package ve.com.telefonica.application.libs.common.utils;

import org.jasypt.encryption.pbe.StandardPBEStringEncryptor;

public class SessionEncrypt {

    public static String encryptVariable(String key, String var) {
        StandardPBEStringEncryptor textEncrypted = new StandardPBEStringEncryptor();
        textEncrypted.setStringOutputType("hexadecimal");
        textEncrypted.setPassword(key);
        textEncrypted.initialize();
        return textEncrypted.encrypt(var);
    }

    public static String unCryptVariable(String key,String var) {
        StandardPBEStringEncryptor textEncrypted = new StandardPBEStringEncryptor();
        textEncrypted.setStringOutputType("hexadecimal");
        textEncrypted.setPassword(key);
        textEncrypted.initialize();
        return textEncrypted.decrypt(var);
    }
}