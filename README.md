# DCIT 201 – Assignment 1 (Java OOP)

**Full name:** Christine Agyeiwaa Opare  
**Student ID:** 22461977  
**Public repository:** <https://github.com/Christine419/dcit201-assignment1-java-22461977>

## Requirements

- Java 16 or later is required because Question 3 and Question 4 use pattern matching with `instanceof`.
- There are no package statements.
- Compile and run each question from inside its own folder.
- `.gitignore` excludes compiled `.class` files.

## Question 1 – Encapsulation: Mobile Money Wallet

### Run Question 1

```bash
cd q1-encapsulation
javac *.java
java WalletTest
```

### Sample output (Question 1)

```text
Valid deposit: true
Invalid deposit: false
Wrong PIN withdrawal: false
Successful withdrawal: true
Transfer to Kojo: true
Withdrawal larger than balance: false
Kojo withdraws more than balance: false
Withdrawal breaking daily limit: false
Transfer to null: false
Transfer to same wallet: false
Change PIN with wrong old PIN: false
Change PIN to invalid PIN: false
Change PIN: true
Use new PIN successfully: true
Invalid phone number caught: Phone number must be 10 digits and start with 0.
Invalid PIN caught: PIN must contain exactly 4 digits.

Final wallets:
Ama Mensah (024****567): GHS 4400.00
Kojo Boateng (055****543): GHS 500.00
Ama transactions: 4
Kojo transactions: 1
```

### README: Encapsulation Notes

There is no `setBalance()` because outside code should not be allowed to change the wallet balance directly. Deposits, withdrawals and transfers must pass through methods that check the rules and update the transaction records. There is no `getPin()` because the PIN is secret and should not be exposed to other classes. If balance were public, any code could change it to an incorrect value, bypass the daily withdrawal limit, or add money without a valid transaction.

## Question 2 – Inheritance: Transport Fares

### Run Question 2

```bash
cd q2-inheritance
javac *.java
java VehicleTest
```

### Sample output (Question 2)

```text
Reg: GR-1234-24 | Capacity: 15 | Route: Legon - Madina
20 km fare: GHS 21.00

Reg: GR-5678-24 | Capacity: 4 | A/C: Yes
20 km fare: GHS 60.00

Reg: AS-2468-24 | Capacity: 45 | Company: STC
20 km fare: GHS 70.00

Reg: BA-1357-24 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes
20 km fare: GHS 135.00
```

### Class hierarchy

```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

### README: final method experiment

I added this method to `Taxi`:

```java
@Override
public String getRegistrationNumber() { return "x"; }
```

The compiler reported:

```text
Taxi.java:4: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() { return "x"; }
                  ^
  overridden method is final
1 error
```

`getRegistrationNumber()` is declared `final` in `Vehicle`, so no subclass can override it. This keeps the way a registration number is returned the same for every vehicle. I removed the method afterwards.

## Question 3 – Polymorphism: Staff Payroll

### Run Question 3

```bash
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Sample output (Question 3)

```text
ID: EMP001 | Name: Ama Mensah | Role: Salaried | Pay: GHS 5000.00
ID: EMP002 | Name: Kojo Asare | Role: Hourly | Pay: GHS 4375.00
ID: EMP003 | Name: Abena Owusu | Role: Commission | Pay: GHS 2500.00
ID: INT001 | Name: Yaw Boateng | Role: Intern | Pay: GHS 1200.00

Total payroll: GHS 13075.00
10% bonus for Ama Mensah: GHS 500.00
15% bonus for Ama Mensah: GHS 750.00

Employee descriptions:
Ama Mensah is on a fixed amount.
Kojo Asare worked 170.0 hours.
Abena Owusu made sales of GHS 10000.00.
Yaw Boateng is on a fixed amount.
```

### README: Polymorphism Notes

**Compile-time polymorphism** is shown by the two overloaded `calculateBonus()` methods. The compiler chooses the method based on whether it receives one argument or two arguments.

**Run-time polymorphism** is shown when overridden methods such as `calculatePay()` and `getRole()` are called through an `Employee` reference. The actual object determines which subclass implementation runs.

Each employee prints the correct role even though the array type is `Employee[]` because every array element refers to an actual object. Java uses the object's run-time class to select the overridden `getRole()` and `calculatePay()` methods. The `toString()` method calls those methods instead of directly reading the parent class's salary field.

## Question 4 – Abstraction: Student Notification Service

### Run Question 4

```bash
cd q4-abstraction
javac *.java
java NotificationTest
```

### Sample output (Question 4)

```text
Sending notifications:
SENT via SMS to 0241234567 | Message: Your registration has been con... | Cost: GHS 0.05
SENT via Email to student@example.com | Message: Your assignment feedback is no... | Cost: GHS 0.00
SENT via Push notification to tok_1234567890 | Message: You have a new notification. | Cost: GHS 0.00
FAILED: Invalid recipient for SMS.
SENT via SMS to 0559876543 | Message: This is a long SMS message. Th... | Cost: GHS 0.10

Total cost of valid notifications: GHS 0.15

Scheduling valid schedulable notifications:
SMS to 0241234567 scheduled for 2027-01-05 09:00
Email to student@example.com scheduled for 2027-01-05 09:00
SMS to 0559876543 scheduled for 2027-01-05 09:00
```

### README: Abstraction Notes

I added this line to `main`:

```java
Notification n = new Notification("a", "b");
```

The compiler reported:

```text
NotificationTest.java:5: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("a", "b");
                         ^
1 error
```

An abstract class is incomplete: `getChannel()`, `isValidRecipient()` and `getCost()` have no body in `Notification`, so Java does not allow an object of it. I removed the line afterwards.

`Notification` is an abstract class because it provides shared recipient and message data, shared getters, and the common `send()` method, while requiring each notification type to implement its own channel, recipient validation and cost.

`Schedulable` is an interface because it describes an ability that different notification classes can provide. SMS and email implement scheduling, but push notifications do not. An interface allows a class to promise that it supports a behaviour without forcing every notification type to support it.

## AI tool declaration

I used ChatGPT to understand the assignment requirements.