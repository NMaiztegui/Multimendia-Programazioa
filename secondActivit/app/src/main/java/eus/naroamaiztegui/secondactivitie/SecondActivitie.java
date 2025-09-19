
package eus.naroamaiztegui.secondactivitie;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

public class SecondActivitie extends AppCompatActivity {
    private TextView messageReceived;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.second_activitie);

        messageReceived = findViewById(R.id.recivedMesagge);
        // Recuperar el mensaje
        String message = getIntent().getStringExtra("key");
        messageReceived.setText(message);


    }
}
