package ru.edu.pr07;

public class DeliveryService {
    private final DeliveryPolicyFactory factory;

    public DeliveryService(DeliveryPolicyFactory factory) { this.factory = factory; }

    public double calculate(DeliveryRequest request) {
        if (request == null) throw new IllegalArgumentException("Нужны параметры доставки");
        DeliveryPolicy policy = factory.get(request.type());
        if (!policy.supports(request))
            throw new IllegalArgumentException(request.type() + " недоступен для расстояния "
                + request.distanceKm() + " км и массы " + request.weightKg() + " кг");
        double cost = policy.calculateCost(request);
        if (!Double.isFinite(cost)) throw new IllegalArgumentException("Стоимость вне диапазона");
        return cost;
    }
}
