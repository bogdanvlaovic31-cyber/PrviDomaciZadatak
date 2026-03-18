package DrzaveGradovi;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.List;

@Entity
public class Drzava {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "drzava_seq")
    @SequenceGenerator(name = "drzava_seq", sequenceName = "drzava_seq", allocationSize = 1)

    public Long id;

    public String naziv;

    @JsonIgnore
    @OneToMany(mappedBy = "drzava")
    public List<Gradovi> gradovi;

    public Drzava(){}

    public Long getId() {
        return id;
    }

    public String getNaziv() {
        return naziv;
    }

    public List<Gradovi> getGradovi() {
        return gradovi;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public void setGradovi(List<Gradovi> gradovi) {
        this.gradovi = gradovi;
    }
}
