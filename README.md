# AriesWallet - Aries Framework Kotlin

A comprehensive Android wallet application implementing the [Aries](https://github.com/hyperledger/aries) protocol using Aries Framework Kotlin. AriesWallet enables decentralized identity management, credential exchange, and proof presentation on Android devices.

**Repository:** [https://github.com/arifulandroidios/AriesWallet](https://github.com/arifulandroidios/AriesWallet)

## Overview

AriesWallet is a full-featured digital wallet for managing verifiable credentials and decentralized identities. It implements Aries protocols v1.0 and v2.0 for seamless interoperability with other agents in the decentralized identity ecosystem.

### Key Capabilities
- Create and manage decentralized identities (DIDs)
- Exchange credentials with credential issuers
- Present proofs to credential verifiers
- DID Exchange and Connection protocols
- Mediator-based message routing
- Secure wallet encryption and key management
- Trust Ping and basic messaging

## Features

Aries Framework Kotlin supports most of [AIP 1.0](https://github.com/hyperledger/aries-rfcs/tree/main/concepts/0302-aries-interop-profile#aries-interop-profile-version-10) features for mobile agents.

### Supported features
- ✅ ([RFC 0160](https://github.com/hyperledger/aries-rfcs/blob/master/features/0160-connection-protocol/README.md)) Connection Protocol
- ✅ ([RFC 0211](https://github.com/hyperledger/aries-rfcs/blob/master/features/0211-route-coordination/README.md)) Mediator Coordination Protocol
- ✅ ([RFC 0095](https://github.com/hyperledger/aries-rfcs/blob/master/features/0095-basic-message/README.md)) Basic Message Protocol
- ✅ ([RFC 0036](https://github.com/hyperledger/aries-rfcs/blob/master/features/0036-issue-credential/README.md)) Issue Credential Protocol
- ✅ ([RFC 0037](https://github.com/hyperledger/aries-rfcs/tree/master/features/0037-present-proof/README.md)) Present Proof Protocol
  - Does not implement alternate begining (Prover begins with proposal)
- ✅ HTTP & WebSocket Transport
- ✅ ([RFC 0434](https://github.com/hyperledger/aries-rfcs/blob/main/features/0434-outofband/README.md)) Out of Band Protocol (AIP 2.0)
- ✅ ([RFC 0023](https://github.com/hyperledger/aries-rfcs/tree/main/features/0023-did-exchange)) DID Exchange Protocol (AIP 2.0)

### Not supported yet
- ❌ ([RFC 0035](https://github.com/hyperledger/aries-rfcs/blob/main/features/0035-report-problem/README.md)) Report Problem Protocol
- ❌ ([RFC 0056](https://github.com/hyperledger/aries-rfcs/blob/main/features/0056-service-decorator/README.md)) Service Decorator

## Requirements & Installation

### System Requirements
- **Android:** 7.0+ (API level 24+)
- **Development Environment:**
  - Android Studio (latest stable)
  - JDK 17 or JBR (Java Runtime)
  - Gradle 8.13+

### Building the Project

1. **Clone the repository:**
```bash
git clone https://github.com/arifulandroidios/AriesWallet.git
cd AriesWallet
```

2. **Set up environment variables:**
```powershell
# Windows - Set GRADLE_USER_HOME to a writable directory
$env:GRADLE_USER_HOME = "C:\Users\<username>\.gradle"
[Environment]::SetEnvironmentVariable("GRADLE_USER_HOME", "C:\Users\<username>\.gradle", "User")
```

3. **Build the debug APK:**
```bash
./gradlew assembleDebug
```

The built APK will be located at: `app/build/outputs/apk/debug/app-debug.apk`

4. **Install on Android device:**
```bash
adb install app/build/outputs/apk/debug/app-debug.apk
```

### Framework Dependency

Aries Framework Kotlin requires Android 7.0+. It is distributed as a Maven package hosted by GitHub Packages.

You can add a dependency to your app's build.gradle file:
```groovy
dependencies {
    implementation("org.hyperledger:aries-framework-kotlin:2.0.0")
}
```

You need to add the following to your project's build.gradle file to use GitHub Packages:
```groovy
allprojects {
    repositories {
        maven {
            setUrl("https://maven.pkg.github.com/LF-Decentralized-Trust-labs/aries-framework-kotlin")
            credentials {
                // You should put these in the local.properties file
                username = "your github username"
                password = "your github token for read:packages"
            }
        }
        maven { url 'https://jitpack.io' }
    }
}
```

## Project Structure

```
AriesWallet/
├── app/                          # Android application
│   ├── src/main/
│   │   ├── java/                # Application code
│   │   │   └── org/hyperledger/ariesproject/
│   │   │       ├── WalletApp.kt          # App initialization & agent setup
│   │   │       └── WalletMainActivity.kt # Main UI activity
│   │   ├── assets/
│   │   │   └── bcovrin-genesis.txn       # BcovrinTestNet ledger config
│   │   └── AndroidManifest.xml
│   └── build.gradle
│
├── ariesframework/               # Aries Framework Kotlin library
│   ├── src/main/java/
│   │   └── org/hyperledger/ariesframework/
│   │       ├── agent/           # Agent initialization & coordination
│   │       ├── connection/      # Connection & DID Exchange protocols
│   │       ├── credentials/     # Credential issuance (v1.0 & v2.0)
│   │       ├── proofs/          # Proof presentation protocols
│   │       ├── anoncreds/       # Anonymous credentials support
│   │       ├── ledger/          # Ledger operations (VDR)
│   │       ├── oob/             # Out-of-Band protocol
│   │       ├── basicmessage/    # Basic message protocol
│   │       ├── wallet/          # Wallet key management
│   │       └── ...other services
│   └── build.gradle
│
├── gradle/                       # Gradle wrapper
├── build.gradle                  # Root build configuration
├── gradle.properties             # Gradle properties & JVM settings
├── settings.gradle               # Project settings
└── README.md                     # This file
```

## Architecture

### Agent-Based Architecture
AriesWallet uses an agent-based pattern where the `Agent` class coordinates all Aries protocol operations:

```
┌─────────────────────────────────────┐
│   WalletApp / WalletMainActivity    │
│   (UI & Lifecycle)                  │
└──────────────┬──────────────────────┘
               │
┌──────────────▼──────────────────────┐
│   Agent (Core Coordinator)          │
├─────────────────────────────────────┤
│  ├─ ConnectionService / OOB         │
│  ├─ CredentialService (v1 & v2)     │
│  ├─ ProofService                    │
│  ├─ LedgerService (VDR)             │
│  ├─ BasicMessageService             │
│  └─ MessageDispatcher               │
└──────────────┬──────────────────────┘
               │
┌──────────────▼──────────────────────┐
│   Wallet & Storage Layer            │
├─────────────────────────────────────┤
│  ├─ ConnectionRepository            │
│  ├─ CredentialExchangeRepository    │
│  └─ Other Record Repositories       │
└──────────────┬──────────────────────┘
               │
┌──────────────▼──────────────────────┐
│   Encrypted Wallet & Local Storage  │
└─────────────────────────────────────┘
```

### Protocol Implementation
- **Connection Protocol (RFC 0160):** DIDComm connection establishment
- **DID Exchange (RFC 0023):** Modern connection protocol (AIP 2.0)
- **Out-of-Band (RFC 0434):** Invitation and routing protocols
- **Credentials v1.0 (RFC 0036):** Indy credential issuance
- **Credentials v2.0:** Modern format for credential exchange
- **Proof (RFC 0037):** Zero-knowledge proof presentation
- **Basic Message (RFC 0095):** Text messaging between agents
- **Mediator Protocol (RFC 0211):** Message routing through mediators

## Quick Start

Get AriesWallet running in 4 steps:

1. **Build the APK:**
   ```bash
   ./gradlew assembleDebug
   ```

2. **Install on device:**
   ```bash
   adb install app/build/outputs/apk/debug/app-debug.apk
   ```

3. **Launch the app** and wait for wallet initialization

4. **Scan a connection invitation QR code** to connect with an issuer or verifier

The agent will automatically handle credential offers and proof requests based on your configured event handlers.

## Configuration

### WalletApp.kt
The main application file where the Agent is initialized. Key configurations:

```kotlin
val config = AgentConfig(
    walletKey = key,                           // Wallet encryption key
    genesisPath = genesisFile.absolutePath,     // Ledger config file
    mediatorConnectionsInvite = mediatorUrl,    // Mediator routing
    mediatorPickupStrategy = MediatorPickupStrategy.Implicit,
    label = "AriesWallet",
    autoAcceptCredential = AutoAcceptCredential.Never,
    autoAcceptProof = AutoAcceptProof.Never,
)
```

### Ledger Configuration
- **Genesis File:** `app/src/main/assets/bcovrin-genesis.txn`
- **Ledger:** BcovrinTestNet (Sovrin BcovrinDev)
- **URL:** Located at `138.197.138.255`

### Mediator Configuration
- **Endpoint:** `https://public.mediator.indiciotech.io`
- **Pickup Strategy:** Implicit (automatic message retrieval)
- **Protocol:** RFC 0211 Mediator Coordination

## Usage

App development using Aries Framework Kotlin is done in following steps:
1. Create an Agent instance.
2. Create a connection with another agent by receiving a connection invitation.
3. Receive credentials or proof requests by subscribing to event bus.

### Create an Agent instance

```kotlin
    val config = AgentConfig(
        walletKey = key,
        genesisPath = File(applicationContext.filesDir.absolutePath, genesisPath).absolutePath,
        mediatorConnectionsInvite = invitationUrl,
        mediatorPickupStrategy = MediatorPickupStrategy.Implicit,
        label = "SampleApp",
        autoAcceptCredential = AutoAcceptCredential.Never,
        autoAcceptProof = AutoAcceptProof.Never,
    )
    val agent = Agent(applicationContext, config)
    agent.initialize()
```

To create an agent, first create a key to encrypt the wallet and save it in the [EncryptedSharedPreferences](https://developer.android.com/reference/androidx/security/crypto/EncryptedSharedPreferences).
```Kotlin
    val key = Agent.generateWalletKey()
```

A genesis file for the indy pool should be included as a resource in the app bundle and should be copied to the file system before initializing the agent.
```kotlin
    val genesisPath = "genesis.txn"
    val inputStream = applicationContext.assets.open(genesisPath)
    val file = File(applicationContext.filesDir.absolutePath, genesisPath)
    if (!file.exists()) {
        file.outputStream().use { inputStream.copyTo(it) }
    }
```

If you want to use a mediator, set the `mediatorConnectionsInvite` in the config.
`mediatorConnectionsInvite` is a url containing either a connection invitation or an out-of-band invitation.
`mediatorPickupStrategy` need to be `MediatorPickupStrategy.Implicit` to connect to an ACA-Py mediator.

You can use WebSocket transport without a mediator, but you will need a mediator if the counterparty agent only supports http transport.

### Receive an invitation

Create a connection by receiving a connection invitation.
```kotlin
    val (_, connection) = agent.oob.receiveInvitationFromUrl(url)
```

You will generally get the invitation url by QR code scanning.
Once the connection is created, it is stored in the wallet and your counterparty agent can send you a credential or a proof request using the connection at any time. The connection record contains keys to encrypt or decrypt messages exchanged through the connection.

### Receive credentials or proof requests

Subscribe to agent.eventBus to receive events from the agent and use `agent.credentials` or `agent.proofs` commands to handle the requests.

```kotlin
    private fun subscribeEvents() {
        val app = application as WalletApp
        app.agent.eventBus.subscribe<AgentEvents.CredentialEvent> {
            lifecycleScope.launch(Dispatchers.Main) {
                if (it.record.state == CredentialState.OfferReceived) {
                    getCredential(it.record.id)
                } else if (it.record.state == CredentialState.Done) {
                    showAlert("Credential received")
                }
            }
        }
        app.agent.eventBus.subscribe<AgentEvents.ProofEvent> {
            lifecycleScope.launch(Dispatchers.Main) {
                if (it.record.state == ProofState.RequestReceived) {
                    sendProof(it.record.id)
                } else if (it.record.state == ProofState.Done) {
                    showAlert("Proof done")
                }
            }
        }
    }

    private fun getCredential(id: String) {
        val app = application as WalletApp
        lifecycleScope.launch(Dispatchers.IO) {
            try {
                app.agent.credentials.acceptOffer(
                    AcceptOfferOptions(credentialRecordId = id, autoAcceptCredential = AutoAcceptCredential.Always),
                )
            } catch (e: Exception) {
                lifecycleScope.launch(Dispatchers.Main) {
                    showAlert("Failed to receive a credential.")
                }
            }
        }
    }

    private fun sendProof(id: String) {
        val app = application as WalletApp
        lifecycleScope.launch(Dispatchers.IO) {
            try {
                val retrievedCredentials = app.agent.proofs.getRequestedCredentialsForProofRequest(id)
                val requestedCredentials = app.agent.proofService.autoSelectCredentialsForProofRequest(retrievedCredentials)
                app.agent.proofs.acceptRequest(id, requestedCredentials)
            } catch (e: Exception) {
                lifecycleScope.launch(Dispatchers.Main) {
                    showAlert("Failed to present proof.")
                }
            }
        }
    }
```

If you set `autoAcceptCredential` and `autoAcceptProof` to `Always` in the config, it will be done automatically and you don't need to subscribe to the events and handle the requests.

Another way to handle those requests is to implement your own `MessageHandler` class and register it to the agent.
```kotlin
    val messageHandler = MyOfferCredentialHandler()
    agent.dispatcher.registerHandler(messageHandler)
```

For your information, Aries Framework Kotlin refers to [Aries Framework Swift](https://github.com/hyperledger/aries-framework-swift) a lot, so the class name and API are almost the same.

## Sample App

The `app` directory contains the AriesWallet Android application that demonstrates how to use Aries Framework Kotlin.

### Key Files

- **WalletApp.kt** - Application initialization and Agent setup
  - Creates the Agent instance
  - Initializes wallet and wallet database
  - Sets mediator configuration
  
- **WalletMainActivity.kt** - Main UI Activity
  - Handles wallet initialization UI flow
  - Displays wallet status and events
  - Manages connection and credential interfaces
  - 60-second timeout for wallet initialization

- **Genesis Files** - Ledger configuration
  - `app/src/main/assets/bcovrin-genesis.txn` - BcovrinTestNet configuration

### Framework Components

The wallet implements the complete Aries Framework Kotlin module including:

**Services:**
- Connection Service - Connection establishment and DID exchange
- Credential Service - v1.0 and v2.0 credential protocols
- Proof Service - Proof request and presentation
- Ledger Service - Blockchain operations via Indy VDR
- OOB Service - Out-of-Band invitations and routing
- Basic Message Service - Text messaging

**Handlers:**
- Connection Request/Response Handlers
- Credential Offer/Request/Issue/Ack Handlers (v1 & v2)
- Proof Request/Presentation/Ack Handlers
- Trust Ping Handlers

**Storage:**
- Connection Records
- Credential Exchange Records  
- Proof Records
- Wallet Encryption

## Troubleshooting

### Build Issues

**Gradle Wrapper Download Failures:**
```powershell
# Set GRADLE_USER_HOME to a writable directory
$env:GRADLE_USER_HOME = "C:\Users\<username>\.gradle"
[Environment]::SetEnvironmentVariable("GRADLE_USER_HOME", "C:\Users\<username>\.gradle", "User")
```

**Clean and Rebuild:**
```bash
./gradlew clean
./gradlew assembleDebug
```

### Runtime Issues

**Wallet Initialization Timeout:**
- Ensure device has internet connectivity
- Check that ledger is reachable (138.197.138.255)
- Verify mediator is accessible (public.mediator.indiciotech.io)
- Check JVM args in gradle.properties: `-Xmx4g`

**Ledger Connection Errors:**
- Confirm genesis file is in app/src/main/assets/
- Check device network connectivity
- Verify BcovrinTestNet is accessible

**Mediator Issues:**
- Ensure mediator URL is correct: `https://public.mediator.indiciotech.io`
- Check MediatorPickupStrategy is set to Implicit
- Verify connection invitation URL format

### Debugging

Enable logcat filtering to monitor app activity:
```bash
adb logcat | grep -i "demo\|error\|wallet"
```

Key log tags:
- `demo` - General application logging
- `org.hyperledger.ariesframework` - Framework logs
- `Agent` - Agent operations

## Contributing

We welcome contributions to AriesWallet and Aries Framework Kotlin. Please see our [Developer Guide](DEVELOP.md) for more information.

### Development Setup
1. Follow the Building the Project section above
2. Review DEVELOP.md for architecture and coding standards
3. Run tests: `./gradlew test`
4. Submit pull requests with clear descriptions

## License

Aries Framework Kotlin is licensed under the [Apache License 2.0](LICENSE).
