package mentcare;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class EmailValidatorTest {
    private EmailValidator validator;

    @Before
    public void setUp() {
        validator = new EmailValidator();
    }

    @Test
    public void acceptsNormalEmail() {
        assertTrue(validator.isValidEmail("patient@example.com"));
    }

    @Test
    public void acceptsPlusAlias() {
        assertTrue(validator.isValidEmail("patient+file@example.com"));
    }

    @Test
    public void acceptsSubdomain() {
        assertTrue(validator.isValidEmail("user@mail.hospital.org"));
    }

    @Test
    public void rejectsNull() {
        assertFalse(validator.isValidEmail(null));
    }

    @Test
    public void rejectsEmptyString() {
        assertFalse(validator.isValidEmail(""));
    }

    @Test
    public void rejectsMissingAtSign() {
        assertFalse(validator.isValidEmail("patient.example.com"));
    }

    @Test
    public void rejectsTwoAtSigns() {
        assertFalse(validator.isValidEmail("patient@@example.com"));
    }

    @Test
    public void rejectsMissingLocalPart() {
        assertFalse(validator.isValidEmail("@example.com"));
    }

    @Test
    public void rejectsMissingDomain() {
        assertFalse(validator.isValidEmail("patient@"));
    }

    @Test
    public void rejectsDomainWithoutDot() {
        assertFalse(validator.isValidEmail("patient@hospital"));
    }

    @Test
    public void rejectsWhitespace() {
        assertFalse(validator.isValidEmail("patient name@example.com"));
    }

    @Test
    public void rejectsConsecutiveDots() {
        assertFalse(validator.isValidEmail("pa..tient@example.com"));
    }

    @Test
    public void rejectsDomainLabelStartingWithHyphen() {
        assertFalse(validator.isValidEmail("patient@-hospital.com"));
    }

    @Test
    public void rejectsNumericTopLevelDomain() {
        assertFalse(validator.isValidEmail("patient@example.123"));
    }
}
