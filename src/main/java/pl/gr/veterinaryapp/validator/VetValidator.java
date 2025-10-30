package pl.gr.veterinaryapp.validator;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import pl.gr.veterinaryapp.exception.IncorrectDataException;
import pl.gr.veterinaryapp.model.dto.VetRequestDto;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class VetValidator {

    public static void validateCreateVet(VetRequestDto vetRequestDTO) {
        if (vetRequestDTO.getSurname() == null || vetRequestDTO.getName() == null) {
            throw new IncorrectDataException("Name and Surname cannot be null.");
        }
    }
}
