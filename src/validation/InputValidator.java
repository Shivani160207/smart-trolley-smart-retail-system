package validation;

import interfaces.Validatable;

public class InputValidator implements Validatable {

    private String name;
    private String phone;
    private String email;

    public InputValidator(
            String name,
            String phone,
            String email) {

        this.name = name;
        this.phone = phone;
        this.email = email;
    }

    @Override
    public boolean validate() {

        if (name == null ||
                name.trim().isEmpty()) {

            return false;
        }

        if (phone == null ||
                !phone.matches("\\d{10}")) {

            return false;
        }

        if (email == null ||
                !email.matches(
                        "^[A-Za-z0-9+_.-]+@(.+)$")) {

            return false;
        }

        return true;
    }
}