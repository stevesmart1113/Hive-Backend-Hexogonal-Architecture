package com.gh.indegobackend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.security.autoconfigure.ReactiveUserDetailsServiceAutoConfiguration;

@SpringBootApplication(exclude = {
    ReactiveUserDetailsServiceAutoConfiguration.class
})
public class IndegoBackendApplication {

  public static void main(String[] args) {
    SpringApplication.run(IndegoBackendApplication.class, args);
  }
}
