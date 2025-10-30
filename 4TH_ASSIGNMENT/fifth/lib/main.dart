// We import the basic Material design widgets we need for the app.
import 'package:flutter/material.dart';

// ----------------------------------------------------------------------
// 1. The Main Entry Point
// ----------------------------------------------------------------------

void main() {
  // This function tells Flutter to run our main application widget, MyApp.
  runApp(const MyApp());
}

// ----------------------------------------------------------------------
// 2. The Root Widget (The entire App)
// ----------------------------------------------------------------------

class MyApp extends StatelessWidget {
  const MyApp({super.key});

  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      // Set the title that appears in the app switcher/task manager
      title: 'Bottom Nav Demo (TIMSCDR)',
      // Define a pleasant, modern color theme
      theme: ThemeData(
        primarySwatch: Colors.teal,
        useMaterial3: true,
      ),
      // Start the app with our screen that contains the Bottom Nav Bar
      home: const MainScreen(),
      debugShowCheckedModeBanner: false,
    );
  }
}

// ----------------------------------------------------------------------
// 3. The Reusable Page Widget (The Screens)
// ----------------------------------------------------------------------

// This is a simple widget that represents one of the three screens.
// We make it take a color and a title so we can reuse it easily.
class PageWidget extends StatelessWidget {
  final String title;
  final Color color;
  final IconData icon;

  const PageWidget({
    super.key,
    required this.title,
    required this.color,
    required this.icon,
  });

  @override
  Widget build(BuildContext context) {
    return Container(
      // The color fills the entire background of the screen
      color: color.withOpacity(0.1),
      child: Center(
        child: Column(
          mainAxisAlignment: MainAxisAlignment.center,
          children: [
            // Display a large icon
            Icon(
              icon,
              size: 80,
              color: color,
            ),
            const SizedBox(height: 20),
            // Display the title of the page
            Text(
              title,
              style: TextStyle(
                fontSize: 28,
                fontWeight: FontWeight.bold,
                color: color,
              ),
            ),
            const SizedBox(height: 10),
            Text(
              'This is the content for the "$title" tab.',
              style: TextStyle(fontSize: 16, color: color.withOpacity(0.8)),
            ),
          ],
        ),
      ),
    );
  }
}

// ----------------------------------------------------------------------
// 4. The Stateful Screen (Manages the Navigation Bar)
// ----------------------------------------------------------------------

// We use a StatefulWidget because its content (the selected tab) changes
// when the user interacts with it.
class MainScreen extends StatefulWidget {
  const MainScreen({super.key});

  @override
  State<MainScreen> createState() => _MainScreenState();
}

class _MainScreenState extends State<MainScreen> {
  // This variable stores the index (position) of the currently selected tab.
  // 0 means the first tab, 1 means the second, and so on.
  int _selectedIndex = 0;

  // FIX APPLIED HERE: We changed the type from List<Widget> to List<PageWidget>
  // This lets the compiler know that every item has a '.title' property.
  static const List<PageWidget> _widgetOptions = <PageWidget>[
    PageWidget(
      title: 'Home',
      color: Colors.teal,
      icon: Icons.home,
    ),
    PageWidget(
      title: 'Search',
      color: Colors.orange,
      icon: Icons.search,
    ),
    PageWidget(
      title: 'Profile',
      color: Colors.blue,
      icon: Icons.person,
    ),
  ];

  // This function runs every time the user taps on a tab icon.
  void _onItemTapped(int index) {
    // setState is the magical function that tells Flutter:
    // "Hey, something has changed! Please rebuild the screen with the new value."
    setState(() {
      _selectedIndex = index; // Update the selected index to the new one
    });
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        // Line 144: This is now fixed because the compiler knows that
        // _widgetOptions[_selectedIndex] is a PageWidget and has a .title property.
        title: Text('TIMSCDR Mobile Nav: ${_widgetOptions[_selectedIndex].title}'),
        backgroundColor: Colors.teal.shade400,
        foregroundColor: Colors.white,
      ),
      // This is the core control for the bottom navigation bar
      body: Center(
        // The body displays the widget from the list based on the current index
        child: _widgetOptions.elementAt(_selectedIndex),
      ),
      bottomNavigationBar: BottomNavigationBar(
        // Define the list of buttons (items) to show
        items: const <BottomNavigationBarItem>[
          BottomNavigationBarItem(
            icon: Icon(Icons.home),
            label: 'Home',
          ),
          BottomNavigationBarItem(
            icon: Icon(Icons.search),
            label: 'Search',
          ),
          BottomNavigationBarItem(
            icon: Icon(Icons.person),
            label: 'Profile',
          ),
        ],
        // Tell the navigation bar which item is currently selected (for highlighting)
        currentIndex: _selectedIndex,
        // The color of the icon/label when it is selected
        selectedItemColor: Colors.teal.shade700,
        // The color of the icon/label when it is not selected
        unselectedItemColor: Colors.grey,
        // Tell the navigation bar what function to run when an item is tapped
        onTap: _onItemTapped,
        // Ensure all labels are visible even when not selected (type fixed)
        type: BottomNavigationBarType.fixed,
      ),
    );
  }
}
