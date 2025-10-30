package com.example.co_1_14;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
// Important! We need to use the androidx Fragment class
import androidx.fragment.app.Fragment;

// Step 4.1: Make this class a Fragment by extending Fragment
public class MessageFragment extends Fragment {

    // Step 4.2: This is the special method where the fragment connects to its design
    // The onCreateView is like the 'onCreate' for an Activity.
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        // Step 4.3: Tell the Fragment to use the fragment_message.xml design.
        // R.layout.fragment_message points to the XML file we created.
        View view = inflater.inflate(R.layout.fragment_message, container, false);

        return view; // Return the design, ready to be shown!
    }
}