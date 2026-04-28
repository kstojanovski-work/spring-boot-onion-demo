# Spring Boot Onion Architecture Demo

This project is a small shop-ordering API designed to make Onion Architecture easy to see.

The important rule is: domain and application code stay in the inner rings and do not depend on Spring MVC, Spring Data JPA, H2, or HTTP. Those technologies live in the outer infrastructure ring.

## Architecture

```text
HTTP client
   |
   v
infrastructure/web
   |
   v
application/port/in  <--- use-case interfaces
   |
   v
application/service  <--- orchestration
   |
   v
application/port/out <--- persistence/number-generator contracts
   |
   v
infrastructure/*
```

## Package Tour

`domain/model`

Pure business objects: `Order`, `OrderLine`, `Product`, `Money`. There are no Spring or JPA annotations here.

`application/order/*`

Order use cases. `PlaceOrderService`, `GetOrderService`, `CancelOrderService`, and `DeleteOrderService` each coordinate one use case and depend only on ports.

`application/*/port/out`

Outbound ports. These describe what the application needs from the outside world: loading products, loading orders, saving orders, deleting orders, and generating order numbers.

`infrastructure/web`

Inbound adapter. `OrderController` translates HTTP JSON into an application command.

`infrastructure/persistence`

Outbound adapter. JPA entities and Spring Data repositories translate between database rows and domain objects.

`infrastructure/number`

Outbound adapter. Generates order numbers.

`config`

Spring wiring. This is where Spring creates the application service and injects adapter implementations into its ports.

## Run It

```bash
mvn spring-boot:run
```

Open the browser UI:

```text
http://localhost:8080
```

The UI can:

- create orders
- show created orders in a table
- fetch an order by id
- cancel an order
- delete an order from the database
- fetch seeded products
- show the latest API response

If port `8080` is already in use, start on another port:

```bash
mvn spring-boot:run -Dspring-boot.run.arguments=--server.port=18080
```

Then open:

```text
http://localhost:18080
```

## API Examples

Create an order:

```bash
curl -i -X POST http://localhost:8080/orders \
  -H 'Content-Type: application/json' \
  -d '{
    "customerEmail": "learner@example.com",
    "items": [
      {
        "productId": "11111111-1111-1111-1111-111111111111",
        "quantity": 2
      }
    ]
  }'
```

The response includes the generated `id`. Use it to fetch the order:

```bash
curl http://localhost:8080/orders/{id}
```

List created orders:

```bash
curl http://localhost:8080/orders
```

Cancel an order:

```bash
curl -i -X POST http://localhost:8080/orders/{id}/cancel
```

This keeps the order in the database and changes its status to `CANCELLED`.

Delete an order:

```bash
curl -i -X DELETE http://localhost:8080/orders/{id}
```

This removes the order from the database. A later `GET /orders/{id}` returns `404`.

Fetch a product:

```bash
curl http://localhost:8080/products/11111111-1111-1111-1111-111111111111
```

## Test It

Run the tests:

```bash
mvn test
```

Run the fast unit tests without Spring integration tests:

```bash
mvn test -Dtest='!*IntegrationTest'
```

## Learning Checklist

1. Start with `PlaceOrderService`.
2. Notice that it depends on interfaces from `application/port/out`, not repositories.
3. Follow `LoadProductPort` to `ProductPersistenceAdapter`.
4. Notice that JPA entities are not the domain model.
5. Compare `CancelOrderService` with `DeleteOrderService`; one changes domain state, the other removes persistence state.
6. Read the service tests; they test the use cases without Spring.
7. Read `OrderControllerIntegrationTest`; it tests full adapter-to-adapter flows.

## Example Products

The app starts with three H2 products from `src/main/resources/data.sql`:

| Product | ID |
| --- | --- |
| Clean Architecture Book | `11111111-1111-1111-1111-111111111111` |
| Domain-Driven Design Notes | `22222222-2222-2222-2222-222222222222` |
| Refactoring Mug | `33333333-3333-3333-3333-333333333333` |
