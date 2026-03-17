public class Book {


        private String title;
        private String author;
        private int pageCount;
        private boolean available;

        public Book(String title, String author, int pageCount, boolean available) {
            this.title = title;
            this.author = author;
            this.pageCount = pageCount;
            this.available = available;
        }

        public void printInfo() {
            System.out.println("Title: " + title);
            System.out.println("Author: " + author);
            System.out.println("Pages: " + pageCount);
            System.out.println("Avaialable: "+available);
          //  if (available) {
         //       available = false;
          //      System.out.print(" No");
           // } else { // why ln print?
         //       System.out.print("Yes");
          //  }
          //  System.out.println("Available: "+if() {
         //       available = false;
         //       System.out.println("NO");
          //  } else {
           //     System.out.println("YES");
         //   };);
            System.out.println(" ");
        }

        public void borrow() {
            if (available) {
                available = false;
                System.out.println("You successfully borrowed: " + title);
            } else {
                System.out.println(title+" is not available.");
            }
        }


        public void returnBook() {
            if (!available) {
                available = true;
                System.out.println(title+" returned" );
            } else {
                System.out.println(title+" hasn't been borrowed");
            }
        }
}

