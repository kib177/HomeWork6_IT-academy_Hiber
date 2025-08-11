package by.HomeWork.jd2.entity.onetomany;

import jakarta.persistence.*;

@Entity
@Table(name = "vote_genre")
public class VoteGenre {
    @EmbeddedId
    private VoteGenreId id;

    @MapsId("voteId")
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "vote_id")
    private Vote vote;

    @MapsId("genreId")
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "genre_id")
    private Genre genre;

    public VoteGenreId getId() {
        return id;
    }

    public void setId(VoteGenreId id) {
        this.id = id;
    }

    public Vote getVote() {
        return vote;
    }

    public void setVote(Vote vote) {
        this.vote = vote;
    }

    public Genre getGenre() {
        return genre;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

}