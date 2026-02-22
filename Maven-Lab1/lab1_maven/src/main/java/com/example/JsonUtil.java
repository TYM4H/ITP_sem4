package com.example;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class JsonUtil {
    
    private static final Logger logger = LoggerFactory.getLogger(JsonUtil.class);
    private static final ObjectMapper mapper = new ObjectMapper();

    public static String toJson(PalindromeResult result) throws com.fasterxml.jackson.core.JsonProcessingException {
        logger.info("Serializing object to JSON");
        return mapper.writeValueAsString(result);
    }

    public static PalindromeResult fromJson(String json) throws com.fasterxml.jackson.core.JsonProcessingException {
        logger.info("Deserializing JSON to object");
        return mapper.readValue(json, PalindromeResult.class);
    }
}
