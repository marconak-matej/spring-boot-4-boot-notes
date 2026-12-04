package io.github.mm.kafka.infrastructure.config;

import org.springframework.boot.kafka.autoconfigure.KafkaConfigBuilder;
import org.springframework.boot.kafka.autoconfigure.KafkaConnectionDetails;
import org.springframework.boot.kafka.autoconfigure.KafkaProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.ShareKafkaListenerContainerFactory;
import org.springframework.kafka.core.DefaultShareConsumerFactory;
import org.springframework.kafka.core.ShareConsumerFactory;

@Configuration
public class KafkaShareConsumerConfig {

    @Bean
    public ShareConsumerFactory<?, ?> shareConsumerFactory(
            KafkaProperties properties, KafkaConnectionDetails connectionDetails) {
        var props = KafkaConfigBuilder.of(properties)
                .consumer()
                .withConnectionDetails(connectionDetails)
                .build();
        // auto.offset.reset, isolation.level cannot be set when using a share group.
        props.remove("isolation.level");
        props.remove("auto.offset.reset");

        return new DefaultShareConsumerFactory<>(props);
    }

    @Bean
    public ShareKafkaListenerContainerFactory<?, ?> shareKafkaListenerContainerFactory(
            ShareConsumerFactory<?, ?> shareConsumerFactory) {
        return new ShareKafkaListenerContainerFactory<>(shareConsumerFactory);
    }
}
