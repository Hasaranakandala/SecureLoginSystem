package config;

public class SecretKeyManager {
    private int secretKey;

    public SecretKeyManager(int secretKey){
        this.secretKey=secretKey;
    }
    protected int getSecretKey(){
        return secretKey;
    }


}
