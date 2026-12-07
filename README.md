# Shop Manager

A small shop management app built with Spring Boot, Thymeleaf, Bootstrap, and an embedded H2 database. It tracks products, stock, sales, daily revenue, estimated daily profit, and the top three best-selling products.

## Requirements

- Java 17 or newer
- Maven 3.6 or newer
- Internet access the first time Maven downloads dependencies and the browser loads Bootstrap from its CDN

## Run

Open a terminal in this project folder and run:

```bash
mvn spring-boot:run
```

Then open [http://localhost:8080](http://localhost:8080). Stop the app with `Ctrl+C` in the terminal. Product and sales data is stored in `data/shop-manager.mv.db` and persists between runs.

If `mvn` is not recognized, install Maven first. On macOS with Homebrew, run `brew install maven`; on Windows, install Maven and reopen the terminal. You can also open the project in IntelliJ IDEA, import `pom.xml`, and run `ShopManagerApplication`. For a standalone JAR, run `mvn clean package`, then `java -jar target/shop-manager-1.0.0.jar`.

## Use

1. Add a product with its buying price, selling price, and starting stock.
2. Use **Add** to increase stock when new stock arrives.
3. Use **Sell** to record a sale. The app checks available stock and reduces it automatically.
4. Review today's revenue and estimated profit, best sellers, and recent sales on the dashboard.

The displayed currency is Bangladeshi taka (৳). Daily totals use the timezone of the computer running the application.

## Project folders and files

- `pom.xml` defines the Java version, Spring Boot version, libraries, and Maven build plugins.
- `src/main/java/com/shopmanager/ShopManagerApplication.java` starts the Spring Boot application.
- `src/main/java/com/shopmanager/controller/` receives browser requests. `ShopController` prepares dashboard data and handles product, stock, and sale forms.
- `src/main/java/com/shopmanager/service/` contains business rules. `ShopService` validates stock operations, records sales, and calculates dashboard totals.
- `src/main/java/com/shopmanager/repository/` contains Spring Data JPA interfaces that read and write database records.
- `src/main/java/com/shopmanager/model/` defines the database entities: `Product` and `Sale`.
- `src/main/resources/templates/dashboard.html` is the Thymeleaf dashboard template rendered into HTML.
- `src/main/resources/static/css/style.css` contains the dashboard's custom styles.
- `src/main/resources/application.properties` configures the H2 database, JPA, Thymeleaf, and web server port.
- `data/` stores the local H2 database created when the app runs. It is ignored by Git.
- `target/` contains generated build output. Maven recreates it and Git ignores it.

## How the pieces work together

When the browser requests `/`, `ShopController` asks `ShopService` for products, recent sales, best sellers, and today's totals. The service uses repository interfaces to query the H2 database. Spring Data JPA implements those repository methods, while the `Product` and `Sale` entities describe the tables. The controller passes the results to Thymeleaf, which fills `dashboard.html` and sends the resulting page to the browser. Form submissions return to controller routes; the service applies the shop rules and repositories save the changes.
