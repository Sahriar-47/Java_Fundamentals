package programWithJava;

class AppUser{
        private String username;
        private String password;

        public AppUser(String username, String password) {
            this.username = username;
            this.password = password;
        }
        public void setUsername(String username) {
            this.username = username;
        }
     public String getUsername() {
         return username;
     }
     public void setPassword(String password) {
         this.password = password;
     }
     public String getPassword() {
            return password;
        }
 }
 public class Constructor2 {
    public static void main(String[] args){

        AppUser u1 = new AppUser("algorithmWithJava","sah@1234");
        System.out.println(u1.getUsername());
        System.out.println(u1.getPassword());
    }
}
