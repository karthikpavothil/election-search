package com.example.votersearch;

import com.example.votersearch.model.Voter;
import com.example.votersearch.repository.VoterRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class VoterSearchApplication {

    public static void main(String[] args) {
        SpringApplication.run(VoterSearchApplication.class, args);
    }

    @Bean
    CommandLineRunner initData(VoterRepository repo) {
        return args -> {
            if (repo.count() == 0) {
                repo.save(new Voter(1, "Krishnan", "Viswanathan", "/38", "Sreelakshmi"));
                repo.save(new Voter(2, "Sundari", "Krishnan", "/38", "Sreelakshmi"));
                repo.save(new Voter(3, "Vinodapai", "Gopalakrishnapai", "037/18", "Elanjiparampil"));
                repo.save(new Voter(4, "Seetha", "Vinodapai", "037/18", "Elanjiparamp"));
                repo.save(new Voter(5, "Sheena Ajith", "K G Ajith", "038/1G", "Sabari Gardens"));
                repo.save(new Voter(7, "K.K.Shankaran", "K.Kesavan Nambuthiri", "038/2", "Spice Garden D"));
                repo.save(new Voter(8, "Sheela Shankaran", "K.K.Shankaran", "038/2", "Spice Garden D"));
            }
        };
    }
}
