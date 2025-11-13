package com.example.profilemanager;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;

public class MainActivity extends AppCompatActivity {

    ImageView avatarImage;
    EditText nameInput, postalInput;

    ActivityResultLauncher<Intent> avatarLauncher =
            registerForActivityResult(
                    new ActivityResultContracts.StartActivityForResult(),
                    result -> {
                        if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                            int selectedId = result.getData().getIntExtra("selectedFlag", 0);
                            avatarImage.setImageResource(selectedId);
                        }
                    }
            );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        avatarImage = findViewById(R.id.avatarImage);
        nameInput = findViewById(R.id.nameInput);
        postalInput = findViewById(R.id.postalInput);

        avatarImage.setOnClickListener(v -> openAvatarSelector());
    }

    private void openAvatarSelector() {
        Intent intent = new Intent(MainActivity.this, ProfileActivity.class);
        avatarLauncher.launch(intent);
    }

    public void OnOpenInGoogleMaps(View view) {
        String postal = postalInput.getText().toString();
        if (postal.isEmpty()) return;
        Uri mapUri = Uri.parse("geo:0,0?q=" + Uri.encode(postal));
        Intent mapIntent = new Intent(Intent.ACTION_VIEW, mapUri);
        mapIntent.setPackage("com.google.android.apps.maps");
        startActivity(mapIntent);
    }
}
