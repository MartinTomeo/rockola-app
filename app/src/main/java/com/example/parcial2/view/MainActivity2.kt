package com.example.parcial2.view

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AlertDialog
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.parcial2.adapter.SongAdapter
import com.example.parcial2.databinding.ActivityMain2Binding
import androidx.core.content.IntentCompat
import com.example.parcial2.model.Album
import androidx.activity.viewModels
import com.example.parcial2.viewmodel.SongViewModel

class MainActivity2 : AppCompatActivity() {

    private lateinit var binding: ActivityMain2Binding
    private val songViewModel: SongViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMain2Binding.inflate(layoutInflater)
        setContentView(binding.root)

        val albumId = intent.getIntExtra("album_id", -1)


        binding.root.layoutManager =
            LinearLayoutManager(this)

        songViewModel.album.observe(this) { album ->

            if (album == null) {
                finish()
                return@observe
            }

            binding.root.adapter =
                SongAdapter(album.songs, album.cover) { song ->
                    showSongDialog(song, album.author)
                }

        }

        songViewModel.loadAlbum(albumId)

    }

    private fun showSongDialog(
        song: String,
        author: String
    ) {
        AlertDialog.Builder(this)
            .setTitle("Song Details")
            .setMessage("Author: $author\nSong: $song")
            .setPositiveButton("OK", null)
            .show()
    }
}