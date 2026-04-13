VEHICLE_RATES = {
    "Economy": 10,
    "Premium": 18,
    "SUV": 25
}

SURGE_MULTIPLIER = 1.5
SURGE_RANGE = range(17,21)


def calculate_fare(km, vehicle_type, hour):

    lookup = {k.lower(): k for k in VEHICLE_RATES}

    if vehicle_type not in lookup:
        raise ValueError(f"Service Not Available: '{vehicle_type}'")
    
    base_rate = VEHICLE_RATES[lookup[vehicle_type]]
    subtotal = base_rate * km

    if hour in SURGE_RANGE:
        final_price = subtotal * SURGE_MULTIPLIER
    else:
        final_price = subtotal

    return round(final_price, 2)


def generate_receipt(km, vehicle, hour, fare):
    surge = hour in SURGE_RANGE
    print("\n" + "="*30)
    print("       CITYCAB RECEIPT       ")
    print("="*30)
    print(f"  Distance        : {km} km")
    # print(f"  Vehicle Type    : {vehicle.upper() if vehicle == 'Suv' or 'suv' or 'SUV' else vehicle.capitalize()}")
    print(f"  Vehicle Type    : {vehicle.upper() if vehicle == 'suv' else vehicle.capitalize()}")
    print(f"  Hour of the Day : {hour}:00 hrs")
    print(f"  Surge Pricing   : {'Yes (1.5x)' if surge else 'No'}")
    print("="*30)
    print(f"  Total Fare      : ${fare}")
    print("="*30 + "\n")
    print("Thank you for choosing CityCab! Have a safe trip    \n")


def main():
    print("\n******** Welcome to CityCab ********\n")
    try:
        distance_input = float(input("Enter distance to be traveled (in km): "))
        if distance_input <= 0:
            raise ValueError("Distance cannot be Negative or Zero")
        
        vehicle_input = input(f"Enter vehicle type {list(VEHICLE_RATES.keys())}: ").strip().lower()

        hour_input = int(input("Enter hour of the day (0 - 23): "))
        if hour_input < 0 or hour_input > 23:
            raise ValueError("Hour must be between 0 and 23")

        total_fare = calculate_fare(distance_input, vehicle_input, hour_input)

        generate_receipt(distance_input, vehicle_input, hour_input, total_fare)

    except ValueError as e:
        print(f"\n Entry Error: {e}\n")

    except Exception as e:
        print(f"\n An unexpected error occurred: {e}\n")


if __name__ == "__main__":
    main()


