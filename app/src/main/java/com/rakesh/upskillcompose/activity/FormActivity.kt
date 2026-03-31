package com.rakesh.upskillcompose.activity

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.rakesh.upskillcompose.ui.theme.UpSkillComposeTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.google.gson.Gson
import com.rakesh.upskillcompose.R
import com.rakesh.upskillcompose.screens.CustomDialog
import com.rakesh.upskillcompose.screens.ImagePickerDialog
import com.rakesh.upskillcompose.screens.InputDialog
import com.rakesh.upskillcompose.screens.SpinnerComponent
import com.rakesh.upskillcompose.screens.datePickerDialog
import com.rakesh.upskillcompose.model.User
import com.rakesh.upskillcompose.viewModel.UserViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class FormActivity : ComponentActivity() {
    private val viewModel: UserViewModel by viewModels()
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UpSkillComposeTheme {
                var expended by remember { mutableStateOf(false) }
                var showDialog by remember { mutableStateOf(false) }
                var userList: MutableList<User> = mutableListOf()

                Scaffold(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(colorResource(R.color.light_black)),
                    topBar = {
                        TopAppBar(
                            title = {
                                Text("Form page", color = Color.White)
                            },
                            actions = {
                                IconButton(
                                    onClick = { expended = true }
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.MoreVert,
                                        contentDescription = "Menu"
                                    )
                                }

                                DropdownMenu(
                                    expanded = expended,
                                    onDismissRequest = { expended = false }
                                ) {
                                    DropdownMenuItem(
                                        text = {
                                            Text("Show Custom Input Dialog", color = Color.White)
                                        },
                                        onClick = {
                                            expended = false
                                            showDialog = true
                                        }
                                    )
                                    DropdownMenuItem(
                                        text = {
                                            Text("User List", color = Color.White)
                                        },
                                        onClick = {
                                            expended = false
                                            val gson = Gson()

                                            val jsonUserList = gson.toJson(userList)
                                            val intent = Intent(this@FormActivity, UserListActivity::class.java)
                                            intent.putExtra("userList", jsonUserList)

                                            startActivity(intent)
                                        }
                                    )
                                    DropdownMenuItem(
                                        text = {
                                            Text("Custom Dialog - 1", color = Color.White)
                                        },
                                        onClick = {
                                            expended = false
                                        }
                                    )

                                    DropdownMenuItem(
                                        text = {
                                            Text("Custom Dialog - 2", color = Color.White)
                                        },
                                        onClick = {
                                            showDialog = true
                                            expended = false
                                        }
                                    )
                                }
                            }
                        )
                    },
                ) { innerPadding ->
                        MyForm(
                            modifier = Modifier.padding(innerPadding),
                            showDialog = showDialog,
                            onDismissDialog = {showDialog = false},
                            userList,
                            viewModel = viewModel
                        )
                }
            }
        }
    }
}

