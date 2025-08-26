package br.ufes.circularmarketplace.util;

import java.util.UUID;

public class IdGenerator {
    public static String generate() {
        return "IDC-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}
