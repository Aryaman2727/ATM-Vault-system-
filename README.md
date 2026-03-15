# ATM Vault System

A simple Java-based ATM simulation using **MVC architecture**.

## ✅ Features
- PIN-based authentication
- Balance inquiry
- Deposit funds
- Withdraw funds
- In-memory data store (simulated database)

## 🏗️ Project Structure
- `src/main/java/com/atm/vault/controller` - controller and entry point
- `src/main/java/com/atm/vault/service` - business logic layer
- `src/main/java/com/atm/vault/model` - domain objects (Account)
- `src/main/java/com/atm/vault/database` - simple in-memory database simulation

## ▶️ Run
Build and run with Maven:

```bash
mvn clean package
java -jar target/atm-vault-system-1.0.0.jar
```

## 🧪 Sample accounts
The system seeds a couple of accounts on startup:
- Account `123456` / PIN `1111`
- Account `987654` / PIN `2222`
