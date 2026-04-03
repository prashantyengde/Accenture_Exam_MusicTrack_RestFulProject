package exam.music.track.model;


import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "tracks")
public class Track {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String albumName;
    private LocalDate releaseDate;
    private Integer playCount;

    public Track() {}

    public Track(String title, String albumName, 
                 LocalDate releaseDate, Integer playCount) {
        this.title = title;
        this.albumName = albumName;
        this.releaseDate = releaseDate;
        this.playCount = playCount;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAlbumName() { return albumName; }
    public void setAlbumName(String albumName) { 
        this.albumName = albumName; 
    }

    public LocalDate getReleaseDate() { return releaseDate; }
    public void setReleaseDate(LocalDate releaseDate) { 
        this.releaseDate = releaseDate; 
    }

    public Integer getPlayCount() { return playCount; }
    public void setPlayCount(Integer playCount) { 
        this.playCount = playCount; 
    }
}