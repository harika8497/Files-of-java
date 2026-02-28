import java.util.ArrayList;
public class Array{
    public static void main(String[] args) {
        ArrayList<String> arrlist=new ArrayList<String>();
        System.out.println("Array list contents are:" +arrlist);
        arrlist.add("AAA");
        arrlist.add("BBB");
        arrlist.add("CCC");
        arrlist.add("DDD");
        arrlist.add("EEE");
        arrlist.add("FFF");
        System.out.println("Array list contents are:" +arrlist);
        arrlist.addFirst("XXX");
        System.out.println("Arraylist contents are:" +arrlist);
        int indexOfAAA=arrlist.indexOf("AAA");
        System.out.println(indexOfAAA);
        arrlist.remove(indexOfAAA);
        System.out.println("Array list contents are:" +arrlist);
        int indexOfBBB=arrlist.indexOf("BBB");
        arrlist.set(indexOfBBB,"AAA");
        System.out.println("Array list contents are:" +arrlist);
    }
}