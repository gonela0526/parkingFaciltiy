package lld.parkingfacility;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class Main {
    static void main() {

        Main main1 = new Main();
        main1.func();



    }

    public void func()
    {
        List<Floor> floors = new ArrayList<>();

        List<ParkingSpot> parkingSpots = new ArrayList<>();
        parkingSpots.add(new ParkingSpot("101",ParkingSpotType.LARGE));
        parkingSpots.add(new ParkingSpot("102",ParkingSpotType.COMPACT));
        parkingSpots.add(new ParkingSpot("103",ParkingSpotType.LARGE));
        parkingSpots.add(new ParkingSpot("104",ParkingSpotType.ELECTRIC));
        parkingSpots.add(new ParkingSpot("105",ParkingSpotType.ELECTRIC));

        List<ParkingSpot> parkingSpots2 = new ArrayList<>();
        parkingSpots2.add(new ParkingSpot("201",ParkingSpotType.COMPACT));
        parkingSpots2.add(new ParkingSpot("202",ParkingSpotType.LARGE));
        parkingSpots2.add(new ParkingSpot("203",ParkingSpotType.LARGE));
        parkingSpots2.add(new ParkingSpot("204",ParkingSpotType.ELECTRIC));
        parkingSpots2.add(new ParkingSpot("205",ParkingSpotType.ELECTRIC));


        floors.add(new Floor(1,parkingSpots));
        floors.add(new Floor(2,parkingSpots2));

        ParkingFacility pf  = new ParkingFacility(floors);


//        Vehicle v2 = new Vehicle("ID124",VehicleType.LARGE);
//        Vehicle v3 = new Vehicle("ID125",VehicleType.COMPACT);


        PricingStrategy pricing = new EvChargingDecorator(
                new WeekendSurgeDecorator(
                        new BasePricingStrategy()
                ));
        ParkingFacilityService service = new ParkingFacilityService(pf,pricing);

        Vehicle v1 = new Bike("ID124");
        Ticket ticket = service.parkVehicle(v1,LocalDateTime.now().minusHours(5));
        PaymentStrategy payment = new CardPaymentService();





        Vehicle v2 = new EV("ID125",true);
        Ticket ticket2 = service.parkVehicle(v2,LocalDateTime.now().minusHours(4));
        PaymentStrategy payment2 = new CashPaymentService();


        for(Floor floor: floors)
        {
            System.out.println("Floor: "+ floor.getLevel());
            Map<ParkingSpotType,Long> parkingSpotMap =  floor.displayBoard();
            for(ParkingSpotType spotType: parkingSpotMap.keySet())
            {
                System.out.println("Spot Type: "+spotType+ " count: "+parkingSpotMap.get(spotType));
            }
        }


        service.exitVehicle(ticket,LocalDateTime.now().plusHours(2),payment);
        service.exitVehicle(ticket2,LocalDateTime.now().plusHours(1),payment2);


    }
}
