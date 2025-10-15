package br.com.pedrocpneto.isobarfm;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class IsobarfmApplication {

	static void main(String[] args) {
        SpringApplication.run(IsobarfmApplication.class, args);
	}

}
