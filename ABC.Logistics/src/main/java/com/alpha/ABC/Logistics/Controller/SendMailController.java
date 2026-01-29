package com.alpha.ABC.Logistics.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alpha.ABC.Logistics.DTO.OrderDto;
import com.alpha.ABC.Logistics.DTO.ResponseStructure;
import com.alpha.ABC.Logistics.Entity.Order;
import com.alpha.ABC.Logistics.Service.MailService;
import com.alpha.ABC.Logistics.Service.OrderService;

@RestController
public class SendMailController {
	@Autowired
	MailService mailService;
	
	@GetMapping("/sendmail")
	public void sendMail() {
		String tomail = "j.pavan5803@gmail.com";
		String subject = "This is a sample Mail";
		String content = "This is Dummy Mail please ignore it";
		mailService.sendMail(tomail,subject,content);
	}
	
	
}
