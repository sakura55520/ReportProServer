package dataunity;


import dataunity.core.common.ClassTransformer;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {"dataunity"})
public class DataUnityServerApplication {

    public static void main(String[] args) {
        ClassTransformer.transform();
        SpringApplication.run(DataUnityServerApplication.class, args);
    }

}