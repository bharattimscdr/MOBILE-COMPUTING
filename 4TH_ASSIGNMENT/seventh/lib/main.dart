import 'dart:convert';
import 'package:flutter/material.dart';
// We need to import our "Internet Helper" tool (http)
import 'package:http/http.dart' as http;

// We need to import the Post blueprint we just created
import 'post_model.dart';

// -----------------------------------------------------------------------------
// 1. THE MAIN WIDGET
// -----------------------------------------------------------------------------

void main() {
  runApp(const MyApp());
}

class MyApp extends StatelessWidget {
  const MyApp({super.key});

  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      title: 'REST API Fetcher',
      debugShowCheckedModeBanner: false,
      theme: ThemeData(
        primarySwatch: Colors.indigo,
        visualDensity: VisualDensity.adaptivePlatformDensity,
        fontFamily: 'Inter',
        useMaterial3: true, // Use modern Material 3 design
      ),
      home: const PostListPage(title: 'TIMSCDR REST API Demo'),
    );
  }
}

class PostListPage extends StatefulWidget {
  const PostListPage({super.key, required this.title});
  final String title;

  @override
  State<PostListPage> createState() => _PostListPageState();
}

class _PostListPageState extends State<PostListPage> {
  // This holds the promise of the list of posts (used by GET)
  late Future<List<Post>> futurePosts;

  // State to track the result of POST, PUT, DELETE actions
  String apiActionStatus = 'Click POST, PUT, or DELETE to test the methods.';

  // The base URL for the API. We use a testing endpoint.
  final String apiUrl = 'https://jsonplaceholder.typicode.com/posts';


  @override
  void initState() {
    super.initState();
    // Start the internet fetching job (GET) right when the screen is built!
    futurePosts = fetchPosts();
  }

  // ---------------------------------------------------------------------------
  // REST API METHODS IMPLEMENTATION
  // ---------------------------------------------------------------------------

  // 1. GET (READ) METHOD - Function to retrieve data
  // This is the function already used in your FutureBuilder
  Future<List<Post>> fetchPosts() async {
    final response = await http.get(Uri.parse(apiUrl));

    if (response.statusCode == 200) {
      final List<dynamic> jsonList = jsonDecode(response.body);
      return jsonList.map((json) => Post.fromJson(json)).toList();
    } else {
      throw Exception('Failed to load posts (Status Code: ${response.statusCode})');
    }
  }

  // 2. POST (CREATE) METHOD - Function to send new data
  Future<void> postExample() async {
    setState(() => apiActionStatus = 'Sending POST request to create a new post...');

    final response = await http.post(
      Uri.parse(apiUrl),
      headers: <String, String>{
        'Content-Type': 'application/json; charset=UTF-8',
      },
      // This is the new JSON data we are sending to be created on the server
      body: jsonEncode(<String, dynamic>{
        'title': 'New MCA Topic Added via POST',
        'body': 'This post was successfully sent to the API.',
        'userId': 101, // Custom user ID
      }),
    );

    if (response.statusCode == 201) {
      // 201 means "Created" - Success!
      final newPostId = jsonDecode(response.body)['id'];
      setState(() => apiActionStatus = '✅ POST Success! Created new item with mock ID: $newPostId');
    } else {
      setState(() => apiActionStatus = '❌ POST Failed (Status Code: ${response.statusCode})');
    }
  }

  // 3. PUT (UPDATE) METHOD - Function to replace existing data (ID 1)
  Future<void> putExample() async {
    setState(() => apiActionStatus = 'Sending PUT request to update Post ID 1...');

    // We target a specific resource, Post with ID 1, using the URL /posts/1
    final response = await http.put(
      Uri.parse('$apiUrl/1'),
      headers: <String, String>{
        'Content-Type': 'application/json; charset=UTF-8',
      },
      // This data will completely REPLACE Post ID 1
      body: jsonEncode(<String, dynamic>{
        'id': 1,
        'title': 'PUT: Completely Replaced by TIMSCDR App',
        'body': 'This content replaces the original Post 1 body.',
        'userId': 1,
      }),
    );

    if (response.statusCode == 200) {
      // 200 means "OK" - Success!
      setState(() => apiActionStatus = '✅ PUT Success! Post ID 1 completely updated.');
    } else {
      setState(() => apiActionStatus = '❌ PUT Failed (Status Code: ${response.statusCode})');
    }
  }

  // 4. DELETE METHOD - Function to remove existing data (ID 1)
  Future<void> deleteExample() async {
    setState(() => apiActionStatus = 'Sending DELETE request for Post ID 1...');

    // We target a specific resource, Post with ID 1, using the URL /posts/1
    final response = await http.delete(
      Uri.parse('$apiUrl/1'),
      headers: <String, String>{
        'Content-Type': 'application/json; charset=UTF-8',
      },
    );

    if (response.statusCode == 200) {
      // 200 means "OK" (sometimes 204 "No Content" is also used) - Success!
      setState(() => apiActionStatus = '✅ DELETE Success! Post ID 1 is now removed (from the server\'s perspective).');
    } else {
      setState(() => apiActionStatus = '❌ DELETE Failed (Status Code: ${response.statusCode})');
    }
  }


