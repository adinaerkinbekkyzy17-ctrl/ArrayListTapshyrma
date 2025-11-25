import Enums.Gender;
import Enums.Genre;
import Model.Book;
import Model.Library;
import Service.BookService;
import Service.LibraryService;
import Service.ReaderService;
import ServiceImpl.BookServiceImpl;
import ServiceImpl.LibraryServiceImpl;
import ServiceImpl.ReaderServiceImpl;

//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
void main() {
    Scanner sc = new Scanner(System.in);

    LibraryService libraryService = new LibraryServiceImpl();
    BookService bookService = new BookServiceImpl();
    ReaderService readerService = new ReaderServiceImpl();

    boolean isTrue1 = true;

    while (isTrue1) {
        System.out.println("""
                    ==== Menu ====
                     1.Library
                     2.Book
                     3.Reader
                     4.Exit
                    """);
        System.out.print("Выберите действие: ");
        int num1 = sc.nextInt();

        switch (num1) {
            case 1 -> {
                boolean isTrue2 = true;

                while (isTrue2) {
                    System.out.println("""
                                === Menu Library ===
                                1.Save Library
                                2.Get All Libraries
                                3.Get Library By ID
                                4.Update Library
                                5.Delete Library
                                6.Exit
                                """);
                    System.out.print("Выберите действие: ");
                    int num2 = sc.nextInt();

                    switch (num2) {

                        case 1 -> {
                            System.out.print("ID: ");
                            long id = sc.nextLong();
                            sc.nextLine();
                            System.out.print("Name: ");
                            String name = sc.nextLine();
                            System.out.print("Address: ");
                            String address = sc.nextLine();

                            Library library = new Library(id, name, address,
                                    new ArrayList<>(), new ArrayList<>());

                            List<Library> libs = new ArrayList<>();
                            libs.add(library);
                            libraryService.saveLibrary(libs);

                            System.out.println("Успешно создано");
                            System.out.println();
                        }

                        case 2 -> {
                            System.out.println(libraryService.getAllLibraries());
                            System.out.println();
                        }

                        case 3 -> {
                            System.out.print("Введите ID: ");
                            long id = sc.nextLong();
                            System.out.println(libraryService.getLibraryById(id));
                            System.out.println();
                        }

                        case 4 -> {
                            System.out.print("Введите ID: ");
                            long id = sc.nextLong();
                            sc.nextLine();
                            System.out.print("New name: ");
                            String name = sc.nextLine();
                            System.out.print("New address: ");
                            String address = sc.nextLine();

                            Library newLib = new Library(id, name, address,
                                    new ArrayList<>(), new ArrayList<>());
                            libraryService.updateLibrary(id, newLib);
                            System.out.println("Обновление успешно выполнено");
                            System.out.println();
                        }

                        case 5 -> {
                            System.out.print("Введите ID: ");
                            long id = sc.nextLong();
                            System.out.println(libraryService.deleteLibrary(id));
                            System.out.println();
                        }

                        case 6 -> isTrue2 = false;
                    }
                }
            }


            case 2 -> {
                boolean isBooks = true;

                while (isBooks) {
                    System.out.println("""
                                 === Menu Book ===
                                1.Save Book
                                2.Get All Books
                                3.Get Book By ID
                                4.Delete Book
                                5.Clear Books By Library ID
                                6.Exit
                                """);
                    System.out.print("Выберите действие: ");
                    int num3 = sc.nextInt();

                    switch (num3) {

                        case 1 -> {
                            System.out.print("Library ID: ");
                            long libId = sc.nextLong();

                            System.out.print("Book ID: ");
                            long id = sc.nextLong();
                            sc.nextLine();
                            System.out.print("Name: ");
                            String name = sc.nextLine();
                            System.out.print("Author: ");
                            String author = sc.nextLine();

                            System.out.print("Выберите genre: ");
                            Genre[] genres = Genre.values();
                            for (int i = 0; i < genres.length; i++) {
                                System.out.println((i + 1) + ") " + genres[i]);
                            }
                            int g = sc.nextInt();
                            Genre genre = genres[g - 1];

                            Book book = new Book(id, name, author, genre);

                            bookService.saveBook(libId, book);

                            System.out.println("Книга успешно добавлено");
                            System.out.println();
                        }

                        case 2 -> {
                            System.out.print("Library ID: ");
                            long id = sc.nextLong();
                            System.out.println(bookService.getAllBooks(id));
                        }

                        case 3 -> {
                            System.out.print("Library ID: ");
                            long lib = sc.nextLong();
                            System.out.print("Book ID: ");
                            long b = sc.nextLong();

                            System.out.println(bookService.getBookById(lib, b));
                        }

                        case 4 -> {
                            System.out.print("Library ID: ");
                            long lib = sc.nextLong();
                            System.out.print("Book ID: ");
                            long b = sc.nextLong();

                            System.out.println(bookService.deleteBook(lib, b));
                        }

                        case 5 -> {
                            System.out.print("Library ID:  ");
                            long lib = sc.nextLong();
                            bookService.clearBooksByLibraryId(lib);
                        }

                        case 6 -> isBooks = false;
                    }
                }
            }


            case 3 -> {
                boolean isReaders = true;

                while (isReaders) {
                    System.out.println("""
                                === Menu Reader ===
                                1.Save Reader
                                2.Get All Readers
                                3.Get Reader By ID
                                4.Update Reader
                                5.Assign Reader To Library
                                6.Exit
                                """);

                    int r = sc.nextInt();

                    switch (r) {

                        case 1 -> {
                            System.out.print("ID: ");
                            long id = sc.nextLong();
                            sc.nextLine();
                            System.out.print("Full name: ");
                            String name = sc.nextLine();
                            System.out.print("Email: ");
                            String email = sc.nextLine();
                            System.out.print("Phone: ");
                            int phone = sc.nextInt();

                            System.out.print("Gender (1-MALE, 2-FEMALE):  ");
                            int g = sc.nextInt();
                            Gender gender = Gender.values()[g - 1];

                            Reader reader = new Reader() {
                                @Override
                                public int read(char[] cbuf, int off, int len) throws IOException {
                                    return 0;
                                }

                                @Override
                                public void close() throws IOException {

                                }
                            };
                            readerService.saveReader(reader);

                            System.out.println("Успешно создано");
                            System.out.println();
                        }

                        case 2 -> System.out.println(readerService.getAllReaders());

                        case 3 -> {
                            System.out.print("ID: ");
                            long id = sc.nextLong();
                            System.out.println(readerService.getReaderById(id));
                        }

                        case 4 -> {
                            System.out.print("ID: ");
                            long id = sc.nextLong();
                            sc.nextLine();
                            System.out.print("New full name: ");
                            String name = sc.nextLine();
                            System.out.print("New email: ");
                            String email = sc.nextLine();
                            System.out.print("New phone number: ");
                            int phone = sc.nextInt();

                            System.out.print("Gender (1-MALE 2-FEMALE):  ");
                            int g = sc.nextInt();
                            Gender gender = Gender.values()[g - 1];

                            Reader nr = new Reader() {
                                @Override
                                public int read(char[] cbuf, int off, int len) throws IOException {
                                    return 0;
                                }

                                @Override
                                public void close() throws IOException {

                                }
                            };
                            readerService.updateReader(id, nr);
                            System.out.println("Успешно обновлено");
                            System.out.println();
                        }

                        case 5 -> {
                            System.out.print("Reader ID: ");
                            long rid = sc.nextLong();
                            System.out.print("Library ID: ");
                            long lid = sc.nextLong();

                            readerService.assignReaderToLibrary(rid, lid);
                            System.out.println("Читатель успешно назначено в библиотеку");
                            System.out.println();
                        }

                        case 6 -> isReaders = false;
                    }
                }

            }

            case 4 -> isTrue1 = false;
        }
    }
}





