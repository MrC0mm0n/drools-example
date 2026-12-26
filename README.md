# Drools Example — Order Discount Engine

A sample **Apache Drools 10.2.0** Maven project demonstrating rule-based order discounts and free-shipping eligibility.

## Structure

- `pom.xml` — Drools BOM (`10.2.0`), `drools-compiler`, `drools-mvel`, `drools-xml-support`, and Logback (`1.5.38`)
- `src/main/resources/META-INF/kmodule.xml` — Defines `discountKBase` and `discountKSession`
- `src/main/resources/rules/discount-rules.drl` — DRL rules using `salience`, `no-loop`, and `modify(...)`
- `src/main/resources/logback.xml` — Console logging configuration (`WARN` level)
- `src/main/java/com/example/drools/model/` — `Order` fact and `CustomerTier` enum
- `src/main/java/com/example/drools/DiscountService.java` — Executes rules via `KieContainer` / `KieSession`
- `src/main/java/com/example/drools/Main.java` — Runs sample orders through the rule engine

## Rules Included

1. **Gold Member 20% Discount** (`salience 100`) — 20% off for `GOLD` customers
2. **Silver Member 10% Discount** (`salience 100`) — 10% off for `SILVER` customers
3. **Regular Member Bulk 5% Discount** (`salience 100`) — 5% off for `REGULAR` customers on orders >= `$100`
4. **High Value Order Extra $25 Off** (`salience 50`) — extra `$25` off orders >= `$500`
5. **Free Shipping for Gold Members** (`salience 10`) — free shipping for `GOLD` customers
6. **Free Shipping for Final Total >= $75** (`salience 10`) — free shipping when post-discount total >= `$75`

## Build (Offline-Ready)

```bash
mvn -o clean package
```

## Run from STS (Spring Tool Suite)

1. Open STS with workspace `D:\Work Desk\workspace-sts-5.5.0.RELEASE`.
2. Go to **File → Import → Maven → Existing Maven Projects**.
3. Select `D:\Work Desk\workspace-sts-5.5.0.RELEASE\drools-example` and click **Finish**.
4. Right-click `Main.java` → **Run As → Java Application**.

## Run from Terminal

```powershell
mvn -o clean compile dependency:build-classpath -Dmdep.outputFile=target\cp.txt
java -cp "target\classes;$(Get-Content target\cp.txt)" com.example.drools.Main
```
