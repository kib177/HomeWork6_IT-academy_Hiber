package by.HomeWork.jd2.entity.manytomany;

import jakarta.persistence.*;

import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(name = "genres")
public class GenreEntityMTM {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private long id;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @ManyToMany(mappedBy = "genres", cascade = {CascadeType.DETACH, CascadeType.MERGE, CascadeType.REFRESH})
    private Set<VoteEntityMTM> votes = new LinkedHashSet<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Set<VoteEntityMTM> getVotes() {
        return votes;
    }

    public void setVotes(Set<VoteEntityMTM> votes) {
        this.votes = votes;
    }


    @Override
    public String toString() {
        return "Genre {" +
                " id= " + id +
                ", name=' " + name + '\'' +
                ", votes= " + votes +
                '}';
    }
}