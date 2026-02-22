package com.example;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Main {
    private static final Logger logger = LoggerFactory.getLogger(Main.class);

    public static String reverseString(String original) {
        logger.debug("Reversing string: {}", original);
        StringBuilder sb = new StringBuilder();
        for (int i = original.length() - 1; i >= 0; i--) {
            sb.append(original.charAt(i));
        }  
        String reversed = sb.toString();
        logger.debug("Reversed string: {}", reversed);
        return reversed;
    }
    public static boolean isPalindrome(String s) {
        String reversed = reverseString(s);
        boolean result = s.equals(reversed);
        logger.info("Checking if '{}' is a palindrome: {}", s, result);
        return result;
    }
    public static void main(String[] args) {
        if (args.length == 0 ){
            logger.warn("No input strings provided.");
            return;
        }
        for (String s : args) {
            boolean result = isPalindrome(s);

            PalindromeResult pr = new PalindromeResult(s, result);
            
            try {
                String json = JsonUtil.toJson(pr);
                logger.info("JSON: {}", json);
            
                PalindromeResult restored = JsonUtil.fromJson(json);
                logger.info("Restored object: value={}, palindrome={}",
                        restored.getValue(), restored.isPalindrome());
            } catch (Exception e) {
                logger.error("Error during JSON processing", e);
            }
        }
    }
}
