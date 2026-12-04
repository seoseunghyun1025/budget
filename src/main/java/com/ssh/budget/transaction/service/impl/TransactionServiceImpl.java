package com.ssh.budget.transaction.service.impl;

import com.ssh.budget.common.vo.BaseSearchVO;
import com.ssh.budget.transaction.exception.TransactionNotFoundException;
import com.ssh.budget.transaction.mapper.TransactionMapper;
import com.ssh.budget.transaction.service.TransactionService;
import com.ssh.budget.transaction.vo.TransactionVO;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

import static com.ssh.budget.transaction.vo.TransactionType.EXPENSE;
import static com.ssh.budget.transaction.vo.TransactionType.INCOME;

@Service
// 클래스 안의 메소드들을 기본적으로 읽기 전용 트랜잭션으로 실행하겠다는 뜻
@Transactional(readOnly = true)
public class TransactionServiceImpl implements TransactionService {

    private static final String NOT_DELETED = "N";

    private final TransactionMapper transactionMapper;

    public TransactionServiceImpl(TransactionMapper transactionMapper){
        this.transactionMapper = transactionMapper;
    }

    @Override
    public List<TransactionVO> selectTransactionList(BaseSearchVO searchVO) {
        BaseSearchVO condition = (searchVO != null) ? searchVO : new BaseSearchVO();

        int totalCount = transactionMapper.selectTransactionCount(condition);
        condition.setTotalCount(totalCount);

        if(totalCount == 0){
            //내용이 비어 있고 수정할 수 없는 불변 List를 반환하는 메소드
            return Collections.emptyList();
        }

        return transactionMapper.selectTransactionList(condition);
    }

    @Override
    public TransactionVO selectTransaction(Long transactionId) {
        validateId(transactionId, "유효하지 않은 거래 ID입니다: " + transactionId);
        TransactionVO transaction = transactionMapper.selectTransaction(transactionId);
        if (transaction == null) {
            throw new TransactionNotFoundException();
        }
        return transaction;
    }

    @Override
    @Transactional
    public int insertTransaction(TransactionVO transactionVO) {
        validateTransaction(transactionVO);

        transactionVO.setDelYn(NOT_DELETED);

        // 시간이 비어있다면 현재 날짜와 시간으로 채움
        if(transactionVO.getTransactedAt() == null){
            transactionVO.setTransactedAt(LocalDateTime.now());
        }

        return transactionMapper.insertTransaction(transactionVO);
    }

    @Override
    @Transactional
    public int updateTransaction(TransactionVO transactionVO) {
        validateTransaction(transactionVO);
        validateId(transactionVO.getTransactionId(), "유효하지 않은 거래 ID입니다: " + transactionVO.getTransactionId());

        // 수정된 행의 개수 반환
        return requireAffectedRowCount(transactionMapper.updateTransaction(transactionVO));
    }

    @Override
    @Transactional
    public int deleteTransaction(Long transactionId) {
        validateId(transactionId, "유효하지 않은 거래 ID입니다: " + transactionId);

        //삭제된 행의 개수가 반환
        return requireAffectedRowCount(transactionMapper.deleteTransaction(transactionId));
    }

    /**
     * 변경된 행이 없으면 거래 없음 예외를 던지고, 변경된 행이 있으면 그 건수를 반환한다.
     */
    private int requireAffectedRowCount(int affectedRowCount) {
        if (affectedRowCount == 0) {
            throw new TransactionNotFoundException();
        }
        return affectedRowCount;
    }

    private void validateId(Long transactionId, String message){
        if(transactionId == null || transactionId <= 0){
            throw new IllegalArgumentException(message);
        }
    }

    private void validateTransaction(TransactionVO transactionVO){
        if(transactionVO == null){
            throw new IllegalArgumentException("거래 정보가 비어 있습니다.");
        }
        if(transactionVO.getTitle() == null || transactionVO.getTitle().isBlank()){
            throw new IllegalArgumentException("거래명은 필수입니다.");
        }
        String type = transactionVO.getType();
        if (!EXPENSE.name().equals(type) && !INCOME.name().equals(type)) {
            throw new IllegalArgumentException("거래 구분은 EXPENSE 또는 INCOME이어야 합니다.");
        }
        if(transactionVO.getAmount() == null || transactionVO.getAmount() <= 0){
            throw new IllegalArgumentException("거래 금액은 0보다 커야 합니다.");
        }
    }
}
