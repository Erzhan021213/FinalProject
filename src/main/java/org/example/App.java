package org.example;

import config.HibernateConfig;
import entity.Address;
import entity.Agency;
import entity.Owner;
import enums.Gender;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import service.AddressService;
import service.AgencyService;
import service.CustomerService;
import service.OwnerService;
import service.serviceImpl.AddressServiceImpl;
import service.serviceImpl.AgencyServiceImpl;
import service.serviceImpl.CustomerServiceImpl;
import service.serviceImpl.OwnerServiceImpl;

import java.time.LocalDate;
import java.util.List;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args ) {
     System.out.println(HibernateConfig.getEntityManager());
     AgencyService agencyService = new AgencyServiceImpl();
     OwnerService ownerService = new OwnerServiceImpl();
     AddressService addressService = new AddressServiceImpl();
     CustomerService customerService = new CustomerServiceImpl();
//       agencyService.createAgency(new Agency("Avangard","+996555010203 ",new Address("Bishkek","Chuy","Ahunbyev 120")));
//
//
//
//        Agency agency = new Agency();
//        agency.setName("Elite House");
//        agency.setPhoneNumber("+996700123456");
//        agency.setAddress(new Address("Balykchi", "Isik_kol","Karalaev"));
//        Agency agency1=new Agency();
//        agency1.setName("Imperial");
//        agency1.setPhoneNumber("+996555152535");
//        agency1.setAddress(new Address("Bishkek","Chi","Chi"));
//        Agency agency2=new Agency();
//        agency2.setName("KG group");
//        agency2.setPhoneNumber("+996500331323");
//        agency2.setAddress(new Address("Kara-Balta","Chi","Kojomkul"));
//        Agency agency3=new Agency();
//        agency3.setName("Avangard");
//        agency3.setPhoneNumber("+996500321333");
//        agency3.setAddress(new Address("Karakol", "Isik-Kol","Karasaev"));
//        Agency agency4=new Agency();
//        agency4.setName("Bishkek kurulush");
//        agency4.setPhoneNumber("+996700321321");
//        agency4.setAddress(new Address("Tokmok","Chi","Manap-byi"));
//        Agency agency6 = new Agency();
//        agency6.setName("Bishkek KG");
//        agency6.setPhoneNumber("+996709321321");
//        agency6.setAddress(new Address("Bishkek","Manas","Manap-byi"));
//        agencyService.createAgency(agency6);
//
//        List<Agency>agencies= List.of(agency,agency1,agency2,agency3,agency4);
//        for(Agency a:agencies){
//            agencyService.createAgency(a);
//        }
//        System.out.println("Agency saved ");
     System.out.println(agencyService.getAgencyById(7L));
    }
}
