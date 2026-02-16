package com.example.ocena;
import androidx.appcompat.app.AppCompatActivity;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.RatingBar;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    RatingBar ratingBar;
    TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ratingBar = findViewById(R.id.ratingBar);
        tvResult = findViewById(R.id.tvResult);

        ratingBar.setOnRatingBarChangeListener(
                new RatingBar.OnRatingBarChangeListener() {
                    @Override
                    public void onRatingChanged(RatingBar ratingBar,
                                                float rating,
                                                boolean fromUser) {

                        tvResult.setText("Ocena: " + rating + "/5");

                        if (rating < 2.5) {
                            tvResult.setText("Słabo (" + rating + "/5)");
                            tvResult.setTextColor(Color.RED);

                        } else if (rating <= 4.0) {
                            tvResult.setText("OK (" + rating + "/5)");
                            tvResult.setTextColor(Color.rgb(255, 165, 0)); // pomarańczowy

                        } else {
                            tvResult.setText("Super! (" + rating + "/5)");
                            tvResult.setTextColor(Color.GREEN);
                        }
                    }
                });
    }
}
