package com.example.flowhomework

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.flowhomework.data.Item
import com.example.flowhomework.presentation.FlowScreen
import com.example.flowhomework.presentation.FlowViewModel
import com.example.flowhomework.presentation.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

class FakeFlowViewModel(initialState: UiState) : FlowViewModel() {
    private val _uiState = MutableStateFlow(initialState)
    override val uiState: StateFlow<UiState> = _uiState

    fun setState(newState: UiState) {
        _uiState.value = newState
    }
}

@RunWith(AndroidJUnit4::class)
class FlowScreenUiTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private val testItems = listOf(
        Item("1", "Данные один", "from 1 source"),
        Item("2", "Данные два", "from 2 source"),
        Item("3", "Данные три", "from 3 source")
    )

    @Test
    fun testLoadingState() {
        val fakeViewModel = FakeFlowViewModel(UiState(isLoading = true, error = null, items = emptyList()))

        composeTestRule.setContent {
            FlowScreen(viewModel = fakeViewModel)
        }

        composeTestRule.onNodeWithText("Ошибка").assertDoesNotExist()
        composeTestRule.onNodeWithText("Данные один").assertDoesNotExist()
    }

    @Test
    fun testErrorState() {
        val errorMessage = "Network Error"
        val fakeViewModel = FakeFlowViewModel(UiState(isLoading = false, error = errorMessage, items = emptyList()))

        composeTestRule.setContent {
            FlowScreen(viewModel = fakeViewModel)
        }

        composeTestRule.onNodeWithText("Ошибка: $errorMessage").assertIsDisplayed()
        composeTestRule.onNodeWithText("Данные один").assertDoesNotExist()
    }

    @Test
    fun testSuccessState() {
        val fakeViewModel = FakeFlowViewModel(UiState(isLoading = false, error = null, items = testItems))

        composeTestRule.setContent {
            FlowScreen(viewModel = fakeViewModel)
        }

        composeTestRule.onNodeWithText("Данные один").assertIsDisplayed()
        composeTestRule.onNodeWithText("Данные два").assertIsDisplayed()
        composeTestRule.onNodeWithTag("loading").assertDoesNotExist()
        composeTestRule.onNodeWithTag("success").assertIsDisplayed()
    }

    @Test
    fun testCardContent() {
        val fakeViewModel = FakeFlowViewModel(UiState(isLoading = false, error = null, items = testItems))

        composeTestRule.setContent {
            FlowScreen(viewModel = fakeViewModel)
        }

        composeTestRule.onNodeWithText("from 1 source").assertIsDisplayed()
        composeTestRule.onNodeWithText("from 2 source").assertIsDisplayed()
    }

    @Test
    fun testStateChange() {
        val fakeViewModel = FakeFlowViewModel(UiState(isLoading = true, error = null, items = emptyList()))

        composeTestRule.setContent {
            FlowScreen(viewModel = fakeViewModel)
        }

        composeTestRule.onNodeWithText("Данные один").assertDoesNotExist()

        fakeViewModel.setState(UiState(isLoading = false, error = null, items = testItems))

        composeTestRule.onNodeWithText("Данные один").assertIsDisplayed()
    }
}