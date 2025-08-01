package nl.vintik.injectfunctions

import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.test.context.TestPropertySource

@SpringBootTest
@TestPropertySource(properties = ["config.prop=TestConfigValue"])
class PublishMessageTest {

    @Autowired
    lateinit var publishMessage: (String) -> Unit

    @Test
    fun testPublishMessage() {
        // Call the publishMessage function with a test message
        // The first parameter will be ignored and the injected config.prop value will be used
        publishMessage("Test message")
        // The output should show: "Publishing message with config property 'TestConfigValue': Test message"
    }
}