STUDENT NAME: RAHEEM NORTEI ADOM
STUDENT ID: 22445246
QUESTION NUMBER: 3

**Compile-time polymorphism**

Compile-time polymorphism is demonstrated through method overloading in the `Payroll` class. The two `calculateBonus()` methods have different parameter lists, allowing Java to select the appropriate method based on the arguments supplied.

**Runtime polymorphism**

Runtime polymorphism is demonstrated through method overriding in the employee subclasses. Different employee types provide their own implementations of methods such as `calculatePay()` and `getRole()`.

**Why does each employee display the correct role even though the array type is Employee[]?**

Although the array is declared as `Employee[]`, it contains objects of different subclasses. Java uses the actual object's type at runtime to determine which overridden method to execute. Therefore, each employee displays the correct role and calculates pay according to its own class.

