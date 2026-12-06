
package com.sana.util;

import java.util.Scanner;

public class ScannerUtil {

    public static final Scanner scanner = new Scanner(System.in);

    public static int readInteger() {
        return Integer.parseInt(scanner.nextLine().trim());
    }

    public static String readString() {
        return scanner.nextLine();
    }
}
