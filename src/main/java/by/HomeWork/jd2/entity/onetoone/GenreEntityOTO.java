package by.HomeWork.jd2.entity.onetoone;

import jakarta.persistence.*;

@Entity
@Table(name = "genres")
public class GenreEntityOTO {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private long id;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @OneToOne (cascade = CascadeType.ALL)
    @JoinTable(name = "votes_genres",
            joinColumns = @JoinColumn(name = "genre_id"),
            inverseJoinColumns = @JoinColumn(name = "vote_id"))
    private VoteEntityOTO votes;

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

    public VoteEntityOTO getVotes() {
        return votes;
    }

    public void setVotes(VoteEntityOTO votes) {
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