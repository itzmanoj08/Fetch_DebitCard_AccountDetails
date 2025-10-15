package com.dukhan.bank.FetchAccountDetails;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class FetchAccountDetailsApplicationTests {

	@Test
	void contextLoads() {
        assertDoesNotThrow(()->FetchAccountDetailsApplication.main(new String[]{}));
	}

}
