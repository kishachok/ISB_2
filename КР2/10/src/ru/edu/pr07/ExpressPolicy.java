package ru.edu.pr07;

public class ExpressPolicy implements DeliveryPolicy {

    @Override public boolean supports(DeliveryRequest r) {
        return r.type() == DeliveryType.EXPRESS && r.weightKg() <= 5 && r.distanceKm() <= 15;
    }

    @Override public double calculateCost(DeliveryRequest r) {
        return 300 + 25 * r.distanceKm();
    }
}
