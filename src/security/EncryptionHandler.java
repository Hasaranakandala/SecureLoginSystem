package security;

import config.SecretKeyManager;

public class EncryptionHandler extends SecretKeyManager {

  private EncryptedDecrypted  en;



    public EncryptionHandler(int secretKey) {
        super(secretKey);
        this.en = new EncryptedDecrypted() ;
    }
public String encryptText(String text){
        Integer k = getSecretKey();
        if(k==null){
            k=0;
        }
        return en.encrypted(text,k);
}
public String decryptText(String encryptedText){
        Integer k=getSecretKey();
        if(k==null){
            k=0;
        }
        return en.decrypted(encryptedText,k);

}


}