@Composable
fun MyForm(modifier: Modifier, showDialog: Boolean, onDismissDialog:() -> Unit, userList: MutableList<User>, viewModel: UserViewModel){
    val context = LocalContext.current
    var isDatePickerDialog by remember { mutableStateOf(false) }
    var selectedDate by remember { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
            .verticalScroll(rememberScrollState())
    ) {

        val options = listOf("Male", "Female", "Others")
        val dropDownOption = listOf("Secondary", "Higher Secondary", "BA/B.Com/B.Sc", "MA/M.Com/M.Sc", "Professional Degree")

        var tfFirstName by remember { mutableStateOf("") }
        var tvMiddleName by remember { mutableStateOf("") }
        var tvLastName by remember { mutableStateOf("") }
        var rememberTextDisplay by remember { mutableStateOf("") }
        val optionsSkil = listOf("Android", "Java", "Kotlin", "Flutter", "FlutterFlow")
        var selectedOptions by remember { mutableStateOf("") }
        var textOfSelectedRadioButton by remember { mutableStateOf("") }
        var selectedOptionSkil by remember { mutableStateOf(setOf<String>()) }
        var textOfSelectedCheckBox by remember { mutableStateOf("") }
        var selectedImageUri by remember { mutableStateOf<Uri?>(null) }
        var mobileNumber by remember { mutableStateOf("") }
        var email by remember { mutableStateOf("") }
        val maxMobileNoLength = 10
        var inputResultFromDialog by remember { mutableStateOf("") }
        var dropDownSelectedValue by remember { mutableStateOf("") }

        // Circular image
        Spacer(modifier = Modifier.height(10.dp))
        CircularAvatar(selectedImageUri = selectedImageUri, onImageSelected = {uri -> selectedImageUri = uri})
        Spacer(modifier = Modifier.height(20.dp))
        OutlinedTextField(
            value = tfFirstName,
            onValueChange = { tfFirstName = it },
            label = { Text("First Name") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(5.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.Black,
                unfocusedTextColor = Color.Black,
                focusedBorderColor = Color.Black,
                unfocusedBorderColor = Color.Gray,
                focusedLabelColor = Color.Black,
                unfocusedLabelColor = Color.Gray,
                cursorColor = Color.Black
            ),
            singleLine = true,
            maxLines = 1,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text, capitalization = KeyboardCapitalization.Sentences),
        )
        OutlinedTextField(
            value = tvMiddleName,
            onValueChange = { tvMiddleName = it },
            label = { Text("Middle Name") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(5.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.Black,
                unfocusedTextColor = Color.Black,
                focusedBorderColor = Color.Black,
                unfocusedBorderColor = Color.Gray,
                focusedLabelColor = Color.Black,
                unfocusedLabelColor = Color.Gray,
                cursorColor = Color.Black
            ),
            singleLine = true,
            maxLines = 1,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text, capitalization = KeyboardCapitalization.Sentences),
        )
        OutlinedTextField(
            value = tvLastName,
            onValueChange = { tvLastName = it },
            label = { Text("Last Name") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(5.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.Black,
                unfocusedTextColor = Color.Black,
                focusedBorderColor = Color.Black,
                unfocusedBorderColor = Color.Gray,
                focusedLabelColor = Color.Black,
                unfocusedLabelColor = Color.Gray,
                cursorColor = Color.Black
            ),
            singleLine = true,
            maxLines = 1,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text, capitalization = KeyboardCapitalization.Sentences),
        )
        OutlinedTextField(
            value = mobileNumber,
            onValueChange = {
                if (it.length <= maxMobileNoLength) {
                    mobileNumber = it
                }
            },
            label = { Text("Mobile Number") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(5.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.Black,
                unfocusedTextColor = Color.Black,
                focusedBorderColor = Color.Black,
                unfocusedBorderColor = Color.Gray,
                focusedLabelColor = Color.Black,
                unfocusedLabelColor = Color.Gray,
                cursorColor = Color.Black
            ),
            singleLine = true,
            maxLines = 1,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            prefix = {
                Text("+91 ", color = Color.Black)
            }
        )
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(5.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.Black,
                unfocusedTextColor = Color.Black,
                focusedBorderColor = Color.Black,
                unfocusedBorderColor = Color.Gray,
                focusedLabelColor = Color.Black,
                unfocusedLabelColor = Color.Gray,
                cursorColor = Color.Black
            ),
            singleLine = true,
            maxLines = 1,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Email,
                    contentDescription = "Email",
                    tint = Color.Black
                )
            }
        )
        Spacer(Modifier.height(10.dp))
        OutlinedTextField(
            value = selectedDate,
            onValueChange = { selectedDate = it },
            label = { Text("Date Of Birth") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(5.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.Black,
                unfocusedTextColor = Color.Black,
                focusedBorderColor = Color.Black,
                unfocusedBorderColor = Color.Gray,
                focusedLabelColor = Color.Black,
                unfocusedLabelColor = Color.Gray,
                cursorColor = Color.Black
            ),
            singleLine = true,
            maxLines = 1,
            readOnly = true,
            trailingIcon = {
                IconButton(
                    onClick = {
                        isDatePickerDialog = true
                    }
                ) {
                    Icon(
                        imageVector = Icons.Default.DateRange,
                        contentDescription = "dob",
                        tint = Color.Black
                    )
                }
            }
        )
        Spacer(Modifier.height(10.dp))
        Text("Select Gender:-", fontSize = 18.sp, fontStyle = FontStyle.Normal, color = Color.Black, modifier = Modifier.padding(start = 5.dp))
        RadioButtons(options, selectedOptions) { selectedOptions = it }
        CheckBoxes(optionsSkil, selectedOptionSkil, onOptionChecked = {option ->
            selectedOptionSkil = if (selectedOptionSkil.contains(option)) {
                selectedOptionSkil - option
            } else {
                selectedOptionSkil + option
            }
        })
        Spacer(Modifier.height(10.dp))
        SpinnerComponent(
            label = "Select Qualification",
            options = dropDownOption,
            selectedValue = dropDownSelectedValue,
            onItemSelected = {qualification ->
                dropDownSelectedValue = qualification
                Toast.makeText(context, dropDownSelectedValue, Toast.LENGTH_SHORT).show()
            }
        )
        Spacer(Modifier.height(10.dp))
        Button(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            onClick= {
                // Displaying test on the same page


                rememberTextDisplay = if (tvMiddleName.isEmpty() || tvMiddleName == "") {
                    "$tfFirstName $tvLastName"
                } else {
                    "$tfFirstName $tvMiddleName $tvLastName"
                }
                textOfSelectedRadioButton = selectedOptions
                textOfSelectedCheckBox = if (selectedOptionSkil.isNotEmpty()){
                    selectedOptionSkil.joinToString(", ")
                } else {
                    "No Skill Selected"
                }

                //Intent
//                val intent = Intent(context, SecondActivity::class.java)
//                intent.putExtra("name", rememberTextDisplay)
//                intent.putExtra("gender", textOfSelectedRadioButton)
//                intent.putExtra("skills", textOfSelectedCheckBox)
//                intent.putExtra("imageUri", selectedImageUri?.toString()) // converting Uri to String
//                context.startActivity(intent)

                val user = User(
                    0,
                    selectedImageUri!!.toString(),
                    rememberTextDisplay,
                    mobileNumber,
                    email,
                    selectedDate,
                    textOfSelectedRadioButton,
                    textOfSelectedCheckBox,
                    dropDownSelectedValue
                )
                // todo: Add the user to the local list
//                userList.add(user)

                viewModel.addUser(user)
            }
        ) {
            Text("Submit", color = Color.White)
        }

        Spacer(modifier = Modifier.padding(20.dp))

        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = rememberTextDisplay,
                color = Color.Black
            )
            Spacer(modifier = Modifier.padding(5.dp))
            Text(
                text = textOfSelectedRadioButton,
                color = Color.Black
            )
            Spacer(modifier = Modifier.padding(5.dp))
            Text(
                text = textOfSelectedCheckBox,
                color = Color.Black
            )

        }
    }
    CustomDialog(
        showDialog = showDialog,
        title = "Custom Dialog",
        message = "This is a custom dialog",
        onConfirm = {
            onDismissDialog()
            // TODO: DO UR WORk
        },
        onDismiss = {
            onDismissDialog()
        }
    )

    if (showDialog){
        InputDialog(
            onSubmit = {value ->
                Toast.makeText(context, value, Toast.LENGTH_SHORT).show()
                onDismissDialog()
            },
            onDismiss = {
                onDismissDialog()
            }
        )
    }

    if (isDatePickerDialog){
        datePickerDialog(
            showDialog = isDatePickerDialog,
            onDismiss = {
                isDatePickerDialog = false
            },
            onDateSelected = {date ->
                selectedDate = date
                isDatePickerDialog = false
            }
        )
    }
}

