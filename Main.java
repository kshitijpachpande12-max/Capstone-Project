import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library library = new Library();
        while (sc.hasNextLine()) {
            String s = sc.nextLine();
            if (s.isBlank())
                continue;
            String[] cmd = s.split("\\|");
            switch (cmd[0].toUpperCase()) {
                case "ADD_BOOK":
                    try {
                        if (cmd.length != 4)
                            throw new InvalidInputException("Unknown Command: Please try with proper command");
                        library.addItem(new Book(cmd[1], cmd[2], cmd[3]));
                        System.out.println("OK");
                    } catch (LibraryException e) {
                        System.out.print("ERROR ");
                        System.out.println(e.getMessage());
                    }
                    break;

                case "ADD_MAGAZINE":
                    try {
                        if (cmd.length != 4)
                            throw new InvalidInputException("Unknown Command: Please try with proper command");
                        library.addItem(new Magazine(cmd[1], cmd[2], cmd[3]));
                        System.out.println("OK");
                    } catch (LibraryException e) {
                        System.out.print("ERROR ");
                        System.out.println(e.getMessage());
                    }
                    break;

                case "ADD_REFERENCE":
                    try {
                        if (cmd.length != 4)
                            throw new InvalidInputException("Unknown Command: Please try with proper command");
                        library.addItem(new ReferenceBook(cmd[1], cmd[2], cmd[3]));
                        System.out.println("OK");
                    } catch (LibraryException e) {
                        System.out.print("ERROR ");
                        System.out.println(e.getMessage());
                    }
                    break;

                case "ADD_MEMBER":
                    try {
                        if (cmd.length != 4)
                            throw new InvalidInputException("Unknown Command: Please try with proper command");
                        switch (cmd[3].toUpperCase()) {
                            case "STUDENT":
                                library.addMember(new Student(cmd[1], cmd[2]));
                                break;
                            case "STAFF":
                                library.addMember(new Staff(cmd[1], cmd[2]));
                                break;
                            case "FACULTY":
                                library.addMember(new Faculty(cmd[1], cmd[2]));
                                break;
                            default:
                                throw new InvalidInputException("Please choose a valid member type");
                        }
                        System.out.println("OK");
                    } catch (LibraryException e) {
                        System.out.print("ERROR ");
                        System.out.println(e.getMessage());
                    }
                    break;

                case "BORROW":
                    try {
                        if (cmd.length != 3)
                            throw new InvalidInputException("Unknown Command: Please try with proper command");
                        int c = library.borrow(cmd[1], cmd[2]);
                        System.out.println("OK due on day " + c);
                    } catch (LibraryException e) {
                        System.out.print("ERROR ");
                        System.out.println(e.getMessage());
                    }
                    break;

                case "RETURN":
                    try {
                        if (cmd.length != 2)
                            throw new InvalidInputException("Unknown Command: Please try with proper command");
                        int c = library.returnItem(cmd[1]);
                        System.out.print("OK fine " + c);
                        LibraryItem item = library.items.get(cmd[1]);
                        Member member = ((Borrowable)item).getNext();
                        if (member == null) {
                            System.out.println();
                        } else {
                            int d = library.borrow(member.getID(), cmd[1]);
                            System.out.println(", issued to " + member.getID() + " due on day " + d);
                        }
                    } catch (LibraryException e) {
                        System.out.print("ERROR ");
                        System.out.println(e.getMessage());
                    }
                    break;

                case "ADVANCE":
                    try {
                        if (cmd.length != 2)
                            throw new InvalidInputException("Unknown Command: Please try with proper command");
                        int c = Integer.parseInt(cmd[1]);
                        if(c <=0) throw new NumberFormatException();
                        library.advance(c);
                        System.out.println("OK today is day " + library.today);
                    } catch (LibraryException e) {
                        System.out.print("ERROR ");
                        System.out.println(e.getMessage());
                    } catch (Exception e) {
                        System.out.print("ERROR ");
                        System.out.println("Please enter valid number of days to advance");
                    }
                    break;

                case "SEARCH":
                    try {
                        if (cmd.length != 2)
                            throw new InvalidInputException("Unknown Command: Please try with proper command");
                        List<LibraryItem> result = library.search(cmd[1]);
                        if (result.size() == 0) {
                            System.out.println("NONE");
                            break;
                        }
                        result.forEach(t -> System.out.println(t.getID() + "|" + t.getType() + "|" + t.getTitle()));
                    } catch (LibraryException e) {
                        System.out.print("ERROR ");
                        System.out.println(e.getMessage());
                    }
                    break;

                case "LOANS":
                    try {
                        if (cmd.length != 2)
                            throw new InvalidInputException("Unknown Command: Please try with proper command");
                        List<Loan> result = library.loansOf(cmd[1]);
                        if (result.size() == 0) {
                            System.out.println("NONE");
                            break;
                        }
                        result.forEach(t -> System.out
                                .println(t.getItem().getID() + "|" + t.getItem().getTitle() + "|" + t.getDueDay()));
                    } catch (LibraryException e) {
                        System.out.print("ERROR ");
                        System.out.println(e.getMessage());
                    }
                    break;

                case "OVERDUE":
                    try {
                        if (cmd.length != 1)
                            throw new InvalidInputException("Unknown Command: Please try with proper command");
                        List<Loan> result = library.overdue();
                        if (result.size() == 0) {
                            System.out.println("NONE");
                            break;
                        }
                        result.forEach(t -> System.out.println(t.getItem().getID() + "|" + t.getMember().getID() + "|"
                                + t.daysLate(library.today) + "|" + t.fine(library.today)));
                    } catch (LibraryException e) {
                        System.out.print("ERROR ");
                        System.out.println(e.getMessage());
                    }
                    break;

                case "INVENTORY":
                    try {
                        if (cmd.length != 1)
                            throw new InvalidInputException("Unknown Command: Please try with proper command");
                        List<LibraryItem> result = library.inventory();
                        if (result.size() == 0) {
                            System.out.println("NONE");
                            break;
                        }
                        for (LibraryItem item : result) {
                            if (item instanceof Borrowable) {
                                if (((Borrowable)item).getStatus()) {
                                    System.out.println(item.getID() + "|" + item.getType() + "|ON_LOAN|"
                                            + library.loans.get(item.getID()).getMember().getID());
                                } else {
                                    System.out.println(item.getID() + "|" + item.getType() + "|AVAILABLE");
                                }
                            } else {
                                System.out.println(item.getID() + "|" + item.getType() + "|NOT_BORROWABLE");
                            }
                        }
                    } catch (LibraryException e) {
                        System.out.print("ERROR ");
                        System.out.println(e.getMessage());
                    }
                    break;

                case "RESERVE":
                    try {
                        if (cmd.length != 3)
                            throw new InvalidInputException("Unknown Command: Please try with proper command");
                        library.reserve(cmd[1], cmd[2]);
                        System.out.println("OK reserved");
                    } catch (Exception e) {
                        System.out.print("ERROR ");
                        System.out.println(e.getMessage());
                    }
                    break;

                default:
                    System.out.print("ERROR ");
                    System.out.println("Unknown Command: Please try with proper command");
                    break;
            }
        }
        sc.close();
    }
}