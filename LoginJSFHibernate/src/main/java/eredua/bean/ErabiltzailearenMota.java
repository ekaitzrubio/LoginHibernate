package eredua.bean;

import java.util.Objects;

public class ErabiltzailearenMota {
    public String erabMota;
    public int kodea;

    public ErabiltzailearenMota() {
    }

    public ErabiltzailearenMota(int kodea, String erabMota) {
        this.erabMota = erabMota;
        this.kodea = kodea;
    }

    public String getErabMota() {
        return erabMota;
    }

    public void setErabMota(String erabMota) {
        this.erabMota = erabMota;
    }

    public int getKodea() {
        return kodea;
    }

    public void setKodea(int kodea) {
        this.kodea = kodea;
    }

    @Override
    public String toString() {
        return erabMota;
    }

    @Override
    public int hashCode() {
        return Objects.hash(kodea);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null || getClass() != obj.getClass())
            return false;
        ErabiltzailearenMota other = (ErabiltzailearenMota) obj;
        return kodea == other.kodea;
    }
}