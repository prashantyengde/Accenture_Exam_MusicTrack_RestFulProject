package exam.music.track.controller;



import exam.music.track.dto.TrackRequest;
import exam.music.track.model.Track;
import exam.music.track.service.TrackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("music/platform/v1/tracks")
public class TrackController {

    private final TrackService trackService;

    @Autowired
    public TrackController(TrackService trackService) {
        this.trackService = trackService;
    }

    // POST /music/platform/v1/tracks
    @PostMapping()
    public ResponseEntity<Track> createTrack(
            @RequestBody TrackRequest trackRequest) {
        Track created = trackService.createTrack(trackRequest);
        return ResponseEntity
                .status(HttpStatus.CREATED)   // 201
                .body(created);
    }

    // GET /music/platform/v1/tracks
    @GetMapping()
    public ResponseEntity<List<Track>> getAllTracks() {
        return ResponseEntity
                .status(HttpStatus.OK)         // 200
                .body(trackService.getAllTracks());
    }

    // DELETE /music/platform/v1/tracks/{trackId}
    @DeleteMapping("/{trackId}")
    public ResponseEntity<Void> deleteTrack(
            @PathVariable Long trackId) {
        trackService.deleteTrack(trackId);
        return ResponseEntity
                .status(HttpStatus.ACCEPTED) // 204
                .build();
    }

    // GET /music/platform/v1/tracks/sorted
    @GetMapping("/sorted")
    public ResponseEntity<List<Track>> getSortedTracks() {
        return ResponseEntity
                .status(HttpStatus.OK)         // 200
                .body(trackService.getSortedTracks());
    }
}