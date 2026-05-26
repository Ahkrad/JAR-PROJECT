package app.classes;

import java.io.*;
import java.util.ArrayList;

/*███████╗██╗██╗     ███████╗███╗   ███╗ █████╗ ███╗   ██╗ █████╗  ██████╗ ███████╗██████╗ 
██╔════╝██║██║     ██╔════╝████╗ ████║██╔══██╗████╗  ██║██╔══██╗██╔════╝ ██╔════╝██╔══██╗
█████╗  ██║██║     █████╗  ██╔████╔██║███████║██╔██╗ ██║███████║██║  ███╗█████╗  ██████╔╝
██╔══╝  ██║██║     ██╔══╝  ██║╚██╔╝██║██╔══██║██║╚██╗██║██╔══██║██║   ██║██╔══╝  ██╔══██╗
██║     ██║███████╗███████╗██║ ╚═╝ ██║██║  ██║██║ ╚████║██║  ██║╚██████╔╝███████╗██║  ██║
╚═╝     ╚═╝╚══════╝╚══════╝╚═╝     ╚═╝╚═╝  ╚═╝╚═╝  ╚═══╝╚═╝  ╚═╝ ╚═════╝ ╚══════╝╚═╝  ╚═╝*/


public class AccountRepository {

    private static final String FILE_PATH;

    static {
        String path;
        try {
            path = new File(AccountRepository.class
                .getProtectionDomain()
                .getCodeSource()
                .getLocation()
                .toURI())
                .getParentFile()
                .getParent() + "/AccountsList.txt";
        } catch (Exception e) {
            // FALLBACK TO PROJECT ROOT IF URI FAILS
            path = System.getProperty("user.dir") + "/AccountsList.txt";
        }
        FILE_PATH = path;
    }
    public static void save(ArrayList<Account> accounts) {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))) {
            for (Account acc : accounts) {
                writer.write(acc.getAccountNumber()  + "\n");
                writer.write(acc.getAccountName()    + "\n");
                writer.write(acc.getAccountSex()     + "\n");
                writer.write(acc.getAccountAge()     + "\n");
                writer.write(acc.getAccountEmail()   + "\n");
                writer.write(acc.getAccountType()    + "\n");
                writer.write(acc.getAccountPin()     + "\n");
                writer.write(acc.getAccountBalance() + "\n");
                writer.write("---\n");
            }
        } catch (IOException e) {
            System.out.println();
        }
    }

    // This block loads accounts 

    public static ArrayList<Account> load() {

        ArrayList<Account> accounts = new ArrayList<>();
        File file = new File(FILE_PATH);

        if (!file.exists()) return accounts;

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;

            while ((line = reader.readLine()) != null) {

                if (line.equals("---")) continue;

                String accountNumber = line;
                String accountName   = reader.readLine();
                String accountSex    = reader.readLine();
                int accountAge       = Integer.parseInt(reader.readLine());
                String accountEmail  = reader.readLine();
                String accountType   = reader.readLine();
                String accountPin    = reader.readLine();
                int accountBalance   = (int) Double.parseDouble(reader.readLine());
                reader.readLine();

                if (accountName == null || accountSex == null ||
                    accountEmail == null || accountType == null ||
                    accountPin == null) continue;

                accounts.add(new Account(accountNumber, accountName, accountSex, accountAge, accountEmail, accountType, accountPin, accountBalance));
            }

        } catch (IOException | NumberFormatException e) {
            System.out.println();
        }

        return accounts;
    }

    //  This block adds one account

    public static void addAccount(Account newAccount) {

        ArrayList<Account> accounts = load();
        accounts.add(newAccount);
        save(accounts);
    }

    // This block deletes an account by their number
    
    public static void deleteAccount(String accountNumber) {

        ArrayList<Account> accounts = load();
        accounts.removeIf(acc -> acc.getAccountNumber().equals(accountNumber));
        save(accounts);
    }

    // This account finds an account by their number

    public static Account findByNumber(String accountNumber) {

        ArrayList<Account> accounts = load();

        for (Account acc : accounts) {
            if (acc.getAccountNumber().equals(accountNumber)) return acc;
        }
        return null;
    }

    // This block updates an account by their number

    public static void updateAccount(Account updatedAccount) {

        ArrayList<Account> accounts = load();

        for (int i = 0; i < accounts.size(); i++) {
            if (accounts.get(i).getAccountNumber().equals(updatedAccount.getAccountNumber())) {
                accounts.set(i, updatedAccount);
                save(accounts);
                return;
            }
        }
    }

    // This block generates the account number and iterate them to following created accounts

    public static String generateAccountNumber() {

        ArrayList<Account> accounts = load();

        if (accounts.isEmpty()) return "1000";

        String lastNumber = accounts.get(accounts.size() - 1).getAccountNumber();
        int nextNumber = Integer.parseInt(lastNumber) + 1;

        return String.valueOf(nextNumber);
    }

    // This block checks if an account already exist

    public static boolean exists(String accountNumber) {

        return findByNumber(accountNumber) != null;
    }

    // This block checks if there is no account

    public static boolean isEmpty() {
        return load().isEmpty();
    }
}