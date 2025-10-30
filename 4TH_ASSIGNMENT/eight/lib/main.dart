// lib/main.dart

// We need this special tool for converting things to and from JSON strings.
import 'dart:convert';
import 'package:flutter/material.dart';
// Import the User blueprint we created.
import 'user_model.dart';

void main() {
  runApp(const MyApp());
}

class MyApp extends StatelessWidget {
  const MyApp({super.key});

  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      title: 'JSON Converter',
      theme: ThemeData(
        primarySwatch: Colors.blue,
        useMaterial3: true,
      ),
      home: const JsonConverterScreen(),
    );
  }
}

class JsonConverterScreen extends StatefulWidget {
  const JsonConverterScreen({super.key});

  @override
  State<JsonConverterScreen> createState() => _JsonConverterScreenState();
}

class _JsonConverterScreenState extends State<JsonConverterScreen> {
  // 1. The original Dart object (our neat and tidy User).
  final originalUser = User(
    name: "Ada Lovelace",
    age: 207,
    hobbies: ["Coding", "Mathematics", "Writing"],
  );

  String serializedJson = "Press the button to serialize...";
  User? deserializedUser;

  // --- THE CORE LOGIC ---

  void performSerialization() {
    // 2. Perform Serialization: Dart Object -> JSON Map -> JSON String
    // Step 2a: Convert the Dart object (originalUser) into a Dart Map (dictionary)
    final userMap = originalUser.toJson();

    // Step 2b: Use the 'jsonEncode' tool from dart:convert to turn the Map into a proper JSON string.
    final jsonString = jsonEncode(userMap);

    setState(() {
      serializedJson = jsonString;
      deserializedUser = null; // Clear previous deserialization
    });
  }

  void performDeserialization() {
    // This function runs AFTER serialization, so we have a valid JSON string.

    // Check if we have a JSON string to work with.
    if (serializedJson.startsWith('{')) {
      // 3. Perform Deserialization: JSON String -> JSON Map -> Dart Object

      // Step 3a: Use the 'jsonDecode' tool to turn the JSON string back into a Dart Map.
      final jsonMap = jsonDecode(serializedJson);

      // Step 3b: Use the User.fromJson factory to convert the Dart Map into a new User object.
      final newUser = User.fromJson(jsonMap);

      setState(() {
        deserializedUser = newUser;
      });
    } else {
      // If serialization hasn't run, we show an error.
      setState(() {
        deserializedUser = null;
        serializedJson = "ERROR: Serialize first!";
      });
    }
  }

  // --- THE USER INTERFACE (UI) ---

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        title: const Text('JSON S/D Demo (Manual)'),
        backgroundColor: Colors.blueAccent,
        foregroundColor: Colors.white,
      ),
      body: SingleChildScrollView(
        padding: const EdgeInsets.all(24.0),
        child: Column(
          crossAxisAlignment: CrossAxisAlignment.stretch,
          children: <Widget>[
            // Original Object Display
            Card(
              elevation: 4,
              child: Padding(
                padding: const EdgeInsets.all(16.0),
                child: Column(
                  crossAxisAlignment: CrossAxisAlignment.start,
                  children: [
                    const Text('1. Original Dart Object', style: TextStyle(fontSize: 18, fontWeight: FontWeight.bold, color: Colors.blue)),
                    const SizedBox(height: 8),
                    Text('Name: ${originalUser.name}'),
                    Text('Age: ${originalUser.age}'),
                    Text('Hobbies: ${originalUser.hobbies.join(', ')}'),
                  ],
                ),
              ),
            ),
            const SizedBox(height: 20),

            // Serialization Button
            ElevatedButton.icon(
              onPressed: performSerialization,
              icon: const Icon(Icons.archive),
              label: const Text('Serialize (Pack) Object to JSON String'),
              style: ElevatedButton.styleFrom(
                backgroundColor: Colors.green,
                foregroundColor: Colors.white,
                padding: const EdgeInsets.symmetric(vertical: 15),
              ),
            ),
            const SizedBox(height: 20),

            // Serialized JSON String Display
            Card(
              elevation: 4,
              color: Colors.grey[100],
              child: Padding(
                padding: const EdgeInsets.all(16.0),
                child: Column(
                  crossAxisAlignment: CrossAxisAlignment.start,
                  children: [
                    const Text('2. Serialized JSON String (The Secret Code)', style: TextStyle(fontSize: 16, fontWeight: FontWeight.bold, color: Colors.green)),
                    const SizedBox(height: 8),
                    // This is the actual JSON text!
                    Text(
                      serializedJson,
                      style: const TextStyle(fontFamily: 'monospace', color: Colors.black87),
                    ),
                  ],
                ),
              ),
            ),
            const SizedBox(height: 20),

            // Deserialization Button
            ElevatedButton.icon(
              onPressed: performDeserialization,
              icon: const Icon(Icons.unarchive),
              label: const Text('Deserialize (Unpack) JSON String'),
              style: ElevatedButton.styleFrom(
                backgroundColor: Colors.orange,
                foregroundColor: Colors.white,
                padding: const EdgeInsets.symmetric(vertical: 15),
              ),
            ),
            const SizedBox(height: 20),

            // Deserialized Object Display
            Card(
              elevation: 4,
              color: deserializedUser != null ? Colors.orange[50] : Colors.white,
              child: Padding(
                padding: const EdgeInsets.all(16.0),
                child: Column(
                  crossAxisAlignment: CrossAxisAlignment.start,
                  children: [
                    const Text('3. Deserialized Dart Object', style: TextStyle(fontSize: 18, fontWeight: FontWeight.bold, color: Colors.orange)),
                    const SizedBox(height: 8),
                    if (deserializedUser == null)
                      const Text('Press "Deserialize" to convert the JSON back into a User object.', style: TextStyle(fontStyle: FontStyle.italic)),
                    if (deserializedUser != null)
                      Column(
                        crossAxisAlignment: CrossAxisAlignment.start,
                        children: [
                          Text('Name: ${deserializedUser!.name}'),
                          Text('Age: ${deserializedUser!.age}'),
                          Text('Hobbies: ${deserializedUser!.hobbies.join(', ')}'),
                          const SizedBox(height: 10),
                          const Text('Success! This new object came from the JSON string!', style: TextStyle(fontWeight: FontWeight.bold)),
                        ],
                      ),
                  ],
                ),
              ),
            ),
          ],
        ),
      ),
    );
  }
}
