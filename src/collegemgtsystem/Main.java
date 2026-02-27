package collegemgtsystem;

public class Main 
{
	public static void main(String[] args) {
		Course c=new Course();
		
		c.setCid(1);
		c.setCname("English");
		
		Course c1=new Course();
		c1.setCid(2);
		c1.setCname("java");

		
	
		Faculty f=new Faculty();
		
		f.setFid(101);
		f.setFname("sumit");
		f.setC(c);
		
		Faculty f1=new Faculty();
		
		f1.setFid(102);
		f1.setFname("ajay");
		f1.setC(c1);
		
		Batch b=new Batch();
		b.setbId(012);
		b.setbName("b1");
		b.setF(f);
		
		Batch b1=new Batch();
		b1.setbId(013);
		b1.setbName("b2");
		b1.setF(f1);
		
		Student s=new Student();
		s.setSid(34);
		s.setSname("anant");
		s.setB(b);
		
		Student s1=new Student();	
		s1.setSid(35);
		s1.setSname("pranjali");
		s1.setB(b1);
		
		System.out.println(s);
		System.out.println(s1);
	}
	

}
