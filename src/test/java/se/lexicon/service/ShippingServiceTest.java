package se.lexicon.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;

import se.lexicon.AppConfig;
import se.lexicon.model.Destination;
import se.lexicon.model.ShippingRequest;
import se.lexicon.model.Speed;

@SpringJUnitConfig(AppConfig.class)
class ShippingServiceTest {

    @Autowired
    private ShippingService shippingService;

    @Autowired
    private ApplicationContext context;

    @Test
    void contextInitializesAllFourCalculatorBeans() {
        String[] beanNames = context.getBeanNamesForType(se.lexicon.service.ShippingCostCalculator.class);
        assertEquals(4, beanNames.length,
                "Expected 4 ShippingCostCalculator beans, found " + beanNames.length);
    }

    @Test
    void quoteDomesticStandard() {
        ShippingRequest req = new ShippingRequest(Destination.DOMESTIC, Speed.STANDARD, 10.0);
        assertEquals(17.0, shippingService.quote(req));
    }

    @Test
    void quoteDomesticExpress() {
        ShippingRequest req = new ShippingRequest(Destination.DOMESTIC, Speed.EXPRESS, 8.0);
        assertEquals(12.0 + 2.5 * 8.0, shippingService.quote(req));
    }

    @Test
    void quoteInternationalStandard() {
        ShippingRequest req = new ShippingRequest(Destination.INTERNATIONAL, Speed.STANDARD, 12.0);
        assertEquals(18.0 + 3.0 * 12.0, shippingService.quote(req));
    }

    @Test
    void quoteInternationalExpress() {
        ShippingRequest req = new ShippingRequest(Destination.INTERNATIONAL, Speed.EXPRESS, 15.0);
        assertEquals(25.0 + 4.5 * 15.0, shippingService.quote(req));
    }

    @Test
    void quoteZeroWeightReturnsBaseCost() {
        ShippingRequest req = new ShippingRequest(Destination.DOMESTIC, Speed.STANDARD, 0.0);
        assertEquals(5.0, shippingService.quote(req));
    }

    @Test
    void quoteNegativeWeightThrows() {
        ShippingRequest req = new ShippingRequest(Destination.DOMESTIC, Speed.STANDARD, -1.0);
        assertThrows(IllegalArgumentException.class, () -> shippingService.quote(req));
    }
}
