package com.example.flash.ui
import android.content.Context
import com.example.flash.R
import android.widget.Toast
import androidx.annotation.StringRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.flash.ui.data.DataSource

@Composable
fun StartScreen(flashViewModel: FlashViewModel,onCategoryClicked: (Int) -> Unit){
    val context = LocalContext.current
    val flashUiState by flashViewModel .uiState.collectAsState()
    LazyVerticalGrid(columns = GridCells.Adaptive(220.dp),
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(10.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp),
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        item(
            span = { GridItemSpan(maxLineSpan) },
        )   {
            Column {
                Image(painterResource(R.drawable.categoryoffer),"Offer Image",modifier = Modifier.fillMaxWidth())
                Card (
                    colors = CardDefaults.cardColors(
                        containerColor = Color(108,196,111,255)
                    ),modifier = Modifier.fillMaxWidth().padding(3.dp)
                ){
                    Text(stringResource(R.string.shop_by_category), fontSize = 20.sp, fontWeight = FontWeight.SemiBold,modifier = Modifier.padding(horizontal = 10.dp), color = Color.White)
                }
            }
        }
        items(DataSource.loadCategories()){
            CategoriesCard(
                context,
                it.stringResourceId,
                it.imageResourceId,
                flashViewModel = flashViewModel,
                onCategoryClicked
            )
        }
    }
}
@Composable
fun CategoriesCard(context: Context,
                   stringResourceId: Int,
                   imageResourceId : Int,
                   flashViewModel: FlashViewModel,
                   onCategoryClicked: (Int) -> Unit
){

    val categoryName = stringResource(id = stringResourceId)
    Card(modifier = Modifier.clickable {
        flashViewModel.updateClickText(categoryName)
        Toast.makeText(context,"Card Clicked",Toast.LENGTH_SHORT).show()
        onCategoryClicked(stringResourceId)
    },
        colors = CardDefaults.cardColors(
            containerColor = Color(248,221,248,255)
        )
    ) {
        Column (modifier = Modifier.padding(15.dp).fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally){
            Text(
                text = categoryName,
                fontSize = 20.sp,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )
            Image(
                painter = painterResource(id = imageResourceId),
                contentDescription = "Fresh Fruits",
                modifier = Modifier.size(150.dp)
            )
        }

    }
}