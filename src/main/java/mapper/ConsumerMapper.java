package mapper;

import model.dto.ConsumerDTO;
import model.entities.Consumer;

public class ConsumerMapper {

    public static Consumer mapToEntity(ConsumerDTO consumerDTO) {
        return new Consumer(consumerDTO.getId(), consumerDTO.getName(), consumerDTO.getDateOfBirth(), consumerDTO.getGender(), consumerDTO.getCountryCode());
    }

    public static ConsumerDTO mapToDTO(Consumer consumer) {
        return new ConsumerDTO(consumer.getId(), consumer.getName(), consumer.getDateOfBirth(), consumer.getGender(), consumer.getCountryCode());
    }
}
