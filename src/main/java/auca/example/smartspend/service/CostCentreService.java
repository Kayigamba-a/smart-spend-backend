package auca.example.smartspend.service;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import auca.example.smartspend.model.CostCentre;
import auca.example.smartspend.repository.CostCentreRepository;

@Service
public class CostCentreService {

    private final CostCentreRepository costCentreRepository;

    public CostCentreService(CostCentreRepository repository) {
        this.costCentreRepository = repository;
    }

    public List<CostCentre> getAllCostCentres() {
        return costCentreRepository.findAll();
    }

    public CostCentre saveCostCentre(CostCentre costCentre) {

        if (costCentreRepository.existsByCentreNumber(costCentre.getCentreNumber())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Centre number already exists");
        }

        return costCentreRepository.save(costCentre);
    }

    public CostCentre getCostCentreById(UUID id) {
        return costCentreRepository.findById(id).orElse(null);
    }

    public CostCentre updateCostCentre(UUID id, CostCentre costCentre) {

        CostCentre existingCostCentre = getCostCentreById(id);

        if (existingCostCentre != null) {

            if (costCentreRepository.existsByCentreNumberAndIdNot(costCentre.getCentreNumber(), id)) {
                throw new ResponseStatusException(HttpStatus.CONFLICT, "Centre number already exists");
            }

            existingCostCentre.setCentreNumber(costCentre.getCentreNumber());
            existingCostCentre.setName(costCentre.getName());

            return costCentreRepository.save(existingCostCentre);
        }

        return null;
    }

    public boolean deleteCostCentre(UUID id) {

        CostCentre costCentre = getCostCentreById(id);

        if (costCentre != null) {
            costCentreRepository.delete(costCentre);
            return true;
        }

        return false;
    }

    public List<CostCentre> getFreeCostCentres() {

        return costCentreRepository.findFreeCostCentres();
    }
}