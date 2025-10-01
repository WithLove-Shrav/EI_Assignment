# Adapter Pattern - Payment Gateway Integration

## Overview
This project demonstrates the Adapter structural design pattern by integrating multiple payment gateways (e.g., PayPal, Stripe, Razorpay) into a unified interface for an e-commerce application.

## Sample Input/Output
```
Select Payment Gateway:
1. PayPal
2. Stripe
3. Razorpay
Enter choice: 2
Enter amount: 500
Payment of $500 processed via Stripe.
```

## Code Walkthrough
- Each payment gateway has its own adapter implementing a common interface.
- The main program dynamically selects and uses the appropriate adapter.
- Robust logging, exception handling, and input validation are implemented throughout.

## How to Run
Compile and run `Main.java` in this folder. Follow the prompts to process payments using different gateways.
