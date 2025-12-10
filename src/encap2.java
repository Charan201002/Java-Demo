class encapsu{
    private String name ;
    private int age;
    private String College ;
    private String branch ;
    public void setName(String name)
    {
        this.name = name;
    }
    public void setAge(int age)
    {
        this.age = age;
    }
    public void setCollege(String College)
    {
        this.College=College;
    }
    public void setBranch(String branch)
    {
        this.branch = branch;
    }
    public String getName(){
        return name;
    }
    public int getAge(){
        return age;
    }
    public String getCollege(){
        return College;
    }
    public String getBranch(){
        return branch;
    }
}
public class encap2 {
    public static void main(String[] args) {
        encapsu obj = new encapsu();
        obj.setName("CHARAN");
        obj.setAge(23);
        obj.setCollege("DSATM");
        obj.setBranch("MCA");
        System.out.println(obj.getName()+" "+obj.getAge()+" "+obj.getCollege()+" "+obj.getBranch());
    }
}