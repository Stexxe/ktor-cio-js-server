import io.ktor.serialization.kotlinx.json.json
import io.ktor.server.application.install
import io.ktor.server.cio.CIO
import io.ktor.server.engine.embeddedServer
import io.ktor.server.plugins.contentnegotiation.ContentNegotiation
import io.ktor.server.response.respond
import io.ktor.server.routing.get
import io.ktor.server.routing.routing
import kotlinx.coroutines.DelicateCoroutinesApi
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import kotlinx.serialization.Serializable

@OptIn(DelicateCoroutinesApi::class)
fun main() {
    GlobalScope.launch {
        embeddedServer(CIO, port = 8080, host = "127.0.0.1") {
            install(ContentNegotiation) {
                json()
            }

            routing {
                get("/") {
                    call.respond(Response("OK"))
                }
            }
        }.startSuspend(wait = true)
    }
}

@Serializable
data class Response(val data: String)