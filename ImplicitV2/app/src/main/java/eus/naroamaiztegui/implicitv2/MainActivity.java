package eus.naroamaiztegui.implicitv2;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Log;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import eus.naroamaiztegui.implicitv2.databinding.ActivityMainBinding;
import androidx.core.content.FileProvider;

import java.io.File;
import java.io.IOException;

public class MainActivity extends AppCompatActivity {

    ActivityMainBinding binding;
    private Uri photoUri;
    private ActivityResultLauncher<Intent> takePictureLauncher;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // urls
        binding.btnOpenWeb.setOnClickListener(v ->{
            //coger el texto de la url- trim() para quitar espacios
            String url = binding.webUrl.getText().toString().trim();

            // si url esta vacio no hacer nada
            if (url.isEmpty()){
                Log.d("info", "URL vacio");
                return;
            };
            // URLa http:// edo https://-rekin hasten ez bada, automatikoki gehitu
            if (!url.startsWith("http://") && !url.startsWith("https://")) {
                url = "http://" + url;
            }
            // convertir el string a uri
            Uri webpage = Uri.parse(url);

            // crear el intent
            Intent intent = new Intent(Intent.ACTION_VIEW, webpage);
            startActivity(intent);
        });

        //google location
        binding.btnOpenLocation.setOnClickListener(v->{
            //coger el texto
            String location = binding.locationTxt.getText().toString();

            // si location vacio
            if (location.isEmpty()){
                Toast.makeText(MainActivity.this, "Kokapena idatzi mesedez", Toast.LENGTH_SHORT).show();
                return;
            }
            // Uri "geo:" eskemarekin sortu --> Maps aplikazioak ulertzen du
            // q= parametroarekin bilaketa egiten du
            Uri gmmIntentUri = Uri.parse("geo:0,0?q=" + Uri.encode(location));
            Intent mapIntent = new Intent(Intent.ACTION_VIEW, gmmIntentUri);
            mapIntent.setPackage("com.google.android.apps.maps");
            startActivity(mapIntent);

        });
        // share text
        binding.btnShareTxt.setOnClickListener(v->{
            String txtToShare=binding.textToShare.getText().toString();
            if (txtToShare.isEmpty()){
                Toast.makeText(MainActivity.this, "Testua idatzi mesedez", Toast.LENGTH_SHORT).show();
                return;
            }
            Intent sendTextIntent = new Intent();
            // indica al intent que su acción será enviar algo
            sendTextIntent.setAction(Intent.ACTION_SEND);
            //EXTRA_TEXT → es la clave estándar para decir "este es el texto a compartir".
            sendTextIntent.putExtra(Intent.EXTRA_TEXT, txtToShare);
            //Define el tipo de dato que vas a compartir.
            sendTextIntent.setType("text/plain");
            //Crea un selector (chooser): una ventana emergente que te permite elegir con qué aplicación quieres compartir el texto (WhatsApp, Gmail, Telegram, etc.).
            Intent shareIntent = Intent.createChooser(sendTextIntent, null);
            //Lanza el imtent
            startActivity(shareIntent);
        });

        // USE TEH CAMERA
        takePictureLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK && photoUri != null) {
                        binding.imageView.setImageURI(photoUri);
                    }
                }
        );

        binding.btnTakePhoto.setOnClickListener( v->{
            // Crear archivo temporal para la foto
            File photoFile = new File(getExternalFilesDir("Pictures"),
                    "foto_" + System.currentTimeMillis() + ".jpg");
            try {
                if (!photoFile.exists()) photoFile.createNewFile();
            } catch (IOException e) {
                Toast.makeText(MainActivity.this, "Error al crear el archivo", Toast.LENGTH_SHORT).show();
                return;
            }
            // Crear Uri con FileProvider
            photoUri = FileProvider.getUriForFile(
                    MainActivity.this,
                    getPackageName() + ".fileprovider",
                    photoFile
            );
            Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
            intent.putExtra(MediaStore.EXTRA_OUTPUT, photoUri);
            takePictureLauncher.launch(intent);

        });


    }
}