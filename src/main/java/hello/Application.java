package hello;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class Application {

    @RequestMapping("/")
    public String home() {
        return "You have successfully created a pipeline that retrieved this source application from an Amazon S3 bucket acting as a source repository and deployed it to an Amazon EC2 instance using AWS CodeDeploy.";
    }

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

}
