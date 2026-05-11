package gbcorp.c362.gemnest.official.ui.composable.shared

import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import gbcorp.c362.gemnest.official.ui.state.GMNSTDataUiState

@Composable
fun <T> GMNSTContentWrapper(
    modifier: Modifier = Modifier,
    dataState: GMNSTDataUiState<T>,
    dataPopulated: @Composable (() -> Unit),
    dataEmpty: @Composable (() -> Unit),
    dataInitial: @Composable (() -> Unit) = {},
) {
    Box(modifier = modifier) {
        when (dataState) {
            is GMNSTDataUiState.Populated -> {
                dataPopulated()
            }

            GMNSTDataUiState.Empty -> {
                dataEmpty()
            }

            GMNSTDataUiState.Initial -> {
                dataInitial()
            }
        }
    }
}