package LibraryManagementTask3;

public class Library {

    Book[][] shelves;

    public Library(int rows, int columns) {
        shelves = new Book[rows][columns];
    }

    public void viewBooks(){
        for (Book[] row : shelves){
            for (Book name : row){
                if(name==null){
                    System.out.println("[ NULL ]");
                }else {
                    name.getInfo();
                }
            }
        }
        System.out.println();
    }

    public void addBook(int row, int col, Book book){
        if (shelves[row][col]==null) {
            shelves[row][col]=book;
            System.out.println(book.getTitle()+" is added to shelves" + "[" + row + "]" + "][" + col + "]\t\tId : "+book.getId());
        }else{
            throw new LibraryException("Add is not successful... shelves"+"["+row+"]"+"]["+col+"] is not empty\n");
        }
        System.out.println();
    }

    public void updateBook(int row, int col, String title, String author, int year, double price){

        if(shelves[row][col]==null){
            throw new LibraryException("Update is not successful... shelves ["+row+"]["+col+"] is empty");
        }else{
            shelves[row][col].setTitle(title);
            shelves[row][col].setAuthor(author);
            shelves[row][col].setYear(year);
            shelves[row][col].setPrice(price);
            System.out.println("Update is successful");
        }
        System.out.println();
    }

    public void searchByTitle(String title){
        boolean isFound = false;
        int counter=0;
        for (int i = 0; i <shelves.length ; i++) {
            for (int j = 0; j <shelves[i].length ; j++) {
                counter++;
                if(shelves[i][j]!=null){
                    if(shelves[i][j].getTitle().equalsIgnoreCase(title)){
                        System.out.println(title+" is found... shelves["+i+"]["+j+"] .... №"+counter);
                        isFound=true;
                    }
                }
            }
        }
        if(!isFound){
            System.out.println(title+" is not found");
        }
        System.out.println();
    }

    public void deleteBook(int row, int col){
        if(shelves[row][col]==null){
            throw new LibraryException("Delete is not successful...shelves["+row+"]["+col+"] is already empty");
        }else{
            System.out.println("Delete is successful");
            shelves[row][col]=null;
        }
        System.out.println();
    }

}
