package eredua.bean;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.AjaxBehaviorEvent;
import jakarta.faces.application.FacesMessage;
import org.primefaces.event.SelectEvent;



@Named("login")
@SessionScoped
public class LoginBean implements Serializable {
    private static final long serialVersionUID = 1L;

    private String izena;
    private String pasahitza;
    private Date data;
    
    private ErabiltzailearenMota mota;
    private static List<ErabiltzailearenMota> motak = new ArrayList<ErabiltzailearenMota>();
    
    public LoginBean(){
    }
    
    public List<ErabiltzailearenMota> getMotak() {
        motak = new ArrayList<ErabiltzailearenMota>();
        motak.add(new ErabiltzailearenMota(1, "ikaslea"));
        motak.add(new ErabiltzailearenMota(2, "irakaslea"));
        return motak;
    }
    public ErabiltzailearenMota getMota() {
        return mota;
    }

    public void setMota(ErabiltzailearenMota mota) {
        this.mota = mota;
    }

    public void listener(AjaxBehaviorEvent event) {
        FacesContext.getCurrentInstance().addMessage(null,
            new FacesMessage("Erabiltzailearen mota: " + mota.getKodea() + "/" + mota.getErabMota()));
    }

    public void onEventSelect(SelectEvent event) {
        this.mota = (ErabiltzailearenMota) event.getObject();
        FacesContext.getCurrentInstance().addMessage("nireForm:mezuak",
            new FacesMessage("Erabiltzailearen mota (taula): " + mota.getKodea() + "/" + mota.getErabMota()));
    }
    
    public String getIzena() {
        return izena;
    }

    public void setIzena(String izena) {
        this.izena = izena;
    }

    public String getPasahitza() {
        return pasahitza;
    }

    public void setPasahitza(String pasahitza) {
        this.pasahitza = pasahitza;
    }

    public Date getData() {
        return data;
    }

    public void setData(Date data) {
        this.data = data;
    }

    public String egiaztatu() {
        // Validación personalizada de longitud (Parte 9)
        if (izena != null && pasahitza != null && izena.length() != pasahitza.length()){
            FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage("Errorea: izenaren eta pasahitzaren luzera desberdinak dira."));
            return null;
        }

        if (izena != null && izena.equals("pirata")) return "error";
        else return "ok";
    }

    // Listener para el componente PrimeFaces datePicker con Ajax (Parte 10)
    public void onDateSelect(SelectEvent event) {
        FacesContext.getCurrentInstance().addMessage(null,
            new FacesMessage("Data aukeratua: " + event.getObject()));
    }
}