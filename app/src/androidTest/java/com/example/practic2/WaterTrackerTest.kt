package com.example.practic2



import androidx.activity.ComponentActivity
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.example.practic2.ui.theme.Practic2Theme
import org.junit.Rule
import org.junit.Test

class WaterTrackerTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<ComponentActivity>()

    @Test
    fun addButtonWorks() {
        composeTestRule.setContent { Practic2Theme { WaterTracker() } }
        composeTestRule.onNodeWithText("+250 мл").assertExists()
        composeTestRule.onNodeWithText("100 мл").assertExists()
        composeTestRule.onNodeWithText("+250 мл").performClick()
        composeTestRule.onNodeWithText("350 мл").assertExists()
    }

    @Test
    fun endDayButtonWorks() {
        composeTestRule.setContent { Practic2Theme { WaterTracker() } }
        composeTestRule.onNodeWithText("Завершить день").assertExists()
        composeTestRule.onNodeWithText("+250 мл").performClick()
        composeTestRule.onNodeWithText("Завершить день").performClick()
        composeTestRule.onNodeWithText("0 мл").assertExists()
    }

    @Test
    fun streakTextShowsDays() {
        composeTestRule.setContent { Practic2Theme { WaterTracker() } }
        composeTestRule.onNodeWithText("Дней подряд: 0").assertExists()
        repeat(6) { composeTestRule.onNodeWithText("+250 мл").performClick() }   // 100 + 1500 = 1600
        composeTestRule.onNodeWithText("Завершить день").performClick()
        composeTestRule.onNodeWithText("Дней подряд: 1").assertExists()
        composeTestRule.onNodeWithText("Завершить день").performClick()           // 0 мл < 1500
        composeTestRule.onNodeWithText("Дней подряд: 0").assertExists()
    }
}
