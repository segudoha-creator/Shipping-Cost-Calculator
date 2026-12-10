
package se.lexicon.calculator;

import se.lexicon.model.Destination;
import se.lexicon.model.ShippingRequest;
import se.lexicon.model.Speed;
import se.lexicon.service.ShippingCostCalculator;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class StandardDomesticShipping implements ShippingCostCalculator {

    private final double baseCost;
    private final double costPerKg;

    public StandardDomesticShipping(
            @Value("${shipping.domestic.base-cost}") double baseCost,
            @Value("${shipping.domestic.cost-per-kg}") double costPerKg) {
        this.baseCost = baseCost;
        this.costPerKg = costPerKg;
    }

    @Override
    public boolean supports(ShippingRequest r) {
        return r.destination() == Destination.DOMESTIC
                && r.speed() == Speed.STANDARD;
    }

    @PostConstruct
    public void init() {
        System.out.println("Initialized bean: " + getClass().getSimpleName());
    }

    @Override
    public double calculate(ShippingRequest r) {
        return baseCost + costPerKg * r.weightKg();
    }
}
