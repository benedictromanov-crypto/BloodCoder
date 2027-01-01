package com.example.bloodcoder

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class BloodViewModel : ViewModel() {

    private val _inventory = MutableStateFlow(
        listOf(
            BloodInventoryItem(bloodGroup = BloodGroup.O_NEG, unitsAvailable = 14, expiryDate = "2026-04-15", branchName = "Central Blood Bank"),
            BloodInventoryItem(bloodGroup = BloodGroup.O_POS, unitsAvailable = 45, expiryDate = "2026-04-20", branchName = "Central Blood Bank"),
            BloodInventoryItem(bloodGroup = BloodGroup.A_POS, unitsAvailable = 38, expiryDate = "2026-04-18", branchName = "City General Hospital"),
            BloodInventoryItem(bloodGroup = BloodGroup.A_NEG, unitsAvailable = 8, expiryDate = "2026-04-10", branchName = "City General Hospital"),
            BloodInventoryItem(bloodGroup = BloodGroup.B_POS, unitsAvailable = 22, expiryDate = "2026-04-25", branchName = "St. Jude Medical Center"),
            BloodInventoryItem(bloodGroup = BloodGroup.B_NEG, unitsAvailable = 5, expiryDate = "2026-04-12", branchName = "St. Jude Medical Center"),
            BloodInventoryItem(bloodGroup = BloodGroup.AB_POS, unitsAvailable = 12, expiryDate = "2026-04-28", branchName = "University Hospital"),
            BloodInventoryItem(bloodGroup = BloodGroup.AB_NEG, unitsAvailable = 3, expiryDate = "2026-04-08", branchName = "University Hospital")
        )
    )
    val inventory: StateFlow<List<BloodInventoryItem>> = _inventory.asStateFlow()

    private val _donors = MutableStateFlow(
        listOf(
            Donor(name = "Alice Smith", bloodGroup = BloodGroup.O_POS, phone = "+1 (555) 019-2834", email = "alice@example.com", lastDonationDate = "2025-11-10", totalDonations = 6, isEligible = true),
            Donor(name = "Bob Johnson", bloodGroup = BloodGroup.O_NEG, phone = "+1 (555) 432-8765", email = "bob@example.com", lastDonationDate = "2026-01-15", totalDonations = 3, isEligible = false),
            Donor(name = "Carol Davis", bloodGroup = BloodGroup.A_POS, phone = "+1 (555) 789-0123", email = "carol@example.com", lastDonationDate = "2025-08-20", totalDonations = 12, isEligible = true),
            Donor(name = "David Miller", bloodGroup = BloodGroup.AB_POS, phone = "+1 (555) 345-6789", email = "david@example.com", lastDonationDate = "2025-12-05", totalDonations = 2, isEligible = true)
        )
    )
    val donors: StateFlow<List<Donor>> = _donors.asStateFlow()

    private val _requests = MutableStateFlow(
        listOf(
            EmergencyRequest(patientName = "John Doe", bloodGroup = BloodGroup.O_NEG, hospitalName = "City General Hospital", unitsNeeded = 3, urgency = "Critical", contactNumber = "+1 (555) 911-2233", timestamp = "Today, 14:32", isFulfilled = false),
            EmergencyRequest(patientName = "Emily Watson", bloodGroup = BloodGroup.A_POS, hospitalName = "St. Jude Medical Center", unitsNeeded = 2, urgency = "Urgent", contactNumber = "+1 (555) 444-5566", timestamp = "Today, 11:15", isFulfilled = false),
            EmergencyRequest(patientName = "Michael Brown", bloodGroup = BloodGroup.B_NEG, hospitalName = "University Hospital", unitsNeeded = 1, urgency = "Moderate", contactNumber = "+1 (555) 777-8899", timestamp = "Yesterday", isFulfilled = true)
        )
    )
    val requests: StateFlow<List<EmergencyRequest>> = _requests.asStateFlow()

    fun addInventoryItem(item: BloodInventoryItem) {
        _inventory.update { current -> listOf(item) + current }
    }

    fun addDonor(donor: Donor) {
        _donors.update { current -> listOf(donor) + current }
    }

    fun addRequest(request: EmergencyRequest) {
        _requests.update { current -> listOf(request) + current }
    }

    fun toggleRequestFulfilled(requestId: String) {
        _requests.update { list ->
            list.map { if (it.id == requestId) it.copy(isFulfilled = !it.isFulfilled) else it }
        }
    }
}