@Composable
fun RadioButtons(
    options: List<String>,
    selectedOption: String,
    onOptionSelected: (String) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        options.forEach { option ->
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = (option == selectedOption),
                    onClick = { onOptionSelected(option) }
                )
                Text(text = option, color = Color.Black)
            }
        }
    }
}

@Composable
fun CheckBoxes(optionSkill: List<String>, selectedOptionSkill: Set<String>, onOptionChecked: (String) -> Unit){
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(5.dp),
        ) {
            Text("Select Skills:-", fontSize = 18.sp, fontStyle = FontStyle.Normal, color = Color.Black)
            Spacer(modifier = Modifier.height(10.dp))

            optionSkill.forEach { option ->
                var isChecked = selectedOptionSkill.contains(option)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                   Checkbox(
                       checked = isChecked,
                       onCheckedChange = {
                           onOptionChecked(option)
                       }
                   )
                    Text(text = option, color = Color.Black)

                }

            }
        }
}

@Composable
fun CircularAvatar(selectedImageUri: Uri?,
                   onImageSelected: (Uri?) -> Unit){
    var showDialog by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (selectedImageUri != null){
            AsyncImage(
                model = selectedImageUri,
                contentDescription = "Profile Image",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(120.dp)
                    .clip(CircleShape)
                    .border(2.dp, Color.Gray, CircleShape)
                    .clickable { showDialog = true }

            )
        }else {
            Image(
                imageVector = Icons.Default.Person,
                contentDescription = "Profile image",
                modifier = Modifier
                    .size(120.dp)
                    .clip(CircleShape)
                    .border(1.dp, Color.Gray, CircleShape)
                    .clickable(
                        onClick = {
                            showDialog = true
                        }
                    )
            )
        }
        ImagePickerDialog(
            showDialog = showDialog,
            onDismiss = {showDialog = false},
            onImageSelected = {uri ->
                onImageSelected(uri)
                showDialog = false
            }
        )
    }
}