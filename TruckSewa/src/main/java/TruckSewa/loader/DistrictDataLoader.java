package TruckSewa.loader;

import TruckSewa.entity.District;
import TruckSewa.enums.TerrainType;
import TruckSewa.repository.DistrictRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.util.ArrayList;
import java.util.List;
@AllArgsConstructor
@Component
public class DistrictDataLoader implements CommandLineRunner {

    private final DistrictRepository districtRepository;


    @Override
    public void run(String... args) throws Exception {

        // If districts already exist, skip
        if (districtRepository.count() > 0) {
            System.out.println("Districts already seeded. Skipping...");
            return;
        }

        // Create empty list
        List<District> districts = new ArrayList<>();

        // Province 1
        districts.add(new District(null, "ILA", "Ilam", TerrainType.HILLY, "Province 1"));
        districts.add(new District(null, "PAN", "Panchthar", TerrainType.HILLY, "Province 1"));
        districts.add(new District(null, "TAP", "Taplejung", TerrainType.HILLY, "Province 1"));
        districts.add(new District(null, "SAN", "Sankhuwasabha", TerrainType.HILLY, "Province 1"));
        districts.add(new District(null, "SOL", "Solukhumbu", TerrainType.HILLY, "Province 1"));
        districts.add(new District(null, "OKH", "Okhaldhunga", TerrainType.HILLY, "Province 1"));
        districts.add(new District(null, "KHO", "Khotang", TerrainType.HILLY, "Province 1"));
        districts.add(new District(null, "BHO", "Bhojpur", TerrainType.HILLY, "Province 1"));
        districts.add(new District(null, "DHA", "Dhankuta", TerrainType.HILLY, "Province 1"));
        districts.add(new District(null, "TER", "Terhathum", TerrainType.HILLY, "Province 1"));
        districts.add(new District(null, "MOR", "Morang", TerrainType.TERAI, "Province 1"));
        districts.add(new District(null, "SUN", "Sunsari", TerrainType.TERAI, "Province 1"));
        districts.add(new District(null, "UDA", "Udayapur", TerrainType.HILLY, "Province 1"));
        districts.add(new District(null, "SIR", "Siraaha", TerrainType.TERAI, "Province 1"));
        districts.add(new District(null, "SAP", "Saptari", TerrainType.TERAI, "Province 1"));

        // Province 2
        districts.add(new District(null, "PAR", "Parsa", TerrainType.TERAI, "Province 2"));
        districts.add(new District(null, "BAR", "Bara", TerrainType.TERAI, "Province 2"));
        districts.add(new District(null, "RAU", "Rautahat", TerrainType.TERAI, "Province 2"));
        districts.add(new District(null, "SAR", "Sarlahi", TerrainType.TERAI, "Province 2"));
        districts.add(new District(null, "MAH", "Mahottari", TerrainType.TERAI, "Province 2"));
        districts.add(new District(null, "DHN", "Dhanusa", TerrainType.TERAI, "Province 2"));
        districts.add(new District(null, "SI2", "Siraha", TerrainType.TERAI, "Province 2"));
        districts.add(new District(null, "SAU", "Sauaha", TerrainType.TERAI, "Province 2"));

        // Bagmati Province
        districts.add(new District(null, "KTM", "Kathmandu", TerrainType.HILLY, "Bagmati"));
        districts.add(new District(null, "LAL", "Lalitpur", TerrainType.HILLY, "Bagmati"));
        districts.add(new District(null, "BHK", "Bhaktapur", TerrainType.HILLY, "Bagmati"));
        districts.add(new District(null, "NUW", "Nuwakot", TerrainType.HILLY, "Bagmati"));
        districts.add(new District(null, "RAS", "Rasuwa", TerrainType.HILLY, "Bagmati"));
        districts.add(new District(null, "DHD", "Dhading", TerrainType.HILLY, "Bagmati"));
        districts.add(new District(null, "MKW", "Makwanpur", TerrainType.HILLY, "Bagmati"));
        districts.add(new District(null, "CHI", "Chitwan", TerrainType.TERAI, "Bagmati"));
        districts.add(new District(null, "SNH", "Sindhuli", TerrainType.HILLY, "Bagmati"));
        districts.add(new District(null, "RMC", "Ramechhap", TerrainType.HILLY, "Bagmati"));
        districts.add(new District(null, "DOL", "Dolakha", TerrainType.HILLY, "Bagmati"));
        districts.add(new District(null, "SIN", "Sindhupalchok", TerrainType.HILLY, "Bagmati"));
        districts.add(new District(null, "KAV", "Kavrepalanchok", TerrainType.HILLY, "Bagmati"));

        // Gandaki Province
        districts.add(new District(null, "KAS", "Kaski", TerrainType.HILLY, "Gandaki"));
        districts.add(new District(null, "TAN", "Tanahun", TerrainType.HILLY, "Gandaki"));
        districts.add(new District(null, "SYA", "Syangja", TerrainType.HILLY, "Gandaki"));
        districts.add(new District(null, "LAM", "Lamjung", TerrainType.HILLY, "Gandaki"));
        districts.add(new District(null, "GOR", "Gorkha", TerrainType.HILLY, "Gandaki"));
        districts.add(new District(null, "MNA", "Manang", TerrainType.HILLY, "Gandaki"));
        districts.add(new District(null, "MUS", "Mustang", TerrainType.HILLY, "Gandaki"));
        districts.add(new District(null, "MYA", "Myagdi", TerrainType.HILLY, "Gandaki"));
        districts.add(new District(null, "BAG", "Baglung", TerrainType.HILLY, "Gandaki"));
        districts.add(new District(null, "NAW", "Nawalpur", TerrainType.TERAI, "Gandaki"));

        // Lumbini Province
        districts.add(new District(null, "RUP", "Rupandehi", TerrainType.TERAI, "Lumbini"));
        districts.add(new District(null, "KAP", "Kapilvastu", TerrainType.TERAI, "Lumbini"));
        districts.add(new District(null, "ARG", "Arghakhanchi", TerrainType.HILLY, "Lumbini"));
        districts.add(new District(null, "GUL", "Gulmi", TerrainType.HILLY, "Lumbini"));
        districts.add(new District(null, "PAL", "Palpa", TerrainType.HILLY, "Lumbini"));
        districts.add(new District(null, "DAN", "Dang", TerrainType.TERAI, "Lumbini"));
        districts.add(new District(null, "BNK", "Banke", TerrainType.TERAI, "Lumbini"));
        districts.add(new District(null, "BRD", "Bardiya", TerrainType.TERAI, "Lumbini"));
        districts.add(new District(null, "ROL", "Rolpa", TerrainType.HILLY, "Lumbini"));
        districts.add(new District(null, "RUK", "Rukum East", TerrainType.HILLY, "Lumbini"));
        districts.add(new District(null, "PYU", "Pyuthan", TerrainType.HILLY, "Lumbini"));

        // Karnali Province
        districts.add(new District(null, "SUR", "Surkhet", TerrainType.HILLY, "Karnali"));
        districts.add(new District(null, "DAI", "Dailekh", TerrainType.HILLY, "Karnali"));
        districts.add(new District(null, "JAJ", "Jajarkot", TerrainType.HILLY, "Karnali"));
        districts.add(new District(null, "DLP", "Dolpa", TerrainType.HILLY, "Karnali"));
        districts.add(new District(null, "HUM", "Humla", TerrainType.HILLY, "Karnali"));
        districts.add(new District(null, "JUM", "Jumla", TerrainType.HILLY, "Karnali"));
        districts.add(new District(null, "KLK", "Kalikot", TerrainType.HILLY, "Karnali"));
        districts.add(new District(null, "MUG", "Mugu", TerrainType.HILLY, "Karnali"));
        districts.add(new District(null, "RK2", "Rukum West", TerrainType.HILLY, "Karnali"));
        districts.add(new District(null, "SAL", "Salyan", TerrainType.HILLY, "Karnali"));

        // Sudurpashchim Province
        districts.add(new District(null, "KAI", "Kailali", TerrainType.TERAI, "Sudurpashchim"));
        districts.add(new District(null, "KAN", "Kanchanpur", TerrainType.TERAI, "Sudurpashchim"));
        districts.add(new District(null, "DOD", "Doti", TerrainType.HILLY, "Sudurpashchim"));
        districts.add(new District(null, "BAI", "Baitadi", TerrainType.HILLY, "Sudurpashchim"));
        districts.add(new District(null, "DAD", "Dadeldhura", TerrainType.HILLY, "Sudurpashchim"));
        districts.add(new District(null, "ACH", "Achham", TerrainType.HILLY, "Sudurpashchim"));
        districts.add(new District(null, "BJR", "Bajura", TerrainType.HILLY, "Sudurpashchim"));
        districts.add(new District(null, "BJH", "Bajhang", TerrainType.HILLY, "Sudurpashchim"));
        districts.add(new District(null, "DAR", "Darchula", TerrainType.HILLY, "Sudurpashchim"));

        districtRepository.saveAll(districts);
        System.out.println("Districts seeded successfully!");
    }
}