package com.example.parcial2.model

class AlbumRepo {
    companion object{
        val listAlbum = listOf(
            Album(id = 1 ,title = "Ten", author = "Pearl Jam"
                ,cover = "https://upload.wikimedia.org/wikipedia/en/2/2d/PearlJam-Ten2.jpg"
                ,year = 1992
                , songs = listOf("Once",
                "Alive",
                "Slough",
                "Ocean",
                "Porch",
                "Treeline",
                "Wash",
                "Release",
                "Jeremy",
                "Black")
            ),
            Album(id = 2, title = "Appetite for destruction", author = "Guns and Roses"
                ,cover = "https://upload.wikimedia.org/wikipedia/en/6/60/GunsnRosesAppetiteforDestructionalbumcover.jpg"
                ,year = 1987
                ,songs = listOf("Welcome to the Jungle",
                    "It's So Easy",
                    "Nightrain",
                    "Out ta Get Me",
                    "Mr. Brownstone",
                    "Paradise City",
                    "My Michelle",
                    "Think About You",
                    "Sweet Child o' Mine",
                    "You're Crazy",
                    "Anything Goes")
            ),
            Album(id = 3, title = "De entorno", author = "Almafuerte"
                , cover = "https://upload.wikimedia.org/wikipedia/en/1/10/Del_entorno.jpg"
                ,year = 1996
                ,songs = listOf("Del entorno",
                    "Lucero del alba",
                    "Hacia el abismo",
                    "Por nacer",
                    "Amistades de tierra adentro",
                    "Los delirios del defacto",
                    "Espiando el cielo",
                    "Viejo loco",
                    "Del pasado",
                    "Y no me olvidaré"
                )
            )
        )

        fun getAlbumById(id: Int): Album? {
            return listAlbum.find { it.id == id }
        }


    }



}