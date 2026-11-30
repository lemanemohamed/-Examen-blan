package enset.ma.discovryms;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class DiscovryMsApplication {

    public static void main(String[] args) {
        SpringApplication.run(DiscovryMsApplication.class, args);
    }

}
