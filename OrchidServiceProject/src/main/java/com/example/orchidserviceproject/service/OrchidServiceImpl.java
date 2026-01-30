package com.example.orchidserviceproject.service;

import com.example.orchidserviceproject.entity.Orchid;
import com.example.orchidserviceproject.repositories.OrchidRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrchidServiceImpl implements OrchidService {

    @Autowired
    private OrchidRepository orchidRepository;


    @Override
    public List<Orchid> getAllOrchids() {
        return orchidRepository.findAll();
    }

    @Override
    public Orchid insertOrchid(Orchid orchid) {
        return orchidRepository.save(orchid);
    }

    @Override
    public Orchid updateOrchid(Orchid orchid, Long norchid) {
        Orchid orchiD = orchidRepository.getById(norchid);
        if (orchid != null) {
            orchid.setOrchidName(orchiD.getOrchidName());
            orchid.setNatural(orchiD.isNatural());
            return  orchidRepository.save(orchid);
        }
        return orchid;
    }

    @Override
    public void deleteOrchid(Orchid orchId) {
        orchidRepository.delete(orchId);
    }

    @Override
    public Optional<Orchid> getOrchidById(Long orchId) {
        return orchidRepository.findById(orchId);
    }

    @Override
    public void test() {
    }
}
