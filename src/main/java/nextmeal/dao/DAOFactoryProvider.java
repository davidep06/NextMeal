package nextmeal.dao;

import nextmeal.dao.db.DbDAOFactory;
import nextmeal.dao.demo.DemoDAOFactory;
import nextmeal.dao.file.FileDAOFactory;
import nextmeal.exception.DAOException;

public class DAOFactoryProvider {

    private DAOFactory daoFactory;

    private DAOFactoryProvider() {
    }

    // con l'holder l'istanza la creo una volta sola, quando serve la prima volta
    private static class Holder {
        private static final DAOFactoryProvider INSTANCE = new DAOFactoryProvider();
    }

    public static DAOFactoryProvider getInstance() {
        return Holder.INSTANCE;
    }

    public void initialize(PersistenceMode mode) throws DAOException {

        daoFactory = switch (mode) {
            case DEMO -> new DemoDAOFactory();
            case FILE -> new FileDAOFactory();
            case DBMS -> new DbDAOFactory();
        };

    }

    public DAOFactory getDaoFactory() {

        if (daoFactory == null) {
            throw new IllegalStateException("DAOFactoryProvider not initialized");
        }
        return daoFactory;

    }

}
