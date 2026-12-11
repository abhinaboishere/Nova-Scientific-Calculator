
package calculator;

public class ExpressionParser {

    private String input;
    private int pos;
    private boolean degrees;

    public double evaluate(String expression, boolean degrees) {
        this.input = expression
                .replace("×", "*")
                .replace("÷", "/")
                .replace("−", "-")
                .replace("π", "pi");
        this.pos = 0;
        this.degrees = degrees;

        double result = parseExpression();

        skipSpaces();

        if (pos < input.length()) {
            throw new IllegalArgumentException("Invalid expression");
        }

        if (!Double.isFinite(result)) {
            throw new ArithmeticException("Math error");
        }

        return result;
    }

    private void skipSpaces() {
        while (pos < input.length() &&
                Character.isWhitespace(input.charAt(pos))) {
            pos++;
        }
    }

    private boolean match(char c) {
        skipSpaces();

        if (pos < input.length() && input.charAt(pos) == c) {
            pos++;
            return true;
        }

        return false;
    }

    private double parseExpression() {
        double value = parseTerm();

        while (true) {
            if (match('+')) {
                value += parseTerm();
            } else if (match('-')) {
                value -= parseTerm();
            } else {
                return value;
            }
        }
    }

    private double parseTerm() {
        double value = parseUnary();

        while (true) {
            if (match('*')) {
                value *= parseUnary();
            } else if (match('/')) {
                double divisor = parseUnary();

                if (divisor == 0) {
                    throw new ArithmeticException("Cannot divide by zero");
                }

                value /= divisor;
            } else {
                return value;
            }
        }
    }

    private double parseUnary() {
        if (match('+')) {
            return parseUnary();
        }

        if (match('-')) {
            return -parseUnary();
        }

        return parsePower();
    }

    private double parsePower() {
        double value = parsePostfix();

        if (match('^')) {
            value = Math.pow(value, parseUnary());
        }

        return value;
    }

    private double parsePostfix() {
        double value = parsePrimary();

        while (true) {
            if (match('%')) {
                value /= 100.0;
            } else if (match('!')) {
                value = factorial(value);
            } else {
                return value;
            }
        }
    }

    private double parsePrimary() {
        skipSpaces();

        if (match('(')) {
            double value = parseExpression();

            if (!match(')')) {
                throw new IllegalArgumentException("Missing closing bracket");
            }

            return value;
        }

        if (pos < input.length() &&
                (Character.isDigit(input.charAt(pos)) ||
                 input.charAt(pos) == '.')) {
            return parseNumber();
        }

        if (pos < input.length() &&
                Character.isLetter(input.charAt(pos))) {
            String name = parseIdentifier().toLowerCase();

            switch (name) {
                case "pi":
                    return Math.PI;
                case "e":
                    return Math.E;
            }

            if (!match('(')) {
                throw new IllegalArgumentException("Expected ( after function");
            }

            double argument = parseExpression();

            if (!match(')')) {
                throw new IllegalArgumentException("Missing closing bracket");
            }

            return applyFunction(name, argument);
        }

        throw new IllegalArgumentException("Invalid expression");
    }

    private double parseNumber() {
        int start = pos;
        boolean decimal = false;

        while (pos < input.length()) {
            char c = input.charAt(pos);

            if (Character.isDigit(c)) {
                pos++;
            } else if (c == '.' && !decimal) {
                decimal = true;
                pos++;
            } else {
                break;
            }
        }

        return Double.parseDouble(input.substring(start, pos));
    }

    private String parseIdentifier() {
        int start = pos;

        while (pos < input.length() &&
                Character.isLetter(input.charAt(pos))) {
            pos++;
        }

        return input.substring(start, pos);
    }

    private double applyFunction(String name, double value) {
        double angle = degrees ? Math.toRadians(value) : value;

        switch (name) {
            case "sin":
                return Math.sin(angle);
            case "cos":
                return Math.cos(angle);
            case "tan":
                return Math.tan(angle);
            case "asin":
                return degrees ? Math.toDegrees(Math.asin(value)) : Math.asin(value);
            case "acos":
                return degrees ? Math.toDegrees(Math.acos(value)) : Math.acos(value);
            case "atan":
                return degrees ? Math.toDegrees(Math.atan(value)) : Math.atan(value);
            case "sqrt":
                return Math.sqrt(value);
            case "log":
                return Math.log10(value);
            case "ln":
                return Math.log(value);
            case "abs":
                return Math.abs(value);
            case "exp":
                return Math.exp(value);
            default:
                throw new IllegalArgumentException("Unknown function: " + name);
        }
    }

    private double factorial(double value) {
        if (value < 0 || value != Math.floor(value) || value > 170) {
            throw new ArithmeticException("Invalid factorial");
        }

        double result = 1;

        for (int i = 2; i <= (int) value; i++) {
            result *= i;
        }

        return result;
    }
}
