import 'package:flutter/material.dart';

// 1. The main function starts the app.
void main() {
  runApp(const MyApp());
}

// 2. MyApp is a StatelessWidget (it doesn't need to change).
// It just sets up the basic look (MaterialApp).
class MyApp extends StatelessWidget {
  const MyApp({super.key});

  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      title: 'TIMSCDR MCA Stateful Widget Demo',
      theme: ThemeData(
        // Set the primary color for a clean look
        primarySwatch: Colors.blueGrey,
        useMaterial3: true,
      ),
      // We set our StatefulWidget as the home screen.
      home: const CounterScreen(title: 'Stateful Widget Example'),
    );
  }
}

// ====================================================================
// 3. THE STATEFUL WIDGET
// This widget is the "frame" or "container" that can hold changing data.
// It is IMMUTABLE itself, but it creates a separate mutable State object.
// ====================================================================
class CounterScreen extends StatefulWidget {
  // A StatefulWidget often has properties (like the title) which are final (unchangeable).
  final String title;
  const CounterScreen({super.key, required this.title});

  // The createState method is the only way a StatefulWidget interacts with State.
  // It tells Flutter which State object to create and link to this widget.
  @override
  State<CounterScreen> createState() => _CounterScreenState();
}

// ====================================================================
// 4. THE STATE CLASS
// This is where the actual "state" (the changeable data) is held.
// This object is MUTABLE, and its build method is called every time
// the data changes.
// ====================================================================
class _CounterScreenState extends State<CounterScreen> {
  // This is the changeable data (the state). We start it at 0.
  int _counter = 0;

  // This function is called when the Floating Action Button is pressed.
  void _incrementCounter() {
    // The setState() function is the MOST IMPORTANT part of a Stateful Widget.
    // 1. It tells Flutter that the internal state (_counter) is about to change.
    // 2. It runs the code inside its curly braces, changing the data.
    // 3. MOST CRITICALLY: It tells Flutter to immediately re-run the
    //    build() method below, which redraws the screen with the new value.
    setState(() {
      _counter++; // Change the data
    });
  }

  @override
  Widget build(BuildContext context) {
    // The build method is executed whenever setState() is called.
    return Scaffold(
      appBar: AppBar(
        // Use the title passed from the parent widget
        title: Text(widget.title),
        backgroundColor: Theme.of(context).colorScheme.inversePrimary,
      ),
      body: Center(
        child: Column(
          mainAxisAlignment: MainAxisAlignment.center,
          children: <Widget>[
            const Text(
              'The current count is:',
              style: TextStyle(fontSize: 20, color: Colors.black54),
            ),
            // Display the current value of the state variable (_counter)
            Text(
              '$_counter',
              style: Theme.of(context).textTheme.headlineLarge?.copyWith(
                fontSize: 72,
                fontWeight: FontWeight.w800,
                color: Colors.blueGrey,
              ),
            ),
            const SizedBox(height: 20),
            ElevatedButton.icon(
              onPressed: _incrementCounter,
              icon: const Icon(Icons.add),
              label: const Text('Increase Count'),
              style: ElevatedButton.styleFrom(
                padding: const EdgeInsets.symmetric(horizontal: 30, vertical: 15),
                textStyle: const TextStyle(fontSize: 18),
                shape: RoundedRectangleBorder(borderRadius: BorderRadius.circular(10)),
              ),
            ),
          ],
        ),
      ),
      // FloatingActionButton is another way to trigger the state change.
      floatingActionButton: FloatingActionButton(
        onPressed: _incrementCounter, // Call the function that uses setState()
        tooltip: 'Increment',
        child: const Icon(Icons.add_circle_outline, size: 30),
      ),
    );
  }
}
