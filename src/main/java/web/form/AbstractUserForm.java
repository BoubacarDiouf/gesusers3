package web.form;

import java.util.HashMap;
import java.util.Map;

public abstract class AbstractUserForm {
    
    protected Map<String, String> errors = new HashMap<>();

    public boolean isValid() {
        validate();
        return errors.isEmpty();
    }

    protected abstract void validate();

    public Map<String, String> getErrors() {
        return errors;
    }
}
