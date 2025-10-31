package yjh.ontongsal.sharingplanner.sample;

import org.springframework.boot.SpringApplication;
import yjh.ontongsal.sharingplanner.SharingPlannerApplication;

/**
 * TestContainer Sample
 */
public class TestSharingPlannerApplication {

    public static void main(String[] args) {
        SpringApplication.from(SharingPlannerApplication::main)
                .with(TestcontainersConfiguration.class)
                .run(args);
    }

}
