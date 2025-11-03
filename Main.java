import java.net.InetAddress;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.URL;
import java.net.UnknownHostException;
import java.net.MalformedURLException;
import java.net.URI;


/**
* @author ArpaDev
* I made this with the help of StackOverFlow forums
*/
public class Main {
    
    public static void main(String[] args) {
        Main obj = new Main();
        String link = "https://stackoverflow.com/questions";
        String ip = "0.0.0.0";

        obj.find_hostname(ip);
        obj.find_local_IP();
        obj.determine_IP_type(ip);
        obj.save_webpage_to_file(link);
    }

    public void find_hostname(String ip){
        try{
            InetAddress addr = InetAddress.getByName(ip);
            String host = addr.getHostName();
            System.out.println("Hostname for "+addr+" is "+host);
        }
        catch (Exception e){
             System.out.println("Error finding hostname");
        }
    }
    
    public void find_local_IP(){  
        try{
            String ip = InetAddress.getLocalHost().toString();
            System.out.println("Local IP Address: " + ip);
        }
        catch (UnknownHostException e){
            System.out.println("Error finding local IP address");
        }
    }

    
    private void determine_IP_type(String ip){
        try{
            InetAddress addr = InetAddress.getByName(ip);
          
            if (addr instanceof Inet6Address) {
                System.out.println(ip+" is IPV6.");
            } else if (addr instanceof Inet4Address) {
                System.out.println(ip+" is IPV4.");
            }
        }
        catch(UnknownHostException e){
              System.out.println("Error finding IP address");
        }

    }

    private void save_webpage_to_file(String link){
        try{
            URI uri = new URI(link);
            URL url = uri.toURL();

            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");

            BufferedReader br = new BufferedReader(new InputStreamReader(connection.getInputStream()));
            BufferedWriter bw = new BufferedWriter(new FileWriter("webpage.txt"));

            String line;
            while ((line = br.readLine()) != null) {
                bw.write(line);
                bw.newLine(); 
            }

            br.close();
            bw.close();

            System.out.println("Webpage downloaded");
        }
        catch (MalformedURLException | IllegalArgumentException e) {
            System.out.println("Error URL is invalid");
        } 
        catch (IOException e) {
            System.out.println("Error cannot download the webpage");
        } 
        catch (Exception e) {
            System.out.println("Error invalid URI");
        }
    }

}


