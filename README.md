
# 🅿️ Parking Lot Low-Level Design (LLD) Demo

This project demonstrates a modular, object-oriented design for a Parking Lot system. It models real-world parking operations using clean architecture and SOLID principles, suitable for interview preparation, system design practice, or educational demos.

---

## 🚀 Features

- Vehicle types: Car, Bike, extensible to Truck, Electric
- Parking spot types: Small, Compact, Large, extensible to Electric, Handicapped
- Ticketing system with entry/exit time tracking
- Spot allocation and availability management
- Basic payment simulation
- Scalable design for multi-level parking and future extensions

---
## 📁 Project Structure (Spring Boot + Maven)

```
parkinglotSystem/
├── .idea/                         # IDE configuration files
├── .mvn/                          # Maven wrapper files
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com.parkinglot.parkinglotSystem/
│   │   │       ├── fare/          # Fare calculation logic
│   │   │       ├── parking/       # Parking spot and lot management
│   │   │       ├── ticket/        # Ticket generation and tracking
│   │   │       ├── vehical/       # Vehicle models (note: consider renaming to 'vehicle')
│   │   │       └── ParkinglotSystemApplication.java  # Spring Boot main class
│   └── resources/
│       └── application.properties # Spring Boot config file
├── test/                          # Unit and integration tests
├── HELP.md                        # Internal design and usage guide
├── README.md                      # Project overview and setup
├── .gitignore                     # Git exclusions
└── pom.xml                        # Maven build configuration
```

---

## 🛠️ How to Run (Spring Boot)

### 1. Prerequisites
- Java 17+ installed
- Maven installed or use Maven wrapper (`./mvnw`)
- IDE (IntelliJ, Eclipse) or terminal

### 2. Build and Run
#### Using Maven
```bash
mvn clean install
mvn spring-boot:run
```

#### Or using Maven Wrapper
```bash
./mvnw spring-boot:run
```

### 3. Output
Since no REST endpoints are defined yet, the application will start and log Spring Boot initialization messages. You can use this phase to test service classes via `main()` methods or unit tests.

---

## 📚 Documentation

For design rationale, class breakdowns, and extension ideas, see [`help.md`](./help.md).

---

## 🤝 Contributing

Feel free to fork, extend, or refactor. You can:
- Add REST APIs using Spring Boot
- Integrate real payment gateways
- Simulate concurrency and multi-threaded access

---

## 👨‍💻 Author

**Swapnil** — Senior Software Engineer  
🔗 [Neural Transformers on YouTube](https://www.youtube.com/@NeuralTransformers)

---
