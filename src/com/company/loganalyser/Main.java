package com.company.loganalyser;

public class Main {
    public static void main(String[] args) {

        Thread t1 = new Thread(new FileReaderTask("server1.log"));
        Thread t2 = new Thread(new FileReaderTask("server2.log"));

        Thread p1 = new Thread(new LogProcessor("Error Log"));
        Thread p2 = new Thread(new LogProcessor("Warning Log"));
        Thread s=new Thread(new FileReaderTask("task1.txt"));
        s.start();
        t1.start();
        t2.start();
        p1.start();
        try {
            s.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        try {
            t1.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        try {
            t2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
       
        try {
            p1.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        p2.start();
        try {
            p2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}