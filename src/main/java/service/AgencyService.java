package service;

import entity.Agency;
import entity.RentInfo;

import java.util.List;
import java.util.Map;

public interface AgencyService {
    void createAgency(Agency agency);
    Agency getAgencyById(Long Id);
    List<Agency> getAllAgency();
    void updateAgency (Long Id,Agency agency);
    void deleteAgency(Long id);
    Map<String, List<Agency>> groupByRegion();
}
