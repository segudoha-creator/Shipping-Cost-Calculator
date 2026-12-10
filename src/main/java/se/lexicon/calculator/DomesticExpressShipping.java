
package se.lexicon.calculator;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import se.lexicon.model.Destination;
import se.lexicon.model.ShippingRequest;
import se.lexicon.model.Speed;
import se.lexicon.service.ShippingCostCalculator;

@Component
public class DomesticExpressShipping implements ShippingCostCalculator {

    private final double baseCost;
    private final double costPerKg;

    public DomesticExpressShipping(
            @Value("${shipping.domestic-express.base-cost}") double baseCost,
            @Value("${shipping.domestic-express.cost-per-kg}") double costPerKg) {
        this.baseCost = baseCost;
        this.costPerKg = costPerKg;
    }

    @PostConstruct
    public void init() {
        System.out.println("Initialized bean: " + getClass().getSimpleName());
    }

    @Override
    public boolean supports(ShippingRequest req) {
        return req.destination() == Destination.DOMESTIC
                && req.speed() == Speed.EXPRESS;
    }

    @Override
    public double calculate(ShippingRequest req) {
        return baseCost + costPerKg * req.weightKg();
    }
}
