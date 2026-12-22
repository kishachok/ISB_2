package ru.edu.pr07;

public class CargoPolicy implements DeliveryPolicy {
    private static final double MAX_WEIGHT_KG = 35;

    @Override public boolean supports(DeliveryRequest r) {
        return r.type() == DeliveryType.CARGO && r.weightKg() <= MAX_WEIGHT_KG;
    }

    @Override public double calculateCost(DeliveryRequest r) {
        return 500 + 20 * r.distanceKm() + 10 * r.weightKg();
    }
}
