package exam.music.track.dto;



import java.time.LocalDate;

public record TrackRequest(
    String title,
    String albumName,
    LocalDate releaseDate,
    Integer playCount
) {}