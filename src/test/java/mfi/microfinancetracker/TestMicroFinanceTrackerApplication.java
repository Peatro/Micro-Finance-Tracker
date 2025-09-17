package mfi.microfinancetracker;

import org.springframework.boot.SpringApplication;

public class TestMicroFinanceTrackerApplication {

    public static void main(String[] args) {
        SpringApplication.from(MicroFinanceTrackerApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
