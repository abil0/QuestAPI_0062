package com.example.mydatasiswa.viewmodel

class EditViewModel {
    private fun validasiInput(uiState: DetailSiswa = uiStateSiswa.detailSiswa): Boolean{
        returm with(uiState){
            nama.isNotBlank() && alamat.isNotBlank() && telpon.isNotBlank()
        }
    }


    suspend fun editSatuSiswa(){
        if (validasiInput(uiStateSiswa.detailSiswa)){
            val call: Response<Void> = repositoryDataSiswa.editSatuSiswa(
                idSiswa
                uiStateSiswa.detailSiswa.toDataSiswa()
            )
            if (call.isSuccessful){
                println("Update Sukses: ${call.message()}")
            }
            else{
                println("Update Erorr: ")
            }
        }
    }
}



