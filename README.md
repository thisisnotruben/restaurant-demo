# README

## Run
1. Have Docker Engine running
2. Run this command in the directory where [compose.yaml](compose.yaml) resides in.

```bash
docker compose up
```

### Front-end
To access the ***Kiosk*** to make an order, open in browser: [http://localhost:8080](http://localhost:8080)

### Back-End

#### Spring-Framework
To access ***kitchen*** to check the logs, you can open the container `kitchen` through Docker Desktop or thought the `docker compose up` command.

<!-- To view the REST docs of the back-end (Application needs to be running):
- [Swagger UI](http://localhost:8080/swagger-ui/index.html)
- [Open API JSON](http://localhost:8080/v3/api-docs)
- [Open API YAML](http://localhost:8080/v3/api-docs.yaml) -->

#### PostgreSQL
To view the database run command with password `admin123`
```bash
psql -h localhost -p 5432 -d los_pollos_hermanos -U admin
# SELECT * FROM food_item;
# SELECT * FROM customer_order;
# etc...
```
#### RabbitMq
To view the management console of the message broker open in browser: [http://localhost:15672](http://localhost:15672) with username `admin` and password `admin123`.

## Flow
### Workflow Sequence
![Workflow sequence](diagram/work_flow.svg)
### Database Schema
![Database ER](diagram/database_schema.svg)
### Queue Messages
![Queue Message](diagram/message.svg)

## Description

The **Kitchen** is the back-end for the ***Restaurant Application***, it provides the service of fulfilling orders by the means of:

- A REST Controller to speak with the front-end by a PostgreSQL database implemented by a JPA for reading/writing. The controller provides the service of:
    - Submitting an order
    - Order status
    - Retrieving the food menu
- When an order is submitted the kitchen uses a queue to distribute the work of a customer's order, where each worker interfaces with the queue for additional work until the queue is empty of work.
- The customer can track the status of their order by checking in the kiosk where each individual item of their is tracked as either *PREPARING* or *READY*. 

<!-- ## Misc
```
keytool -genkey -alias tomcat -storetype PKCS12 -keyalg RSA -keysize 2048 -keystore keystore.p12 -validity 3650
``` -->
