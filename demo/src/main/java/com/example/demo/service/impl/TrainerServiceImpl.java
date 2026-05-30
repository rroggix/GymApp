package com.example.demo.service.impl;

import com.example.demo.model.Trainer;
import com.example.demo.model.User;
import com.example.demo.model.enums.BookingStatus;
import com.example.demo.model.enums.TrainerSpecialization;
import com.example.demo.model.dto.TrainerDto;
import com.example.demo.repository.TrainerRepository;
import com.example.demo.service.TrainerService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TrainerServiceImpl implements TrainerService {

    private final TrainerRepository trainerRepository;

    private final ModelMapper modelMapper;

    public TrainerServiceImpl(TrainerRepository trainerRepository, ModelMapper modelMapper) {
        this.trainerRepository = trainerRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public TrainerDto find(int id) {
        return trainerRepository.findById(id)
                .map(trainer -> modelMapper.map(trainer, TrainerDto.class))
                .orElseThrow(() -> new RuntimeException("Trainer not found"));
    }

    @Override
    public int create(String name, TrainerSpecialization trainerSpecialization) {
        Trainer trainer = new Trainer(name, trainerSpecialization);
        return trainerRepository.save(trainer).getId();
    }

    @Override
    public List<TrainerDto> findAll() {
        return trainerRepository.findAll().stream().map((trainer) -> modelMapper.map(trainer, TrainerDto.class)).toList();
    }

    @Override
    public void edit(int id, String name, TrainerSpecialization trainerSpecialization) {
        var trainer = trainerRepository.findById(id).orElseThrow(() -> new RuntimeException("Trainer not found"));
        trainer.setId(id);
        trainer.setName(name);
        trainer.setTrainerSpecialization(trainerSpecialization);
        trainerRepository.save(trainer);
    }

    @Override
    public void deleteById(int id) {
        trainerRepository.deleteById(id);
    }
}
