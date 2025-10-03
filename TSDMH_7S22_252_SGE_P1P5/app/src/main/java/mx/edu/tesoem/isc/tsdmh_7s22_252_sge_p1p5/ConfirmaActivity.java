package mx.edu.tesoem.isc.tsdmh_7s22_252_sge_p1p5;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ConfirmaActivity extends AppCompatActivity {
    Button btn1p2, btn2p2;
    TextView lblnombre;
    private String nombreRecibido = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_confirma);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        btn1p2 = findViewById(R.id.btn1p2);
        btn2p2 = findViewById(R.id.btn2p2);
        lblnombre = findViewById(R.id.lblsaludo);


        Bundle datos = getIntent().getExtras();
        if (datos != null) {
            nombreRecibido = datos.getString("nombre", "");
        }

        lblnombre.setText("");


        btn1p2.setOnClickListener(v -> {
            Intent intentDeRegreso = new Intent();
            String saludo = "Bienvenido " + nombreRecibido;
            intentDeRegreso.putExtra("Saludo", saludo);
            setResult(RESULT_OK, intentDeRegreso);
            finish();
        });


        btn2p2.setOnClickListener(v -> {
            setResult(RESULT_CANCELED);
            finish();
        });
    }
}
