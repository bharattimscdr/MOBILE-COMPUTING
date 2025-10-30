package com.example.co2_3;

import androidx.appcompat.app.AppCompatActivity;

import android.net.Uri;
import android.os.Bundle;
import android.widget.MediaController;
import android.widget.VideoView;

public class MainActivity extends AppCompatActivity {

    // 1. Declare the VideoView object
    private VideoView videoPlayerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // This line connects the Java code to the XML layout (activity_main.xml)
        setContentView(R.layout.activity_main);

        // 2. Find the VideoView in the layout using its ID
        videoPlayerView = findViewById(R.id.video_player_view);

        // 3. Define the path (URI) of the video file
        // R.raw.my_video refers to the my_video.mp4 file inside the res/raw folder
        // The resource ID R.raw.my_video is automatically generated when you added the file.
        String videoPath = "android.resource://" + getPackageName() + "/" + R.raw.my_video;
        Uri uri = Uri.parse(videoPath);

        // 4. Set the URI to the VideoView
        videoPlayerView.setVideoURI(uri);

        // 5. Create a MediaController (this provides the controls like play/pause/seek bar)
        MediaController mediaController = new MediaController(this);

        // 6. Attach the MediaController to the VideoView
        videoPlayerView.setMediaController(mediaController);

        // 7. Make the MediaController anchor to the VideoView
        mediaController.setAnchorView(videoPlayerView);

        // 8. Set up a listener to automatically start playing when the video is prepared
        videoPlayerView.setOnPreparedListener(mp -> {
            // Optional: You can loop the video by setting setLooping(true)
            mp.setLooping(true);
            // Start playing the video
            videoPlayerView.start();
        });

        // 9. Handle errors (optional but good practice)
        videoPlayerView.setOnErrorListener((mp, what, extra) -> {
            // Log the error for debugging purposes
            System.err.println("Video Error: " + what + ", " + extra);
            // Return true to indicate that the error has been handled
            return true;
        });
    }
}
