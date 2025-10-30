package pl.gr.veterinaryapp.validator;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import pl.gr.veterinaryapp.exception.IncorrectDataException;
import pl.gr.veterinaryapp.model.dto.ClientRequestDto;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class ClientValidator {

    public static void validateCreateClient(ClientRequestDto clientRequestDTO) {
        if (clientRequestDTO.getSurname() == null || clientRequestDTO.getName() == null) {
            throw new IncorrectDataException("Name and Surname should not be null.");
        }
    }
}