  // ---------------------------------------------------------------------------
  // WIDGET BUILD (UI)
  // ---------------------------------------------------------------------------

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        title: Text(widget.title),
        backgroundColor: Colors.indigo.shade700,
        foregroundColor: Colors.white,
      ),
      body: Column(
        children: [
          // 1. Status Bar for Action Results
          Container(
            padding: const EdgeInsets.all(12.0),
            color: Colors.indigo.shade100,
            width: double.infinity,
            child: Text(
              apiActionStatus,
              style: TextStyle(
                fontWeight: FontWeight.w600,
                color: apiActionStatus.startsWith('❌') ? Colors.red.shade900 : Colors.indigo.shade900,
              ),
              textAlign: TextAlign.center,
            ),
          ),

          // 2. Action Buttons (POST, PUT, DELETE)
          Padding(
            padding: const EdgeInsets.symmetric(horizontal: 8.0, vertical: 10.0),
            child: Row(
              mainAxisAlignment: MainAxisAlignment.spaceEvenly,
              children: [
                _buildActionButton('POST', Colors.green.shade600, postExample),
                _buildActionButton('PUT', Colors.orange.shade600, putExample),
                _buildActionButton('DELETE', Colors.red.shade600, deleteExample),
                // Re-fetch button acts as an explicit GET call
                _buildActionButton('GET', Colors.indigo.shade600, () {
                  setState(() {
                    futurePosts = fetchPosts();
                    apiActionStatus = 'Data re-fetched using GET method.';
                  });
                }),
              ],
            ),
          ),

          // 3. The Main List Viewer (uses FutureBuilder for the GET data)
          Expanded(
            child: Center(
              child: FutureBuilder<List<Post>>(
                future: futurePosts,
                builder: (context, snapshot) {

                  // State A: Waiting
                  if (snapshot.connectionState == ConnectionState.waiting) {
                    return const Column(
                      mainAxisAlignment: MainAxisAlignment.center,
                      children: [
                        CircularProgressIndicator(color: Colors.indigo),
                        Padding(
                          padding: EdgeInsets.only(top: 16.0),
                          child: Text('Fetching data from the API (GET)...'),
                        ),
                      ],
                    );
                  }

                  // State B: Error
                  else if (snapshot.hasError) {
                    return Padding(
                      padding: const EdgeInsets.all(24.0),
                      child: Text(
                        'Error: ${snapshot.error}',
                        textAlign: TextAlign.center,
                        style: const TextStyle(color: Colors.red, fontSize: 16),
                      ),
                    );
                  }

                  // State C: Success
                  else if (snapshot.hasData) {
                    final posts = snapshot.data!;

                    return ListView.builder(
                      padding: const EdgeInsets.all(8.0),
                      itemCount: posts.length,
                      itemBuilder: (context, index) {
                        final post = posts[index];
                        return _buildPostCard(post);
                      },
                    );
                  }

                  return const Text('No posts available.');
                },
              ),
            ),
          ),
        ],
      ),
    );
  }

  // Helper function to build the action buttons
  Widget _buildActionButton(String text, Color color, VoidCallback onPressed) {
    return Expanded(
      child: Padding(
        padding: const EdgeInsets.symmetric(horizontal: 4.0),
        child: ElevatedButton(
          onPressed: onPressed,
          style: ElevatedButton.styleFrom(
            backgroundColor: color,
            foregroundColor: Colors.white,
            shape: RoundedRectangleBorder(borderRadius: BorderRadius.circular(8)),
            padding: const EdgeInsets.symmetric(vertical: 12),
          ),
          child: Text(text, style: const TextStyle(fontWeight: FontWeight.bold, fontSize: 14)),
        ),
      ),
    );
  }

  // Helper function to build a single post card
  Widget _buildPostCard(Post post) {
    return Card(
      elevation: 4,
      margin: const EdgeInsets.symmetric(vertical: 8.0, horizontal: 4.0),
      shape: RoundedRectangleBorder(
        borderRadius: BorderRadius.circular(12.0),
      ),
      child: ListTile(
        leading: CircleAvatar(
          backgroundColor: Colors.indigo,
          child: Text(
            post.id.toString(),
            style: const TextStyle(color: Colors.white, fontWeight: FontWeight.bold),
          ),
        ),
        title: Text(
          post.title,
          style: const TextStyle(fontWeight: FontWeight.bold, fontSize: 16),
          maxLines: 2,
          overflow: TextOverflow.ellipsis,
        ),
        subtitle: Padding(
          padding: const EdgeInsets.only(top: 4.0),
          child: Text(
            'User ${post.userId}: ${post.body}',
            maxLines: 3,
            overflow: TextOverflow.ellipsis,
          ),
        ),
        isThreeLine: true,
        contentPadding: const EdgeInsets.all(12.0),
      ),
    );
  }
}
