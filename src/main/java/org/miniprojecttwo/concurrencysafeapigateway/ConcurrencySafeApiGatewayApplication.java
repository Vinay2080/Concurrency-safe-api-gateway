package org.miniprojecttwo.concurrencysafeapigateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.TimeZone;

@SpringBootApplication
public class ConcurrencySafeApiGatewayApplication {

//    refer to PDF as SRS to develop this project
    public static void main(String[] args) {
        TimeZone.setDefault(TimeZone.getTimeZone("Asia/Kolkata"));
        SpringApplication.run(ConcurrencySafeApiGatewayApplication.class, args);
    }

}
