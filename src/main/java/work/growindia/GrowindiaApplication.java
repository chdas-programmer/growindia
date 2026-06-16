package work.growindia;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import java.net.UnknownHostException;

@SpringBootApplication
@EntityScan("work.growindia")
@EnableJpaRepositories("work.growindia")
public class GrowindiaApplication {

	public static void main(String[] args) throws UnknownHostException {
        System.out.println(
                java.net.InetAddress.getLocalHost().getHostAddress()
        );
        System.out.println("IPv4 forced = " + System.getProperty("java.net.preferIPv4Stack"));

        SpringApplication.run(GrowindiaApplication.class, args);

	}

}
