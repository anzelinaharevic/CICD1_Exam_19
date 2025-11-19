package atu.ie.cicd1_exam_19;


import org.yaml.snakeyaml.constructor.DuplicateKeyException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Service {
    private class Service{
        private final List<Attendee> store = new ArrayList<>();
        public List<Attendee> findAll(){
            return new ArrayList<>(store);
        }
    }

    public Optional<Attendee> findByCode(String Code){
        for(Attendee p : store){
            if(p.getTicketCode().equals(Code)){
                return Optional.of(p);
            }
        }
            return Optional.empty();
        }
    }

    public Attendee create(Attendee p){
        if(findByCode(p.getTicketCode()).isPresent()){
            throw new DuplicateException("Attendee with ticketCode " + p.getTicketCode() + " already exists");
        }
        store.add(p);
        return p;
    }
    public Optional<Attendee> update(Attendee attendee){
        Optional<Attendee> maybeAttendee = findByCode(Attendee.getticketCode());
        if(maybeAttendee.isPresent()) {
            Attendee update = maybeAttendee.get();
            update.setAttendeeName(attendee.getAttendeeName());
            update.setEmail(attendee.getEmail());
            return Optional.of(update);
        }
        else {
            return Optional.empty();
        }
    }
}
