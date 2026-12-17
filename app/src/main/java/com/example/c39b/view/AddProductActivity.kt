package com.example.c39b.view

import android.app.Activity
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.c39b.R
import com.example.c39b.model.ProductModel
import com.example.c39b.model.UserModel
import com.example.c39b.repo.ProductRepoImpl
import com.example.c39b.repo.UserRepoImpl
import com.example.c39b.view.AddProductBody
import com.example.c39b.view.ui.theme.C39BTheme
import com.example.c39b.viewmodel.ProductViewModel
import com.example.c39b.viewmodel.UserViewModel

class AddProductActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AddProductBody()
        }
    }
}

@Composable
fun AddProductBody() {


    var name by remember() { mutableStateOf("") }
    var price by remember() { mutableStateOf("") }
    var desc by remember() { mutableStateOf("") }

    val productViewModel = remember { ProductViewModel(ProductRepoImpl()) }

    val context = LocalContext.current

    val activity = context as Activity

    val productId: String? = activity.intent.getStringExtra("productId")

    val product= productViewModel.products.observeAsState(initial = null)

    LaunchedEffect(product.value) {
        if(productId != null){
            productViewModel.getProductById(productId)
        }
        if(product.value != null){
            name = product.value?.name.toString()
            price = product.value?.price.toString()
            desc = product.value?.desc.toString()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color.White)
    ) {

        Spacer(modifier = Modifier.height(100.dp))

        OutlinedTextField(
            value = name,
            colors = TextFieldDefaults.colors(
                unfocusedContainerColor = Color.Blue.copy(alpha = 0.1f),
                focusedContainerColor = Color.Blue.copy(alpha = 0.1f),
                focusedIndicatorColor = Color.Blue,
                unfocusedIndicatorColor = Color.Transparent
            ),
            placeholder = {
                Text("product name")
            },
            onValueChange = {
                name = it
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
        )

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = price,

            colors = TextFieldDefaults.colors(
                unfocusedContainerColor = Color.Blue.copy(alpha = 0.1f),
                focusedContainerColor = Color.Blue.copy(alpha = 0.1f),
                focusedIndicatorColor = Color.Blue,
                unfocusedIndicatorColor = Color.Transparent
            ),
            placeholder = {
                Text("Rs 20")
            },
            onValueChange = {
                price = it
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
        )

        Spacer(modifier = Modifier.height(20.dp))
        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            OutlinedTextField(
                value = desc,

                colors = TextFieldDefaults.colors(
                    unfocusedContainerColor = Color.Blue.copy(alpha = 0.1f),
                    focusedContainerColor = Color.Blue.copy(alpha = 0.1f),
                    focusedIndicatorColor = Color.Blue,
                    unfocusedIndicatorColor = Color.Transparent
                ),
                placeholder = {
                    Text("product description")
                },
                onValueChange = {
                    desc = it
                },
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 20.dp)
            )

        }
        Spacer(modifier = Modifier.height(20.dp))

        ElevatedButton(onClick = {

            if(productId == null){
                //add
                val model =
                    ProductModel(id = "", name = name, price = price, desc = desc)
                productViewModel.addProduct(model) { success, message ->
                    if (success) {
                        activity?.finish();
                    } else {
                        Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
                    }
                }
            }else{
                //update
                val model =
                    ProductModel(id = productId, name = name,price = price, desc = desc)
                productViewModel.editProduct(productId,model) { success, message ->
                    if (success) {
                        activity?.finish();
                    } else {
                        Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }) {
            if (productId == null) {
                Text("Add Product")

            } else {
                Text("Update Product")

            }
        }

    }

}

@Preview
@Composable
fun AddProductPreview() {
    AddProductBody()
}