package ru.edu.pr07;

public class PickupPolicy implements DeliveryPolicy {

    @Override public boolean supports(DeliveryRequest r) {
        return r.type() == DeliveryType.PICKUP;
    }

    @Override public double calculateCost(DeliveryRequest r) {
        return 0;
    }
}
