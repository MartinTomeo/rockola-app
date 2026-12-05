package com.example.parcial2.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.parcial2.model.Album
import com.example.parcial2.model.AlbumRepo

class AlbumViewModel : ViewModel() {

    private val _albums =
        MutableLiveData(AlbumRepo.listAlbum)

    val albums: LiveData<List<Album>> = _albums
}