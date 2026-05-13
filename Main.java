import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {
public static void main(String[] args) {
Scanner scanner= new Scanner(System.in);
System.out.println("Введите текст с iр-адресом");
Stringe b=scanner.nextLine();
Pattern c= Pattern.compile("\\b((25[0-5]|2[0-4]\\d|1\\d\\d|\\d?\\d)\\.){3}(25[0-5]|2[0-4]\\d|1\\d\\d|\\d?\\d)\\b");
Matcher p=c.matcher(b);
if (p.find()) {
}
System.out.println("ip-адрес: " + m.group());
else {
System.out.println("ip-адрес не найден");
}}}
