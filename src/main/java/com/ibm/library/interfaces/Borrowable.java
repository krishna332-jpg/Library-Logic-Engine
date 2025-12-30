package com.ibm.library.interfaces;


public interface Borrowable {
    void borrowItem(String memberId);
    void returnItem();
    boolean isAvailable();
}