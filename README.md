# SauceDemo Checkout Automation

Automated end-to-end test for the checkout flow of [saucedemo.com](https://www.saucedemo.com), written in Java with Selenium WebDriver and TestNG, using the Page Object Model.

## What the test covers

`EndToEndTest` runs this flow as `standard_user`:

1. Log in.
2. Add "Sauce Labs Fleece Jacket" to the cart from the Products page.
3. Open the "Sauce Labs Onesie" details page and add it to the cart from there.
4. Check that the cart badge shows 2.
5. Open the cart and check the name and price of each product.
6. Start checkout and fill First Name, Last Name and Zip/Postal Code with a user from the JSONPlaceholder API.
7. On the Overview page, check each product's name and price, plus Item total, Tax and Total.
8. Click Finish and check the "Thank you for your order!" message on the Complete page.

## Test documentation

- [SauceDemo Test Ideas](https://docs.google.com/spreadsheets/d/1UyuK-fY8DUap0ysAtccbGNW7cnSCPOwtLUZcg6qeHbA/edit?usp=sharing)
- [API Test Cases](https://docs.google.com/spreadsheets/d/162ggmekQSdyx49RYoxKrMp-RMF5APZtgVSwL4DbmyzU/edit?usp=sharing)
- [Postman collection](postman/Khazna.postman_collection.json): Get Delivery History request (`GET {{baseUrl}}/shipments/track/{{trackingNumber}}`)
- [Postman environment](postman/Bosta.postman_environment.json): sets `baseUrl`; fill in `trackingNumber` before running

## Tech stack

| Tool | Version |
|---|---|
| Java | 21 |
| Maven | 3.9+ |
| Selenium WebDriver | 4.55.0 |
| TestNG | 7.12.0 |
| REST Assured | 6.3.0 |
| Maven Surefire plugin | 3.5.5 |

## Project structure

```
src/main/java
├── api
│   └── UserApi.java              gets a random user from JSONPlaceholder
├── data
│   └── Product.java              enum with the product ids used in the test
└── pages
    ├── PageBase.java             shared waits and actions, cart icon, product name/price
    ├── LoginPage.java
    ├── ProductsPage.java
    ├── ProductDetailsPage.java
    ├── CartPage.java
    ├── YourInformationPage.java
    ├── OverviewPage.java
    └── CheckoutCompletePage.java
src/test/java
└── tests
    ├── TestBase.java             opens and closes Chrome, creates the pages
    └── EndToEndTest.java         the checkout test
testng.xml                        the test suite
```

## Prerequisites

- JDK 21 or newer
- Maven 3.9+ (or IntelliJ IDEA, which includes Maven)
- Google Chrome. No driver download is needed; Selenium Manager gets the matching ChromeDriver.
- Internet access to `saucedemo.com` and `jsonplaceholder.typicode.com` (see Limitations)

## Installation

```
git clone https://github.com/AbdelrhmanGaberKhamis/SauceDemo.git
cd SauceDemo
mvn clean install -DskipTests
```

The last command downloads the dependencies and compiles the project without running the test.

## How to run

From the project folder:

```
mvn test
```

From IntelliJ: right-click `testng.xml` and choose **Run**, or run `EndToEndTest` directly.

Reports are created in `target/surefire-reports` (open `index.html` or `emailable-report.html`).

### Expected result

The test currently **fails on purpose** with one soft assert:

```
The Item total price is not correct expected [Item total: $57.98] but found [Item total: $57.980000000000004]
```

This is a real bug in the site (reported as BUG-03 in the manual testing part): the Item total is not rounded to 2 decimals. All other checks pass, and the test still goes through Finish and the Complete page because the totals use soft asserts.

## Design decisions

- **Page Object Model.** Each page has its own class with its locators and actions. Tests only call page methods, so a locator change is fixed in one place.
- **PageBase.** All pages extend it. It holds the driver, one `WebDriverWait` (10 seconds) and the shared `click`, `type` and `getText` methods, so every action waits for the element first. No `Thread.sleep`.
- **Locators.** `id` or `data-test` attributes where possible, since they are stable. XPath is used in one place only: to read the price that belongs to a given product name.
- **Product enum.** The product ids (Fleece Jacket = 5, Onesie = 2) are kept in one enum. The product name is read from the page using the id (`item_<id>_title_link`), so the test compares what the site shows instead of a typed string. Adding a product means adding one line to the enum.
- **Expected values come from the site.** Names and prices are read on the Products page and the details page, then compared with the Cart and Overview pages. Each price is read next to its own product name, so swapped prices would be caught.
- **Hard vs soft asserts.**
  - Hard: cart badge count, and each product's name and price on every page. If one of these is wrong, the order itself is wrong, so the test stops there.
  - Soft: Item total, Tax, Total and the Complete message. These are checked, but the test continues so Finish and the Complete page are still tested. `assertAll()` is called at the end.
- **Login with parameters.** `login(userName, password)` takes the credentials as parameters, so each test can pass its own values (for example a locked-out user or a wrong password).
- **Checkout data from the API.** `UserApi` picks a random user id from 1 to 10, calls `GET /users/{id}` with REST Assured, and returns the first name, last name and zip code. The chosen id is printed in the run output (`Checkout user id: 6`), so a failing run shows which user was used.
- **Surefire 3.5.5.** Surefire 3.6 and newer can't run TestNG suite files (`testng.xml`), so the version is pinned.

## Assumptions

- JSONPlaceholder has 10 users (ids 1 to 10).
- The API returns one `name` field, so it is split at the first space: the first word is the First Name and the rest is the Last Name. For example, "Nicholas Runolfsdottir V" becomes "Nicholas" / "Runolfsdottir V".
- Expected totals: Item total = 49.99 + 7.99 = 57.98, Tax = 8% = 4.64, Total = 62.62.
- `standard_user` / `secret_sauce` are the public demo credentials shown on the SauceDemo login page.

## Limitations

- **Known failure:** the test fails because of BUG-03 until the site rounds the Item total.
- **Network:** some networks block `jsonplaceholder.typicode.com` (the error is `java.net.SocketException: Connection reset` in `UserApi`). The browser can still open it, but Java can't. Running with a VPN fixes it (Cloudflare WARP worked).
- User 6 is "Mrs. Dennis Schulist", so "Mrs." becomes the First Name. The checkout still works.
- Expected totals are fixed for these two products. Changing the products means updating those values.
- Runs on Chrome only, with a visible browser (no headless or cross-browser option).
