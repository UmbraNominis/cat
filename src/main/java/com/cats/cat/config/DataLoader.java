package com.cats.cat.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.cats.cat.entity.Cat;
import com.cats.cat.entity.User;
import com.cats.cat.repository.CatRepository;
import com.cats.cat.repository.UserRepository;

@Configuration
public class DataLoader {
    // Seed data
    @Bean
    CommandLineRunner loadData(UserRepository repoUser, CatRepository repoCat, PasswordEncoder encoder) {
        return args -> {
            // If there are no Users...
            if (repoUser.count() == 0) {

                User user = new User();
                user.setUsername("Johnny");
                user.setPassword(encoder.encode("123"));
                repoUser.save(user);

                User user2 = new User();
                user2.setUsername("Jack");
                user2.setPassword(encoder.encode("123"));
                repoUser.save(user2);

                User user3 = new User();
                user3.setUsername("Jill");
                user3.setPassword(encoder.encode("123"));
                repoUser.save(user3);

                User user4 = new User();
                user4.setUsername("John");
                user4.setPassword(encoder.encode("123"));
                repoUser.save(user4);

                Cat cat1 = new Cat();
                cat1.setName("Dan");
                cat1.setAge(3);
                cat1.setImageUrl("images/cats/cat.avif");
                cat1.setOwner(user);
                repoCat.save(cat1);

                Cat cat2 = new Cat();
                cat2.setName("Ben");
                cat2.setAge(2);
                cat2.setImageUrl("images/cats/coolcat.jpg");
                cat2.setOwner(user);
                repoCat.save(cat2);

                Cat cat3 = new Cat();
                cat3.setName("Bluie");
                cat3.setAge(4);
                cat3.setImageUrl("images/cats/blueyes.jpg");
                cat3.setOwner(user2);
                repoCat.save(cat3);

                Cat cat4 = new Cat();
                cat4.setName("Kyle");
                cat4.setAge(3);
                cat4.setImageUrl("images/cats/cleaning.jpg");
                cat4.setOwner(user2);
                repoCat.save(cat4);

                Cat cat5 = new Cat();
                cat5.setName("Cutie");
                cat5.setAge(2);
                cat5.setImageUrl("images/cats/cute.jpg");
                cat5.setOwner(user3);
                repoCat.save(cat5);

                Cat cat6 = new Cat();
                cat6.setName("James");
                cat6.setAge(5);
                cat6.setImageUrl("images/cats/regal.jpg");
                cat6.setOwner(user3);
                repoCat.save(cat6);

                Cat cat7 = new Cat();
                cat7.setName("Dave");
                cat7.setAge(2);
                cat7.setImageUrl("images/cats/relaxing.jpg");
                cat7.setOwner(user4);
                repoCat.save(cat7);

                Cat cat8 = new Cat();
                cat8.setName("George");
                cat8.setAge(4);
                cat8.setImageUrl("images/cats/resting.jpg");
                cat8.setOwner(user4);
                repoCat.save(cat8);
            }
        };
    }
}
