package TruckSewa.loader;

import TruckSewa.entity.PricingConfig;
import TruckSewa.repository.PricingConfigRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Component
public class PricingConfigDataLoader implements CommandLineRunner {

    private final PricingConfigRepository pricingConfigRepository;

    public PricingConfigDataLoader(PricingConfigRepository pricingConfigRepository) {
        this.pricingConfigRepository = pricingConfigRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (pricingConfigRepository.count() > 0) {
            System.out.println("Pricing config already seeded. Skipping...");
            return;
        }

        List<PricingConfig> configs = new ArrayList<>();

        configs.add(new PricingConfig(null, "TERAI_RATE", "5.5", "Rate per km per tonne in Terai", LocalDateTime.now()));
        configs.add(new PricingConfig(null, "HILLY_RATE", "8.0", "Rate per km per tonne in Hilly", LocalDateTime.now()));
        configs.add(new PricingConfig(null, "RETURN_DISCOUNT_PERCENT", "20", "20% discount for return trips", LocalDateTime.now()));
        configs.add(new PricingConfig(null, "COMMISSION_PERCENT", "10", "10% platform commission", LocalDateTime.now()));

        pricingConfigRepository.saveAll(configs);
        System.out.println("✅ Pricing config seeded successfully!");
    }
}