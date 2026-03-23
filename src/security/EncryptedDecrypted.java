package security;

 class EncryptedDecrypted {



     String encrypted(String text,int secretKey) {

         if (text == null) {
             return null;
         }
         StringBuilder stringBulder = new StringBuilder(text.length());
         int shift = secretKey % 26;
         for (char ch : text.toCharArray()) {
             if (Character.isUpperCase(ch)) {
                 char base = 'A';
                 char e = (char) (((ch - base + shift + 26) % 26) + base);
                 stringBulder.append(e);

             } else if (Character.isLowerCase(ch)) {
                 char base = 'a';
                 char e = (char) (((ch - base + shift + 26) % 26) + base);
                 stringBulder.append(e);

             } else {
                 stringBulder.append(ch);
             }





         }
         return stringBulder.toString();
     }


     String  decrypted(String text,int secretKey){
return encrypted(text,-secretKey);

     }

}
