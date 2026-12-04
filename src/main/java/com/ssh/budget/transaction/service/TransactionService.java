package com.ssh.budget.transaction.service;

import com.ssh.budget.common.vo.BaseSearchVO;
import com.ssh.budget.transaction.vo.TransactionVO;

import java.util.List;

public interface TransactionService {
    List<TransactionVO> selectTransactionList(BaseSearchVO baseSearchVO);

    TransactionVO selectTransaction(Long transactionId);

    int insertTransaction(TransactionVO transactionVO);

    int updateTransaction(TransactionVO transactionVO);

    int deleteTransaction(Long transactionId);
}
