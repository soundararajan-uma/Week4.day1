package week4.day1;

public class JavaConnection extends MySqlConnection implements DatabaseConnection {

	@Override
	//implementation of the abstract methods from the DatabaseConnnection Interface
	public void connect() {
		// TODO Auto-generated method stub
		System.out.println("The Connetion is Established");
		
	}

	@Override
	public void disconnect() {
		// TODO Auto-generated method stub
		System.out.println("The Connection is disabled");
		
	}

	@Override
	public void executeUpdate() {
		// TODO Auto-generated method stub
		System.out.println("The conection is updated for execution");
	}
//implementation os method from Abstract class
@Override
public void executeQuery() {
	// TODO Auto-generated method stub
	System.out.println("The Query is exceuted-->Abstract Class");
}
public static void main(String[]args) {
	JavaConnection jc=new JavaConnection();
	//Calling the methods of DatabaseConnection Interface
	jc.connect();
	jc.disconnect();
	jc.executeUpdate();
	jc.executeQuery();
}
}
