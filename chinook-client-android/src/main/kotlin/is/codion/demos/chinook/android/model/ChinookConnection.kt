package `is`.codion.demos.chinook.android.model

import `is`.codion.framework.db.EntityConnection.CLIENT_CONNECTION_TYPE
import `is`.codion.framework.db.http.HttpEntityConnection

/**
 * The server this demo talks to, over HTTP — the app's connection policy, in one place. Chinook is no field app: it
 * needs its server, so there is no database on the device.
 *
 * [configure] is handed to `EntityApplication.Builder.configure`, so it runs before the connection is built. The
 * Activity is not involved.
 */
object ChinookConnection {

    // The public Render cloud server terminates TLS at the edge (443) and forwards to the server's HTTP 8088.
    // private const val HOSTNAME = "chinook-server-latest.onrender.com"
    // private const val PORT = 443
    // A local LAN dev server needs android:usesCleartextTraffic in the manifest (it's set) and the hostname
    // pointing at the dev machine's IP.
    private const val HOSTNAME = "192.168.1.18"
    private const val PORT = 8088

    /** Points the connection this app will build at the server. Run once, before connecting. */
    fun configure() {
        CLIENT_CONNECTION_TYPE.set("http")
        HttpEntityConnection.HOSTNAME.set(HOSTNAME)
        HttpEntityConnection.SECURE.set(false)
        HttpEntityConnection.PORT.set(PORT)
    }
}
