package ma.project.dao;

public interface IDao<T> {
	boolean create(T objet);
    T findById(int id);
    List<T> findAll();
    boolean update(T objet);
    boolean delete(int id);

}
