package com.starter.agendamento_service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication
public class AgendamentoServiceApplication {
	public static void main(String[] args) {
		SpringApplication.run(AgendamentoServiceApplication.class, args);
	}

}
