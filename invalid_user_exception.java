//uc12
public class invalid_user_exception extends RuntimeException {

    public invalid_user_exception(String msg) {
        super(msg);
    }
}



//uc1-uc8
import java.util.regex.Pattern;

public class user_validator {

    // UC1 – first name
    public boolean check_first_name(String fname) {
        String rule = "^[A-Z][a-z]{2,}$";
        if (!Pattern.matches(rule, fname)) {
            throw new invalid_user_exception("invalid first name");
        }
        return true;
    }

    // UC2 – last name
    public boolean check_last_name(String lname) {
        String rule = "^[A-Z][a-z]{2,}$";
        if (!Pattern.matches(rule, lname)) {
            throw new invalid_user_exception("invalid last name");
        }
        return true;
    }

    // UC3 – email (SHORT & EASY REGEX)
    public boolean check_email(String email) {
        String rule = "^[a-z]+[a-z0-9._+-]*@[a-z]+\\.[a-z.]{2,}$";
        if (!Pattern.matches(rule, email)) {
            throw new invalid_user_exception("invalid email");
        }
        return true;
    }

    // UC4 – mobile number
    public boolean check_mobile(String mobile) {
        String rule = "^[0-9]{2}\\s[0-9]{10}$";
        if (!Pattern.matches(rule, mobile)) {
            throw new invalid_user_exception("invalid mobile number");
        }
        return true;
    }

    // UC5–UC8 – password rules
    public boolean check_password(String pass) {

        // UC5 – min 8 characters
        if (pass.length() < 8)
            throw new invalid_user_exception("password too short");

        // UC6 – at least 1 uppercase
        if (!pass.matches(".*[A-Z].*"))
            throw new invalid_user_exception("no uppercase letter");

        // UC7 – at least 1 number
        if (!pass.matches(".*[0-9].*"))
            throw new invalid_user_exception("no number");

        // UC8 – exactly 1 special character
        if (!pass.matches("^[a-zA-Z0-9]*[@#$%][a-zA-Z0-9]*$"))
            throw new invalid_user_exception("must have exactly one special char");

        return true;
    }
}

