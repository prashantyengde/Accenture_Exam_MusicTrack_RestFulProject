package exam.music.track.service;



import exam.music.track.dto.TrackRequest;
import exam.music.track.model.Track;

import java.util.List;

public interface TrackService {

    Track createTrack(TrackRequest trackRequest);

    List<Track> getAllTracks();

    void deleteTrack(Long trackId);

    List<Track> getSortedTracks();
}