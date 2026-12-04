package com.ssh.budget.transaction.mapper;

import com.ssh.budget.common.vo.BaseSearchVO;
import com.ssh.budget.transaction.vo.TransactionVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface TransactionMapper {
    /**
     * 거래 내역 수를 조회한다.
     */
    int selectTransactionCount(BaseSearchVO searchVO);

    /**
     * 거래 내역을 조회한다.
     */
    List<TransactionVO> selectTransactionList(BaseSearchVO searchVO);

    /**
     * 거래 내역 단건을 조회한다.
     */
    TransactionVO selectTransaction(Long transactionId);

    /**
     * 거래 내역을 입력한다.
     */
    int insertTransaction(TransactionVO transactionVO);

    /**
     * 거래 내역을 수정한다.
     */
    int updateTransaction(TransactionVO transactionVO);

    /**
     * 거래 내역을 제거한다.
     */
    int deleteTransaction(Long transactionId);
}
