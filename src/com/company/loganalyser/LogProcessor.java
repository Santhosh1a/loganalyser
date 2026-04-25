package com.company.loganalyser;

public class LogProcessor implements Runnable {

    private String log;

    public LogProcessor(String log){
        this.log = log;
    }

    public void run(){
        System.out.println(Thread.currentThread().getName()
                + " Processing: " + log);
    }
}