package br.com.pedrocpneto.isobarfm;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class IsobarfmApplication {

	public static void main(String[] args) {
	  //	SpringApplication.run(IsobarfmApplication.class, args);
	    System.out.println(new BandsApiClient().listAllBands());
    }

}
