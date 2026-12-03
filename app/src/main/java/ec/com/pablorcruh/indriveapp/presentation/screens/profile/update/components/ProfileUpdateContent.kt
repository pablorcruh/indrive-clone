package ec.com.pablorcruh.indriveapp.presentation.screens.profile.update.components

import android.app.Activity
import android.content.Intent
import androidx.activity.compose.LocalActivity
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavHostController
import coil3.compose.AsyncImage
import ec.com.pablorcruh.indriveapp.R
import ec.com.pablorcruh.indriveapp.presentation.components.DefaultIconButton
import ec.com.pablorcruh.indriveapp.presentation.components.DefaultTextField
import ec.com.pablorcruh.indriveapp.presentation.components.DialogCapturePicture
import ec.com.pablorcruh.indriveapp.presentation.screens.profile.update.ProfileUpdateViewModel

@Composable
fun ProfileUpdateContent(
    navHostController: NavHostController,
    paddingValues: PaddingValues,
    viewModel: ProfileUpdateViewModel = hiltViewModel()
){
    val activity = LocalActivity.current as? Activity

    val state = viewModel.state

    viewModel.resultingActivityHandler.handle()

    var dialogState =  remember{ mutableStateOf(false) }

    DialogCapturePicture(
        status = dialogState,
        takePhoto = { viewModel.takePhoto() },
        pickImage = { viewModel.pickImage() }
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
    ){
        Column{
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(250.dp)
                    .background(
                        brush = Brush.linearGradient(
                            colors = listOf(Color(0XFFAC9E1F),Color(0xFFFFE91F))
                        )
                    ),
                contentAlignment = Alignment.TopCenter
            ){
                Text(
                    text = "PERFIL DE USUARIO",
                    modifier = Modifier.padding(top = 40.dp),
                    fontWeight = FontWeight.Bold,
                    fontSize = 19.sp
                )
            }
            Spacer(modifier = Modifier.weight(1f))
            DefaultIconButton(
                modifier = Modifier,
                title = "ACTUALIZAR USUARIO",
                icon = Icons.Default.Edit,
                onClick = {
                    viewModel.onSubmitUpdate()
                }
            )
        }
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.8f)
                .padding(horizontal = 35.dp, vertical = 100.dp),
            colors= CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ){
                if(!state.image.isNullOrBlank()){
                    AsyncImage(
                        modifier = Modifier
                            .size(130.dp)
                            .clip(CircleShape)
                            .align(Alignment.CenterHorizontally)
                            .clickable{
                            dialogState.value = true
                        },
                        model= state.image,
                        contentDescription = null,
                        contentScale = ContentScale.Crop
                    )
                }else{
                    Image(
                        modifier = Modifier
                            .size(130.dp)
                            .clip(CircleShape)
                            .align(Alignment.CenterHorizontally)
                            .clickable{
                            dialogState.value = true
                        },
                        painter= painterResource(R.drawable.user_image),
                        contentDescription = null
                    )
                }
                Spacer(modifier = Modifier.height(20.dp))
                DefaultTextField(
                    modifier = Modifier,
                    value = state.name,
                    label = "Nombre",
                    icon = Icons.Default.Person,
                    onValueChange = {
                        viewModel.onNameInput(it)
                    }
                )
                DefaultTextField(
                    modifier = Modifier,
                    value = state.lastname,
                    label = "Apellido",
                    icon = Icons.Outlined.Person,
                    onValueChange = {
                        viewModel.onLastnameInput(it)
                    }
                )
                DefaultTextField(
                    modifier = Modifier,
                    value = state.phone,
                    label = "Telefono",
                    icon = Icons.Default.Phone,
                    onValueChange = {
                        viewModel.onPhoneInput(it)
                    }
                )
            }
        }
    }
}