package br.com.meu_primeiro_camel;

import org.apache.camel.Exchange;
import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

@Component
public class MinhaPrimeiraRota extends RouteBuilder {

    @Override
    public void configure() throws Exception {

        System.out.println("Iniciando rota de TRANSFORMAÇÃO ...");

        from("file:dados/entrada?noop=true")
                .log("Recebi o arquivo: ${header.CamelFileName}")


                .transform(simple("${bodyAs(String).replaceAll('(\\r|\\n)+', ' ').trim().toUpperCase()}"))


                .bean(this, "converterParaObjeto")


                .marshal().json()

                .log("JSON profissional criado: ${body}")


                .setHeader(Exchange.FILE_NAME, simple("${file:name.noext}.json"))

                .to("file:dados/saida");
    }


    public MensagemJson converterParaObjeto(String corpo) {
        return new MensagemJson(corpo);
    }
}