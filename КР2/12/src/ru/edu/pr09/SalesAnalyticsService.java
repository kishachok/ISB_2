package ru.edu.pr09;

import java.util.*;
import java.util.stream.*;

public class SalesAnalyticsService {
    private static final double LARGE_SALE_PERCENT = 35;
    private static final Comparator<Sale> ORDER = Comparator.comparingDouble(Sale::amount)
        .reversed().thenComparing(Sale::id);

    private Stream<Sale> stream(List<Sale> sales) {
        if (sales == null || sales.stream().anyMatch(Objects::isNull))
            throw new IllegalArgumentException("Отсутствуют данные продажи");
        return sales.stream();
    }

    public List<Sale> topSales(List<Sale> sales, double min, int limit) {
        if (!Double.isFinite(min) || min < 0 || limit < 0)
            throw new IllegalArgumentException("Недопустимый порог или лимит");
        return stream(sales).filter(s -> s.amount() >= min).sorted(ORDER).limit(limit).toList();
    }

    public Optional<Sale> maxSale(List<Sale> sales) {
        return stream(sales).max(ORDER.reversed());
    }

    public Map<String,Double> totalsByManager(List<Sale> sales) {
        return stream(sales).collect(Collectors.groupingBy(Sale::manager,
            TreeMap::new, Collectors.summingDouble(Sale::amount)));
    }

    public double averageByRegion(List<Sale> sales, String region) {
        if (region == null || region.isBlank()) throw new IllegalArgumentException("Не задан регион");
        return stream(sales).filter(s -> region.equals(s.region()))
            .mapToDouble(Sale::amount).average().orElse(0);
    }

    public long countLargeSales(List<Sale> sales) {
        double mean = stream(sales).mapToDouble(Sale::amount).average().orElse(0);
        double threshold = mean * LARGE_SALE_PERCENT / 100;
        return sales.stream().filter(s -> s.amount() > threshold).count();
    }

    public long countLargeLoop(List<Sale> sales) {
        double sum = 0;
        for (Sale sale : sales) sum += sale.amount();
        if (sales.isEmpty()) return 0;
        double threshold = sum / sales.size() * LARGE_SALE_PERCENT / 100;
        long count = 0;
        for (Sale sale : sales) if (sale.amount() > threshold) count++;
        return count;
    }
}
