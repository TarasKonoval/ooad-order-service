package ua.edu.ucu.apps.orders.payment;

/** Pays by card: a 16-digit number (spaces allowed) that passes the Luhn check. Counts what was charged. */
public class CreditCardPaymentStrategy implements Payment {
    private static final int CARD_LENGTH = 16;

    private final boolean valid;
    private double charged;

    public CreditCardPaymentStrategy(String cardNumber) {
        this.valid = isValid(cardNumber);
    }

    @Override
    public boolean pay(double amount) {
        if (!valid || amount <= 0) {
            return false;
        }
        charged += amount;
        return true;
    }

    public double getCharged() {
        return charged;
    }

    static boolean isValid(String cardNumber) {
        if (cardNumber == null) {
            return false;
        }
        String digits = cardNumber.replace(" ", "");
        if (digits.length() != CARD_LENGTH || !digits.chars().allMatch(Character::isDigit)) {
            return false;
        }
        return passesLuhn(digits);
    }

    /** Luhn: from the right, double every second digit (minus 9 if it is over 9); the sum must end in 0. */
    private static boolean passesLuhn(String digits) {
        int sum = 0;
        boolean doubleIt = false;
        for (int i = digits.length() - 1; i >= 0; i--) {
            int d = digits.charAt(i) - '0';
            if (doubleIt) {
                d *= 2;
                if (d > 9) {
                    d -= 9;
                }
            }
            sum += d;
            doubleIt = !doubleIt;
        }
        return sum % 10 == 0;
    }
}
