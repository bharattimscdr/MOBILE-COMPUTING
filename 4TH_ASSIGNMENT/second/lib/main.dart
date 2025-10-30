import 'package:flutter/material.dart';

// 1. The main function is the first thing Flutter runs.
void main() {
  // runApp takes the main widget of our application and displays it.
  runApp(const MyApp());
}

// 2. This is the root of our application. It's a StatelessWidget
//    because the basic look and feel of the app won't change.
class MyApp extends StatelessWidget {
  // Every widget needs a constructor (the blue text) that is "const"
  // if it's a StatelessWidget.
  const MyApp({super.key});

  @override
  Widget build(BuildContext context) {
    // MaterialApp is a special widget that sets up the look and feel
    // of a standard Android/iOS app (like the title bar and colors).
    return MaterialApp(
      title: 'Stateless Widget Demo',
      // <<< NEW LINE ADDED HERE to remove the debug banner! >>>
      debugShowCheckedModeBanner: false,
      // We set the main color scheme.
      theme: ThemeData(
        primarySwatch: Colors.blue,
      ),
      // The 'home' is the main screen of our app.
      home: const HomeScreen(),
    );
  }
}

// 3. This is the main screen (Scaffold) of our app.
//    It is also a StatelessWidget because the layout of the screen
//    (Title, body background) is fixed.
class HomeScreen extends StatelessWidget {
  const HomeScreen({super.key});

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        title: const Text('Stateless Widget Example'),
        centerTitle: true,
      ),
      // The body of the screen holds the main content.
      body: const Center(
        child: WelcomeCard(), // <<< This is our demonstration widget!
      ),
    );
  }
}

// 4. *** OUR STATLESS WIDGET DEMO CLASS ***
//    A Stateless Widget is like a printed sign—it just shows data
//    and cannot change that data on its own.
class WelcomeCard extends StatelessWidget {
  // The 'const' keyword is a big hint that this is stateless.
  const WelcomeCard({super.key});

  // The 'build' method describes the UI (what it looks like).
  @override
  Widget build(BuildContext context) {
    return Card(
      // The card will have a nice blue color.
      color: Colors.lightBlue.shade50,
      // We make the corners rounded.
      shape: RoundedRectangleBorder(
        borderRadius: BorderRadius.circular(15.0),
      ),
      elevation: 4.0, // Gives the card a nice shadow (lifted look).
      margin: const EdgeInsets.all(20.0), // Space around the card.
      child: Padding(
        padding: const EdgeInsets.all(30.0),
        child: Column(
          // Makes the card only as tall as its content.
          mainAxisSize: MainAxisSize.min,
          children: <Widget>[
            // A simple, fixed icon.
            const Icon(
              Icons.info_outline,
              size: 50,
              color: Colors.blue,
            ),
            const SizedBox(height: 15), // Small space
            // This Text widget is the fixed content.
            // It will NEVER change as long as the app is running.
            const Text(
              'Hello! This is a StatelessWidget.',
              style: TextStyle(
                fontSize: 18,
                fontWeight: FontWeight.bold,
                color: Colors.blueGrey,
              ),
              textAlign: TextAlign.center,
            ),
            const SizedBox(height: 10),
            const Text(
              'It displays information that remains constant.',
              style: TextStyle(
                fontSize: 14,
                color: Colors.grey,
              ),
              textAlign: TextAlign.center,
            ),
          ],
        ),
      ),
    );
  }
}
