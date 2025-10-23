import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class GymCheck {
    List<Member> members = new ArrayList<>();

    public GymCheck() {
        String line;
        String split = ";";
        String[] splitradString;

        String name;
        String address;
        String email;
        String personalNumber;
        LocalDate memberSince;
        LocalDate lastPayment;
        String membershipType;

        try {

            BufferedReader reader = new BufferedReader(new FileReader("resources/Member.txt"));
            line = reader.readLine();    //Hoppa över rubrik

            while ((line = reader.readLine()) != null) {
                System.out.println(line);
                splitradString = line.split(split);
                if (splitradString.length >= 7) {
                    name = splitradString[0].trim();
                    address = splitradString[1].trim();
                    email = splitradString[2].trim();
                    personalNumber = splitradString[3].trim();
                    memberSince = LocalDate.parse(splitradString[4].trim());
                    lastPayment = LocalDate.parse(splitradString[5].trim());
                    membershipType = splitradString[6].trim();
                    Member member = new Member(name, address, email, personalNumber, memberSince, lastPayment, membershipType);
                    members.add(member);
                    System.out.println("+++++++++++++++");

                }

            }

            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void printMember() {
        for (Member member : members) {
            System.out.println(member.getName() + "+++" + member.getAddress());
        }
    }

    public void searchMemberByInput() {
        Scanner sc = new Scanner(System.in);
        String nameOrId;
        boolean find = false;
        LocalDate today = LocalDate.now();

        Member currentMember = null;

        do {
            nameOrId = sc.nextLine();

            if (nameOrId.isEmpty()) {
                System.out.println("You need to enter your name or personal number!");
            } else {
                for (Member member : members) {
                    if (member.getName().equalsIgnoreCase(nameOrId) || member.getPersonalNumber().equals(nameOrId)) {
                        find = true;
                        currentMember = member;
                        break;
                    }
                }
                if (!find) {
                    System.out.println("Person not found - Unauthorized visitor!");
                } else{
                    if (currentMember.getLastPayment().isBefore(today.minusYears(1))) {
                        System.out.println("Former member - Payment is expired!");
                    } else {
                        System.out.println("Authorized!");
                        try (FileWriter traningLog = new FileWriter("resources/MemberLog.txt", true)){;
                            traningLog.write("name;personnummer;AktivityLog\n");
                            traningLog.write(currentMember.getName() + ";" + currentMember.getPersonalNumber() + ";" + today + "\n");
                        } catch (IOException e) {
                            System.out.println("Error writing to file");
                            e.printStackTrace();
                        }

                    }
                }
            }
        }while(true);


    }

}