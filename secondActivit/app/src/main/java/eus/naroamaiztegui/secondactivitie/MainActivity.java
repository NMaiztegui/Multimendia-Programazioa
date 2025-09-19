package eus.naroamaiztegui.secondactivitie;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText sendMessage;
    private Button sendButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        /*Asignar los ID a las variables*/
        sendMessage = findViewById(R.id.sendMessage);
        sendButton = findViewById(R.id.btnSend);

        // button listerner to send the message to the second activity
        sendButton.setOnClickListener(v->{
            String smessage = sendMessage.getText().toString();
            Intent intent = new Intent (MainActivity.this, SecondActivitie.class);
            intent.putExtra("key", smessage);
            startActivity(intent);

        });
    }
}