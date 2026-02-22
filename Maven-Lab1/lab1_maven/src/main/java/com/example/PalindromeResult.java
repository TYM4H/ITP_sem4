package com.example;

public class PalindromeResult {
    private String value;
    private boolean palindrome;
    
    public PalindromeResult(String value, boolean palindrome) {
        this.value = value;
        this.palindrome = palindrome;
    }

    public PalindromeResult() {
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public boolean isPalindrome() {
        return palindrome;
    }

    public void setPalindrome(boolean palindrome) {
        this.palindrome = palindrome;
    }

}
