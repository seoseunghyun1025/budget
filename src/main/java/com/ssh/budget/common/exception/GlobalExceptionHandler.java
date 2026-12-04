package com.ssh.budget.common.exception;

import com.ssh.budget.transaction.exception.TransactionNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

// Controller에서 터지는 예외를 한곳에서
@ControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    /**
     * 거래를 찾을 수 없다는 안내 화면을 HTTP 404 상태로 반환한다.
     */
    @ExceptionHandler(TransactionNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String handleTransactionNotFound(TransactionNotFoundException e, Model model) {
        model.addAttribute("errorMessage", e.getMessage());
        return "error/common";
    }

    /**
     * 잘못된 입력으로 발생한 예외를 경고 로그에 기록하고 공통 오류 화면을 반환한다.
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public String handlerIllegalArgument(IllegalArgumentException e, Model model){
        log.warn("잘못된 요청 발생: {}", e.getMessage());
        model.addAttribute("errorMessage", "에러입니다.");
        return "error/common";
    }

    /**
     * 별도 핸들러에서 처리하지 않은 예외의 스택 트레이스를 오류 로그에 기록하고 공통 오류 화면을 반환한다.
     */
    @ExceptionHandler(Exception.class)
    public String handleException(Exception e, Model model){
        log.error("예상치 못한 오류 발생", e);
        model.addAttribute("errorMessage", "에러입니다.");
        return "error/common";
    }
}
