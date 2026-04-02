# The Formula Vault — Precision API for Creative Colorists

A robust RESTful API built for **Midnight Mane**, a high-end boutique salon specializing in experimental hair color. This system serves as a centralized digital recipe book for stylists to store, retrieve, and search color formulas across client appointments.

## Table of Contents

- [Overview](#overview)
- [Tech Stack](#tech-stack)
- [Getting Started](#getting-started)
- [API Endpoints](#api-endpoints)
- [Data Model](#data-model)
- [Validation Rules](#validation-rules)
- [Sample Requests](#sample-requests)
- [API Documentation](#api-documentation)

---

## Overview

Colorists at Midnight Mane work in teams and need consistent access to the exact chemical formulas used on each client. This API manages two primary entities:

- **Clients** — salon client profiles with contact info and hair type notes
- **Formulas** — detailed color formula records linked to clients, including products, ratios, processing times, and stylist attribution

Key capabilities:
- Full CRUD operations on both Clients and Formulas
- Search clients by name or phone number
- Filter formulas by client ID
- Search formulas by product name (for inventory impact analysis)
- Search formulas by stylist name
- Filter formulas by date range
- Data integrity validation (no orphaned formulas, consistent time format)

## Tech Stack

| Component        | Technology                     |
|------------------|--------------------------------|
| Language         | Java 17                        |
| Framework        | Spring Boot 3.4.1              |
| Build Tool       | Maven                          |
| Database         | H2 (file-based, persistent)    |
| ORM              | Spring Data JPA / Hibernate    |
| Validation       | Jakarta Bean Validation        |
| Documentation    | SpringDoc OpenAPI (Swagger UI) |
| Code Generation  | Lombok                         |

## Getting Started

### Prerequisites

- **Java 17** or higher
- **Maven 3.8+** (or use the included Maven wrapper)

### Build and Run

```bash
# Clone the repository
git clone https://github.com/yourusername/formula-vault.git
cd formula-vault

# Build the project
./mvnw clean package

# Run the application
./mvnw spring-boot:run