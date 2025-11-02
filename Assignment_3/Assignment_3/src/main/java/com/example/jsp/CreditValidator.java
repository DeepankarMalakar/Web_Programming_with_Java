import jakarta.faces.application.FacesMessage;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.validator.FacesValidator;
import jakarta.faces.validator.Validator;
import jakarta.faces.validator.ValidatorException;

@FacesValidator("creditValidator")
public class CreditValidator implements Validator<Object> {
    @Override
    public void validate(FacesContext context, UIComponent component, Object value) throws ValidatorException {
        String card = value.toString();
        if (!card.matches("\\d{16}")) {
            throw new ValidatorException(new FacesMessage("Invalid credit card number (must be 16 digits)."));
        }
    }
}
