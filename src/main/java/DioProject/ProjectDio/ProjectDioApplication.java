package DioProject.ProjectDio;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;


@EnableFeignClients
@SpringBootApplication
public class ProjectDioApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProjectDioApplication.class, args);
	}

}
