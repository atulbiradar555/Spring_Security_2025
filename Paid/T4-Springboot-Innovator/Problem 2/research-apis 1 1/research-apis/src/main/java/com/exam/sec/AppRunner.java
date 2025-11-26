package com.exam.sec;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.exam.sec.model.UserInfo;
import com.exam.sec.repo.UserInfoRepo;

@Component
public class AppRunner implements CommandLineRunner {

	@Autowired
	UserInfoRepo userInfoRepo;

	@Override
	public void run(String... args) throws Exception {
		UserInfo user1 = new UserInfo("Atul", "123", "PROFESSOR");
		UserInfo user2 = new UserInfo("Ayaj", "123", "STUDENT");
		user1 = userInfoRepo.save(user1);
		user2 = userInfoRepo.save(user2);
	}

}
