package eng.nhk_english.infrastructure.transfer

//import eng.nhk_english.infrastructure.transfer.response.Program

import com.fasterxml.jackson.databind.ObjectMapper
import com.fasterxml.jackson.databind.PropertyNamingStrategies
import com.fasterxml.jackson.databind.PropertyNamingStrategy
import eng.nhk_english.application.AudioUrlRepository
import eng.nhk_english.domain.*
import org.springframework.http.MediaType
import org.springframework.http.codec.ClientCodecConfigurer
import org.springframework.http.codec.json.Jackson2JsonDecoder
import org.springframework.stereotype.Component
import org.springframework.web.reactive.function.client.ExchangeStrategies
import org.springframework.web.reactive.function.client.WebClient
import org.springframework.web.reactive.function.client.bodyToMono
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter


@Component
class AudioUrlRetriever(/*val client: WebClient*/) : AudioUrlRepository {


    override fun audioSourcesOf(programUrl: String): Sources {
//        val newMapper: ObjectMapper = ObjectMapper()
//        newMapper.propertyNamingStrategy = PropertyNamingStrategies.SNAKE_CASE
//
//        val exchangeStrategies = ExchangeStrategies.builder()
//            .codecs { configurer: ClientCodecConfigurer ->
//                configurer.defaultCodecs().jackson2JsonDecoder(Jackson2JsonDecoder(newMapper))
//            }
//            .build()
//
//        val client: WebClient = WebClient.builder().exchangeStrategies(exchangeStrategies).build();
        val client: WebClient = WebClient.builder().build();

        val program: Program = client.get().uri(programUrl).accept(MediaType.APPLICATION_JSON)
            .retrieve()
            .bodyToMono<Program>()

            .block()!!


        val sources: List<Source> = program.main.detailList
            .flatMap { it.fileList }
            .map { Source(it.fileTitle, it.fileName, LocalDateTime.parse(it.openTime, DateTimeFormatter.ISO_OFFSET_DATE_TIME)) }
//            .map { AudioUrl(it.fileName) }

        return Sources(sources)
    }
}