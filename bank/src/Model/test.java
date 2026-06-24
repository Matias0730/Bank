package Model;
import java.io.IOException;
import java.util.Date;

public class test {
	public static void main(String[]args) {
		acountDAO adao=new acountDAO(new acount(123456789,100.5,1,0.0,new Date()));
	
	try {
		adao.writerAcount();
	}catch(IOException e) {
		e.printStackTrace();
	}
}
}