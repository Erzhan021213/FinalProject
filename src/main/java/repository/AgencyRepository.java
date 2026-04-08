package repository;

import entity.Agency;
import entity.RentInfo;

import java.util.List;

public interface AgencyRepository {
    void createAgency(Agency agency);
    Agency getAgencyById(Long Id);
    List<Agency> getAllAgency();
    void updateAgency (Long Id,Agency agency);
    void deleteAgency(Long id);
    List<Object[]> groupByRegionRaw();




}
