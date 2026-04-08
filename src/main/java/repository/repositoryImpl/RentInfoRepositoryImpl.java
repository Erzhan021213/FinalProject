package repository.repositoryImpl;

import config.HibernateConfig;
import entity.RentInfo;
import jakarta.persistence.EntityManager;
import repository.RentInfoRepository;

import java.time.LocalDate;
import java.util.List;

public class RentInfoRepositoryImpl implements RentInfoRepository {

    @Override
    public List<RentInfo> getByCheckOutBetweenDates(LocalDate start, LocalDate end) {
        EntityManager entityManager= HibernateConfig.getEntityManager();
        List<RentInfo> rentInfos = entityManager.createQuery("SELECT r FROM RentInfo r  WHERE r.checkIn BETWEEN: start AND :end",RentInfo.class)
                .setParameter("srartDate", start).setParameter("endDate", end).getResultList();
        entityManager.close();
        return rentInfos;
    }

    @Override
    public Long countCurrentRentedHouses(Long agencyId) {
        EntityManager entityManager=HibernateConfig.getEntityManager();
        LocalDate today = LocalDate.now();

        Long l= entityManager.createQuery("SELECT COUNT(r) FROM RentInfo r"+
                        "Join r.agency a Where a.id=:agencyId And:today Between r.checkIn And r. checkOut",Long.class)
                .setParameter("today",LocalDate.now()).setParameter("agencyId",agencyId).getSingleResult();

        entityManager.close();
        return l;

    }
}
