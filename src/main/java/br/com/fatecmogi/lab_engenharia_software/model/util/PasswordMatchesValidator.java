package br.com.fatecmogi.lab_engenharia_software.model.util;

import br.com.fatecmogi.lab_engenharia_software.model.entity.Client;
import br.com.fatecmogi.lab_engenharia_software.model.util.validatorinterface.PasswordMatches;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PasswordMatchesValidator implements ConstraintValidator<PasswordMatches, Client> {

  @Override
  public boolean isValid(Client client, ConstraintValidatorContext context) {
    boolean isValid = client.getPasswordHash() != null && client.getPasswordHash().equals(client.getConfirmPassword());

    if (!isValid) {
      // Desabilita o relatório de erro padrão
      context.disableDefaultConstraintViolation();

      // Adiciona um erro específico para o campo confirmPassword
      context.buildConstraintViolationWithTemplate("As senhas devem ser iguais")
          .addPropertyNode("confirmPassword")
          .addConstraintViolation();
    }

    return isValid;
  }
}


