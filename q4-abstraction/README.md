STUDENT NAME: RAHEEM NORTEI ADOM
STUDENT ID: 22445246
QUESTION NUMBER: 4

**Attempt to instantiate Notification**

Compiler error:

'Notification' is abstract; cannot be instantiated

**Explanation**

`Notification` is an abstract class. Abstract classes cannot be instantiated directly. They provide a common structure and define abstract methods that their subclasses must implement.

`Schedulable` is an interface because it defines a capability that different notification classes can implement. Classes that implement it provide their own scheduling behaviour.