package se331.lab.dao;

import se331.lab.entity.Event;
import java.util.List;

public interface EventDao {
    List<Event> getEvents(Integer pageSize, Integer page);
    Event getEvent(Long id);
    Integer getEventSize();
}
