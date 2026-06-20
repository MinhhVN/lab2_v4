/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
 /*
 * package tools;
 */
package tools;
/**
 *
 * @author Minh
 */
import java.util.Scanner;

public class Inputter {

    private Scanner ndl;

    public Inputter() {
        this.ndl = new Scanner(System.in);
    }

 public String getString(String messageInfo, String messageError, final String REGEX) {
        do {
            System.out.print(messageInfo);
            String str = ndl.nextLine();
            if (str.matches(REGEX)) {
                return str;
            }
            System.out.println(messageError);
        } while (true);
    }
 
      public String getStringUpdate(String messageInfo, String messageError, final String REGEX, String oldData) {
        do {
            System.out.print(messageInfo);
            String str = ndl.nextLine();
            if (str.trim().isEmpty()) {
                return oldData; // Bỏ qua cập nhật nếu để trống
            }
            if (str.matches(REGEX)) {
                return str;
            }            
            System.out.println(messageError);
        } while (true);
    }


    public int getInt(String messageInfo, String messageErrorOutOfRange, String messageErrorNumber, int min, int max) {
        do {
            try {
                System.out.print(messageInfo);
                int number = Integer.parseInt(ndl.nextLine());
                if (number >= min && number <= max) {
                    return number;
                }
                System.out.println(messageErrorOutOfRange);
            } catch (NumberFormatException e) {
                System.out.println(messageErrorNumber);
            }
        } while (true);
    }

    public int getIntUpdate(String messageInfo, String messageErrorOutOfRange, String messageErrorNumber, int min, int max, int oldData) {
        do {
            try {
                System.out.print(messageInfo);
                String input = ndl.nextLine();
                if (input.trim().isEmpty()) {
                    return oldData;
                }
                int number = Integer.parseInt(input);
                if (number >= min && number <= max) {
                    return number;
                }
                System.out.println(messageErrorOutOfRange);
            } catch (NumberFormatException e) {
                System.out.println(messageErrorNumber);
            }
        } while (true);
    }

    public double getDouble(String messageInfo, String messageErrorOutOfRange, String messageErrorNumber, double min, double max) {
        do {
            try {
                System.out.print(messageInfo);
                double number = Double.parseDouble(ndl.nextLine());
                if (number >= min && number <= max) {
                    return number;
                }
                System.out.println(messageErrorOutOfRange);
            } catch (NumberFormatException e) {
                System.out.println(messageErrorNumber);
            }
        } while (true);
    }

    public double getDoubleUpdate(String messageInfo, String messageErrorOutOfRange, String messageErrorNumber, double min, double max, double oldData) {
        do {
            try {
                System.out.print(messageInfo);
                String input = ndl.nextLine();
                if (input.trim().isEmpty()) {
                    return oldData;
                }
                double number = Double.parseDouble(input);
                if (number >= min && number <= max) {
                    return number;
                }
                System.out.println(messageErrorOutOfRange);
            } catch (NumberFormatException e) {
                System.out.println(messageErrorNumber);
            }
        } while (true);
    }

}

