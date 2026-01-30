package com.example.orchidserviceproject.config;

import com.example.orchidserviceproject.entity.Category;
import com.example.orchidserviceproject.entity.Orchid;
import com.example.orchidserviceproject.repositories.CategoryRepository;
import com.example.orchidserviceproject.repositories.OrchidRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {
    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private OrchidRepository orchidRepository;


    @Override
    public void run(String... args) throws Exception {
        if (categoryRepository.count() > 0 || orchidRepository.count() > 0) {
            System.out.println("Data already exists, skipping initialization.");
            return;
        }

        //Create categories
        Category naturalCategory = new Category();
        naturalCategory.setCategoryName("Natural");
        categoryRepository.save(naturalCategory);

        Category hybridCategory = new Category();
        hybridCategory.setCategoryName("Hybrid");
        categoryRepository.save(hybridCategory);

        //Create new orchids
        Orchid orchid = new Orchid();
        orchid.setOrchidName("Phalaenopsis Amabilis");
        orchid.setNatural(true);
        orchid.setPrice(1000.0);
        orchid.setOrchidDescription("The moth orchid is a natural orchid species known for its elegant white flowers resembling moths in flight.");
        orchid.setCategory(naturalCategory);
        orchidRepository.save(orchid);

        Orchid orchid2 = new Orchid();
        orchid2.setOrchidName("Dendrobium Hybrid");
        orchid2.setNatural(false);
        orchid2.setPrice(3000.0);
        orchid2.setOrchidDescription("Dendrobium Hybrid is a popular hybrid orchid known for its vibrant colors and diverse flower shapes.");
        orchid2.setCategory(hybridCategory);
        orchidRepository.save(orchid2);

        System.out.println("Categories and Orchids initialized successfully.");
    }
}
