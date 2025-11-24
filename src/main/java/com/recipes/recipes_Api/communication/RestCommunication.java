package com.recipes.recipes_Api.communication;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

public class RestCommunication {

    public String sendRequest(String uri) {
        System.out.println("Start Sending Request");
        RestTemplate template = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setConnection("keep-alive");
        ResponseEntity responseMsg = template.getForEntity(
                uri,
                String.class
        );
        System.out.println("Response Received :" + responseMsg.getBody().toString());
        System.out.println("End Sending Request");
        return responseMsg.getBody().toString();
    }


}
