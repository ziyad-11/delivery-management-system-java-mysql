# Delivery Management System — Test Cases

| Test | Input | Expected Result |
|---|---|---|
| Normal delivery | 2 customers, 1 driver; orders `1 5`, `6 3` | Both orders assigned to D1 |
| Driver busy | 3 customers, 1 driver; orders `1 10`, `2 5`, `3 4` | First assigned; next two rejected |
| Multiple drivers | 5 customers, 2 drivers | Orders assigned based on driver availability |
| Invalid customer count | Enter `0` customers | Program displays a validation message |
| Invalid travel time | Enter travel time `0` | Program rejects the input |
| Database integration | Run the program with valid MySQL credentials | Delivery records saved in `delivery_db.deliveries` |

## Notes
- Orders must be entered in chronological order.
- Completion time is calculated as order time plus travel time.
- The database stores assigned and rejected orders.
- The application currently replaces previous simulation records when a new run is saved.