package TruckSewa.service.pricing.impl;

import TruckSewa.dto.request.admin.ConfirmMatchRequest;
import TruckSewa.entity.BookingPriceBreakdown;
import TruckSewa.entity.PricingConfig;
import TruckSewa.repository.PricingConfigRepository;
import TruckSewa.service.pricing.PricingService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class PricingServiceImpl implements PricingService {

    private final PricingConfigRepository pricingConfigRepository;

    @Override
    public BookingPriceBreakdown calculatePrice(ConfirmMatchRequest request) {

        double terraiRate = getConfigValue("TERAI_RATE");
        double hillyRate = getConfigValue("HILLY_RATE");
        double returnDiscountPercent = getConfigValue("RETURN_DISCOUNT_PERCENT");
        double commissionPercent = getConfigValue("COMMISSION_PERCENT");

        double terraiKm = request.getTerraiKm();
        double hillyKm = request.getHillyKm();
        double weightTonnes = request.getWeightTonnes();
        double seasonMultiplier = request.getSeasonMultiplier();

        double basePrice = (terraiKm * weightTonnes * terraiRate)
                + (hillyKm * weightTonnes * hillyRate);

        double returnDiscountAmount = basePrice * returnDiscountPercent / 100;
        double discountedBasePrice = basePrice - returnDiscountAmount;

        double extras = request.getTollCharge()
                + request.getLoadingFee()
                + request.getUnloadingFee()
                + request.getInsuranceCharge()
                + request.getWaitingCharge();

        double subtotal = (discountedBasePrice + extras) * seasonMultiplier;

        double commissionAmount = subtotal * commissionPercent / 100;

        double customerFinalPrice = subtotal + commissionAmount;
        double truckOwnerPayout = subtotal;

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

    private double getConfigValue(String key) {
        PricingConfig config = pricingConfigRepository.findByConfigKey(key)
                .orElseThrow(() -> new RuntimeException(key + " not found!"));
        return Double.parseDouble(config.getConfigValue());
    }
}