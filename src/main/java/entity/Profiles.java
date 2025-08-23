package entity;

import jakarta.persistence.*;

@Entity
@Table(name = "profiles")
public class Profiles {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "location", nullable = false)
    private String location;
    @Column(name = "price", nullable = false)
    private String averagePrice;
    @Column(name = "bio", nullable = false)
    private String bioAlmamater;
    @OneToOne
    @JoinColumn(name = "university_id", referencedColumnName = "id")
    //1'st название новой связной колонки, референс - колонка id из сущности Universities
    private Universities universities;

    public Profiles(){}

    public Profiles(String location, String averagePrice, String bioAlmamater, Universities universities) {
        this.location = location;
        this.averagePrice = averagePrice;
        this.bioAlmamater = bioAlmamater;
        this.universities = universities;
    }

    public Universities getUniversities() {
        return universities;
    }

    public void setUniversities(Universities universities) {
        this.universities = universities;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getAveragePrice() {
        return averagePrice;
    }

    public void setAveragePrice(String averagePrice) {
        this.averagePrice = averagePrice;
    }

    public String getBioAlmamater() {
        return bioAlmamater;
    }

    public void setBioAlmamater(String bioAlmamater) {
        this.bioAlmamater = bioAlmamater;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
}
