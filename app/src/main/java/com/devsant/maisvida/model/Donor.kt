package com.devsant.maisvida.model

data class Donor(
    val id: String = "", // Can use a unique identifier for each donor
    val name: String = "",
    val identification: String,
    val email: String = "",
    val bloodType: String = "",
    val birthDate: String = "",
    val lastDonation: String = "",
    val canDonate: Boolean = false,
    val donationCount: Int = 0,
    val nextEligibleDate: String = "",
)

data class DonationHistory(
    val date: String,
    val location: String,
    val bloodCenter: String
)

data class BloodCenter(
    val id: String,
    val name: String,
    val address: String,
    val distance: String, // 2.5km
    val rating: Float,
    val openHours: String,
    val phone: String
)

data class Campaign(
    val id: String,
    val title: String,
    val description: String,
    val bloodCenter: String,
    val date: String,
    val urgent: Boolean = false
)