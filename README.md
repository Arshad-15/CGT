# CGT Maven Day 3 Selenium Framework

Java 17, Maven, Selenium, TestNG, and WebDriverManager sample. The test searches Amazon India for the configured product, captures the first five visible result names and prices, prints a console table, and saves a screenshot under `screenshots/`.

## Run

Prerequisites: JDK 17+, Maven on `PATH`, and Chrome or Edge installed. After cloning, create your local config from the example (PowerShell):

```powershell
Copy-Item src/main/resources/config.example.properties src/main/resources/config.properties
```

Edit `config.properties` as needed. It is intentionally ignored by Git; do not put real credentials in the example file. From this project directory, run:

```text
mvn clean test
mvn clean test -Dbrowser=edge -Durl=https://www.amazon.in
mvn clean package
```

`browser`, `url`, and `searchProduct` default to values in `src/main/resources/config.properties`. `-Dbrowser` and `-Durl` override their defaults for that Maven execution. The TestNG report is under `target/surefire-reports/`; screenshots are written to `screenshots/`. Build output, reports, screenshots, local configuration, and Eclipse metadata are excluded from source control.

On Windows, run `runTest.bat` for the defaults, or `runTest.bat edge https://www.amazon.in` to supply a browser and URL. Run `createJar.bat` to package the project. The expected artifact is `target/maven-day3-framework-1.0.0.jar`.

The configured username and password are placeholders and are not used by this search scenario. Do not put real credentials in source control; use protected CI secrets/environment configuration for authenticated tests.

## Maven lifecycle

- `validate`: check that the project model and required information are valid.
- `compile`: compile application code in `src/main/java`.
- `test`: compile and run tests in `src/test/java` (including earlier lifecycle phases).
- `package`: run tests, then package compiled main classes and resources as a JAR in `target/`.
- `install`: run through package and copy the artifact into the local Maven repository for reuse by other local projects.
- `deploy`: publish the artifact to a configured remote Maven repository. A repository and credentials must be configured before this stage can succeed.

`src/main/java` holds reusable framework code; `src/test/java` holds test execution classes. Maven resolves versioned dependencies from `pom.xml`, avoiding manually managed JAR files. `mvn test` does not create the distributable JAR; `mvn package` does. A Jenkins job can check out this repository, provision JDK/Maven/browser, and execute the same `mvn clean test` command while publishing Surefire reports and archived screenshots.

Amazon may change its markup or restrict automated traffic. If its result page changes, update the locators in `SearchPage`; a CAPTCHA, consent page, network restriction, or missing browser can also prevent the live test from passing.