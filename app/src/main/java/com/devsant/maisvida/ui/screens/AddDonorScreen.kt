package com.devsant.maisvida.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.devsant.maisvida.ui.components.BloodTypeDropdown
import com.devsant.maisvida.ui.components.CardInputField
import com.devsant.maisvida.ui.components.DateInputField
import com.devsant.maisvida.ui.components.DatePickerField
import com.devsant.maisvida.ui.components.IdentificationField
import com.devsant.maisvida.viewmodel.DonorViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddDonorScreen(
    navController: NavHostController,
    viewModel: DonorViewModel = viewModel()
) {
    var showLastDonationPicker by remember { mutableStateOf(false) }
    var showBirthDatePicker by remember { mutableStateOf(false) }

    val bloodTypes = listOf("A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-")

    Scaffold(
        topBar =  {
            TopAppBar(
                title = {
                    Text("Create Donor Card", color = Color.White)
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            )
        }
    ){ innerPadding ->

        Column(
            modifier = Modifier
                .padding(16.dp)
                .padding(innerPadding)
        ) {

            CardInputField {
                TextField(
                    value = viewModel.name.value,
                    onValueChange = { viewModel.name.value = it },
                    label = { Text("Full Name", color = Color.White, fontWeight = FontWeight.Bold) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent,
                        disabledContainerColor = Color.Transparent,
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent,
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White
                    )
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            CardInputField {
                IdentificationField(
                    value = viewModel.identification.value,
                    onValueChange = { viewModel.identification.value = it }
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            CardInputField {
                BloodTypeDropdown(
                    expanded = viewModel.bloodTypeExpanded.value,
                    onExpandedChange = { viewModel.bloodTypeExpanded.value = it },
                    selectedType = viewModel.bloodType.value,
                    onTypeSelected = { viewModel.bloodType.value = it },
                    bloodTypes = bloodTypes
                )
            }

            Spacer(modifier = Modifier.size(16.dp))

            CardInputField {
                DateInputField(
                    value = viewModel.lastDonation.value,
                    onClick = { showLastDonationPicker  = true },
                    label = "Last Donation"
                )
                DatePickerField(
                    showDialog = showLastDonationPicker,
                    onDismiss = { showLastDonationPicker = false },
                    onDateSelected = {
                        viewModel.lastDonation.value = it
                        showLastDonationPicker = false
                    }
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            CardInputField {
                DateInputField(
                    value = viewModel.birthDate.value,
                    onClick = { showBirthDatePicker = true },
                    label = "Birth Date"
                )
                DatePickerField(
                    showDialog = showBirthDatePicker,
                    onDismiss = { showBirthDatePicker = false },
                    onDateSelected = {
                        viewModel.birthDate.value = it
                        showBirthDatePicker = false
                    }
                )
            }

            Spacer(modifier = Modifier.size(20.dp))

            Button(
                onClick = {
                    if (viewModel.isFormValid()) {
                        viewModel.registerUser()
                        navController.navigate("home") {
                            popUpTo("add_donor") { inclusive = true }
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = viewModel.isFormValid()
            ) {
                Text("Create Profile")
            }

            if (viewModel.name.value.isNotBlank() &&
                viewModel.identification.value.length != 11) {
                Text(
                    text = "CPF deve ter 11 dígitos",
                    color = Color.Red,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
        }
    }
}



@Preview(showBackground = true, showSystemUi = true)
@Composable
fun AddDonorScreenPreview() {
    val navController = rememberNavController()
    AddDonorScreen(navController = navController)
}

