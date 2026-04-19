# README

## Description

The **Kitchen** is the back-end for the ***Restaurant Application***, it provides the service of fulfilling orders by the means of:

- A REST Controller to speak with the front-end by a PostgreSQL database implemented by a JPA for reading/writing. The controller provides the service of:
    - Submitting an order
    - Order status
    - Retrieving the food menu
- When an order is submitted the kitchen uses a queue to distribute the work of a customer's order, where each worker interfaces with the queue for additional work until the queue is empty of work.
- The customer can track the status of their order by checking in the kiosk where each individual item of their is tracked as either *PREPARING* or *READY*. 

## API Docs
Application needs to be running

- [Swagger UI](http://localhost:8080/swagger-ui/index.html)
- [Open API JSON](http://localhost:8080/v3/api-docs)
- [Open API YAML](http://localhost:8080/v3/api-docs.yaml)

## SSL
```
keytool -genkey -alias tomcat -storetype PKCS12 -keyalg RSA -keysize 2048 -keystore keystore.p12 -validity 3650
```

## TODO
- Create an architectural diagram of how the app works
- Publish docker image
