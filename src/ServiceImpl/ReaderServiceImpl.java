package ServiceImpl;

import DB.dataBase;
import Model.Library;
import Service.ReaderService;

import java.io.IOException;
import java.io.Reader;
import java.util.List;

public class ReaderServiceImpl implements ReaderService {


    @Override
    public void saveReader(Reader reader) {
        dataBase.readers.add(reader);
    }

    @Override
    public List<Reader> getAllReaders() {
        return dataBase.readers;
    }

    @Override
    public Reader getReaderById(Long id) {
        try {
            if (id <= 0) {
                throw new RuntimeException("Ошибка, ID не должен быть меньше 0 или же равнятся 0 ");
            }
            for (Reader reader : dataBase.readers) {
                if (reader.read() == id) {
                    return reader;
                }
            }
        } catch (RuntimeException | IOException e) {
            e.getMessage();
        }
        return null;
    }

    @Override
    public Reader updateReader(Long id, Reader reader) {
        try {
            if (id <= 0) {
                throw new RuntimeException("Ошибка, ID не должен быть меньше 0 или же равнятся 0 ");
            }
            for (int i = 0; i < dataBase.readers.size(); i++) {
                if (dataBase.readers.get(i).read() == id) {
                    Reader newReader = null;
                    dataBase.readers.set(i, newReader);
                }
            }
        } catch (RuntimeException e) {
            e.getMessage();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    @Override
    public void assignReaderToLibrary(Long readerId, Long libraryId) {
        Reader reader = null;
        Library library = null;
        try {
            if (readerId <= 0 || libraryId <= 0) {
                throw new RuntimeException("Ошибка, ID не должен быть меньше 0 или же равнятся 0 ");
            }
            for (Reader r : dataBase.readers) {
                if (r.read() == readerId) {
                    reader = r;
                    break;
                }

            }
            for (Library l : dataBase.libraries) {
                if (l.getId() == libraryId) {
                    library = l;

                }
            }
            if (reader == null) {
                throw new RuntimeException("не существует такого Reader с таким ID");
            }
            if (library == null) {
                throw new RuntimeException("не существует такого Library с таким ID");
            }
            library.getReaders().add(reader);
        } catch (RuntimeException e) {
            e.getMessage();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    }

