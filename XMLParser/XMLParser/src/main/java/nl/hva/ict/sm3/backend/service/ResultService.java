package nl.hva.ict.sm3.backend.service;

import nl.hva.ict.sm3.backend.model.Result;
import nl.hva.ict.sm3.backend.repository.ResultRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ResultService {

    private final ResultRepository resultRepository;

    public ResultService(ResultRepository resultRepository) {
        this.resultRepository = resultRepository;
    }

    public List<Result>getAllResult(){
        return resultRepository.findAll();

    }
}
