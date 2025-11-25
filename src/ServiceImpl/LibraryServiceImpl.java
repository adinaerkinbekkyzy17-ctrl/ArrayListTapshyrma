package ServiceImpl;

import DB.dataBase;
import Model.Library;
import Service.LibraryService;

import java.util.List;

public class LibraryServiceImpl implements LibraryService {
    @Override
    public List<Library> saveLibrary(List<Library> libraries) {
        dataBase.libraries.addAll(libraries);
        return dataBase.libraries;
    }

    @Override
    public List<Library> getAllLibraries() {
        return dataBase.libraries;

    }

    @Override
    public Library getLibraryById(Long id) {
        for(Library library: dataBase.libraries) {
            if (library.getId() == id) {
                return library;
            }
        }
        return null;
    }

    @Override
    public Library updateLibrary(Long id, Library library) {
        for (int i = 0; i < dataBase.libraries.size(); i++) {
            if (dataBase.libraries.get(i).getId() == id) {
                dataBase.libraries.set(i,new Library());
            }
        }
        return null;
    }

    @Override
    public String deleteLibrary(Long id) {
        boolean removed = dataBase.libraries.removeIf(library -> library.getId()==id);
        if (removed){
            return "удалено";
        }else {
            return "не существует такого ID";
        }
    }

}
