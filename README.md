# Design Patterns in Java

Small, runnable Java examples of common GoF design patterns, each in its own file with a realistic mini scenario.

| Pattern | Type | File | Example |
|---|---|---|---|
| Singleton | Creational | `Singlton.java` | One shared instance with double-checked locking |
| Factory Method | Creational | `Factory.java` | Create an `Email` or `Sms` message from a type name |
| Abstract Factory | Creational | `AbstractFactory.java` | Families of objects: create and send email or SMS |
| Builder | Creational | `Builder.java` | Build a `User` with required and optional fields |
| Adapter | Structural | `Adapter.java` | Charge a 110V device from a 220V supply |
| Proxy | Structural | `Broxy.java` | Control access to a `LoginService` |
| Strategy | Behavioral | `Strategy.java` | Pay at checkout with card or InstaPay |

## Run

Open the `design patterns` folder in IntelliJ IDEA (or any Java IDE), then in `Main.java` uncomment the example you want and run it.

```java
Strategy strategy = new Strategy();
strategy.setPaymentStrategy(new Instapayment());
strategy.checkOut(10);
```

## Notes

- Requires Java 8 or later.
- Planned: Observer, Decorator, Command and Template Method examples, and unit tests for each pattern.
