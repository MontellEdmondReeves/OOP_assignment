public class Main_8 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("id:");
        int id = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        System.out.print("createdDate:");
        String createdDate = scanner.nextLine();
        System.out.print("updatedDate:");
        String updatedDate = scanner.nextLine();
        System.out.print("libraryName:");
        String libraryName = scanner.nextLine();
        System.out.print("location:");
        String location = scanner.nextLine();
        System.out.print("phoneNumber:");
        String phoneNumber = scanner.nextLine();
        System.out.print("sectionName:");
        String sectionName = scanner.nextLine();
        System.out.print("sectionCode:");
        String sectionCode = scanner.nextLine();
        System.out.print("title:");
        String title = scanner.nextLine();
        System.out.print("author:");
        String author = scanner.nextLine();
        System.out.print("isbn:");
        String isbn = scanner.nextLine();
        System.out.print("memberName:");
        String memberName = scanner.nextLine();
        System.out.print("memberId:");
        int memberId = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        System.out.print("contactNumber:");
        String contactNumber = scanner.nextLine();
        System.out.print("borrowDate:");
        String borrowDate = scanner.nextLine();
        System.out.print("returnDate:");
        String returnDate = scanner.nextLine();
        System.out.print("fineAmount:");
        double fineAmount = scanner.nextDouble();
        System.out.print("daysLate:");
        int daysLate = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        System.out.print("paymentDate:");
        String paymentDate = scanner.nextLine();
        System.out.print("paymentMode:");
        String paymentMode = scanner.nextLine();
        System.out.print("totalFine:");
        double totalFine = scanner.nextDouble();
        LibraryRecord record = new LibraryRecord(id, createdDate, updatedDate, libraryName, location, phoneNumber, sectionName, sectionCode, title, author, isbn, memberName, memberId, contactNumber, borrowDate, returnDate, fineAmount, daysLate, paymentDate, paymentMode, totalFine);
        record.setId(id);
        record.setCreatedDate(createdDate);
        record.setUpdatedDate(updatedDate);
        record.setLibraryName(libraryName);
        record.setLocation(location);
        record.setPhoneNumber(phoneNumber);
        record.setSectionName(sectionName);
        record.setSectionCode(sectionCode);
        record.setTitle(title);
        record.setAuthor(author);
        record.setIsbn(isbn);
        record.setMemberName(memberName);
        record.setMemberId(memberId);
        record.setContactNumber(contactNumber);
        record.setBorrowDate(borrowDate);
        record.setReturnDate(returnDate);
        record.setFineAmount(fineAmount);
        record.setDaysLate(daysLate);
        record.setPaymentDate(paymentDate);
        record.setPaymentMode(paymentMode);
        record.setTotalFine(totalFine);
        System.out.println("27259: Total fine calculated: " + record.calculateFine());
        
    }
}
