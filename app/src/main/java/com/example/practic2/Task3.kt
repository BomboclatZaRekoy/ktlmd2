package com.example.practic2

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextIndent
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.sp
@Composable
fun TextVariant1() {
    Text(
        text = stringResource(R.string.compose_text),
        color = Color.Green,
        fontSize = 16.sp,
        fontStyle = FontStyle.Italic,
        textAlign = TextAlign.Center,
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
fun TextVariant2() {
    Text(
        text = stringResource(R.string.compose_text),
        maxLines = 1,
        overflow = TextOverflow.Ellipsis
    )
}

@Composable
fun TextVariant3() {
    Text(
        text = stringResource(R.string.compose_text),
        color = Color.Black,
        fontSize = 24.sp,
        textDecoration = TextDecoration.Underline,
        style = TextStyle(
            textIndent = TextIndent(firstLine = 48.sp),
            background = Color.Green
        )
    )
}

@Preview(showBackground = true)
@Composable
fun TextVariantsPreview() {
    Column {
        TextVariant1()


    }
}

