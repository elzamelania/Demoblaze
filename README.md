# Automation Demo – Katalon Studio

## Overview
This project is a web automation demo built using **Katalon Studio**, utilizing **Object Repository**, **Global Variables**, and **Test Suites**. The automation validates category behavior, product filtering, pagination handling, and page refresh consistency on a demo e-commerce site.

All automation logic is written directly inside **Test Cases**, without custom helper classes or keywords, to keep the execution flow explicit and easy to review.

---

## Framework Structure and Rationale

The framework follows Katalon Studio best practices to ensure maintainability, clarity, and scalability.

---

### 1. Test Cases

Test Cases contain the core automation logic and validation steps. Each test case validates a specific behavior and can be executed independently or as part of a Test Suite.

- **Login**  
  Authenticates the user before accessing category and product features.

- **TC01 - Open Category List**  
  Verifies that all category menus (Categories, Phones, Laptops, Monitors) are visible and clickable.

- **TC02 - Filter by Categories**  
  Collects all products across paginated pages, stores the baseline product list locally within the test case, applies category filters, and verifies that filtering updates the product list correctly.

- **TC03 - Click Same Category**  
  Repeatedly clicks the same category to ensure product results remain stable and no duplicates appear.

- **TC04 - Refresh After Filtering**  
  Refreshes the page and verifies that the product list returns to the default unfiltered state.

---

### 2. Object Repository

All UI elements are managed in the **Object Repository** to centralize locator maintenance and avoid hardcoded selectors.

The objects are grouped logically:
- **Dashboard**
  - Category items (Categories, Phones, Laptops, Monitors)
  - Product name elements
  - Pagination Next button
  - Welcome text
- **Log In**
  - Login menu
  - Username input
  - Password input
  - Login button

This structure improves readability and allows UI changes to be handled in one place.

---

### 3. Global Variables

Global Variables are used only for shared configuration and cross-test validation data:
- Application URL
- Login credentials
- Initial unfiltered product list used for verification after page refresh

Global Variables are not used for iterative logic inside test cases, ensuring each test case remains self-contained and easy to understand.

---

### 4. Test Suite

A **Test Suite** is used to control execution order and ensure proper test dependency flow.

Execution order:
1. Login
2. TC01 - Open Category List
3. TC02 - Filter by Categories
4. TC03 - Click Same Category
5. TC04 - Refresh After Filtering

This guarantees that validation starts from a clean and authenticated state.

---

## Steps to Execute the Demo Scripts

### Prerequisites
- Katalon Studio installed
- Internet connection
- Supported browser configured in Katalon

---

### Execution via Test Suite

1. Open Katalon Studio
2. Load the automation project
3. Ensure all required Test Objects exist in the Object Repository
4. Verify Global Variables are correctly configured
5. Open the Test Suite (Test Suites/Functional Test)
6. Select the desired browser in Run Configuration
7. Execute the Test Suite
8. Review execution logs and reports

---

## Expected Outcome

- Login is successful
- All category menus are visible and clickable
- Product lists update correctly when filters are applied
- Pagination collects all products without duplication
- Refreshing the page restores the default product list

---

## Notes

This demo is designed for assessment and demonstration purposes. The structure can be easily extended with data-driven testing, custom keywords, and CI/CD integration.

---

End of README

