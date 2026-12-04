package com.ssh.budget.common.vo;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BaseSearchVO extends BaseVO {
    private static final int DEFAULT_PAGE = 1;          // 기본 시작 페이지 번호 (1페이지)
    private static final int DEFAULT_PAGE_SIZE = 10;    // 기본 페이지당 노출 건수 (10건)

    private Integer pageIndex;              // 현재 페이지 번호 (1부터 시작)
    private Integer pageSize;               // 페이지당 노출 건수 (또는 페이지 바 크기 기준)
    private Integer totalCount;             // 검색 조건에 맞는 전체 데이터 건수
    private Integer firstIndex;             // 조회 시작 오프셋 (0부터 시작, OFFSET용)
    private Integer recordCountPerPage;     // 페이지당 조회 건수 (LIMIT용)
    private Integer rowNum;                 // 목록 내 순번 / 행 번호
    private String searchBgngDt;            // 목록 검색 - 시작일 (YYYY-MM-DD)
    private String searchEndDt;             // 목록 검색 - 종료일 (YYYY-MM-DD)
    private String searchField;             // 목록 검색 - 항목 (''=전체)
    private String searchKeyword;           // 목록 검색 - 검색어
    private String searchBgngYr;            // 목록 검색 - 시작 연도 (YYYY)
    private String searchEndYr;             // 목록 검색 - 종료 연도 (YYYY)
    private String searchBgngYm;            // 목록 검색 - 시작 연월 (YYYY-MM, type=month)
    private String searchEndYm;             // 목록 검색 - 종료 연월 (YYYY-MM, type=month)

    /**
     * 조회 시작 오프셋(OFFSET, 0부터 시작)을 계산해 반환한다.
     */
    public int getResolvedFirstIndex() {
        /**
         * 외부에서 시작 위치를 직접 지정한 경우 해당 값을 우선 사용한다.
         */
        if(firstIndex != null && firstIndex >= 0){
            return firstIndex;
        }

        /**
         * 페이지 번호가 없거나 1 미만인 경우 기본값을 1페이지로 보정한다.
         */
        int size = resolveSize();
        return (getResolvedPageIndex() - DEFAULT_PAGE) * size;
    }

    /**
     * 요청한 페이지 번호를 1 이상, 조회 오프셋을 계산할 수 있는 범위로 보정한다.
     */
    public int getResolvedPageIndex() {
        int page = pageIndex == null ? DEFAULT_PAGE : pageIndex;
        int maxPage = Integer.MAX_VALUE / getResolvedLimit();
        // 너무 큰 페이지는 maxPage로 낮추고, 1보다 작은 값을 1로 올림
        return Math.max(DEFAULT_PAGE, Math.min(page, maxPage));
    }

    /**
     * 전체 건수를 기준으로 현재 페이지 뒤에 조회할 데이터가 있는지 판단한다.
     * 전체 건수를 아직 조회하지 않았다면 false를 반환한다.
     */
    public boolean hasNextPage() {
        return totalCount != null && (long) getResolvedPageIndex() * getResolvedLimit() < totalCount;
    }

    /**
     * SQL의 LIMIT에 사용할 페이지당 조회 건수를 반환한다.
     */
    public int getResolvedLimit(){
        return resolveSize();
    }

    /**
     * 직접 지정한 조회 건수, 페이지 크기, 기본값 순으로 페이지당 건수를 결정한다.
     */
    private int resolveSize(){
        if(recordCountPerPage != null && recordCountPerPage > 0){
            return recordCountPerPage;
        }

        if(pageSize != null && pageSize >= DEFAULT_PAGE){
            return pageSize;
        }

        return DEFAULT_PAGE_SIZE;
    }
}
