package nl.vintik.injectfunctions.config

import nl.vintik.injectfunctions.functions.PublishMessage
import org.springframework.beans.factory.annotation.Value
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class MyConfig {

    @Bean
    @ConditionalOnProperty(
        name = ["cloud.provider"],
        havingValue = "Azure"
    )
    fun publishMessageServiceBus() =
        PublishMessage { message ->
            println("Publishing message on Service Bus: $message")
        }

    @Bean
    @ConditionalOnProperty(
        name = ["cloud.provider"],
        havingValue = "AWS"
    )
    fun publishMessageEventBridge() =
        PublishMessage { message ->
            println("Publishing message on Event Bridge: $message")
        }

    @Bean
    fun publishMessageTypeAlias(): MessageSender =
        { message ->
            println("Publishing message on Event Bridge: $message")
        }

    @Bean
    fun sendEmailTypeAlias(): EmailSender =
        { message ->
            println("Publishing Email to SES: $message")
        }





    @Bean
    fun publishMessage(@Value("\${config.prop}") configProp: String): (String) -> Unit =
        { message -> publishMessage(configProp, message) }

}

fun publishMessage(configProp: String, message: String) {
    println("Publishing message with config property '$configProp': $message")
}

typealias MessageSender = (String) -> Unit

typealias EmailSender = (String) -> Unit
