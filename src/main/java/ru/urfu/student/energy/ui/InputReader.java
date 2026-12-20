package ru.urfu.student.energy.ui;

import java.io.InputStream;
import java.util.Scanner;

public class InputReader {

    private final Scanner scanner;

    public InputReader(InputStream in) {
        this.scanner = new Scanner(in);
    }

    public String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    public String readNonEmpty(String prompt) {
        while (true) {
            String line = readLine(prompt);
            if (!line.isEmpty()) {
                return line;
            }
            System.out.println("Значение не может быть пустым, попробуйте ещё раз");
        }
    }

    public double readDouble(String prompt, double min, boolean minIncluded) {
        while (true) {
            String line = readLine(prompt).replace(',', '.');
            try {
                double value = Double.parseDouble(line);
                if (value > min || (minIncluded && value == min)) {
                    return value;
                }
                System.out.println("Число должно быть " + (minIncluded ? "не меньше " : "больше ") + min);
            } catch (NumberFormatException e) {
                System.out.println("Это не число, попробуйте ещё раз");
            }
        }
    }

    public int readInt(String prompt, int min, int max) {
        while (true) {
            String line = readLine(prompt);
            try {
                int value = Integer.parseInt(line);
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.println("Число должно быть от " + min + " до " + max);
            } catch (NumberFormatException e) {
                System.out.println("Это не целое число, попробуйте ещё раз");
            }
        }
    }
}
