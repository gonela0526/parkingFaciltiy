package lld.parkingfacility;

import java.time.Duration;

public interface PricingStrategy {
     double calculatePrice(Ticket ticket);
}
