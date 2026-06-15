package com.example.flash.ui

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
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

@Composable
fun ItemsScreen(flashViewModel: FlashViewModel,
                items : List<InternetItem>){
    val flashUiState by flashViewModel.uiState.collectAsState()
    val selectedCategory = stringResource(flashUiState.selectedCategory)
    val database = items.filter {
        it.itemCategory.lowercase() == selectedCategory.lowercase()
    }
    LazyVerticalGrid(
        columns = GridCells.Adaptive(220.dp),
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(10.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp),
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        item(
            span = { GridItemSpan(maxLineSpan) },
        )   {
            Column {
                Image(painterResource(R.drawable.itemoffer),"Offer Image",Modifier.fillMaxWidth())
                Card (
                    colors = CardDefaults.cardColors(
                        containerColor = Color(108,196,111,255)
                    ),modifier = Modifier.fillMaxWidth().padding(3.dp)
                ){
                    Text("${stringResource(flashUiState.selectedCategory)} (${database.size})",
                        fontSize = 20.sp, fontWeight = FontWeight.SemiBold,modifier = Modifier.padding(horizontal = 10.dp), color = Color.White)
                }
            }
        }
        items(database){
            ItemCard(
                stringResourceId = it.itemName, imageResourceId = it.imageUrl,
                itemQuantityId = it.itemQuantity, itemPrice = it.itemPrice,flashViewModel)
        }
    }
}
@Composable
fun InternetItemScreen(flashViewModel: FlashViewModel,itemUiState : FlashViewModel.ItemUiState){
    when(itemUiState){
        is FlashViewModel.ItemUiState.Success -> {
            ItemsScreen(flashViewModel,itemUiState.items)
        }
        is FlashViewModel.ItemUiState.Loading -> {
            LoadingScreen()
        }
        else -> {
            ErrorScreen(flashViewModel)
        }
    }
}

@Composable
fun ItemCard(
    stringResourceId: String,
    imageResourceId: String,
    itemQuantityId: String,
    itemPrice: Int, flashViewModel: FlashViewModel
){
    val context = LocalContext.current
    Column (modifier = Modifier.width(180.dp)){
        Card (
            colors = CardDefaults.cardColors(
                containerColor = Color(248,221,248,255)
            )
        ){
            Box(){
                AsyncImage(
                    model = imageResourceId,
                    contentDescription = null,
                    modifier = Modifier.fillMaxWidth().height(120.dp)
                )
                Row (
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.Top,
                    horizontalArrangement = Arrangement.End
                ){
                    Card (modifier = Modifier.width(65.dp).height(30.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color(244,67,54,255)
                        )
                    ){
                        Text(text = "25% Off", color = Color.White, fontSize = 12.sp,
                            modifier = Modifier.padding(horizontal = 5.dp))
                    }
                }
            }
        }
        Text(text = stringResourceId,
            fontSize = 18.sp,
            modifier = Modifier.fillMaxWidth()
                .padding(vertical = 5.dp),
            maxLines = 1,
            textAlign = TextAlign.Left
        )
        Row (
            modifier = Modifier.fillMaxWidth()
                .padding(vertical = 5.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ){
            Column {
                Text(
                    text = "Rs $itemPrice",
                    fontSize = 12.sp,
                    maxLines = 1,
                    textAlign = TextAlign.Center,
                    color = Color(109,109,109,255),
                    textDecoration = TextDecoration.LineThrough
                )
                Text(
                    text = "Rs ${ itemPrice*75/100}",
                    fontSize = 15.sp,
                    maxLines = 1,
                    textAlign = TextAlign.Center,
                    color = Color(255,116,105,255)
                )
                Text(
                    text = itemQuantityId,
                    fontSize = 20.sp,
                    maxLines = 1,
                    color = Color(114,114,114,255)
                )
            }
        }
        Card(modifier = Modifier.fillMaxWidth()
            .align(Alignment.CenterHorizontally)
            .clickable {
                flashViewModel.addToCart(InternetItem(
                    itemName = stringResourceId,
                    itemPrice = itemPrice,
                    itemQuantity = itemQuantityId,
                    imageUrl = imageResourceId,
                    itemCategory = "")
                )
                Toast.makeText(context,context.getString(R.string.added_to_cart),Toast.LENGTH_SHORT).show()
            },
            colors = CardDefaults.cardColors(
                containerColor = Color(108,194,111,255)
            )
        ) {
            Row (modifier = Modifier.fillMaxWidth().height(24.dp).padding(horizontal = 5.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically){
                Text(
                    text = stringResource(R.string.add_to_cart),
                    fontSize = 16.sp,
                    color = Color.White
                )
            }
        }
    }
}

@Composable
fun LoadingScreen(){
    Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()){
        Image(painter = painterResource(R.drawable.loading), contentDescription = "Loading"
        )
    }

}
@Composable
fun ErrorScreen(flashViewModel: FlashViewModel){
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Image(painter = painterResource(R.drawable.error), contentDescription = "Error"
        )
        Text(stringResource(R.string.internet_unavailable)
        , modifier = Modifier.fillMaxWidth().padding(20.dp), textAlign = TextAlign.Center)
        Button(onClick = {
            flashViewModel.getFlashItems()
        }) {
            Text(stringResource(R.string.retry))
        }
    }
}