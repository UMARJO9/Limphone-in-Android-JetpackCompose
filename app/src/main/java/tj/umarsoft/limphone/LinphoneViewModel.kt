package tj.umarsoft.limphone

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import org.linphone.core.Core
import org.linphone.core.CoreListenerStub
import org.linphone.core.Factory
import org.linphone.core.ProxyConfig
import org.linphone.core.RegistrationState

class LinphoneViewModel : ViewModel() {
    private val _registrationStatus = MutableStateFlow("Not registered")
    val registrationStatus: StateFlow<String> = _registrationStatus

    init {
        val core = LinphoneManager.getCore()
        core?.addListener(object : CoreListenerStub() {
            override fun onRegistrationStateChanged(
                core: Core,
                proxyConfig: ProxyConfig,
                state: RegistrationState,
                message: String
            ) {
                _registrationStatus.value = state?.toString() ?: "Unknown"
            }
        })
    }

    fun registerAsterisk(username: String, password: String, serverIp: String) {
        val core = LinphoneManager.getCore() ?: return
        val factory = Factory.instance()

        val authInfo = factory.createAuthInfo(username, null, password, null, null, serverIp)
        core.addAuthInfo(authInfo)

        val proxyCfg = core.createProxyConfig()
        proxyCfg.identityAddress = factory.createAddress("sip:$username@$serverIp")
        proxyCfg.serverAddr = "sip:$serverIp"
        proxyCfg.isRegisterEnabled = true

        core.addProxyConfig(proxyCfg)
        core.defaultProxyConfig = proxyCfg
    }

    fun makeCall(sipUri: String) {
        LinphoneManager.getCore()?.invite(sipUri)
    }
}