package com.microservice.notification.config;

import java.util.HashMap;
import java.util.Map;

import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.config.KafkaListenerContainerFactory;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.core.DefaultKafkaConsumerFactory;
import org.springframework.kafka.listener.ConcurrentMessageListenerContainer;
import org.springframework.kafka.support.serializer.ErrorHandlingDeserializer;
import org.springframework.kafka.support.serializer.JsonDeserializer;

import com.microservice.notification.model.Interview;

@Configuration
public class KafkaConsumerConfig {

	@Bean
	public Map<String,Object> consumerConfig() {
       // Map<String, Object> config = new HashMap<>();
		Map<String,Object> maps = new HashMap<>();
		maps.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092");
		maps.put(ConsumerConfig.GROUP_ID_CONFIG,"sonu-grb");
		maps.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, ErrorHandlingDeserializer.class);
		maps.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, ErrorHandlingDeserializer.class);
		maps.put(ErrorHandlingDeserializer.KEY_DESERIALIZER_CLASS,
	            StringDeserializer.class);
		maps.put(ErrorHandlingDeserializer.VALUE_DESERIALIZER_CLASS,
	            JsonDeserializer.class);
		maps.put(JsonDeserializer.TRUSTED_PACKAGES,
	            "com.microservice.notification.model");
		maps.put(JsonDeserializer.VALUE_DEFAULT_TYPE,
	            "com.microservice.notification.model.Interview");
		return maps;
	}
	
	@Bean
	public ConsumerFactory<String,Object> consumerFactory(){		
		return new DefaultKafkaConsumerFactory<>(consumerConfig());
	}
		
	@Bean
	public KafkaListenerContainerFactory<ConcurrentMessageListenerContainer<String, Object>> kafkaListenerContainerFactory() {
        ConcurrentKafkaListenerContainerFactory<String, Object> factory =
                new ConcurrentKafkaListenerContainerFactory<>();
        factory.setConsumerFactory(consumerFactory());
        return factory;
    }
}
