# SnagBag

SnagBag is an application where bakeries, restaurants and cafes sell their unsold food as "surprise bags" at a lower price. Customers reserve a bag, pick it up in a given time interval and pay at pickup.

# I. Business requirements

1. A partner store can register with a name, address, unique email and opening hours.
2. A customer can register with a name, unique email and phone number.
3. A store can publish surprise bags with an original price, a discounted price, a stock and a pickup interval. A bag can be updated or deleted only if it has no reservations.
4. Customers can see only the bags that are in stock and whose pickup interval has not ended.
5. A customer whose account is not blocked can reserve an available bag. One reservation is for one bag.
6. When a reservation is created, the stock decreases by one and a unique pickup code is generated.
7. A customer can cancel a reservation before the pickup interval starts. The stock increases by one.
8. A bag can be picked up only with a valid code, during the pickup interval. A code can be used once.
9. A reservation that is not picked up until the end of the interval expires and the customer receives a penalty.
10. A penalty is active for 30 days. A customer with 3 active penalties cannot make new reservations.

# II. MVP features

## 1. Store and customer registration

Stores and customers create their accounts.

- Required fields must be filled in and the email must have a valid format.
- Two stores, or two customers, cannot use the same email.

## 2. Surprise bag management

A store publishes, updates and deletes bags. Customers see the list of available bags.

- The discounted price must be lower than the original price.
- The pickup interval must end after it starts and must not be in the past.
- The stock cannot be negative.
- Update and delete are rejected if the bag does not exist or has reservations.

## 3. Reservation and cancellation

A customer reserves a bag and receives a pickup code. The reservation can be cancelled.

- The reservation is rejected if the bag is out of stock, the interval has ended or the customer is blocked.
- Cancellation is rejected after the pickup interval has started.

## 4. Pickup

The store enters the code received from the customer. The reservation becomes `COMPLETED`.

- Unknown, used or cancelled codes are rejected.
- A code cannot be used outside the pickup interval.

## 5. Expiration and penalties

A scheduled task marks the reservations that were not picked up as `EXPIRED` and adds a penalty for each one. It can also be started manually, for testing.

- A reservation is penalized only once.
- A customer can see their penalties and account status.

# III. Data model

![Database diagram](er-diagram.png)

Entities: `PartnerStore`, `SurpriseBag`, `Customer`, `Reservation`, `PickupCode`, `Penalty`.

| Relation | Type |
|---|---|
| `PartnerStore` - `SurpriseBag` | 1:N |
| `Customer` - `Reservation` | 1:N |
| `SurpriseBag` - `Reservation` | 1:N |
| `Reservation` - `PickupCode` | 1:1 |
| `Customer` - `Penalty` | 1:N |

Reservation statuses: `ACTIVE`, `COMPLETED`, `CANCELLED`, `EXPIRED`.
