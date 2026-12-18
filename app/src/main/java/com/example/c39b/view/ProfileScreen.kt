package com.example.c39b.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.c39b.R

@Composable
fun ProfileScreen() {
    LazyColumn(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxSize()) {
       item {
           Row(
               modifier = Modifier.fillMaxWidth(),
               horizontalArrangement = Arrangement.Center
           ) {
               Image(
                   painterResource(R.drawable.apple),
                   contentDescription = null,
                   modifier = Modifier.size(100.dp)
               )
           }
           Text("sandis prajapati")
           Text("sandisprajapati52@gmail.com")
           ElevatedButton(onClick = {}) {
               Text("Edit Profile")
           }

           Spacer(modifier = Modifier.height(20.dp))

           Row {
               Text("Order History")
           }
           Text("Shipping Address")
           Text("Create Request")
           Text("Privacy policy")
           Text("Settings")
           Text("Logout")
       }
    }
}