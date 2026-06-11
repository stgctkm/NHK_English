package eng.nhk_english.infrastructure.transfer

//import eng.nhk_english.infrastructure.transfer.response.Program

import eng.nhk_english.application.AudioUrlRepository
import eng.nhk_english.domain.model.Program
import eng.nhk_english.domain.model.Source
import eng.nhk_english.domain.model.Sources
import eng.nhk_english.domain.model.skit.Skit
import org.springframework.http.MediaType
import org.springframework.stereotype.Component
import org.springframework.web.reactive.function.client.WebClient
import org.springframework.web.reactive.function.client.bodyToMono
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.*


@Component
class AudioUrlRetriever(val builder: WebClient.Builder) : AudioUrlRepository {


    fun oldAudioSourcesOf(programUrl: String): Sources {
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
        // TODO NG
//        val client: WebClient = WebClient.builder().build();
        val client: WebClient = builder.build();

        val program: Program = client.get().uri(programUrl).accept(MediaType.APPLICATION_JSON)
            .retrieve()
            .bodyToMono<Program>()

            .block()!!


        val sources: List<Source> = program.main.detailList
            .flatMap { it.fileList }
            .map { Source(it.fileTitle, it.fileName, LocalDate.parse(it.openTime, DateTimeFormatter.ISO_OFFSET_DATE_TIME)) }
//            .map { AudioUrl(it.fileName) }

        return Sources(sources)
    }

    val formatter: DateTimeFormatter = DateTimeFormatter.ofPattern("uuuu年M月d日(E)", Locale.JAPANESE);

    override fun audioSourcesOf(programUrl: String): Sources {
        val client: WebClient = builder.build();

        val skit: Skit = client.get().uri(programUrl).accept(MediaType.APPLICATION_JSON)
            .retrieve()
            .bodyToMono<Skit>()

            .block()!!


        val sources: List<Source> = skit.episodes
            .map {
                if (it.onAirDate().startsWith("12")) {
//                    Source(it.programTitle, it.streamURL, LocalDate.parse((LocalDate.now().year - 1).toString() + "年" + it.onAirDate(), formatter))
                    Source(it.programTitle, it.streamURL, LocalDate.parse((LocalDate.now().year).toString() + "年" + it.onAirDate(), formatter))
                } else {
                    Source(it.programTitle, it.streamURL, LocalDate.parse((LocalDate.now().year).toString() + "年" + it.onAirDate(), formatter))
                }
            }

//        val sources: List<Source> = skit.episodes
//            .map { Source(it.programTitle, it.streamURL, LocalDate.parse(LocalDate.now().year.toString() + "年" + it.onAirDate(), formatter)) }

        return Sources(sources)
    }
}