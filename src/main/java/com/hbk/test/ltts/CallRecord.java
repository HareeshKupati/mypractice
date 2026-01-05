package com.hbk.test.ltts;

public class CallRecord {

    String caller;
    String receiver;
    int duration;

    public CallRecord(String caller, String receiver, int duration) {
        this.caller = caller;
        this.receiver = receiver;
        this.duration = duration;
    }

    public String getCaller() {
        return caller;
    }

    public void setCaller(String caller) {
        this.caller = caller;
    }

    public String getReceiver() {
        return receiver;
    }

    public void setReceiver(String receiver) {
        this.receiver = receiver;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

}
