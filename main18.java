import java.util.LinkedList;
public class main18
{
public static void main(String arg[])
{
LinkedList<String> cars=new LinkedList<String>();
cars.add("FORD");
cars.add("AUDI");
cars.add("BMW");
cars.add("THAR");
cars.removeLast();
System.out.println(cars);
}
}