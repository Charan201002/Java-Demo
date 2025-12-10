public class array2 {
    static void main(String[] args) {
        int array[]={5,8,9,4,6,2,1};
        int large=array[0];
        for (int i=1;i<array.length;i++){
            if (array[i]<large) /*(array[i]>large)*/{
                large=array[i];
            }
        }
        System.out.println("Largest Num is: "+large);
    }
}
