package homeworks.hw02_password;

public class Password {
    private  String username;
    private  String password;

    //username sadce null ise set edilsin


    public void setUsername(String username){
        if (this.username==null){
            this.username=username;
        }
    }


    public String getUsername(String firstThreeChars){

        if (this.username.substring(0,3).equals(firstThreeChars)){
            return this.username;

        }
        return ("invalid char");

    }
    public void setPassword(String username){

        if (username.equals(this.username)&&password!=null){
            this.password=password;
        }
    }

    @Override
    public String toString() {
        return "Password{" +
                "username='" + username + '\'' +
                ", password='" + password + '\'' +
                '}';
    }

    public String getPassword(String username){

        if (this.username.equals(username)){
            return password;
        }
        return ("check your username");

    }
}
