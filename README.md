# CryBlock

A simple blockchain implementation in Java built to demonstrate the core concepts of blockchain technology, including cryptographic hashing, digital signatures, Proof-of-Work mining, and blockchain validation.

## Features

* **SHA-256 Hashing** — Generates unique hashes for blocks and transactions.
* **Proof-of-Work Mining** — Mines blocks by finding a nonce that satisfies the difficulty target.
* **Digital Signatures (ECDSA)** — Secures transactions using public-key cryptography.
* **Blockchain Validation** — Verifies block hashes, chain links, and transaction signatures.
* **Wallet System** — Supports wallet creation, fund transfers, and balance calculation.
* **JSON Serialization** — Displays the blockchain in a readable JSON format using Gson.

## Tech Stack

* Java 21
* Gson
* Java Security API (SHA-256, ECDSA)

## Installation

```bash
git clone <repository-url>
cd CryBlock

# Add gson.jar to lib/
javac -cp "lib/gson.jar" -d out src/*.java
```

## Running the Project

```bash
java -cp ".:lib/gson.jar:out" NoobChain
```

### Expected Output

* Blocks mined successfully
* Blockchain validation result (`true`)
* Wallet balances
* Complete blockchain state in JSON format

## Tamper Detection Test

Modify a transaction before validation:

```java
blockchain.get(1).transactions.get(0).amount = 999;
```

The validation process should detect the modification and mark the blockchain as invalid.

## Project Structure

```text
CryBlock/
├── src/
│   ├── StringUtil.java
│   ├── Transaction.java
│   ├── Wallet.java
│   ├── Block.java
│   ├── NoobChain.java
│   ├── doc.md
│   └── images/
├── lib/
│   └── gson.jar
├── out/
├── .gitignore
└── README.md
```

## Learning Objectives

This project demonstrates:

* Blockchain fundamentals
* Cryptographic hashing
* Public-key cryptography
* Digital signatures
* Proof-of-Work consensus
* Data integrity and tamper detection
* Object-oriented design in Java

```
```
