package com.driveway.mobile.rentalapp.ui.preview

import com.driveway.mobile.rentalapp.data.network.dto.Brand
import com.driveway.mobile.rentalapp.data.network.dto.ClassDetail
import com.driveway.mobile.rentalapp.data.network.dto.ClassName
import com.driveway.mobile.rentalapp.data.network.dto.CreditCard
import com.driveway.mobile.rentalapp.data.network.dto.Customer
import com.driveway.mobile.rentalapp.data.network.dto.Model
import com.driveway.mobile.rentalapp.data.network.dto.Payment
import com.driveway.mobile.rentalapp.data.network.dto.PickupLocation
import com.driveway.mobile.rentalapp.data.network.dto.PriceCategory
import com.driveway.mobile.rentalapp.data.network.dto.Transaction
import com.driveway.mobile.rentalapp.data.network.dto.Vehicle
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object PreviewData {
    fun getSampleVehicle(): Vehicle {
        return Vehicle(
            vehicleId = 1,
            color = "Czerwony",
            engineType = "Benzyna",
            engineCapacity = 2.1,
            maxSpeed = 150,
            year = 2019,
            numberOfSeats = 5,
            locked = false,
            classDetail = ClassDetail(
                classDetailId = 11,
                className = ClassName(
                    classNameId = 3,
                    className = "Kompakt"
                ),
                model = Model(
                    modelId = 3,
                    modelName = "Focus",
                    brand = Brand(
                        brandId = 2,
                        brandName = "Ford"
                    )
                )
            ),
            priceCategory = PriceCategory(
                priceId = 1,
                className = ClassName(className = "Kompakt"),
                price = 100.0
            ),
            pickupLocation = PickupLocation(
                pickupLocationId = 1,
                street = "ul. Floriańska 102",
                city = "Kraków",
                postalCode = "31-0192",
                province = "Małopolskie",
                latitude = 50.06142,
                longitude = 19.93722
            )
        )
    }

    fun getSampleVehiclesList(): List<Vehicle> = listOf(
        getSampleVehicle(),
        getSampleVehicle().copy(
            vehicleId = 2,
            locked = false,
            classDetail = getSampleVehicle().classDetail.copy(
                model = getSampleVehicle().classDetail.model.copy(
                    modelName = "Camry",
                    brand = Brand(2, "Toyota")
                )
            ),
            priceCategory = getSampleVehicle().priceCategory.copy(price = 150.0)
        ),
        getSampleVehicle().copy(
            vehicleId = 3,
            classDetail = getSampleVehicle().classDetail.copy(
                model = getSampleVehicle().classDetail.model.copy(
                    modelName = "Camry",
                    brand = Brand(2, "Toyota")
                )
            ),
            priceCategory = getSampleVehicle().priceCategory.copy(price = 150.0)
        )
    )

    fun getSampleBrandsList(): List<Brand> = listOf(
        Brand(brandName = "Audi"),
        Brand(brandName = "BMW"),
        Brand(brandName = "Ford"),
        Brand(brandName = "Toyota"),
        Brand(brandName = "Mercedes")
    )

    fun getSampleCustomer(): Customer {
        return Customer(
            customerId = 1,
            firstName = "Jan",
            lastName = "Kowalski",
            phone = "+48600123456",
            email = "jan.kowalski@example.com",
            password = "1234",
            drivingLicense = "PKL1234567",
            dateOfBirth = "1985-03-12",
            street = "ul. Słoneczna 5",
            city = "Warszawa",
            postalCode = "00-001",
            province = "Mazowieckie"
        )
    }


    private fun getSamplePayment(): Payment {
        return Payment(
            paymentId = 1,
            paymentDate = "2025-07-16",
            paymentAmount = 1000.0,
            creditCards = getSampleCreditCard()
        )
    }

    private fun getSamplePaymentList(): List<Payment> {
        val formatter = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())

        val payment1 = getSamplePayment()

        val payment2 = payment1.copy(
            paymentId = 2,
            paymentDate = "2025-07-16",
            paymentAmount = 1000.0,
            creditCards = CreditCard(
                cardId = 2,
                lastFourDigits = "2222",
                cardType = "Mastercard",
                expiryDate = formatter.parse("2027-05-31") ?: Date(),
                customer = getSampleCustomer()
            )
        )

        return listOf(payment1, payment2)
    }


    fun getSampleTransaction(): Transaction {
        return Transaction(
            transactionId = 1,
            pickupDate = Date(System.currentTimeMillis() - 50 * 60 * 60 * 1000),
            returnDate = Date(System.currentTimeMillis() - 38 * 60 * 60 * 1000),
            status = "Oczekująca",
            actualPrice = 100.0,
            customer = getSampleCustomer(),
            vehicle = getSampleVehicle(),
            payments = getSamplePaymentList(),
            reservationExpiresAt = Date(System.currentTimeMillis() - 38 * 60 * 60 * 1000)
        )
    }

    fun getSampleTransactionList(): List<Transaction> = listOf(
        getSampleTransaction(),
        getSampleTransaction().copy(
            transactionId = 2,
            pickupDate = Date(System.currentTimeMillis() - 20 * 60 * 60 * 1000),
            returnDate = null,
            status = "Oczekująca",
            actualPrice = 120.0,
            customer = getSampleCustomer(),
            vehicle = getSampleVehicle(),
            payments = getSamplePaymentList()
        )
    )

    fun getSampleCreditCard(): CreditCard {
        val formatter = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())

        return CreditCard(
            cardId = 1,
            customer = getSampleCustomer(),
            lastFourDigits = "1234",
            cardType = "Visa",
            expiryDate = formatter.parse("2027-12-31") ?: Date()
        )
    }

    fun getSampleCreditCardList(): List<CreditCard> {
        val formatter = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())

        return listOf(
            getSampleCreditCard(),
            getSampleCreditCard().copy(
                cardId = 2,
                customer = getSampleCustomer(),
                lastFourDigits = "5678",
                cardType = "Mastercard",
                expiryDate = formatter.parse("2025-09-30") ?: Date()
            ),
            getSampleCreditCard().copy(
                cardId = 3,
                customer = getSampleCustomer(),
                lastFourDigits = "1111",
                cardType = "american express",
                expiryDate = formatter.parse("2025-10-31") ?: Date()
            )
        )
    }

    fun getSamplePickupLocation(): PickupLocation {
        return PickupLocation(
            pickupLocationId = 1,
            street = "ul. Grodzka 15",
            city = "Kraków",
            postalCode = "31-001",
            province = "Małopolskie",
            latitude = 50.0647,
            longitude = 19.9450
        )
    }

    fun getSamplePickupLocationList(): List<PickupLocation> = listOf(
        getSamplePickupLocation(),
        getSamplePickupLocation().copy(
            pickupLocationId = 2,
            street = "ul. Floriańska 21",
            city = "Kraków",
            postalCode = "31-019",
            province = "Małopolskie",
            latitude = 50.0653,
            longitude = 19.9406
        ),
        getSamplePickupLocation().copy(
            pickupLocationId = 1,
            street = "ul. Zwierzyniecka 30",
            city = "Kraków",
            postalCode = "31-105",
            province = "Małopolskie",
            latitude = 50.0546,
            longitude = 19.9335
        )
    )
}