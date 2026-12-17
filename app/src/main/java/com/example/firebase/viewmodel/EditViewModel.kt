package com.example.firebase.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.firebase.modeldata.DetailSiswa
import com.example.firebase.modeldata.UIStateSiswa
import com.example.firebase.modeldata.toDataSiswa
import com.example.firebase.modeldata.toUiStateSiswa
import com.example.firebase.repositori.RepositorySiswa
import com.example.firebase.view.route.DestinasiEdit
import kotlinx.coroutines.launch

class EditViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositorySiswa: RepositorySiswa
) : ViewModel() {
    private val idSiswa: Long =
        checkNotNull(savedStateHandle.get<Int>(DestinasiEdit.itemIdArg)).toLong()

    var uiStateSiswa by mutableStateOf(UIStateSiswa())
        private set

    init {
        viewModelScope.launch {
            try {
                repositorySiswa.getSiswaById(idSiswa)?.let {
                    uiStateSiswa = it.toUiStateSiswa(isEntryValid = true)
                }
            } catch (_: Exception) {
            }
        }
    }

    private fun validasiInput(uiState: DetailSiswa = uiStateSiswa.detailSiswa): Boolean {
        return with(uiState) {
            nama.isNotBlank() && alamat.isNotBlank() && telpon.isNotBlank()
        }
    }

    fun updateUiState(detailSiswa: DetailSiswa) {
        uiStateSiswa =
            UIStateSiswa(detailSiswa = detailSiswa, isEntryValid = validasiInput(detailSiswa))
    }

    suspend fun updateSiswa() {
        if (validasiInput()) {
            repositorySiswa.editSiswa(idSiswa, uiStateSiswa.detailSiswa.toDataSiswa())
        }
    }
}
