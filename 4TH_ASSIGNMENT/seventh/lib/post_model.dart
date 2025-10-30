class Post {
  // These are the clean variables where we will store the messy API data
  final int userId;
  final int id;
  final String title;
  final String body;

  // This is the constructor, which is how we create a new Post object
  Post({
    required this.userId,
    required this.id,
    required this.title,
    required this.body,
  });

  // This is a special "factory" that knows how to take the messy JSON map
  // and turn it into a clean Post object using our blueprint.
  factory Post.fromJson(Map<String, dynamic> json) {
    return Post(
      // We grab the value from the 'json' map using the key (e.g., 'userId')
      // and ensure it's the correct type (e.g., 'int').
      userId: json['userId'] as int,
      id: json['id'] as int,
      title: json['title'] as String,
      body: json['body'] as String,
    );
  }
}
