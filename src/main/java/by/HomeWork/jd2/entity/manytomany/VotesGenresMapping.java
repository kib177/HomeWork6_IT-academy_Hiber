package by.HomeWork.jd2.entity.manytomany;

import jakarta.persistence.*;

@Entity
@Table(name = "votes_genres_mapping")
public class VotesGenresMapping {
    @EmbeddedId
    private VotesGenresMappingId id;

    @MapsId("voteId")
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "vote_id")
    private Vote vote;

    @MapsId("genreId")
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "genre_id")
    private Genre genre;

    public VotesGenresMappingId getId() {
        return id;
    }

    public void setId(VotesGenresMappingId id) {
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