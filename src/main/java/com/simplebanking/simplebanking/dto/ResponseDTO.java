package com.simplebanking.simplebanking.dto;

public class ResponseDTO {

    private String status;
    private String approvalCode;

    public ResponseDTO(String approvalCode, String status) {
        this.status = status;
        this.approvalCode = approvalCode;
    }

    public String getStatus() {
        return status;
    }

    public String getApprovalCode() {
        return approvalCode;
    }

}
