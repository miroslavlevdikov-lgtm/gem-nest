package gbcorp.c362.gemnest.official.ui.state

sealed class GMNSTDataUiState<out T> {

    object Initial : GMNSTDataUiState<Nothing>()
    object Empty : GMNSTDataUiState<Nothing>()

    data class Populated<T : Any>(val data: T) : GMNSTDataUiState<T>()

    companion object {

        fun <T> from(list: List<T>) = if (list.isEmpty()) Empty else Populated(list)

        fun <T : Any> from(data: T?): GMNSTDataUiState<T> = if (data == null) Empty else Populated(data)
    }
}