package Rutas;
import Modelo.Usuario;
import org.apache.camel.LoggingLevel;
import org.apache.camel.builder.RouteBuilder;
import org.apache.camel.http.base.HttpOperationFailedException;
import org.apache.camel.model.dataformat.JsonLibrary;

import java.net.http.HttpConnectTimeoutException;

public class RutaInicial extends RouteBuilder {

    @Override
    public void configure() throws Exception {
        /*onException(Exception.class).handled(true)
                    .log("Salto una excepcion: ${exception}")
                            .end();*/

        onException(Exception.class)
                .maximumRedeliveries(3)
                .redeliveryDelay(2000)
                .retryAttemptedLogLevel(LoggingLevel.WARN)
                .handled(true)
                .log("Fallo con reintento")
                .end();

        from("direct:ejemploExcepcionGlobal")
                .log("Entro una peticion: ${body}")
                .unmarshal().json(JsonLibrary.Jackson, Usuario.class)
                .log("Usuario adaptado: ${body}")
                .end();

        from("direct:ejemploExcepcionLocal")
                .log("Entro una peticion: ${body}")
                .doTry()
                .to("http://localhost.com")
                .doCatch(Exception.class)
                .log("Salto una excepcionLocal: ${exception}")
                .end()
                .end();

        from("direct:ejemploExcepcionReintento")
                .log("Entro una peticion: ${body}")
                .to("http://localhost.com?bridgeEndpoint=true")
                .end();

    }
}

