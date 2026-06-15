package com.example.flash.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.flash.R
import com.example.flash.ui.data.InternetItem
import com.example.flash.ui.data.InternetItemWithQuantity

@Composable
fun CartScreen(flashViewModel: FlashViewModel){

    val cartItems by flashViewModel.cartItems.collectAsState()
    val cartItemsWithQuantity = cartItems.groupBy { it }
        .map {
            (item, cartItems) -> InternetItemWithQuantity(item, cartItems.size)
        }
    LazyColumn (modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)){

        item {
            Image(painterResource(R.drawable.itemoffer),"Offer Image")
        }
        item {
            Text(stringResource(R.string.review_items), fontWeight = FontWeight.Bold, fontSize = 25.sp)
        }
        items (cartItemsWithQuantity){
            CartCard(it.item, flashViewModel = flashViewModel,it.quantity)
        }
        item {
            Text(stringResource(R.string.bill_details), fontWeight = FontWeight.Bold, fontSize = 22.sp)
        }
        val totalPrice = cartItems.sumOf {
            it.itemPrice * 75/100
        }
        val handlingCharge = totalPrice*2/100
        val deliveryFee =  30
        val grandTotal = totalPrice + handlingCharge + deliveryFee
        item {
            Card(colors = CardDefaults.cardColors(
                containerColor = Color(236,236,236,255)
            ), modifier = Modifier.fillMaxWidth())
            {
                Column (Modifier.padding(10.dp)){
                    BillRow(stringResource(R.string.item_total),totalPrice, FontWeight.Normal)
                    BillRow(stringResource(R.string.handling_charge),handlingCharge, FontWeight.Light)
                    BillRow(stringResource(R.string.delivery_fee),deliveryFee, FontWeight.Light)
                    HorizontalDivider(
                        modifier = Modifier.padding(vertical = 5.dp),
                        thickness = 1.dp,
                        color = Color.Black
                    )
                    BillRow(stringResource(R.string.to_pay),grandTotal, FontWeight.ExtraBold)

                }
            }
        }
    }
}
@Composable
fun CartCard(cartItems: InternetItem, flashViewModel: FlashViewModel,cartItemQuantity : Int){
    Row (Modifier.fillMaxWidth().height(90.dp), verticalAlignment = Alignment.CenterVertically){

        AsyncImage(
            model = cartItems.imageUrl,
            contentDescription = "Item Image",
            Modifier.fillMaxHeight().padding(start = 5.dp).weight(4f)
        )
        Column (Modifier.padding(horizontal = 5.dp).fillMaxHeight().weight(4f),
            verticalArrangement = Arrangement.SpaceEvenly)
        {
            Text(cartItems.itemName, fontSize = 22.sp, maxLines = 1)
            Text(cartItems.itemQuantity, fontSize = 17.sp, maxLines = 1)
        }
        Column (Modifier.padding(horizontal = 5.dp).fillMaxHeight().weight(3f),
            verticalArrangement = Arrangement.SpaceEvenly)
        {
            Text("Rs. ${cartItems.itemPrice}", fontSize = 14.sp, maxLines = 1, color = Color.Gray,textDecoration = TextDecoration.LineThrough)
            Text("Rs. ${cartItems.itemPrice*75/100}", fontSize = 20.sp, maxLines = 1, color = Color(254,116,115,255))
        }
        Column (Modifier.fillMaxHeight().weight(3f),
            verticalArrangement = Arrangement.SpaceEvenly)
        {
            Text("Quantity $cartItemQuantity" ,Modifier.fillMaxWidth(), fontSize = 15.sp, textAlign = TextAlign.Center)

            Card(Modifier.clickable{
                flashViewModel.removeFromCart(cartItems)
            }.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color(254,116,105,255))){

                Text(stringResource(R.string.remove),Modifier.fillMaxWidth().padding(vertical = 6.dp), fontSize = 15.sp, textAlign = TextAlign.Center, color = Color.White)
            }
        }
    }
}
@Composable
fun BillRow(itemName: String, itemPrice: Int, fontWeight : FontWeight){

    Row (horizontalArrangement = Arrangement.SpaceBetween,
        modifier = Modifier.fillMaxWidth())
    {
        Text(itemName,fontWeight = fontWeight, fontSize = 24.sp)
        Text("Rs .$itemPrice",fontWeight = fontWeight, fontSize = 22 .sp)
    }
}