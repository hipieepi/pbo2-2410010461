package id.ac.uniska.pbo2.siperpus.dao;

/**
 *
 * @author Elvira
 */
public class DataAksesException extends RuntimeException {

    public DataAksesException(String pesan, Throwable penyebab) {
        super(pesan, penyebab);
    }
}
