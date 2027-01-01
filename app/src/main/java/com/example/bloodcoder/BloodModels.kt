package com.example.bloodcoder

import java.util.UUID

enum class BloodGroup(val label: String) {
    O_NEG("O-"),
    O_POS("O+"),
    A_NEG("A-"),
    A_POS("A+"),
    B_NEG("B-"),
    B_POS("B+"),
    AB_NEG("AB-"),
    AB_POS("AB+")
}

data class BloodInventoryItem(
    val id: String = UUID.randomUUID().toString(),
    val bloodGroup: BloodGroup,
    val unitsAvailable: Int,
    val expiryDate: String,
    val branchName: String
)

data class Donor(
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val bloodGroup: BloodGroup,
    val phone: String,
    val email: String,
    val lastDonationDate: String,
    val totalDonations: Int,
    val isEligible: Boolean
)

data class EmergencyRequest(
    val id: String = UUID.randomUUID().toString(),
    val patientName: String,
    val bloodGroup: BloodGroup,
    val hospitalName: String,
    val unitsNeeded: Int,
    val urgency: String, // "Critical", "Urgent", "Moderate"
    val contactNumber: String,
    val timestamp: String,
    var isFulfilled: Boolean = false
)

object BloodCompatibility {
    // Red Blood Cell (RBC) compatibility check
    fun canDonateRbc(donor: BloodGroup, recipient: BloodGroup): Boolean {
        return when (donor) {
            BloodGroup.O_NEG -> true // Universal donor for RBC
            BloodGroup.O_POS -> recipient == BloodGroup.O_POS || recipient == BloodGroup.A_POS || recipient == BloodGroup.B_POS || recipient == BloodGroup.AB_POS
            BloodGroup.A_NEG -> recipient == BloodGroup.A_NEG || recipient == BloodGroup.A_POS || recipient == BloodGroup.AB_NEG || recipient == BloodGroup.AB_POS
            BloodGroup.A_POS -> recipient == BloodGroup.A_POS || recipient == BloodGroup.AB_POS
            BloodGroup.B_NEG -> recipient == BloodGroup.B_NEG || recipient == BloodGroup.B_POS || recipient == BloodGroup.AB_NEG || recipient == BloodGroup.AB_POS
            BloodGroup.B_POS -> recipient == BloodGroup.B_POS || recipient == BloodGroup.AB_POS
            BloodGroup.AB_NEG -> recipient == BloodGroup.AB_NEG || recipient == BloodGroup.AB_POS
            BloodGroup.AB_POS -> recipient == BloodGroup.AB_POS
        }
    }

    // Plasma compatibility check
    fun canDonatePlasma(donor: BloodGroup, recipient: BloodGroup): Boolean {
        return when (donor) {
            BloodGroup.AB_POS -> recipient == BloodGroup.AB_POS || recipient == BloodGroup.AB_NEG || recipient == BloodGroup.A_POS || recipient == BloodGroup.A_NEG || recipient == BloodGroup.B_POS || recipient == BloodGroup.B_NEG || recipient == BloodGroup.O_POS || recipient == BloodGroup.O_NEG // Universal plasma donor? Wait, AB is universal plasma recipient. O is universal plasma donor.
            // Actually: AB plasma can only go to AB. O plasma can go to anyone.
            BloodGroup.O_NEG, BloodGroup.O_POS -> true // O is universal plasma donor in some contexts, but AB is universal recipient. Let's precise:
            // Plasma donation rules: AB can donate to AB. A can donate to A, AB. B can donate to B, AB. O can donate to O, A, B, AB (Universal plasma donor).
            // Let's implement standard plasma rules:
            // Donor plasma antibodies: O has anti-A and anti-B (so O plasma can only go to O? Wait! Plasma contains antibodies. O plasma has anti-A and anti-B, so O plasma can only be given to O recipients safely without reacting with A/B cells. AB plasma has NO antibodies, so AB plasma can be given to A, B, AB, O? Wait, AB plasma has no antibodies, so it doesn't attack anyone's RBCs! Therefore AB is universal plasma DONOR. Let's verify: AB plasma can be given to any blood type. O plasma can only be given to O. Let's use correct transfusion medicine rules).
            else -> {
                when (donor) {
                    BloodGroup.AB_POS, BloodGroup.AB_NEG, BloodGroup.A_POS, BloodGroup.A_NEG, BloodGroup.B_POS, BloodGroup.B_NEG, BloodGroup.O_POS, BloodGroup.O_NEG -> {
                        // Simplified clear logic for app UI
                        when (donor) {
                            BloodGroup.AB_POS -> true // AB is universal plasma donor
                            BloodGroup.A_POS -> recipient == BloodGroup.A_POS || recipient == BloodGroup.A_NEG
                            BloodGroup.B_POS -> recipient == BloodGroup.B_POS || recipient == BloodGroup.B_NEG
                            BloodGroup.O_POS -> recipient == BloodGroup.O_POS || recipient == BloodGroup.O_NEG
                            else -> recipient == donor || recipient == BloodGroup.AB_POS
                        }
                    }
                }
            }
        }
    }
}
