# Drools Example — Multi-KBase Order Rules Engine

A sample **Apache Drools 10.2.0** Maven project demonstrating **multiple `kbase` definitions** and **multiple DRL files** per knowledge base.

## Structure

- `pom.xml` — Drools BOM (`10.2.0`), `drools-compiler`, `drools-mvel`, `drools-xml-support`, and Logback (`1.5.38`)
- `src/main/resources/META-INF/kmodule.xml` — Defines two knowledge bases:
  - `discountKBase` (`packages="rules.discount"`) → `discountKSession`
  - `shippingKBase` (`packages="rules.shipping"`) → `shippingKSession`
- `src/main/resources/rules/discount/`
  - `tier-discounts.drl` — Tier percentage discounts (`GOLD`, `SILVER`, `REGULAR`)
  - `bonus-discounts.drl` — High-value order bonus (`>= $500`)
- `src/main/resources/rules/shipping/`
  - `member-shipping.drl` — Free shipping perk for `GOLD` members
  - `threshold-shipping.drl` — Free shipping when post-discount `finalAmount >= $75`
- `src/main/resources/logback.xml` — Console logging configuration (`WARN` level)
- `src/main/java/com/example/drools/model/` — `Order` fact and `CustomerTier` enum
- `src/main/java/com/example/drools/DiscountService.java` — Executes `discountKSession` and `shippingKSession` independently or sequentially
- `src/main/java/com/example/drools/Main.java` — Runs sample orders through `discountKBase`, then `shippingKBase`

## Build (Offline-Ready)

```bash
mvn -o clean compile
```

## Run from STS (Spring Tool Suite)

1. Import `D:\git\mrc0mm0n\drools-example` via **File → Import → Maven → Existing Maven Projects**.
2. Right-click `Main.java` → **Run As → Java Application**.
