public class third {
    public static boolean check(int age){
        if(age>=18){
            return true;
        }
        return false;
    }
    public static void main(String[] args) {
        
        int age =2;
        if(check(age)){
            System.out.println("permission granted");
        }
        else{
            System.out.println("Permission denied");
        }

    }
}
