package com.ncu;

public class CorrectedExample {
    public static void main(String[] args) {
        try {
            runScenario(args);
        } catch (NullPointerException e) {
            System.out.println("Caught NullPointerException: " + e.getMessage());
        } catch (ArithmeticException e) {
            System.out.println("Caught ArithmeticException: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Caught Exception: " + e.getMessage());
        } finally {
            System.out.println("Finally block executed");
        }
    }

    static void runScenario(String[] args) throws Exception {
        if (args.length == 0) {
            throw new NullPointerException("no arguments provided");
        }
        String mode = args[0];
        switch (mode) {
            case "arith":
                int x = 1 / 0;
                System.out.println(x);
                break;
            case "checked":
                throw new Exception("explicit checked exception");
            case "runtime":
                throw new IllegalStateException("explicit runtime exception");
            default:
                System.out.println("No exception thrown, mode=" + mode);
        }
    }
}