package ec.com.pablorcruh.indriveapp.presentation.screens.profile.info.components

import android.app.Activity
import android.content.Intent
import androidx.activity.compose.LocalActivity
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import coil3.compose.AsyncImage
import ec.com.pablorcruh.indriveapp.MainActivity
import ec.com.pablorcruh.indriveapp.R
import ec.com.pablorcruh.indriveapp.presentation.components.DefaultIconButton
import ec.com.pablorcruh.indriveapp.presentation.navigation.screen.profile.ProfileScreen
import ec.com.pablorcruh.indriveapp.presentation.screens.profile.info.ProfileInfoViewModel
import ec.com.pablorcruh.indriveapp.ui.theme.IndriveappTheme

@Composable
fun ProfileInfoContent(navHostController: NavHostController,
                       paddingValues: PaddingValues,
                       viewModel: ProfileInfoViewModel = hiltViewModel()
){

    val activity = LocalActivity.current as? Activity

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
                title = "EDITAR PERFIL",
                icon = Icons.Default.Edit,
                onClick = {
                    if(viewModel.user != null){
                        navHostController.navigate(
                            route = ProfileScreen.ProfileUpdate.passUser(viewModel.user!!.toJson())
                        )
                    }
                }
            )
            Spacer(modifier = Modifier.height(20.dp))
            DefaultIconButton(
                modifier = Modifier,
                title = "CERRAR SESION",
                icon = Icons.Default.ExitToApp,
                onClick = {
                    viewModel.logout()
                    activity?.finish()
                    activity?.startActivity(Intent(activity, MainActivity::class.java))
                }
            )
        }
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.6f)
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
                if(!viewModel.user?.image.isNullOrBlank()){
                    AsyncImage(
                        modifier = Modifier
                            .size(120.dp)
                            .clip(CircleShape)
                            .align(Alignment.CenterHorizontally),
                        model=viewModel.user?.image,
                        contentDescription = null,
                        contentScale = ContentScale.Crop
                    )
                }else{
                    Image(
                        modifier = Modifier
                            .size(120.dp)
                            .clip(CircleShape)
                            .align(Alignment.CenterHorizontally),
                        painter= painterResource(R.drawable.user_image),
                        contentDescription = null
                    )
                }
                Text(
                    text = "${viewModel.user?.name} ${viewModel.user?.lastname}",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = viewModel.user?.email ?: "",
                    fontSize = 16.sp,
                )
                Text(
                    text = viewModel.user?.phone ?: "",
                    fontSize = 16.sp,
                )
            }
        }
    }
}

@Preview(
    showBackground = true,
    showSystemUi = true
)
@Composable
fun Preview(){
    IndriveappTheme {
        ProfileInfoContent(rememberNavController(), PaddingValues())
    }
}