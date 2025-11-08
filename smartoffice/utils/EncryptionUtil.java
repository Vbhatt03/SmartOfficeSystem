package smartoffice.utils;

import java.util.Base64;

// Requirement #13: Encryption using Base64 (wrapper class usage)
/**
 * Utility class for encryption and decryption.
 * Uses Base64 encoding as encryption stub.
 */
public class EncryptionUtil {
    
    /**
     * Encrypt plain text using Base64 encoding.
     * @param plainText Text to encrypt
     * @return Encrypted string
     */
    public static String encrypt(String plainText) {
        if (plainText == null || plainText.isEmpty()) {
            return "";
        }
        return Base64.getEncoder().encodeToString(plainText.getBytes());
    }
    
    /**
     * Decrypt Base64 encoded text.
     * @param encryptedText Encrypted string
     * @return Decrypted text
     */
    public static String decrypt(String encryptedText) {
        if (encryptedText == null || encryptedText.isEmpty()) {
            return "";
        }
        try {
            return new String(Base64.getDecoder().decode(encryptedText));
        } catch (IllegalArgumentException e) {
            return "";
        }
    }
    
    /**
     * Hash password (using simple Base64 for demo).
     * In production, use bcrypt or similar.
     */
    public static String hashPassword(String password) {
        return encrypt(password);
    }
}
