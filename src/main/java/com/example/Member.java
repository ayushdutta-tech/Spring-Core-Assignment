package com.example;

public class Member {
    private String memberId;
    private String memberName;

    public void setMemberId(String memberId) {
        this.memberId = memberId;
    }

    public void setMemberName(String memberName) {
        this.memberName = memberName;
    }

    @Override
    public String toString() {
        return "Member ID : " + memberId + " | Member Name : " + memberName;
    }
}
