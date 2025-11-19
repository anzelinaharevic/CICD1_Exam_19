package atu.ie.cicd1_exam_19;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.http.server.DelegatingServerHttpResponse;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.Optional;

public class Controller {
    private final Service service;
    public Controller(Service service){
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<Attendee> getAttendee(@PathVariable String Code){
        Optional<Attendee> attendee = service.findByCode(Code);
        if(attendee.isPresent()){
            return ResponseEntity.ok(attendee.get());
        }
        else{
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<Attendee> createAttendee(@RequestBody @Valid Attendee attendee){
        Attendee created = service.create(attendee);
        return ResponseEntity
                .created(URI.create("/api/attendee" + created.getTicketCode()))
                .body(created);
    }

    @PutMapping
    public ResponseEntity<Attendee>
    Optional<Attendee> maybeAttendee =service.update(Attendee);
    if(maybeAttendee.isPresent()))

    {
        return ResponseEntity.ok(maybeAttendee.getbuild());
    }
    else{
        responseEntity
    }
}
