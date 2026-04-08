package service.serviceImpl;

import entity.RentInfo;
import repository.RentInfoRepository;
import repository.repositoryImpl.RentInfoRepositoryImpl;
import service.RentInfoService;

import java.time.LocalDate;
import java.util.List;

public class RentInfoServiceImpl implements RentInfoService {
    private final RentInfoRepository rentInfoRepository = new RentInfoRepositoryImpl();


    @Override
    public List<RentInfo> getByCheckOutBetweenDates(LocalDate start, LocalDate end) {
        return rentInfoRepository.getByCheckOutBetweenDates(start, end);
    }

    @Override
    public Long countCurrentRentedHouses(Long agencyId) {
        return rentInfoRepository.countCurrentRentedHouses(agencyId);
    }
}