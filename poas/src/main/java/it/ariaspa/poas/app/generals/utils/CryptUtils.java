package it.ariaspa.poas.app.generals.utils;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

import org.apache.commons.codec.binary.Base64;

public class CryptUtils {
	private static CryptUtils instance;
	
	private Cipher cipher;
	private Cipher decipher;
	private byte[] frase;

	private CryptUtils() throws Exception {
		this.init();
	}

	private void init() throws Exception {
		this.frase = "*l@M@1@L@d|tUm@+".getBytes();
		this.cipher = this.getCipher(this.frase, 1);
		this.decipher = this.getCipher(this.frase, 2);
	}

	private Cipher getCipher(byte[] passphrase, int mode) throws Exception {
		SecretKey key = new SecretKeySpec(passphrase, "AES");
		
		Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding", "SunJCE");
		cipher.init(mode, key);
		
		return cipher;
	}

	public static CryptUtils instance() throws Exception {
		if (instance == null) instance = new CryptUtils();
		return instance;
	}

	public String encrypt(String value, String passphrase) throws Exception {
		try {
			Cipher cipher = this.getCipher(passphrase.getBytes(), 1);
			
			byte[] result = cipher.doFinal(value.getBytes());
			String encryptedValue = Base64.encodeBase64String(result);
			
			return encryptedValue;
		} catch (Exception exception) {
			return null;
		}
	}

	public String encrypt(String value) throws Exception {
		try {
			byte[] result = this.cipher.doFinal(value.getBytes());
			String encryptedValue = Base64.encodeBase64String(result);
			
			return encryptedValue;
		} catch (Exception exception) {
			return null;
		}
	}

	public String decrypt(String value) throws Exception {
		try {
			byte[] result = Base64.decodeBase64(value);
			result = this.decipher.doFinal(result);
			String decryptedValue = new String(result);
			
			return decryptedValue;
		} catch (Exception exception) {
			return null;
		}
	}
}