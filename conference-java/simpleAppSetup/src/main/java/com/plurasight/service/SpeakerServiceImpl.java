package com.plurasight.service;

import com.plurasight.model.Speaker;
import com.plurasight.repository.HibernateSpeakerRepositoryImpl;
import com.plurasight.repository.SpeakerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.util.List;

@Service("speakerService")
@Profile("dev")
public class SpeakerServiceImpl implements SpeakerService {
    private SpeakerRepository repository;

    public SpeakerServiceImpl() {
        System.out.println("SpeakerServiceImpl  no args constructor");
    }
    @Autowired
    public SpeakerServiceImpl(SpeakerRepository speakerRepository) {
        System.out.println("SpeakerServiceImpl  constructor with repository");
        repository = speakerRepository;
    }

    @PostConstruct
     private void initialize(){
        System.out.println("We are called after the constructors");
     }


    @Override
    public List<Speaker> findAll() {
        return repository.findAll();
    }


    public void setRepository(SpeakerRepository repository) {
        System.out.println("SpeakerServiceImpl  setRepository");
        this.repository = repository;
    }
}
