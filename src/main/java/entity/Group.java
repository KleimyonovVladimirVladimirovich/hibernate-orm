package entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "university-group")
public class Group {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "number", nullable = false, unique = true)
    private String number;
    @Column(name = "grad_year", nullable = false)
    private Long graduationYear;

    @OneToMany(mappedBy = "group", fetch = FetchType.LAZY)
    private List<Universities> universitiesList;

    public List<Universities> getUniversitiesList() {
        return universitiesList;
    }

    public void setUniversitiesList(List<Universities> universitiesList) {
        this.universitiesList = universitiesList;
    }

    public Group(){}

    public Group(String number, Long graduationYear) {
        this.number = number;
        this.graduationYear = graduationYear;
    }

    public Group(List<Universities> universitiesList) {
        this.universitiesList = universitiesList;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public Long getGraduationYear() {
        return graduationYear;
    }

    public void setGraduationYear(Long graduationYear) {
        this.graduationYear = graduationYear;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
}
