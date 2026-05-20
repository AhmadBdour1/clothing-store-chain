# 🛍️ Clothing Store — Chain of Responsibility Pattern

## 💡 Project Idea

A clothing store order-processing system where every purchase request travels through a **chain of handlers**. Each handler either processes a specific concern or passes the order forward.

---

## 🔗 The Chain

```
StockHandler → DiscountHandler → PaymentHandler → ShippingHandler
```

| # | Handler | Responsibility | Stops chain if... |
|---|---------|---------------|-------------------|
| 1 | **StockHandler** | Checks item availability | Quantity > stock |
| 2 | **DiscountHandler** | Applies VIP / coupon discount | Never (always passes) |
| 3 | **PaymentHandler** | Processes CASH / CARD / WALLET | Wallet insufficient |
| 4 | **ShippingHandler** | Assigns shipping method & fee | Never (last in chain) |

---

## 🗂️ Project Structure

```
clothing-store-chain/
└── src/main/java/com/clothingstore/
    ├── model/
    │   ├── Order.java           — Order entity
    │   ├── ClothingItem.java    — Product entity
    │   ├── Customer.java        — Customer entity
    │   ├── CustomerType.java    — Enum: REGULAR / VIP / PREMIUM
    │   └── PaymentMethod.java   — Enum: CASH / CREDIT_CARD / WALLET
    ├── handler/
    │   ├── OrderHandler.java    — Abstract handler (chain link)
    │   ├── StockHandler.java    — Handler 1
    │   ├── DiscountHandler.java — Handler 2
    │   ├── PaymentHandler.java  — Handler 3
    │   └── ShippingHandler.java — Handler 4
    ├── chain/
    │   └── OrderChainBuilder.java — Builds and links the chain
    ├── service/
    │   └── ClothingStore.java   — Inventory & customer registry
    └── main/
        └── Main.java            — Entry point & 5 demo scenarios
```

---

## 🎯 Design Pattern: Chain of Responsibility

**Intent:** Avoid coupling the sender of a request to its receiver by giving more than one object a chance to handle the request. Chain the receiving objects and pass the request along until one handles it.

**Key roles in this project:**
- **Handler** → `OrderHandler` (abstract)
- **ConcreteHandlers** → `StockHandler`, `DiscountHandler`, `PaymentHandler`, `ShippingHandler`
- **Client** → `Main.java` (sends orders to the head of the chain)

---

## 🧪 Test Scenarios

| Scenario | Description | Expected Result |
|----------|-------------|----------------|
| 1 | Regular customer, Cash, Local | ✅ Full chain — no discount, free shipping |
| 2 | VIP customer, Wallet (80 JD), Domestic | ✅ 10% VIP discount, 2 JD shipping |
| 3 | PREMIUM + coupon VIP25, Card, International | ✅ 25% coupon wins over 20% membership |
| 4 | Out-of-stock item (Summer Dress) | ❌ Rejected at StockHandler |
| 5 | Wallet 15 JD < order total 75 JD | ❌ Rejected at PaymentHandler |

---

## ▶️ How to Run

### Option A — Compile & run manually

```bash
find src -name "*.java" > sources.txt
javac -d out @sources.txt
java -cp out com.clothingstore.main.Main
```

### Option B — IntelliJ IDEA

1. Open the `clothing-store-chain` folder as a project
2. Mark `src/main/java` as **Sources Root**
3. Run `Main.java`

---

## 💬 Discount Rules

| Customer Type | Discount |
|--------------|---------|
| REGULAR | 0% |
| VIP | 10% |
| PREMIUM | 20% |

| Coupon Code | Discount |
|-------------|---------|
| SAVE15 | 15% |
| SUMMER10 | 10% |
| VIP25 | 25% |

> ℹ️ Best discount wins (not stacked).

---

## 🚚 Shipping Fees

| Zone | Method | Fee | ETA |
|------|--------|-----|-----|
| Local / Amman | Same-Day | Free | Today |
| Domestic / Jordan | Courier | 2–5 JD | 1–3 days |
| International | Express | 15 JD + 3/kg | 7–14 days |
