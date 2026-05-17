# SOLID Reflection

## SRP

DriverService only manages drivers.

## OCP

New fare strategies can be added without modifying RideService.

## DIP

RideService depends on FareStrategy interface.