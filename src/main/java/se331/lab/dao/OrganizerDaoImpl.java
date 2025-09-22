package se331.lab.dao;

import jakarta.annotation.PostConstruct;
import se331.lab.entity.Organizer;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
@Profile("manual")
public class OrganizerDaoImpl implements OrganizerDao {
    List<Organizer> organizerList;

    @PostConstruct
    public void init() {
        organizerList = new ArrayList<>();
        organizerList.add(Organizer.builder()
                .id(1L)
                .organizationName("Happy Paws Shelter")
                .address("Meow Town")
                .build());

        organizerList.add(Organizer.builder()
                .id(2L)
                .organizationName("Green Earth Initiative")
                .address("Flora City")
                .build());

        organizerList.add(Organizer.builder()
                .id(3L)
                .organizationName("Beach Lovers Club")
                .address("Playa Del Carmen")
                .build());
    }

    @Override
    public Integer getOrganizerSize() {
        return organizerList.size();
    }

    @Override
    public List<Organizer> getOrganizers(Integer pageSize, Integer page) {
        pageSize = pageSize == null ? organizerList.size() : pageSize;
        page = page == null ? 1 : page;
        Integer firstIndex = (page - 1) * pageSize;
        List<Organizer> output = new ArrayList<>();
        for (int i = firstIndex; i < firstIndex + pageSize && i < organizerList.size(); i++) {
            output.add(organizerList.get(i));
        }
        return output;
    }

    @Override
    public Organizer getOrganizer(Long id) {
        return organizerList.stream()
                .filter(org -> org.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public Organizer save(Organizer organizer){
        organizer.setId(organizerList.get(organizerList.size()-1).getId()+1);
        organizerList.add(organizer);
        return organizer;
    }
}
