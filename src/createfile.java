import java.io.File;

public class createfile {
    public static void main(String[] args){
        File obj=new File("jf.txt");
        try{
            if(obj.createNewFile()){
                System.out.println("file creted successfully");
            }else{
                System.out.println("field to create");
            }
        }catch (Exception e){
            System.out.println(e);
        }
    }
}