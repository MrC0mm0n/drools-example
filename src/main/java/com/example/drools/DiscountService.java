package com.example.drools;

import com.example.drools.model.Order;
import org.kie.api.KieServices;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;

public class DiscountService {

    public static final String DISCOUNT_KSESSION = "discountKSession";
    public static final String SHIPPING_KSESSION = "shippingKSession";

    private final KieContainer kieContainer;

    public DiscountService() {
        KieServices kieServices = KieServices.Factory.get();
        this.kieContainer = kieServices.getKieClasspathContainer();
    }

    public Order applyDiscountRules(Order order) {
        return fireRules(DISCOUNT_KSESSION, order);
    }

    public Order applyShippingRules(Order order) {
        return fireRules(SHIPPING_KSESSION, order);
    }

    public Order applyAllRules(Order order) {
        applyDiscountRules(order);
        applyShippingRules(order);
        return order;
    }

    private Order fireRules(String sessionName, Order order) {
        KieSession kieSession = kieContainer.newKieSession(sessionName);
        try {
            kieSession.insert(order);
            kieSession.fireAllRules();
            return order;
        } finally {
            kieSession.dispose();
        }
    }
}
