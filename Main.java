import java.util.*;
import java.math.BigDecimal;
public class Main {
 static class Account {
  private BigDecimal balance = BigDecimal.ZERO;
  void deposit(BigDecimal amount) { validate(amount); balance=balance.add(amount); }
  void withdraw(BigDecimal amount) { validate(amount); if(balance.compareTo(amount)<0) throw new IllegalArgumentException("Insufficient balance"); balance=balance.subtract(amount); }
  void validate(BigDecimal amount) { if(amount.signum()<=0 || amount.scale()>2) throw new IllegalArgumentException("Enter a positive amount with at most two decimal places"); }
  BigDecimal balance(){return balance;}
 }
 public static void main(String[] args){
  Map<String,Account> accounts=new HashMap<>();
  Scanner in=new Scanner(System.in);
  System.out.println("Commands: create ID | deposit ID amount | withdraw ID amount | balance ID | exit");
  while(in.hasNextLine()){
   String[] p=in.nextLine().trim().split("\\s+");
   if(p[0].equals("exit"))break;
   try{
    if(p.length<2)throw new IllegalArgumentException("Account ID required");
    if(p[0].equals("create")){if(accounts.putIfAbsent(p[1],new Account())!=null)throw new IllegalArgumentException("Account exists");System.out.println("Created");continue;}
    Account a=accounts.get(p[1]);if(a==null)throw new IllegalArgumentException("Unknown account");
    switch(p[0]){
     case "deposit": a.deposit(new BigDecimal(p[2]));break;
     case "withdraw": a.withdraw(new BigDecimal(p[2]));break;
     case "balance":break;
     default:throw new IllegalArgumentException("Unknown command");
    }
    System.out.println("Balance: "+a.balance());
   }catch(RuntimeException e){System.out.println("Error: "+e.getMessage());}
  }
 }
}