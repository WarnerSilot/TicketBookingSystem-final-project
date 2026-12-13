# Ticket Booking System (Java Console)

**IT-OOPROG21 Final Project**

**Members / Section:**
- Cyrus Warner P. Silot – BSIT 2A
- John Kheirby M. Villarin – BSIT 2A

## Features

- Preloaded event with name, date, and time.
- 10 available seats (5 Regular and 5 VIP).
- View all seats with their seat number, type, price, and booking status.
- Book multiple seats in one transaction (enter 0 to finish).
- Prevents booking seats that are already booked.
- Rejects unknown seat numbers and invalid menu inputs.
- Prevents empty bookings.
- Automatically calculates the total ticket price.
- Displays a ticket summary containing event details, selected seats, individual prices, and total payment.

## Class Diagram

```text
             <<interface>>
                Bookable
             + book()
             + cancel()
                  ^
                  | implements
          <<abstract>> Seat
          - seatNumber
          - type
          - price
          - status
          + getSeatNumber()
          + getType()
          + getBasePrice()
          + getStatus()
          + abstract getPrice()
          + abstract displayInfo()
          + book()
          + cancel()
             ^          ^
             |          |
       RegularSeat    VipSeat
       + getPrice()   + getPrice()
       + displayInfo()+ displayInfo()
             |          |
             +----------+

          Event
       - name
       - date
       - time
       + getName()
       + getDate()
       + getTime()

          BookingApp
       + main()
       + viewSeats()
       + bookSeats()
       + readNumber()
```

## Files and Suggested Split

| File | Role | Suggested Owner |
|---|---|---|
| Bookable.java | Interface for booking and cancellation | John Kheirby M. Villarin |
| Seat.java | Abstract parent class for seat categories | Cyrus Warner P. Silot |
| RegularSeat.java | Regular seat subclass | Cyrus Warner P. Silot |
| VipSeat.java | VIP seat subclass and additional pricing | John Kheirby M. Villarin |
| Event.java | Stores event name, date, and time | Cyrus Warner P. Silot |
| BookingApp.java | Main menu, seat viewing, booking workflow, and ticket summary | Both members |

## OOP Concepts

| Concept | Where in the Code |
|---|---|
| Classes and Objects | `Event`, `Seat`, `RegularSeat`, and `VipSeat` |
| Constructors | `Event()`, `Seat()`, `RegularSeat()`, and `VipSeat()` |
| Encapsulation | Private fields in `Seat` and `Event`, accessed through getters |
| Inheritance | `RegularSeat extends Seat` and `VipSeat extends Seat` |
| Abstraction | `abstract class Seat` with abstract `getPrice()` and `displayInfo()` methods |
| Polymorphism | `Seat[] seats` containing RegularSeat and VipSeat objects |
| Interface | `Bookable` with `book()` and `cancel()` methods |
| Method Overriding | `@Override` in the seat subclasses |
| Program Logic | Arrays, loops, conditional statements, Scanner, and input validation |

## Contributions

**Cyrus Warner P. Silot:**
- Created the abstract `Seat` class and its constructor.
- Added getters and abstract methods to the `Seat` class.
- Developed the initial `RegularSeat` subclass.
- Created the `Event` class and its constructor.
- Implemented the interactive main menu.
- Added numeric input validation.
- Refactored `BookingApp` to use the `Bookable` interface.

**John Kheirby M. Villarin:**
- Created the `Bookable` interface.
- Implemented booking and cancellation methods.
- Developed the `VipSeat` subclass and VIP price calculation.
- Implemented polymorphism in seat listing.
- Developed the multiple seat booking functionality.
- Implemented ticket summary and total price calculation.
- Refactored the booking logic and event details.
