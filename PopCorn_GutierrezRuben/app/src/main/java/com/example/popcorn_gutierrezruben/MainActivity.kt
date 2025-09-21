package com.example.popcorn_gutierrezruben

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.GridView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    var adapter: PeliculaAdapter? = null
    private lateinit var gridview: GridView
    var peliculas = ArrayList<Pelicula>()


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }





        cargarPeliculas()


        adapter = PeliculaAdapter(this, peliculas)
        gridview.adapter = adapter
    }


    private fun cargarPeliculas() {
        peliculas.add(
            Pelicula(
                titulo = "Bones",
                imagen = R.drawable.bones,
                header = R.drawable.bonesheader,
                sinopsis = "Dr. Temperance Brennan is a brilliant, but lonely, anthropologist whom is approached by an\n" +
                        "ambitious FBI agent, named Seely Booth, to help the bureau solve a series of unsolved crimes by\n" +
                        "identifying the long-dead bodies of missing persons by their bone structure. But both Agent Booth\n" +
                        "\n" +
                        "and Dr. Brennan and her team come up again a variety of interference from red tape, corruption,\n" +
                        "and local noncooperation."
            )
        )
        peliculas.add(
            Pelicula(
                titulo = "Dr. House",
                imagen = R.drawable.drhouse,
                header = R.drawable.drwhoheader,
                sinopsis = "The series follows the life of anti-social, pain killer addict, witty and arrogant medical doctor Gregory\n" +
                        "House (Hugh Laurie) with only half a muscle in his right leg. He and his team of medical doctors try\n" +
                        "to cure complex and rare diseases from very ill ordinary people in the United States of America."
            )
        )
        peliculas.add(
            Pelicula(
                titulo = "Big Hero 6",
                imagen = R.drawable.bighero6,
                header = R.drawable.headerbighero6,
                sinopsis = "When a devastating event befalls the city of San Fransokyo and catapults Hiro into the\n" +
                        "midst of danger, he turns to Baymax and his close friends adrenaline junkie Go Go\n" +
                        "Tomago, neatnik Wasabi, chemistry whiz Honey Lemon and fanboy Fred. Determined to\n" +
                        "uncover the mystery, Hiro transforms his friends into a band of high-tech heroes called\n" +
                        "&quot;Big Hero 6.&quot;"
            )
        )
        peliculas.add(
            Pelicula(
                titulo = "Dr. Who",
                imagen = R.drawable.drwho,
                header = R.drawable.drwhoheader,
                sinopsis = "Traveling across time and space, the immortal time-lord known as &#39;The Doctor&#39; travels across the\n" +
                        "universe with his many companions and his loyal shape-shifting space-ship: The TARDIS. The\n" +
                        "Doctor faces many threats across many generations: from The Daleks, The Cybermen and his time-\n" +
                        "lord adversary The Master to the sinister Davros, creator of The Daleks."
            )
        )
        peliculas.add(
            Pelicula(
                titulo = "Friends",
                imagen = R.drawable.friends,
                header = R.drawable.friendsheader,
                sinopsis = "Rachel Green, Ross Geller, Monica Geller, Joey Tribbiani, Chandler Bing and Phoebe Buffay are\n" +
                        "six 20 something year-olds, living off of one another in the heart of New York City. Over the course\n" +
                        "of ten years, this average group of buddies goes through massive mayhem, family trouble, past and\n" +
                        "future romances, fights, laughs, tears and surprises as they learn what it really means to be a\n" +
                        "friend."
            )
        )
        peliculas.add(
            Pelicula(
                titulo = "Inception",
                imagen = R.drawable.inception,
                header = R.drawable.inceptionheader,
                sinopsis = "Dom Cobb is a skilled thief, the absolute best in the dangerous art of extraction, stealing\n" +
                        "valuable secrets from deep within the subconscious during the dream state, when the\n" +
                        "mind is at its most vulnerable. Cobb&#39;s rare ability has made him a coveted player in this\n" +
                        "treacherous new world of corporate espionage, but it has also made him an international\n" +
                        "fugitive and cost him everything he has ever loved. Now Cobb is being offered a chance at\n" +
                        "redemption. One last job could give him his life back but only if he can accomplish the\n" +
                        "impossible, inception. Instead of the perfect heist, Cobb and his team of specialists have to\n" +
                        "pull off the reverse: their task is not to steal an idea, but to plant one. If they succeed, it\n" +
                        "could be the perfect crime. But no amount of careful planning or expertise can prepare the\n" +
                        "team for the dangerous enemy that seems to predict their every move. An enemy that only\n" +
                        "Cobb could have seen coming."
            )
        )
        peliculas.add(
            Pelicula(
                titulo = "Leap Year",
                imagen = R.drawable.leapyear,
                header = R.drawable.leapyearheader,
                sinopsis = "A woman who has an elaborate scheme to propose to her boyfriend on Leap Day, an Irish\n" +
                        "tradition which occurs every time the date February 29 rolls around, faces a major setback\n" +
                        "when bad weather threatens to derail her planned trip to Dublin. With the help of an\n" +
                        "innkeeper, however, her cross-country odyssey just might result in her getting engaged."
            )
        )
        peliculas.add(
            Pelicula(
                titulo = "Toy Story",
                imagen = R.drawable.toystory,
                header = R.drawable.toystoryheader,
                sinopsis = "Toy Story is about the &#39;secret life of toys&#39; when people are not around. When Buzz\n" +
                        "Lightyear, a space-ranger, takes Woody&#39;s place as Andy&#39;s favorite toy, Woody doesn&#39;t like\n" +
                        "the situation and gets into a fight with Buzz. Accidentaly Buzz falls out the window and\n" +
                        "Woody is accused by all the other toys of having killed him. He has to go out of the house\n" +
                        "to look for him so that they can both return to Andys room. But while on the outside they\n" +
                        "get into all kind of trouble while trying to get home."
            )
        )
        peliculas.add(
            Pelicula(
                titulo = "Smallville",
                imagen = R.drawable.smallville,
                header = R.drawable.smallvilleheader,
                sinopsis = "The numerous miraculous rescues by the local wonder boy Clark have aroused suspicions amongst\n" +
                        "colonials of Smallville. Interestingly, the boy has managed to downplay his acts of various heroic\n" +
                        "egresses in the past. They say he&#39;s either too fast or has a penchant for finding trouble. He was\n" +
                        "found by Martha and Jonathan Kent on the day of the Meteor Shower, and subsequently adopted.\n" +
                        "Clark&#39;s friend Lex Luthor, the only heir of Luthorcorp, has been secretly investigating grounds for\n" +
                        "Clark&#39;s outlandish valor. However, on the face of it, Clark just seems a normal boy who&#39;s slightly\n" +
                        "more secretive than usual."
            )
        )
    }
    class PeliculaAdapter: BaseAdapter{

        var peliculas = ArrayList<Pelicula>()
        var context: Context? = null

        constructor(context: Context, peliculas: ArrayList<Pelicula>)    {
            this.context = context
            this.peliculas = peliculas
        }

        override fun getCount(): Int {
           return peliculas.size
        }

        override fun getItem(p0: Int): Any? {
            return peliculas[p0]
        }

        override fun getItemId(p0: Int): Long {
            return p0.toLong()
        }

        override fun getView(p0: Int, p1: View?, p2: ViewGroup?): View{
            var pelicula = peliculas[p0]
            var inflator = context!!.getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
            var vista = inflator.inflate(R.layout.pelicula, null)
            vista.iv_pelicula.setImageResource(pelicula.imagen)
            vista.tv_nombre_pelicula.setText(pelicula.titulo)

            vista.iv_pelicula.setOnClickListener(){
                var intent = Intent(context, DetallePelicula::class.java)
                intent.putExtra("titulo", pelicula.titulo)
                intent.putExtra("image", pelicula.imagen)
                intent.putExtra("header", pelicula.header)
                intent.putExtra("sinopsis", pelicula.sinopsis)
                context!!.startActivity(intent)

            }
            return vista
        }

    }
}