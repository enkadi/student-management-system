package com.kwameadi.fullstackapp.student;


import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.util.List;

@Configuration
public class StudentConfig {

    @Bean
CommandLineRunner commandLineRunner(StudentRepository repository){
    return args -> {
        Student emmanuel = new Student( "Emmanuel Adi", "adiemmanuel670@gmail.com"
                , LocalDate.of(2005, 3, 19));

        Student alex = new Student("Alex Adi", "alex@gmail.com"
                , LocalDate.of(2005, 9, 19));

        repository.saveAll(List.of(emmanuel, alex));
    };
}
}
