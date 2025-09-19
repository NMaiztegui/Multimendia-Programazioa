package eus.naroamaiztegui.newsecondactivitie;

import android.os.Bundle;
import android.util.Log;
import android.content.Intent;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText sendMessage;
    private Button sendButton;
    private TextView mssRecived, recivedNotification;

    private final ActivityResultLauncher<Intent> startForResult=
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(),
            result->{
                // comprueba si ha recibido algun mensaje de respuesta
                if (result.getResultCode() == RESULT_OK && result.getData() != null){
                    String reply = result.getData().getStringExtra("reply");
                    // si hay respuesta
                    if (reply != null){
                        // mostrar mensaje de ha recibido respuesta
                        recivedNotification.setVisibility(TextView.VISIBLE);
                        // Oculta la notificación después de 2 segundos
                        recivedNotification.postDelayed(() -> {
                            recivedNotification.setVisibility(TextView.GONE);
                        }, 1500);
                        // mostrar el mensaje recibido
                        mssRecived.setText(reply);
                    }else if (result.getResultCode()==RESULT_CANCELED){
                        // si no hay respuesta
                        Log.d("MainActivity", "No ha habido respuesta");
                    }
                }

            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        /*Asignar los ID a las variables*/
        sendMessage = findViewById(R.id.sendMessage);
        sendButton = findViewById(R.id.btnSend);
        mssRecived = findViewById(R.id.msRecived);
        recivedNotification = findViewById(R.id.recivedNotification);

        // button listerner to send the message to the second activity
        sendButton.setOnClickListener(v->{
            String smessage = sendMessage.getText().toString();
            Intent intent = new Intent (MainActivity.this, SecondActivitie.class);
            intent.putExtra("key", smessage);
            startForResult.launch(intent);

        });
    }
}