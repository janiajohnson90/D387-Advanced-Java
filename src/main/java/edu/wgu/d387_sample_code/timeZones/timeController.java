package edu.wgu.d387_sample_code.timeZones;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@CrossOrigin(origins = "http://localhost:4200")
@RestController
public class timeController {

    @GetMapping("/presentation")
    public ResponseEntity<String> timePresentation() {
        String times = "Live Presentations held at: " + timeConvert.getTime();
        return new ResponseEntity<String> (times, HttpStatus.OK);
    }
}
