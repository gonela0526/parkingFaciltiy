package com.sumanth.parkingfacility;

import java.time.Duration;
import java.time.LocalDateTime;

public interface PricingStrategy {
     double calculatePrice(Ticket ticket, LocalDateTime exitTime);
}
