package com.cafefinder.backend.config;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.cafefinder.backend.entity.Cafe;
import com.cafefinder.backend.entity.Cafe.NoiseLevel;
import com.cafefinder.backend.entity.Cafe.PowerOutlets;
import com.cafefinder.backend.entity.Cafe.SeatingCapacity;
import com.cafefinder.backend.repository.CafeRepository;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedCafe(CafeRepository cafeRepository) {
        return args -> {
            if (cafeRepository.count() == 0){
                Cafe c1 = new Cafe();
                c1.setName("Cafe Deccan Brews");
                c1.setAddress("Shop No 15, 16, 17, Staff Headquarter Rd, ABC Rutuja Elegance, near Akurdi Railway Station Rd.");
                c1.setLatitude(18.6505);
                c1.setLongitude(73.7786);
                c1.setHasWifi(true);
                c1.setNoiseLevel(NoiseLevel.QUIET);
                c1.setPowerOutlets(PowerOutlets.PLENTY);
                c1.setSeatingCapacity(SeatingCapacity.LARGE);
                c1.setAvgRating(new BigDecimal("4.60"));

                Cafe c2 = new Cafe();
                c2.setName("Wanderlust Bistro");
                c2.setAddress("Shop No. 11 & 12, La Regalia, Akurdi Railway Station Rd, Sector 26");
                c2.setLatitude(18.6502);
                c2.setLongitude(73.7662);
                c2.setHasWifi(true);
                c2.setNoiseLevel(NoiseLevel.MODERATE);
                c2.setPowerOutlets(PowerOutlets.NONE);
                c2.setSeatingCapacity(SeatingCapacity.SMALL);
                c2.setAvgRating(new BigDecimal("4.30"));

                Cafe c3 = new Cafe();
                c3.setName("Cafe Phoolaura");
                c3.setAddress("Shri Mhalsakant Vidyalaya Rd, Sector 27A, Pradhikaran, Nigdi/Akurdi");
                c3.setLatitude(18.6517);
                c3.setLongitude(73.7684);
                c3.setHasWifi(true);
                c3.setNoiseLevel(NoiseLevel.MODERATE);
                c3.setPowerOutlets(PowerOutlets.LIMITED);
                c3.setSeatingCapacity(SeatingCapacity.MEDIUM);
                c3.setAvgRating(new BigDecimal("4.90"));

                Cafe c4 = new Cafe();
                c4.setName("La Segreto Cafe");
                c4.setAddress("Near Vitthal Rukmini Mandir, Sector 25, Pradhikaran, Nigdi");
                c4.setLatitude(18.6609375);
                c4.setLongitude(73.7700625);
                c4.setHasWifi(true);
                c4.setNoiseLevel(NoiseLevel.MODERATE);
                c4.setPowerOutlets(PowerOutlets.NONE);
                c4.setSeatingCapacity(SeatingCapacity.SMALL);
                c4.setAvgRating(new BigDecimal("4.40"));

                Cafe c5 = new Cafe();
                c5.setName("Faraway Roasters - Mumbai");
                c5.setAddress("Bandra West, Mumbai");
                c5.setLatitude(19.0596);
                c5.setLongitude(72.8295);
                c5.setHasWifi(true);
                c5.setPowerOutlets(PowerOutlets.PLENTY);
                c5.setNoiseLevel(NoiseLevel.MODERATE);
                c5.setSeatingCapacity(SeatingCapacity.LARGE);
                c5.setAvgRating(new BigDecimal("4.30"));

                cafeRepository.saveAll(List.of(c1, c2, c3, c4, c5));
                System.out.println("Seeded 5 sample cafes into MariaDB.");
            }
        };
    }
}