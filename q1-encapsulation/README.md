 STUDENT NAME: RAHEEM NORTEI ADOM
 STUDENT ID: 22445246
 QUESTION NUMBER: 1

Explanation:
**Why does the class have no setBalance() and no getPin()?**

The class does not provide `setBalance()` because the balance should only change through controlled operations such as deposits, withdrawals and transfers. This ensures that the rules governing the wallet are enforced.

There is no `getPin()` because the PIN is confidential and should not be exposed outside the wallet class.

**What could go wrong if balance were public?**

If balance were public, other classes could change it directly without following the wallet's validation rules. This could lead to incorrect balances, unauthorised changes and inconsistent transaction records.