package ialsaudi.domain.dto;

import ialsaudi.domain.ValidationMessages;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record CreateAnimeResponseDto(
        Long id,
        @NotBlank(message = ValidationMessages.CAN_NOT_BE_NULL_VALIDATION_MESSAGE)
        String title,
        @NotBlank(message = ValidationMessages.CAN_NOT_BE_NULL_VALIDATION_MESSAGE)
        String genre,
        @NotNull(message = ValidationMessages.CAN_NOT_BE_NULL_VALIDATION_MESSAGE)
        @Min(value = 1900, message = ValidationMessages.ANIME_RELEASE_YEAR_VALIDATION_MESSAGE)
        @Max(value = 2100, message = ValidationMessages.ANIME_RELEASE_YEAR_VALIDATION_MESSAGE)
        Integer releaseYear,
        @NotNull(message = ValidationMessages.CAN_NOT_BE_NULL_VALIDATION_MESSAGE)
        @Positive(message = ValidationMessages.ANIME_EPISODES_VALIDATION_MESSAGE)
        Integer episodes,
        @NotNull(message = ValidationMessages.CAN_NOT_BE_NULL_VALIDATION_MESSAGE)
        @DecimalMin(value = "0.0", message = ValidationMessages.ANIME_RATING_VALIDATION_MESSAGE)
        @DecimalMax(value = "10.0", message = ValidationMessages.ANIME_RATING_VALIDATION_MESSAGE)
        BigDecimal rating
) {
}
