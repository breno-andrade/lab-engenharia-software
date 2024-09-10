package br.com.fatecmogi.lab_engenharia_software.model.util.validatorinterface;

import br.com.fatecmogi.lab_engenharia_software.model.util.PasswordMatchesValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Target({ ElementType.TYPE })
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = PasswordMatchesValidator.class)
@Documented
public @interface PasswordMatches {
  String message() default "As senhas devem ser iguais";
  Class<?>[] groups() default {};
  Class<? extends Payload>[] payload() default {};
}

