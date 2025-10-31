package yjh.ontongsal.sharingcalendar.sample;

import org.springframework.boot.SpringApplication;
import yjh.ontongsal.sharingcalendar.SharingCalendarApplication;

/**
 * TestContainer Sample
 */
public class TestSharingCalendarApplication {

    public static void main(String[] args) {
        SpringApplication.from(SharingCalendarApplication::main)
                .with(TestcontainersConfiguration.class)
                .run(args);
    }

}
