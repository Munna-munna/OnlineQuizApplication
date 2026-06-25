package security;

import java.security.MessageDigest;
import java.security.SecureRandom;

public class PasswordUtil {

    /*
     * Generate Random Salt
     */
    public static String generateSalt() {

        SecureRandom random = new SecureRandom();

        byte[] salt = new byte[16];

        random.nextBytes(salt);

        return bytesToHex(salt);
    }

    /*
     * Hash Password + Salt
     */
    public static String hashPassword(String password,
                                      String salt) {

        try {

            MessageDigest md =
                    MessageDigest.getInstance("SHA-256");

            md.update(hexToBytes(salt));

            byte[] hashedBytes =
                    md.digest(password.getBytes());

            return bytesToHex(hashedBytes);

        } catch (Exception e) {

            e.printStackTrace();

            return null;
        }
    }

    /*
     * Verify Password
     */
    public static boolean verifyPassword(
            String enteredPassword,
            String storedHash,
            String storedSalt) {

        String newHash =
                hashPassword(enteredPassword,
                             storedSalt);

        return newHash.equals(storedHash);
    }

    /*
     * Convert bytes to hex
     */
    private static String bytesToHex(byte[] bytes) {

        StringBuilder sb = new StringBuilder();

        for (byte b : bytes) {

            sb.append(
                    String.format("%02x", b)
            );
        }

        return sb.toString();
    }

    /*
     * Convert hex to bytes
     */
    private static byte[] hexToBytes(String hex) {

        byte[] bytes =
                new byte[hex.length() / 2];

        for (int i = 0;
             i < bytes.length;
             i++) {

            int index = i * 2;

            bytes[i] = (byte) Integer.parseInt(
                    hex.substring(index,
                                  index + 2),
                    16
            );
        }

        return bytes;
    }
}