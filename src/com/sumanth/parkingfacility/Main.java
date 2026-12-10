package com.sumanth.parkingfacility;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.*;
import java.util.stream.Collectors;


public class Main {
    public static void main() {

        Main main1 = new Main();
        try{
            main1.func();
        }catch (PaymentFailedException e)
        {
            System.out.println(e.getMessage());
        }catch (InterruptedException e)
        {
            System.out.println("Interruped exception: "+e.getMessage());
        }


    }

    public void func() throws PaymentFailedException,InterruptedException
    {
        ParkingFacility pf = ParkingFacilityFactory.createFacility();

        PricingStrategy pricing = new EvChargingDecorator(
                new WeekendSurgeDecorator(
                        new BasePricingStrategy()
                ));

        ParkingFacilityService service = new ParkingFacilityService(pf,pricing);


        List<EntryGate> entryGates = new ArrayList<>();
        entryGates.add(new EntryGate("ENTRY-1",service));
        entryGates.add(new EntryGate("ENTRY-2",service));
        entryGates.add(new EntryGate("ENTRY-3",service));

        List<ExitGate> exitGates = new ArrayList<>();
        exitGates.add(new ExitGate("EXIT-1",service));
        exitGates.add(new ExitGate("EXIT-2",service));

        ConcurrentLinkedQueue<Ticket> activeTickets = new ConcurrentLinkedQueue<>();

        List<Vehicle> vehicles = new ArrayList<>();
        for(int i=0;i<20;i++)
        {
            if(i%3 == 0)
            {
                vehicles.add(new Bike("ID0"+i));
            }else if(i%3 ==1)
            {
                vehicles.add(new SUV("ID0"+i));
            }else if(i%3 ==2)
            {
                vehicles.add(new EV("ID0"+i,true));
            }
        }

        CountDownLatch startSignal = new CountDownLatch(1);
        CountDownLatch entriesDone = new CountDownLatch(vehicles.size());

        ExecutorService executors = Executors.newFixedThreadPool(5);

        for(int i=0;i< vehicles.size();i++)
        {
            final Vehicle vehicle = vehicles.get(i);
            final EntryGate entryGate = entryGates.get(i% entryGates.size());

            executors.submit(() ->{
                try {
                    startSignal.await();
                    Ticket ticket = entryGate.processEntry(vehicle,LocalDateTime.now().minusHours(2));
                    activeTickets.add(ticket);
                }catch (ParkingFullException e)
                {
                    System.out.println("[" + Thread.currentThread().getName() + "] FULL for " + vehicle.getVehicleNumber());
                }
                catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }finally {
                    entriesDone.countDown();
                }

            });
        }

        startSignal.countDown();
        entriesDone.await();


        Set<String> uniqueSpots = activeTickets.stream()
                .map(a->a.getParkingSpot().getID())
                .collect(Collectors.toSet());

        if(uniqueSpots.size() == activeTickets.size())
        {
            System.out.println("Zero Double bookings");
        }else{
            System.out.println(activeTickets.size()-uniqueSpots.size()+" double bookings");
        }


        CountDownLatch exitsDone = new CountDownLatch(activeTickets.size());

        int i =0;
        for (Ticket ticket: activeTickets)
        {
            final ExitGate exitGate = exitGates.get(i%exitGates.size());
            executors.submit(() ->{
                try{
                    exitGate.processExit(ticket,LocalDateTime.now().plusHours(3),new CardPaymentService());

                } catch (PaymentFailedException e) {
                    System.out.println("[" + Thread.currentThread().getName() + "] payment failed for " + ticket.getVehicle().getVehicleNumber());
                } finally {
                    exitsDone.countDown();
                }
            });

           i++;
        }

        exitsDone.await();
        executors.shutdown();
        executors.awaitTermination(5,TimeUnit.SECONDS);

        System.out.println("Total revenue: "+service.getTotalRevenue());



    }
}
