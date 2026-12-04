package com.ssh.budget.common.vo;

import java.time.LocalDateTime;

public class BaseVO {
    private Long rnum;
    private String delYn;
    private LocalDateTime createAt;
    private LocalDateTime updateAt;

    public String getDelYn(){
        return delYn;
    }
    public void setDelYn(String delYn){
        this.delYn = delYn;
    }

    public LocalDateTime getCreateAt() {
        return createAt;
    }

    public void setCreateAt(LocalDateTime createAt) {
        this.createAt = createAt;
    }

    public LocalDateTime getUpdateAt() {
        return updateAt;
    }

    public void setUpdateAt(LocalDateTime updateAt) {
        this.updateAt = updateAt;
    }
}
