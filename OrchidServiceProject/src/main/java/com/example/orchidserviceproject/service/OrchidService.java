package com.example.orchidserviceproject.service;

import com.example.orchidserviceproject.entity.Orchid;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public interface OrchidService {
    public List<Orchid> getAllOrchids();

    public Orchid insertOrchid(Orchid orchid);

    public Orchid updateOrchid(Orchid orchid, Long orchId);

    public void deleteOrchid(Orchid orchId);

    public Optional<Orchid> getOrchidById(Long orchId);

    public void test();
}
