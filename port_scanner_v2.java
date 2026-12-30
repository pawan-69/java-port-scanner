package apple.java;// remove the package 
import java.util.*;
import java.io.*;
import java.net.*;
import java.util.concurrent.*;
import java.io.IOException;

public class port_scanner_v2{
	static  int start = 1;
	static  int stop  = 65535;
	static String host;
	
	public static void main(String args[]) {
		
		System.out.println("Enter the host IP or name");
		Scanner sc = new Scanner (System.in);
		host = sc.nextLine().trim();
		
		System.out.println("Enter port range Eg:1-1024,80");
		String range = sc.nextLine().trim();
		
		sc.close();
		if(!validate(range))
				return;
		
		System.out.println("Scanning "+host+" on ports "+start+" - "+stop);
		
		ExecutorService exe = Executors.newFixedThreadPool(100);
		
		
		for( int port = start ;port<=stop;port++) {
			final int cport= port;
			
			exe.submit(()->{
				try (Socket so = new Socket()){
					so.connect(new InetSocketAddress(host,cport),500);
					String banner = grabBanner(so,host,cport);
					
					if(!banner.isEmpty())
						System.out.println("Port is open : "+cport+" |Banner :"+ banner);
					else 
					    System.out.println("Port is open"+ cport);
				}
				catch (Exception ex){
						
					}
			});
		}//end of for
		exe.shutdown();
		
		try {
			exe.awaitTermination(10,TimeUnit.MINUTES);
		}
		catch(InterruptedException e) {
			Thread.currentThread().interrupt();
		}
		System.out.println("Scan complete");
			
	}//end of main
	
	
	static String grabBanner(Socket so, String host,int port) {
		try{
			so.setSoTimeout(500);
			
			if(port == 80||port == 8080 || port == 8000) {
				OutputStream out = so.getOutputStream();
				String request = "HEAD / HTTP/1.0\r\nHost: " + host + "\r\n\r\n";
				out.write(request.getBytes());
				out.flush();
			}
			BufferedReader br = new BufferedReader(new InputStreamReader(so.getInputStream()));
			String line = br.readLine();
			return (line != null)? line.trim() :"";
		}
		catch (IOException e) {
			return "";
		}
		
		
	}
	
	
    static boolean validate(String range) {
		
		if(!range.isEmpty()) {
			try {
				
				if(range.contains("-")) {
					String[] parts = range.split("-");
					start = Integer.parseInt(parts[0].trim());
					stop  = Integer.parseInt(parts[1].trim());
				}
				else {
					start = Integer.parseInt(range.trim());
					stop= start;
				}
				if(start <1 || stop >65535||start >stop) {
					System.out.println("Invalid input range");
					return false;
				}
				
			}
			catch (NumberFormatException e) {
				System.out.println("Invalid format from the user");
				return false;
			}
		}
		return true;
    }
}
