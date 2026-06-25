package model;

/**
 *
 * @author piva
 */
public class Palavra {
    private final String palavra;
    private boolean status;

    public Palavra(String palavra) {
        this.palavra = palavra;
    }

    public String getPalavra() {
        return palavra;
    }

    public boolean getStatus() {
        return status;
    }

    public void setStatus(boolean status){
        this.status = status;
    }
}