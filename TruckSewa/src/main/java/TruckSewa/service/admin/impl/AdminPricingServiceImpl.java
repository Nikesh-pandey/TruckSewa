package TruckSewa.service.admin.impl;



import TruckSewa.dto.request.admin.ConfirmMatchRequest;
import TruckSewa.entity.BookingPriceBreakdown;
import TruckSewa.entity.PricingConfig;
import TruckSewa.repository.PricingConfigRepository;
import TruckSewa.service.admin.AdminPricingService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class  AdminPricingServiceImpl implements AdminPricingService {

    private final PricingConfigRepository pricingConfigRepository;

    @Override
    public BookingPriceBreakdown calculatePrice(ConfirmMatchRequest request) {

        // Step 1: Get rates from PricingConfig
        double terraiRate = getConfigValue("TERAI_RATE");
        double hillyRate = getConfigValue("HILLY_RATE");
        double returnDiscountPercent = getConfigValue("RETURN_DISCOUNT_PERCENT");
        double commissionPercent = getConfigValue("COMMISSION_PERCENT");

        // Step 2: Get values from request
        double terraiKm = request.getTerraiKm();
        double hillyKm = request.getHillyKm();
        double weightTonnes = request.getWeightTonnes();
        double seasonMultiplier = request.getSeasonMultiplier();

        // Step 3: Calculate base price
        double basePrice = (terraiKm * weightTonnes * terraiRate)
                + (hillyKm * weightTonnes * hillyRate);

        // Step 4: Apply return discount
        double returnDiscountAmount = basePrice * returnDiscountPercent / 100;
        double discountedBasePrice = basePrice - returnDiscountAmount;

        // Step 5: Add extras
        double extras = request.getTollCharge()
                + request.getLoadingFee()
                + request.getUnloadingFee()
                + request.getInsuranceCharge()
                + request.getWaitingCharge();

        // Step 6: Calculate subtotal
        double subtotal = (discountedBasePrice + extras) * seasonMultiplier;

        // Step 7: Calculate commission
        double commissionAmount = subtotal * commissionPercent / 100;

        // Step 8: Final prices
        double customerFinalPrice = subtotal + commissionAmount;
        double truckOwnerPayout = subtotal;

        // Step 9: Build and return breakdown
        BookingPriceBreakdown breakdown = new BookingPriceBreakdown();
        breakdown.setTerraiKm(terraiKm);
        breakdown.setHillyKm(hillyKm);
        breakdown.setWeightTonnes(weightTonnes);
        breakdown.setTerraiRate(terraiRate);
        breakdown.setHillyRate(hillyRate);
        breakdown.setBasePrice(basePrice);
        breakdown.setReturnDiscountPercent(returnDiscountPercent);
        breakdown.setReturnDiscountAmount(returnDiscountAmount);
        breakdown.setDiscountedBasePrice(discountedBasePrice);
        breakdown.setTollCharge(request.getTollCharge());
        breakdown.setLoadingFee(request.getLoadingFee());
        breakdown.setUnloadingFee(request.getUnloadingFee());
        breakdown.setInsuranceCharge(request.getInsuranceCharge());
        breakdown.setWaitingCharge(request.getWaitingCharge());
        breakdown.setSeasonMultiplier(seasonMultiplier);
        breakdown.setSubtotal(subtotal);
        breakdown.setCommissionPercent(commissionPercent);
        breakdown.setCommissionAmount(commissionAmount);
        breakdown.setCustomerFinalPrice(customerFinalPrice);
        breakdown.setTruckOwnerPayout(truckOwnerPayout);

        return breakdown;
    }

    // Helper method to get config value
    private double getConfigValue(String key) {
        PricingConfig config = pricingConfigRepository.findByConfigKey(key)
                .orElseThrow(() -> new RuntimeException(key + " not found in pricing config!"));
        return Double.parseDouble(config.getConfigValue());
    }
}
