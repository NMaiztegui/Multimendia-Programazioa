package eus.naroamaiztegui.newsecondactivitie;




import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class SecondActivitie extends AppCompatActivity {
    private TextView messageReceived, recivedNotification;
    private EditText responseMessage;
    private Button sendBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activitie_second);

        messageReceived = findViewById(R.id.recivedMesagge);
        recivedNotification= findViewById(R.id.recivedNotification);
        responseMessage = findViewById(R.id.responseText);
        sendBtn = findViewById(R.id.btnSend);

        // Mostrar menssaje recibido de ManinActivity
        String message = getIntent().getStringExtra("key");
        if (message != null) {
            messageReceived.setText(message);
            recivedNotification.setVisibility(TextView.VISIBLE);
            // Oculta la notificación después de 2 segundos
            recivedNotification.postDelayed(() -> {
                recivedNotification.setVisibility(TextView.GONE);
            }, 1500);
        };
        // enviar respuesta a MainActivity
        sendBtn.setOnClickListener(v->{
            String rmessage = responseMessage.getText().toString();
            Intent intent = new Intent();
            intent.putExtra("reply", rmessage);
            setResult(RESULT_OK, intent);
            finish();
        });



    }
}

