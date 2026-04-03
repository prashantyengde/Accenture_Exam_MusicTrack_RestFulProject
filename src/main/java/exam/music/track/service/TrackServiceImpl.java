package exam.music.track.service;



import exam.music.track.dto.TrackRequest;
import exam.music.track.model.Track;
import exam.music.track.repository.TrackRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TrackServiceImpl implements TrackService {

    private final TrackRepository trackRepository;

    @Autowired
    public TrackServiceImpl(TrackRepository trackRepository) {
        this.trackRepository = trackRepository;
    }

    @Override
    public Track createTrack(TrackRequest trackRequest) {
        Track track = new Track(
            trackRequest.title(),
            trackRequest.albumName(),
            trackRequest.releaseDate(),
            trackRequest.playCount()
        );
        return trackRepository.save(track);
    }

    @Override
    public List<Track> getAllTracks() {
        return trackRepository.findAll();
    }

    @Override
    public void deleteTrack(Long trackId) {
        trackRepository.deleteById(trackId);
    }

    @Override
    public List<Track> getSortedTracks() {
        return trackRepository.findAllByOrderByTitleAsc();
    }
}