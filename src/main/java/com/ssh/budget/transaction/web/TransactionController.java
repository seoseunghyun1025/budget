package com.ssh.budget.transaction.web;

import com.ssh.budget.common.vo.BaseSearchVO;
import com.ssh.budget.transaction.service.TransactionService;
import com.ssh.budget.transaction.vo.TransactionType;
import com.ssh.budget.transaction.vo.TransactionVO;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    /**
     * 거래 조회와 저장에 사용할 서비스를 주입받는다.
     */
    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    /**
     * 검색어와 페이지 번호에 맞는 거래를 조회해 목록 화면을 구성한다.
     */
    @GetMapping
    public ModelAndView list(
            @RequestParam(name = "keyword", defaultValue = "") String keyword,
            @RequestParam(name = "page", defaultValue = "1") int page) {
        BaseSearchVO search = new BaseSearchVO();
        search.setSearchKeyword(keyword);
        search.setPageIndex(page);
        int currentPage = search.getResolvedPageIndex();

        ModelAndView view = new ModelAndView("transaction/list");
        view.addObject("transactions", transactionService.selectTransactionList(search));
        view.addObject("totalCount", search.getTotalCount());
        view.addObject("keyword", keyword);
        view.addObject("page", currentPage);
        // 다음 링크를 보여줄지 계산해서 화면에 넘기는 코드
        view.addObject("hasNext", search.hasNextPage());
        return view;
    }

    /**
     * 빈 거래 정보로 등록 폼을 구성한다.
     */
    @GetMapping("/new")
    public ModelAndView newForm() {
        return transactionForm(new TransactionVO());
    }

    /**
     * 거래를 조회해 수정 폼을 구성하고, 거래가 없으면 404 화면을 반환한다.
     */
    @GetMapping("/{transactionId}")
    public ModelAndView detail(@PathVariable("transactionId") Long transactionId) {
        TransactionVO transaction = transactionService.selectTransaction(transactionId);
        return transactionForm(transaction);
    }

    /**
     * 폼으로 제출된 거래를 등록하고 목록으로 이동한다.
     */
    @PostMapping
    public String create(@ModelAttribute TransactionVO transaction) {
        transactionService.insertTransaction(transaction);
        return "redirect:/transactions";
    }

    /**
     * URL의 거래 ID로 거래를 수정한다. 수정된 거래가 없으면 404 화면을 반환한다.
     */
    @PostMapping("/{transactionId}")
    public String update(
            @PathVariable("transactionId") Long transactionId,
            @ModelAttribute TransactionVO transaction) {
        transaction.setTransactionId(transactionId);
        transactionService.updateTransaction(transaction);
        return "redirect:/transactions";
    }

    /**
     * 거래를 삭제하고 목록으로 이동한다. 삭제된 거래가 없으면 404 화면을 반환한다.
     */
    @PostMapping("/{transactionId}/delete")
    public String delete(@PathVariable("transactionId") Long transactionId) {
        transactionService.deleteTransaction(transactionId);
        return "redirect:/transactions";
    }

    /**
     * 거래 정보와 선택할 수 있는 거래 유형을 등록·수정 공용 폼에 담는다.
     */
    private ModelAndView transactionForm(TransactionVO transaction) {
        ModelAndView view = new ModelAndView("transaction/form");
        view.addObject("transaction", transaction);
        // EXPENSE, INCONE 배열에 담겨 반환
        view.addObject("transactionTypes", TransactionType.values());
        return view;
    }
}
