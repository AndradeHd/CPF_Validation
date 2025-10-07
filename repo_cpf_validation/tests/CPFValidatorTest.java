import static org.junit.Assert.*;
import org.junit.Test;

public class CPFValidatorTest {

    @Test
    public void testValidCPF() {
        assertTrue(CPFValidator.isValid("52998224725")); // CPF válido
    }

    @Test
    public void testInvalidCPFLength() {
        assertFalse(CPFValidator.isValid("123456789")); // Menos dígitos
    }

    @Test
    public void testInvalidCPFRepeatedDigits() {
        assertFalse(CPFValidator.isValid("11111111111")); // Dígitos repetidos
    }

    @Test
    public void testInvalidCPFVerifierDigit() {
        assertFalse(CPFValidator.isValid("52998224724")); // Dígito verificador errado
    }

    @Test
    public void testNullCPF() {
        assertFalse(CPFValidator.isValid(null));
    }
}
