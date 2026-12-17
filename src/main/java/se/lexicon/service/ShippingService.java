package se.lexicon.service;
import se.lexicon.model.ShippingRequest;
import org.springframework.stereotype.Service;

@Service
public class ShippingService {
    private final ShippingCalculatorFactory factory;

    public ShippingService(ShippingCalculatorFactory factory) {
        this.factory = factory;
    }

    public double quote(ShippingRequest req) {
        if (req.weightKg() < 0) {
            throw new IllegalArgumentException("Weight cannot be negative: " + req.weightKg());
        }
        ShippingCostCalculator calc = factory.getCalculator(req);
        return calc.calculate(req);
    }
}
