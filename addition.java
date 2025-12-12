package basiccore;

public class addition {
public static void main(String[] args)
{
	add obj=new add();
	int result= obj.a+obj.b;
	System.out.print("result is"+result);
}
}
 class add{	
	int a=10;
	int b=20;
}
