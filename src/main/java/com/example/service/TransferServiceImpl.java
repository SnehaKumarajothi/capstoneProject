package com.example.service;

import com.example.dto.TransferRequestDto;
import com.example.entity.Account;
import com.example.entity.TransactionLog;
import com.example.enums.AccountStatus;
import com.example.enums.TransactionStatus;
import com.example.exception.AccountNotActiveException;
import com.example.exception.InsufficientBalanceException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import org.springframework.web.reactive.function.client.WebClient;

@Service("transferService")
public class TransferServiceImpl implements TransferService{

    @Autowired
    private AccountService accountService;
    @Autowired
    private TransactionLogService transactionLogService;
    @Autowired
    private WebClient.Builder webClientBuilder;

    /*
    checks if the transfer request is valid. 
    Throws RuntimExceptions: AccountNotFoundException, AccountNotActiveException, InsufficientBalanceException
    */
    @Override
    public boolean isValidTransfer(TransferRequestDto transferRequestDto){

            // does account exist?
            Account fromAccount = accountService.getAccountById(transferRequestDto.fromAccountId());
            Account toAccount = accountService.getAccountById(transferRequestDto.toAccountId());

            // status active?
            if (!(fromAccount.getStatus() == AccountStatus.active && toAccount.getStatus() == AccountStatus.active)){
                throw new AccountNotActiveException("Account not active");
            }

            // sufficient balance?
        if (fromAccount.getBalance() < transferRequestDto.amount()){
            throw new InsufficientBalanceException("Insufficient balance, Your Current balance is: Rs." + fromAccount.getBalance());
        }

        return true;
    }

    // Calculate the reward points for a transaction
    @Override
    public Integer calculateReward(TransferRequestDto transferRequestDto) {
        // Assuming 1 reward point for every Rs. 100 transferred
        if (transferRequestDto.amount() > 100 && transferRequestDto.toAccountId() != transferRequestDto.fromAccountId()) {
            Integer reward = transferRequestDto.amount() / 100;
            return reward;
        } else {
            return 0; 
        }
    }
    // Execute the transfer 
    @Transactional
    @Override
    public void executeTransfer(TransferRequestDto transferRequestDto){
        Account fromAccount = accountService.getAccountById(transferRequestDto.fromAccountId());
        Account toAccount = accountService.getAccountById(transferRequestDto.toAccountId());
        fromAccount.setBalance(fromAccount.getBalance() - transferRequestDto.amount());
        fromAccount.setReward(fromAccount.getReward() + calculateReward(transferRequestDto));
        toAccount.setBalance(toAccount.getBalance() + transferRequestDto.amount());
        accountService.updateAccount(fromAccount);
        accountService.updateAccount(toAccount);

    }
    
    // triggers the email notification after transfer
    public String sendEmail(TransferRequestDto transferRequestDto) {
        // logic to make transfer
        String emailMessage ="Transfer of Rs." + transferRequestDto.amount() + " from account " + transferRequestDto.fromAccountId() + " to account " + transferRequestDto.toAccountId() + " successful.";

        // trigger kafka producer to send email
                return webClientBuilder.build()
                .post()
                .uri("http://localhost:8082/sendMessage")
                .bodyValue(emailMessage)
                .retrieve()
                .bodyToMono(String.class)
                .map(response -> "Response from kafka producer is:  " + response)
                .block();
    }

    @Override
    public void transfer(TransferRequestDto transferRequestDto) {
        isValidTransfer(transferRequestDto);
        executeTransfer(transferRequestDto);
        String responseFromEmail = sendEmail(transferRequestDto);
        System.out.println(responseFromEmail);
    }

    }

