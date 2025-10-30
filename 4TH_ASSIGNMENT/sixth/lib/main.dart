import 'package:flutter/material.dart';

// 1. The main function: This is where our Flutter app starts running.
void main() {
  runApp(const LayoutApp());
}

// 2. The main App widget: This sets up the look and feel (like choosing the theme color).
class LayoutApp extends StatelessWidget {
  const LayoutApp({super.key});

  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      title: 'Flutter Layout Demo',
      theme: ThemeData(
        primarySwatch: Colors.indigo,
        visualDensity: VisualDensity.adaptivePlatformDensity,
      ),
      home: const LayoutDemoScreen(),
    );
  }
}

// 3. The actual Screen: This is where we build the layout.
class LayoutDemoScreen extends StatelessWidget {
  const LayoutDemoScreen({super.key});

  // Helper function to easily create a styled box
  Widget _buildColoredContainer(Color color, String text) {
    return Container(
      // The Container acts like a basic, customizable box.
      height: 100, // Giving it a fixed height
      margin: const EdgeInsets.all(4.0), // Space outside the box
      decoration: BoxDecoration(
        color: color,
        borderRadius: BorderRadius.circular(10), // Nice rounded corners
        boxShadow: [
          BoxShadow(
            color: color.withOpacity(0.5),
            spreadRadius: 2,
            blurRadius: 5,
            offset: const Offset(0, 3),
          ),
        ],
      ),
      child: Center(
        child: Text(
          text,
          textAlign: TextAlign.center,
          style: const TextStyle(
            color: Colors.white,
            fontSize: 16,
            fontWeight: FontWeight.w600,
          ),
        ),
      ),
    );
  }

  @override
  Widget build(BuildContext context) {
    // Scaffold is the basic structure (the canvas) for the screen.
    return Scaffold(
      appBar: AppBar(
        title: const Text('Layouts: Column, Row, and Expanded'),
        backgroundColor: Colors.indigo,
      ),

      // The main body of the screen uses a COLUMN.
      // A COLUMN stacks everything vertically (one item on top of the other).
      body: Column(
        // crossAxisAlignment.stretch makes the children take up the full width.
        crossAxisAlignment: CrossAxisAlignment.stretch,
        children: <Widget>[

          // --- SECTION 1: Fixed Height Container ---
          _buildColoredContainer(Colors.indigo.shade700, 'Header: Fixed Height Box (100px)'),

          const Padding(
            padding: EdgeInsets.all(16.0),
            child: Text(
              '1. Column Layout (Vertical Stacking):',
              style: TextStyle(fontSize: 18, fontWeight: FontWeight.bold),
            ),
          ),

          // --- SECTION 2: ROW Layout with EXPANDED ---
          Padding(
            padding: const EdgeInsets.symmetric(horizontal: 16.0, vertical: 8.0),

            // A ROW places widgets horizontally (side-by-side).
            child: Row(
              children: <Widget>[

                // EXPANDED 1: This box gets 1 part of the available space.
                Expanded(
                  flex: 1,
                  child: _buildColoredContainer(Colors.red.shade600, 'Box A (Flex 1)'),
                ),

                // EXPANDED 2: This box gets 2 parts of the available space.
                // It will be twice as wide as Box A!
                Expanded(
                  flex: 2,
                  child: _buildColoredContainer(Colors.green.shade600, 'Box B (Flex 2)'),
                ),

                // EXPANDED 3: This box gets 1 part of the available space.
                Expanded(
                  flex: 1,
                  child: _buildColoredContainer(Colors.blue.shade600, 'Box C (Flex 1)'),
                ),

              ],
            ),
          ),

          const Padding(
            padding: EdgeInsets.only(left: 16.0, top: 16.0, bottom: 8.0),
            child: Text(
              '2. Expanded Takes Remaining Vertical Space:',
              style: TextStyle(fontSize: 18, fontWeight: FontWeight.bold),
            ),
          ),

          // --- SECTION 3: EXPANDED in the COLUMN ---
          // Since the main widget is a COLUMN, using EXPANDED here makes this
          // widget take up ALL the remaining vertical space left on the screen.
          Expanded(
            child: Padding(
              padding: const EdgeInsets.symmetric(horizontal: 16.0),
              child: Container(
                margin: const EdgeInsets.only(bottom: 16.0),
                decoration: BoxDecoration(
                  color: Colors.pink.shade100,
                  borderRadius: BorderRadius.circular(15),
                  border: Border.all(color: Colors.pink.shade400, width: 2),
                ),
                child: Center(
                    child: Column(
                      mainAxisAlignment: MainAxisAlignment.center,
                      children: [
                        const Icon(Icons.fullscreen_exit, color: Colors.pink, size: 40),
                        const SizedBox(height: 10),
                        Text(
                          'I used the main Column\'s EXPANDED widget! \nI fill ALL the space left over!',
                          textAlign: TextAlign.center,
                          style: TextStyle(color: Colors.pink.shade900, fontSize: 16, fontWeight: FontWeight.w500),
                        ),
                      ],
                    )
                ),
              ),
            ),
          ),
        ],
      ),
    );
  }
}
