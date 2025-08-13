package tj.umarsoft.limphone

import android.content.Context
import org.linphone.core.Core
import org.linphone.core.Factory

object LinphoneManager {
    private var core: Core? = null

    fun start(context: Context) {
        if (core != null) return

        val factory = Factory.instance()
        val configPath = context.filesDir.absolutePath + "/linphone.conf"

        core = factory.createCore(configPath, null, context)
        core?.start()

        Thread {
            while (true) {
                core?.iterate()
                Thread.sleep(20)
            }
        }.start()
    }

    fun getCore(): Core? = core
}