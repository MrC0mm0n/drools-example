package com.example.drools;

import com.example.drools.model.Order;
import org.kie.api.KieServices;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;

public class DiscountService {

    private final KieContainer kieContainer;

    public DiscountService() {
        KieServices kieServices = KieServices.Factory.get();
        this.kieContainer = kieServices.getKieClasspathContainer();
    }

    public Order applyDiscounts(Order order) {
        KieSession kieSession = kieContainer.newKieSession("discountKSession");
        try {
            kieSession.insert(order);
            kieSession.fireAllRules();
            return order;
        } finally {
            kieSession.dispose();
        }
    }
}
