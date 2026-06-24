# System Architecture

## Overview

NoobChain is a simplified blockchain implementation developed in Java to demonstrate the core concepts of blockchain technology, including cryptographic wallets, digital signatures, transaction processing, Proof of Work mining, and blockchain validation.

The system consists of four primary components:

### 1. Wallet

A Wallet represents a user in the blockchain network.

Responsibilities:

* Generate public/private key pairs
* Sign transactions using the private key
* Send funds to other wallets

Attributes:

* privateKey
* publicKey

---

### 2. Transaction

A Transaction represents the transfer of funds between two wallets.

Responsibilities:

* Store sender and recipient information
* Store transfer amount
* Generate transaction hash
* Verify digital signatures

Attributes:

* transactionId
* sender
* recipient
* amount
* signature

---

### 3. Block

A Block acts as a container for transactions.

Responsibilities:

* Store transactions
* Generate block hash
* Perform Proof of Work mining
* Link to the previous block

Attributes:

* hash
* previousHash
* timestamp
* nonce
* transactions

---

### 4. NoobChain

NoobChain manages the blockchain network.

Responsibilities:

* Maintain blockchain ledger
* Add newly mined blocks
* Validate blockchain integrity
* Manage wallets and transactions

Attributes:

* blockchain
* difficulty
* walletA
* walletB
* walletC

---

## Architecture Flow

Wallet
↓
Creates Transaction
↓
Transaction added to Block
↓
Block is Mined
↓
Block added to Blockchain
↓
Blockchain Validated

---

## UML Class Diagram

![UML Diagram](images/image.png)