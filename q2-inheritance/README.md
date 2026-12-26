STUDENT NAME: RAHEEM NORTEI ADOM
STUDENT ID: 22445246
QUESTION NUMBER: 2

**Vehicle class hierarchy**

```text
Vehicle
  |
  |--- Trotro
  |
  |--- Taxi
  |
  |--- IntercityBus
          |
          |--- VipBus
```

**Attempt to override getRegistrationNumber() in Taxi**

Compiler error:

'getRegistrationNumber()' cannot override 'getRegistrationNumber()' in 'Vehicle'; overridden method is final.

**Explanation**

The `getRegistrationNumber()` method in `Vehicle` is declared `final`. A final method cannot be overridden by a subclass. Therefore, `Taxi` cannot provide another implementation of that method.