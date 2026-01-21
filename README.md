# PetStoreAPI Automation Framework using Rest Assured

A complete API automation testing framework built from scratch to validate the **Swagger Petstore API** using **Java + Rest Assured + TestNG**.  
This project demonstrates industry-standard API test automation practices — including modular design, data-driven testing, structured assertions, and detailed reporting.

---

## 🧪 🐾 Project Overview

This framework is designed to automate functional API tests for the PetStore API — covering common API operations such as **Create**, **Read**, **Update**, and **Delete** (CRUD).  
It uses **Rest Assured** for interacting with REST endpoints and **TestNG** for test execution and reporting.

🔗 API Under Test: Swagger Petstore (petstore.swagger.io) — a standard sample API used for automation practice and learning. :contentReference[oaicite:0]{index=0}

---

## 📌 Features

✔️ Built with **Java** and **Rest Assured** for REST API testing  
✔️ Organized test suite using **TestNG**  
✔️ Data-driven approach using external test data files  
✔️ Generates structured test reports (HTML/Logs)  
✔️ Modular and scalable project structure for adding new API tests  
✔️ CI/CD friendly (easy to integrate with Jenkins/GitHub Actions)

---

## 🗂️ Project Structure

PetStoreAPIAutomation/
├── src/test/java # API test classes
├── testData # JSON/XML payloads / test data
├── logs # Log files for each test run
├── reports # HTML / extent reports
├── pom.xml # Maven config + dependencies
├── testng.xml # TestNG suite config
└── README.md # Project overview


---

## 🛠️ Tools & Technologies

| Technology | Purpose |
|------------|---------|
| **Java** | Core programming language |
| **Rest Assured** | API interaction & validations |
| **TestNG** | Test suite management |
| **Maven** | Build & dependency management |
| **Logging / Reports** | Test execution logs & visual reports |

---

## 🚀 Getting Started

### Prerequisites

Before running the tests, ensure you have:

✔ Java (JDK 8+) installed  
✔ Maven installed  
✔ IDE (IntelliJ / Eclipse) or terminal access  

---

### Installation & Setup

1. **Clone the repository**
```bash
git clone https://github.com/Sai088/PetStoreAPIAutomation.git

2. **Navigate to project folder**
cd PetStoreAPIAutomation

3. **Run tests using Maven**
mvn clean test

4. **Or run via TestNG suite**

-> Import the project into your IDE
-> Execute testng.xml to run all tests

🧩 What’s Automated?

Example API test scenarios included:

-> Create a new pet
-> Retrieve an existing pet
-> Update pet details
-> Delete a pet
-> Validate API responses and status codes

(Extendable — you can add more endpoints and test scenarios)

📊 Reporting & Logs

After test execution:
✔ Reports are available in the reports/ folder
✔ Execution logs are available in the logs/ folder

Use these for debugging and analysis of test runs.

Happy Testing! 🚀
