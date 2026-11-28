package com.example.module3_t7_8

import androidx.activity.ComponentActivity
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.navigation.compose.ComposeNavigator
import androidx.navigation.testing.TestNavHostController
import com.example.module3_t7_8.navigation.AppNavigation
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class TodoUiTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<ComponentActivity>()

    private lateinit var navController: TestNavHostController

    @Before
    fun setup() {
        composeTestRule.setContent {
            // создаю тестовый навигационный контроллер
            navController = TestNavHostController(LocalContext.current).apply {
                navigatorProvider.addNavigator(ComposeNavigator())
            }
            // передаю его в наше приложение
            AppNavigation(navController = navController)
        }
        // жду пока ViewModel загрузит данные из JSON
        composeTestRule.waitForIdle()
    }

    // тест 3. отображаются все 3 задачи из JSON
    @Test
    fun displaysAllThreeTasks() {
        // проверяю что текст всех трех задач присутствует на экране
        composeTestRule.onNodeWithText("Купить молоко").assertIsDisplayed()
        composeTestRule.onNodeWithText("Позвонить маме").assertIsDisplayed()
        composeTestRule.onNodeWithText("Сделать ДЗ по Android").assertIsDisplayed()
    }

    // тест 4. чекбокс переключает статус
    @Test
    fun checkboxTogglesStatus() {
        // нахожу чекбокс первой задачи по тегу (id = 1)
        val checkbox = composeTestRule.onNodeWithTag("checkbox_1")

        // проверяю что изначально он выключен
        checkbox.assertIsOff()

        // кликаю по нему
        checkbox.performClick()

        // проверяю что он включился
        checkbox.assertIsOn()
    }

    // тест 5. навигация List - Detail - List
    @Test
    fun navigation_ListToDetailToList() {
        // проверяю что мы на экране списка (видим задачу)
        composeTestRule.onNodeWithText("Купить молоко").assertIsDisplayed()

        // кликаю по задаче
        composeTestRule.onNodeWithText("Купить молоко").performClick()

        // проверяем что открылся экран деталей (ищу кнопку "Назад")
        composeTestRule.onNodeWithContentDescription("Назад").assertIsDisplayed()

        //кликаем на кнопку "Назад"
        composeTestRule.onNodeWithContentDescription("Назад").performClick()

        //проверяю что вернулись на экран списка
        composeTestRule.onNodeWithText("Купить молоко").assertIsDisplayed()
    }
}