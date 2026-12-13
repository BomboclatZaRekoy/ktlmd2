package com.example.practic2

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

data class Contact(
    val firstName: String,
    val middleName: String,
    val lastName: String,
    val phone: String?,
    val address: String
)

val sampleContacts = listOf(
    Contact("Евгений", "Андреевич", "Лукашин", "+7 495 495 95 95", "г. Москва, 3-я улица Строителей, д. 25, кв. 12"),
    Contact("Василий", "Егорович", "Кузякин", null, "Ивановская область, дер. Крутово, д. 4"),
    Contact("Людмила", "Прокофьевна", "Калугина", "+7 495 788 78 78", "Москва, Большая Никитская, д. 43, кв. 290")
)

// Строки контакта (используются во всех трёх вариантах)
@Composable
fun ContactLines(contact: Contact, textAlign: TextAlign) {
    Text("Имя: ${contact.firstName}", textAlign = textAlign)
    Text("Отчество: ${contact.middleName}", textAlign = textAlign)
    Text("Фамилия: ${contact.lastName}", textAlign = textAlign)
    Text("Мобильный телефон: ${contact.phone ?: "—"}", textAlign = textAlign)
    Text("Адрес: ${contact.address}", textAlign = textAlign)
}

// Образец 1: один контакт, текст друг под другом, слева
@Composable
fun ContactColumn(contact: Contact, modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        ContactLines(contact, TextAlign.Start)
    }
}

// Образец 2: карточка с серым фоном и текстом по центру
@Composable
fun ContactCard(contact: Contact, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(Color.LightGray)
            .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        ContactLines(contact, TextAlign.Center)
    }
}

// Образец 2: список из трёх карточек
@Composable
fun ContactList(contacts: List<Contact>, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        contacts.forEach { ContactCard(it) }
    }
}

// Образец с Row: карточка, справа звезда
@Composable
fun ContactRow(contact: Contact, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(Color.LightGray)
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier.weight(1f),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ContactLines(contact, TextAlign.Center)
        }
        Icon(
            imageVector = Icons.Default.Star,
            contentDescription = "Избранное",
            tint = Color(0xFFFF9800)
        )
    }
}

@Preview(name = "portrait", showSystemUi = true)
@Composable
fun ContactColumnPreview() {
    ContactColumn(sampleContacts[0])
}

@Preview(name = "portrait", showSystemUi = true)
@Composable
fun ListPreview() {
    ContactList(sampleContacts)
}

@Preview(name = "portrait", showSystemUi = true)
@Composable
fun ContactRowPreview() {
    ContactRow(sampleContacts[0], Modifier.padding(8.dp))
}