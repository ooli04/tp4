package entities;

import java.util.List;
import javax.persistence.*;

@Entity
@Table(name = "salles")
public class Salle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String code;

    @OneToMany(mappedBy = "salle", fetch = FetchType.EAGER)
    private List<Machine> machines;

    public String getCode() {
        return null;
    }

    public int getId() {
        return 0;
    }

    public void setCode(String a101) {
    }

    // Constructeurs, getters et setters
}