package unipiloto.edu.co.myconstrainlayout;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.ParseException;
import java.text.SimpleDateFormat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void onSubmitRequest(View view){
        //ids: employee_name_hint, fuel_types, fuel_quantity_hint, date_hint, observations_hint
        EditText employeeName = findViewById(R.id.employee_name_hint);
        Spinner fuelType = findViewById(R.id.fuel_types);
        EditText fuelQuantity = findViewById(R.id.fuel_quantity_hint);
        EditText date = findViewById(R.id.date_hint);
        String dateString = date.getText().toString();
        EditText observations = findViewById(R.id.observations_hint);

        if (employeeName.getText().toString().isEmpty() ||
                fuelQuantity.getText().toString().isEmpty() ||
                date.getText().toString().isEmpty()){
                Toast.makeText(this, R.string.request_error, Toast.LENGTH_LONG).show();
                return;
        }

        @SuppressLint("SimpleDateFormat") SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        sdf.setLenient(false);

        try {
            sdf.parse(dateString);
        } catch (ParseException e) {
            Toast.makeText(this, R.string.invalid_date_format, Toast.LENGTH_SHORT).show();
            return;
        }

        if (observations.getText().toString().isEmpty()){
            Toast.makeText(this, R.string.request_success_without_observations, Toast.LENGTH_LONG).show();
        }else {
            Toast.makeText(this, R.string.request_success, Toast.LENGTH_LONG).show();

        }
        employeeName.setText("");
        fuelType.setSelection(0);
        fuelQuantity.setText("");
        date.setText("");
        observations.setText("");
    }
}