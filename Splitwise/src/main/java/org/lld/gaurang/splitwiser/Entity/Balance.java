package org.lld.gaurang.splitwiser.Entity;

public class Balance {

    public User getPayingUser() {
        return payingUser;
    }

    public void setPayingUser(User payingUser) {
        this.payingUser = payingUser;
    }

    public Integer getAmtInPaisa() {
        return amtInPaisa;
    }

    public void setAmtInPaisa(Integer amtInPaisa) {
        this.amtInPaisa = amtInPaisa;
    }

    public User getLoaningUser() {
        return loaningUser;
    }

    public void setLoaningUser(User loaningUser) {
        this.loaningUser = loaningUser;
    }

    public Balance(User payingUser, Integer amtInPaisa, User loaningUser) {
        this.payingUser = payingUser;
        this.amtInPaisa = amtInPaisa;
        this.loaningUser = loaningUser;
    }

    private User payingUser;

    private Integer amtInPaisa;

    private User loaningUser;
}
