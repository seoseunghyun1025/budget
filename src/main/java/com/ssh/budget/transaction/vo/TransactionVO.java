package com.ssh.budget.transaction.vo;

import com.ssh.budget.common.vo.BaseVO;
import lombok.Getter;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

@Getter
@Setter
public class TransactionVO extends BaseVO {
    private Long transactionId;             // 거래 고유 ID(PK)
    private Long categoryId;                // 카테고리 ID
    private String title;                   // 거래명 (예: 점심 식사, 구독료)
    private String type;                    // 거래 구분 (수입 / 지출 등)
    private Long amount;                    // 거래 금액
    private String paymentMethod;           // 결제 수단 (현금, 카드, 이체 등)
    private String memo;                    // 거래 메모 / 비고
    // 스프링이 폼에서 받은 날짜 시간을 문자열 LocalDateTime으로 바꿀 때 사용하는 어노테이션
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    private LocalDateTime transactedAt;     // 실제 거래 발생 일시
}
