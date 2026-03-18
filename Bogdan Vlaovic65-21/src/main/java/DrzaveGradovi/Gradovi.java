package DrzaveGradovi;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@NamedQuery(name = Gradovi.GET_ALL_GRADOVI, query = "Select g from Gradovi g")
public class Gradovi {

    public static final String GET_ALL_GRADOVI = "GetAllGradovi";

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "gradovi_seq")
    @SequenceGenerator(name = "grad_seq", sequenceName = "grad_seq", allocationSize = 1)

    private Long id;

    private String naziv;


    @ManyToOne(fetch = FetchType.EAGER)
    private Drzava drzava;

    public Gradovi() {}

    public Long getId() {
        return id;
    }

    public String getNaziv(){
        return naziv;
    }

    public Drzava getDrzava(){
        return drzava;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public void setDrzava(Drzava drzava) {
        this.drzava = drzava;
    }
}
