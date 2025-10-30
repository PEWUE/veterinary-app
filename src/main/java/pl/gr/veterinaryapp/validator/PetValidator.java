package pl.gr.veterinaryapp.validator;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import pl.gr.veterinaryapp.exception.IncorrectDataException;
import pl.gr.veterinaryapp.model.dto.PetRequestDto;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class PetValidator {

    public static void validateCreatePet(PetRequestDto petRequestDto) {
        if (petRequestDto.getName() == null) {
            throw new IncorrectDataException("Name cannot be null.");
        }

        if (petRequestDto.getBirthDate() == null) {
            throw new IncorrectDataException("Birth date cannot be null.");
        }
    }
}
