# 🚗 SmartParking: Spring Boot Management System

A production-ready parking management application built using the Spring Boot framework. This system manages the full lifecycle of a parking session—from vehicle check-in to real-time fee calculation and ticket storage.

## 🌟 Key Features
* **RESTful API Architecture:** Leverages Spring Web to handle communication between the frontend and backend logic.
* **Dynamic Pricing Engine:** A robust `ParkingCalculator` service implementing specialized rates for Cars, Trucks, Bikes, and LMVs.
* **In-Memory Data Persistence:** Implements a Repository pattern (`TicketRepository`) to store and track active parking tickets.
* **Integrated Web Interface:** Responsive UI served via Spring Static Resources (`index.html`).
* **Automated QA Suite:** 12+ JUnit test cases focused on Boundary Value Analysis (BVA) and edge-case validation.

## 🛠️ Tech Stack
* **Framework:** Spring Boot 3.x
* **Language:** Java 17+
* **Build Tool:** Maven
* **Frontend:** HTML5, CSS3, JavaScript (Vanilla)
* **Testing:** JUnit 5

## 📂 Project Architecture
The project follows a clean MVC (Model-View-Controller) separation:
* **`GarageApplication.java`**: Main entry point that bootstraps the Spring context.
* **`ParkingController.java`**: REST controller managing API endpoints for the UI.
* **`ParkingCalculator.java`**: Core service containing the pricing business logic.
* **`TicketRepository.java`**: Data access layer for temporary ticket storage.
* **`ParkingTicket.java`**: Entity model representing a unique parking session.



## 📋 Business Logic & Billing Rules
| Feature | Logic Details |
| :--- | :--- |
| **Hourly Rates** | Car ($3), Truck ($5), Bike ($2), LMV ($4). |
| **Grace Period** | First 15 minutes are free ($0.00). |
| **Daily Cap** | All fees are capped at a maximum of $20.00 per 24-hour cycle. |
| **Billing Boundary** | Uses "Round-Up" logic (e.g., 61 minutes triggers the second hour's rate). |
| **Safety Layers** | Backend validation for null types, empty strings, and negative time inputs. |

## 🧪 Testing Summary
Testing was a priority to ensure billing accuracy. The suite in `src/test/java` includes:
* **`ParkingCalculatorTest.java`**: Focused on the pricing engine using BVA.
* **`GarageApplicationTests.java`**: Smoke testing to verify the Spring Boot context load.
* **Full Report:** View the detailed [Test Summary Report](./docs/Test_Summary_Report.pdf).

## ⚙️ How to Run
1.  **Clone the Repo:**
    ```bash
    git clone [https://github.com/Mitsuha-24/Parking-Calculator.git](https://github.com/Mitsuha-24/Parking-Calculator.git)
    ```
2.  **Launch the App:**
    Run `GarageApplication.java` through your IDE or via terminal:
    ```bash
    mvn spring-boot:run
    ```
3.  **View UI:**
    Access the system at `http://localhost:8080` in your web browser.
