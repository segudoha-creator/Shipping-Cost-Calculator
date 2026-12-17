package se.lexicon;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import se.lexicon.model.Destination;
import se.lexicon.model.ShippingRequest;
import se.lexicon.model.Speed;
import se.lexicon.service.ShippingService;

public class Main {
    public static void main(String[] args) {

        try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class)) {

            ShippingService shippingService = context.getBean(ShippingService.class);

            System.out.println("=== Shipping Cost Calculator ===\n");

            printQuote(shippingService, new ShippingRequest(Destination.DOMESTIC, Speed.STANDARD, 10.0));
            printQuote(shippingService, new ShippingRequest(Destination.INTERNATIONAL, Speed.EXPRESS, 15.0));
            printQuote(shippingService, new ShippingRequest(Destination.DOMESTIC, Speed.EXPRESS, 8.0));
            printQuote(shippingService, new ShippingRequest(Destination.INTERNATIONAL, Speed.STANDARD, 12.0));

            System.out.println("\n=== End ===");
        }
    }

    private static void printQuote(ShippingService service, ShippingRequest request) {
        double cost = service.quote(request);
        System.out.printf("Destination: %-13s | Speed: %-10s | Weight: %5.1f kg | Cost: %.2f%n",
                request.destination(), request.speed(), request.weightKg(), cost);
    }
}
