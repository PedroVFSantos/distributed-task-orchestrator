# Polyglot Real-Time Telemetry System

A distributed monitoring solution that collects system metrics in C++ and visualizes them through a Java/Spring Boot dashboard, connected via RabbitMQ.

## Architecture

```
                    ┌──────────────────────────────────────┐
                    │   TELEMETRY DATA FLOW                │
                    └──────────────────────────────────────┘

    ╔═══════════════╗         ╔═══════════════╗         ╔═══════════════╗
    ║               ║         ║               ║         ║               ║
    ║   C++ Agent   ║ ─AMQP─▶ ║   RabbitMQ    ║ ─AMQP─▶ ║  Spring Boot  ║
    ║   (Producer)  ║         ║    Broker     ║         ║  (Consumer)   ║
    ║               ║         ║               ║         ║               ║
    ╚═══════╦═══════╝         ╚═══════════════╝         ╚═══════╦═══════╝
            ║                                                    ║
            ║ poll every 10s                                     ║ HTTP
            ▼                                                    ▼
     ┌─────────────┐                                      ┌─────────────┐
     │  /proc/     │                                      │    Web      │
     │  - stat     │                                      │  Dashboard  │
     │  - meminfo  │                                      │  :8080      │
     └─────────────┘                                      └─────────────┘
```

### Data Flow

1. **Collection** - C++ agent reads CPU and RAM metrics from Linux `/proc` filesystem
2. **Publishing** - Metrics serialized and pushed to RabbitMQ exchange asynchronously
3. **Consumption** - Spring Boot listener processes messages from queue
4. **Visualization** - Live dashboard updates with real-time telemetry data

## Stack

```
┌─────────────────────────────────────────────────────────────────┐
│  Layer          │  Technology                                   │
├─────────────────────────────────────────────────────────────────┤
│  Agent          │  C++17 · Boost.Asio · AMQP-CPP · CMake        │
│  Broker         │  RabbitMQ 3.x · AMQP Protocol                 │
│  Orchestrator   │  Java 21 · Spring Boot 3 · Thymeleaf          │
│  Build          │  Gradle (Kotlin DSL) · CMake                  │
│  Infrastructure │  Docker · Docker Compose                      │
└─────────────────────────────────────────────────────────────────┘
```

## Quick Start

```bash
# 1. Start infrastructure
docker-compose up -d

# 2. Run orchestrator
cd services/orchestrator-service
./gradlew bootRun

# 3. Build and run agent
cd agents/system-monitor
mkdir build && cd build
cmake .. && make
./system-monitor
```

Dashboard available at `http://localhost:8080`

## Project Structure

```
polyglot-telemetry/
│
├─ agents/
│  └─ system-monitor/              C++ metric collector
│     ├─ src/                      Source files
│     ├─ include/                  Header files
│     └─ CMakeLists.txt            Build configuration
│
├─ services/
│  └─ orchestrator-service/        Spring Boot consumer
│     ├─ src/main/
│     │  ├─ java/                  Application code
│     │  └─ resources/
│     │     ├─ templates/          Thymeleaf views
│     │     └─ application.yml     Configuration
│     └─ build.gradle.kts          Dependencies
│
└─ docker-compose.yml              Infrastructure setup
```

## Configuration

### Message Broker Connection

**Spring Boot** (`application.yml`)
```yaml
spring:
  rabbitmq:
    host: localhost
    port: 5672
    username: guest
    password: guest
```

**C++ Agent** (`config.h`)
```cpp
constexpr const char* RABBITMQ_HOST = "localhost";
constexpr int RABBITMQ_PORT = 5672;
constexpr int COLLECTION_INTERVAL_MS = 10000;
```

## Academic Context

This project demonstrates 5th semester software engineering concepts through practical implementation:

**Distributed Systems Design**
- Asynchronous message-based communication patterns
- Service decoupling through message brokers
- Queue persistence for fault tolerance and reliability

**Software Architecture**
- Observer pattern for metric updates
- Producer-consumer architecture with RabbitMQ
- Dependency injection via Spring IoC container

**Polyglot Programming**
- Low-level system programming in C++ for performance
- High-level orchestration in Java for maintainability
- Inter-language communication through standardized protocols

## Requirements

```
Docker Engine       20.10+
Docker Compose      2.0+
GCC/G++            11+ (C++17 support)
Java JDK           21
CMake              3.20+
Boost Libraries    1.70+
```

## License

MIT License