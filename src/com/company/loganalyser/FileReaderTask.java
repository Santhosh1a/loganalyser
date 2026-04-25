package com.company.loganalyser;

public class FileReaderTask implements Runnable {

    private String fileName;

    public FileReaderTask(String fileName){
        this.fileName = fileName;
    }

    public void run(){
        System.out.println("Reading file: " + fileName);
    }
}