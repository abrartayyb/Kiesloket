package com.example.electionsbackend.dto.response;

public class LogInResponseDto {
    /**
     * messages that might be returned to the user depending on Login process succes
     */
    String returnMessage;
    boolean success;

    public String getReturnMessage() {
        return returnMessage;
    }

    public void setReturnMessage(String returnMessage) {
        this.returnMessage = returnMessage;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public boolean isSuccess() {
        return success;
    }
}
