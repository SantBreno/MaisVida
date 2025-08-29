package com.devsant.maisvida.viewmodel


import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.devsant.maisvida.model.BloodCenter
import com.devsant.maisvida.model.Campaign
import com.devsant.maisvida.model.Donor
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import java.util.UUID

class DonorViewModel: ViewModel() {
    val name = mutableStateOf("")
    val identification = mutableStateOf("")
    val bloodType = mutableStateOf("")
    val bloodTypeExpanded = mutableStateOf(false)
    val birthDate = mutableStateOf("")
    val lastDonation = mutableStateOf("")

    val currentUser = mutableStateOf<Donor?>(null)

    val nearbyBloodCenters = listOf(
        BloodCenter(
            id = "1",
            name = "Hemocentro São Paulo",
            address = "Av. Paulista, 123",
            distance = "2.5km",
            rating = 4.5f,
            openHours = "09:00 - 18:00",
            phone = "(11) 1234-5678"
        ),
        BloodCenter(
            id = "2",
            name = "Hospital Albert Einstein",
            address = "Av. Albert Einstein, 627",
            distance = "3.2 km",
            rating = 4.9f,
            openHours = "07:00 - 16:00",
            phone = "(11) 9876-5432"
        )
    )

    val activeCampaigns = listOf(
        Campaign(
            id = "1",
            title = "Campanha de Sangue",
            description = "Doe sangue hoje!",
            bloodCenter = "Hemocentro São Paulo",
            date = "2023-11-15",
            urgent = true
        )
    )

    fun registerUser() {
        if (isFormValid()) {
            val newUser = Donor(
                id = UUID.randomUUID().toString(),
                name = name.value,
                identification = identification.value,
                bloodType = bloodType.value,
                birthDate = birthDate.value,
                lastDonation = lastDonation.value,
                canDonate = checkEligibility(lastDonation.value),
                donationCount = if (lastDonation.value.isNotBlank()) 1 else 0
            )

            currentUser.value = newUser
            resetForm()
        }
    }


    public fun isFormValid(): Boolean {
    return name.value.isNotBlank() &&
            identification.value.length == 11 &&
            bloodType.value.isNotBlank() &&
            birthDate.value.isNotBlank()
    }

    fun checkEligibility(lastDonation: String): Boolean {
        if (lastDonation.isBlank()) return true // Never donated before

        try {
            val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
            val lastDonationDate = dateFormat.parse(lastDonation)
            val today = Calendar.getInstance().time

            // Calculate difference in days
            val diff = today.time - (lastDonationDate?.time ?: return false)
            val daysSinceLastDonation = diff / (1000 * 60 * 60 * 24)

            // Men can donate every 60 days, women every 90 days
            // Using 60 days as default since we don't have gender info
            return daysSinceLastDonation >= 60
        } catch (e: Exception) {
            return false
        }
    }

    fun updateLastDonation(date: String) {
        currentUser.value?.let { user ->
            val updatedUser = user.copy(
                lastDonation = date,
                canDonate = false,
                donationCount = user.donationCount + 1
            )
            currentUser.value = updatedUser
        }
    }

    private fun resetForm() {
        name.value = ""
        identification.value = ""
        bloodType.value = ""
        lastDonation.value = ""
        birthDate.value = ""
        bloodTypeExpanded.value = false
    }
}