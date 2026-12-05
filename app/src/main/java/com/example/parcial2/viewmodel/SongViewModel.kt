package com.example.parcial2.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.parcial2.model.Album
import com.example.parcial2.model.AlbumRepo

class SongViewModel : ViewModel() {

    private val _album = MutableLiveData<Album>()
    val album: LiveData<Album> = _album

    fun loadAlbum(id: Int) {
        _album.value = AlbumRepo.getAlbumById(id)
    }
}