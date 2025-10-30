// lib/user_model.dart

// 1. This is our blueprint for what a User should look like.
class User {
  final String name;
  final int age;
  final List<String> hobbies;

  // This is the constructor (how we make a new User object).
  User({required this.name, required this.age, required this.hobbies});

  // --- SERIALIZATION (The PACKING process) ---
  // 2. This function converts a User object into a Map (a dictionary of key-value pairs).
  // A Map is easy to turn into a JSON string.
  Map<String, dynamic> toJson() {
    // We match the keys ('name', 'age', 'hobbies') to the values of the User object.
    return {
      'name': name,
      'age': age,
      'hobbies': hobbies,
    };
  }

  // --- DESERIALIZATION (The UNPACKING process) ---
  // 3. This is a special 'factory' constructor that takes a JSON Map and turns it
  // back into a new User object.
  factory User.fromJson(Map<String, dynamic> json) {
    // We take the data from the 'json' Map and use it to build a new User.
    return User(
      // We safely grab the 'name' and tell Dart it must be a String.
      name: json['name'] as String,
      // We safely grab the 'age' and tell Dart it must be an Integer.
      age: json['age'] as int,
      // We safely grab the 'hobbies' and convert it to a List of Strings.
      hobbies: List<String>.from(json['hobbies']),
    );
  }
}
