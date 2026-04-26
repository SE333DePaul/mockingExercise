## **Mocking Exercise — Unit Testing Examples**

This repository contains a collection of small Java examples designed to teach **unit testing** and **mocking concepts**.

The goal is to help you understand:

* The difference between **unit tests** and **integration tests**
* How to use **mocking** to isolate behavior

---

## **Prerequisites**

* Java 11 or higher
* Maven

---

## **Running Tests**

```bash
mvn test
```

---

## **Project Structure**

Each package introduces a different testing scenario:

* `practice0_motivation` — Invoice example (motivation only)
  - ❗No tests required. Demonstrates why testing becomes difficult without mocking

* `practice1_invoice` — Basic invoice service

* `practice2_todo` — Todo service

* `practice3_bank` — Bank/account logic

* `practice4_email` — Email formatting/service

* `practice5_discount` — Time-based discount logic

* `practice6_stock` — Stock/portfolio example

* `practice7_drift` — Order/payment/receipt workflow

---

## **Tests**

Tests are located under:

```
src/test/java
```

They use:

* **JUnit 5**
* Standard **mocking patterns** (e.g., Mockito)

---

## **How to Use This Repository**

1. Start with `practice0_motivation` to understand the problem
2. Move through each practice package
3. Focus on:

    * What dependencies exist
    * What should be mocked
    * What should NOT be mocked

---

## **Key Takeaway**

> Good unit tests isolate behavior.
> Poor design forces you to test everything.

