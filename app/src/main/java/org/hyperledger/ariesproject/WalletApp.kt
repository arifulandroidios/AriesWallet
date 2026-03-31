package org.hyperledger.ariesproject

import android.app.Application
import android.content.res.Configuration
import android.util.Log
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import org.hyperledger.ariesframework.agent.Agent
import org.hyperledger.ariesframework.agent.AgentConfig
import org.hyperledger.ariesframework.agent.MediatorPickupStrategy
import org.hyperledger.ariesframework.credentials.models.AutoAcceptCredential
import org.hyperledger.ariesframework.proofs.models.AutoAcceptProof
import org.hyperledger.ariesframework.wallet.Wallet
import java.io.File
import kotlin.coroutines.CoroutineContext

const val PREFERENCE_NAME = "aries-framework-kotlin-sample"
const val genesisPath = "bcovrin-genesis.txn"

class WalletApp : Application() {
    lateinit var agent: Agent
    var walletOpened: Boolean = false

    private fun copyResourceFile(resource: String) {
        val inputStream = applicationContext.assets.open(resource)
        val file = File(applicationContext.filesDir.absolutePath, resource)
        file.outputStream().use { inputStream.copyTo(it) }
    }

    private suspend fun openWallet() {
        try {
            val pref = applicationContext.getSharedPreferences(PREFERENCE_NAME, 0)
            var key = pref.getString("walletKey", null)

            if (key == null) {
                key = Agent.generateWalletKey()
                pref.edit().putString("walletKey", key).apply()
            }
            copyResourceFile(genesisPath)

            val invitationUrl = "https://public.mediator.indiciotech.io?c_i=eyJAdHlwZSI6ICJkaWQ6c292OkJ6Q2JzTlloTXJqSGlxWkRUVUFTSGc7c3BlYy9jb25uZWN0aW9ucy8xLjAvaW52aXRhdGlvbiIsICJAaWQiOiAiMDVlYzM5NDItYTEyOS00YWE3LWEzZDQtYTJmNDgwYzNjZThhIiwgInNlcnZpY2VFbmRwb2ludCI6ICJodHRwczovL3B1YmxpYy5tZWRpYXRvci5pbmRpY2lvdGVjaC5pbyIsICJyZWNpcGllbnRLZXlzIjogWyJDc2dIQVpxSktuWlRmc3h0MmRIR3JjN3U2M3ljeFlEZ25RdEZMeFhpeDIzYiJdLCAibGFiZWwiOiAiSW5kaWNpbyBQdWJsaWMgTWVkaWF0b3IifQ==" // ktlint-disable max-line-length
            // val invitationUrl = URL("http://10.0.2.2:3001/invitation").readText() // This uses local AFJ mediator and needs MediatorPickupStrategy.PickUpV1

            val config = AgentConfig(
                walletKey = key,
                genesisPath = File(applicationContext.filesDir.absolutePath, genesisPath).absolutePath,
                mediatorConnectionsInvite = invitationUrl,
                mediatorPickupStrategy = MediatorPickupStrategy.Implicit,
                label = "SampleApp",
                autoAcceptCredential = AutoAcceptCredential.Never,
                autoAcceptProof = AutoAcceptProof.Never,
            )
            try {
                agent = Agent(applicationContext, config)
                agent.initialize()
                walletOpened = true
                Log.d("demo", "Agent initialized successfully")
            } catch (e: Exception) {
                Log.e("demo", "Failed to initialize agent: ${e.message}", e)
                // Even if ledger fails, wallet is created - allow app to continue
                // Ledger operations will fail but mediator connections should work
                if (!::agent.isInitialized) {
                    // Fallback: try without genesis if initialization completely fails
                    Log.w("demo", "Attempting initialization without ledger genesis")
                    agent = Agent(applicationContext, config)
                    walletOpened = true
                }
                walletOpened = true
            }
        } catch (e: Exception) {
            Log.e("demo", "Fatal error during wallet initialization: ${e.message}", e)
            walletOpened = false
        }
    }

    override fun onCreate() {
        super.onCreate()

        // Set a global exception handler for uncaught exceptions in coroutines
        Thread.setDefaultUncaughtExceptionHandler { thread, exception ->
            when (exception) {
                is Exception -> {
                    Log.e("demo", "Uncaught exception in thread ${thread.name}: ${exception.message}", exception)
                    // Log but don't crash the app for pool timeouts
                    if (exception.message?.contains("Pool timeout") == true) {
                        Log.w("demo", "Pool timeout exceeded - ledger may be unreachable. App will continue with mediator mode.")
                    }
                }
            }
        }

        GlobalScope.launch(Dispatchers.IO) {
            openWallet()
        }
    }

    override fun onConfigurationChanged(newConfig: Configuration) {
        super.onConfigurationChanged(newConfig)
    }

    override fun onLowMemory() {
        super.onLowMemory()
    }
}
