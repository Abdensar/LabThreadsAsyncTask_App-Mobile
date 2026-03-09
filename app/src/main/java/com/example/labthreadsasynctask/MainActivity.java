package com.example.labthreadsasynctask;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // 1) UI References
    private TextView txtStatus;
    private ProgressBar progressBar;
    private ImageView img;

    // 2) Handler for UI thread communication
    private Handler mainHandler;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // A) Link XML views to Java
        txtStatus = findViewById(R.id.txtStatus);
        progressBar = findViewById(R.id.progressBar);
        img = findViewById(R.id.img);

        Button btnLoadThread = findViewById(R.id.btnLoadThread);
        Button btnCalcAsync = findViewById(R.id.btnCalcAsync);
        Button btnToast = findViewById(R.id.btnToast);

        // B) Create Handler connected to UI thread
        mainHandler = new Handler(Looper.getMainLooper());

        // C) Toast button - tests UI responsiveness
        btnToast.setOnClickListener(v ->
                Toast.makeText(getApplicationContext(),
                        "UI réactive", Toast.LENGTH_SHORT).show()
        );

        // D) Thread button - will implement next
        btnLoadThread.setOnClickListener(v ->
                loadImageViewWithThread()
        );

        // E) AsyncTask button - will implement later
        btnCalcAsync.setOnClickListener(v ->
                new HeavyCalcTask().execute()
        );
    }

    // We'll add the Thread method here in STEP 5
    private void loadImageViewWithThread() {
        // 1) Show ProgressBar (UI thread)
        progressBar.setVisibility(View.VISIBLE);
        progressBar.setProgress(0);
        txtStatus.setText("Statut : chargement image...");

        // 2) Create a background thread
        new Thread(() -> {
            // 3) Simulate long work (e.g., downloading)
            try {
                Thread.sleep(1000); // 1 second delay
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            // 4) Load image in background
            Bitmap bitmap = BitmapFactory.decodeResource(getResources(),
                    R.mipmap.ic_launcher);

            // 5) Return to UI thread to update views
            mainHandler.post(() -> {
                img.setImageBitmap(bitmap);
                progressBar.setVisibility(View.INVISIBLE);
                txtStatus.setText("Statut : image chargée (Thread)");
            });
        }).start(); // 6) Start the thread
    }
    // We'll add the AsyncTask class here in STEP 6
    private class HeavyCalcTask extends AsyncTask<Void, Integer, Long> {

        // 1) Before background work - UI thread
        @Override
        protected void onPreExecute() {
            progressBar.setVisibility(View.VISIBLE);
            progressBar.setProgress(0);
            txtStatus.setText("Statut : calcul lourd...");
        }

        // 2) Background work - Worker thread
        @Override
        protected Long doInBackground(Void... voids) {
            long result = 0;
            for (int i = 1; i <= 100; i++) {
                // Simulation of heavy calculation
                for (int k = 0; k <= 200000; k++) {
                    result += (i * k) % 7;
                }
                // Update progress (calls onProgressUpdate)
                publishProgress(i);
            }
            return result;
        }

        // 3) Progress updates - UI thread
        @Override
        protected void onProgressUpdate(Integer... values) {
            progressBar.setProgress(values[0]);
        }

        // 4) After background work - UI thread
        @Override
        protected void onPostExecute(Long result) {
            progressBar.setVisibility(View.INVISIBLE);
            txtStatus.setText("Statut : calcul terminé résultat = " + result);
        }
    }
}