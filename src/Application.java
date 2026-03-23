import scanner.Input;
import security.EncryptionHandler;



public class Application extends scanner.Input{

    void start(){
      EncryptionHandler encryptionHandler= new EncryptionHandler(3);
      String username;
      String password;
        System.out.println("Enter username :");
        username=readString();
        System.out.println("enter password A-Z a-z 0-9 only :");
        password= readString();

        String encryptedPassword= encryptionHandler.encryptText(password);
        System.out.println("Password stored (encrypted).");

        while(true){

            System.out.println("Enter pasword again");
            String attemp=readString();
            String decryptPassword=encryptionHandler.decryptText(encryptedPassword);
            if(attemp.equals(decryptPassword)){
                System.out.println("The login successfully Welcome "+username+" !");
                break;
            }
            else{
                System.out.println("Incorrect .Try Again !");
            }

        }

    }


}
