# Pharmacy Medication Processing System

## Project Overview
A Java-based pharmacy medication processing system that manages medicine inventory with two categories: Prescription medicines and Over-The-Counter (OTC) medicines. The system handles adding medicines, searching, selling, restocking, and tracking inventory levels.

## Features
- **Multiple Medicine Types**: Support for Prescription and Over-The-Counter medicines
- **Inventory Management**: Add, search, sell, and restock medicines
- **Search Functionality**: Search by medicine name or composition
- **Price Management**: Adjust prices with percentage-based changes
- **Stock Tracking**: Monitor quantities for different medicine categories
- **Duplicate Prevention**: Prevents adding duplicate medicines (same name and dose)

## Class Structure

### Core Classes

- **Medicine** (Parent): Base class for all medicines
  - Attributes: Name, composition, dose, price, quantity
  - Validates dose (minimum 1000mg) and price (minimum $10)
  - Implements equality check based on name and dose

- **Prescription** (Child of Medicine): Prescription-only medicines
  - Additional attribute: Doctor specialization required
  - Requires doctor authorization for dispensing

- **OverTheCounter** (Child of Medicine): OTC medicines
  - Additional attribute: Minimum age requirement (default: 18)
  - No prescription needed

- **Pharmacy**: Main management class
  - Manages medicine inventory (max 100 medicines)
  - Tracks prescription and OTC quantities separately
  - Handles all pharmacy operations

## Requirements
- Java 8 or higher
- No external dependencies required
