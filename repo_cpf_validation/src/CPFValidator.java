public class CPFValidator {

    public static boolean isValid(String cpf) {
        if (cpf == null || cpf.length() != 11 || !cpf.matches("\\d{11}")) {
            return false;
        }

        // Verifica se todos os dígitos são iguais (caso inválido)
        if (cpf.chars().distinct().count() == 1) {
            return false;
        }

        // Calcula os dígitos verificadores
        int d1 = 0, d2 = 0;
        for (int i = 0; i < 9; i++) {
            int digito = Character.getNumericValue(cpf.charAt(i));
            d1 += digito * (10 - i);
            d2 += digito * (11 - i);
        }
        int resto = (d1 * 10) % 11;
        resto = (resto == 10) ? 0 : resto;
        if (resto != Character.getNumericValue(cpf.charAt(9))) {
            return false;
        }

        d2 += resto * 2;
        resto = (d2 * 10) % 11;
        resto = (resto == 10) ? 0 : resto;
        return resto == Character.getNumericValue(cpf.charAt(10));
    }
}
