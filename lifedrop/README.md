# LifeDrop - AI 3D Autonomous Medical & Food Delivery Prototype

LifeDrop is a prototype showcase application built **100% in Java** designed for presentation in VS Code. It features a real-time animated 3D underground delivery tunnel visualizer, an upper order processing machine area, interactive medicine & food selection catalogs, emergency SOS dispatching, and live order/location tracking.

---

## 🎨 Key Features & Visual Layout

1. **Aesthetic Login Screen (`LoginPanel.java`)**:
   - Modern cyberpunk glassmorphic card interface with username/password authentication.
   - Smooth pulse background particle glow.

2. **Dashboard Header (`HeaderPanel.java`)**:
   - Displays **"Welcome to LifeDrop"** heading banner.
   - Status indicators for 3D Tunnel, Overhead Rope Pods, and Emergency SOS.
   - Live clock ticker and current delivery destination pin.

3. **Upper Order Machine & Operator Hub (`OrderMachinePanel.java`)**:
   - Animated fulfillment center overhead gantry showing human operators and automated robotic arms taking, scanning, and loading medical/food orders onto dispatch tracks!

4. **Left Sidebar Menu (`SidebarPanel.java`)**:
   - 🚨 **EMERGENCY (SOS)**: Instant 1-click ambulance and emergency supply dispatch.
   - 🍕 **Food Selection**: Select from 5 restaurants and view menus with prices.
   - 💊 **Medicine Selection**: Interactive list of 18 essential medicines with prices (including **Paracetamol**, **Dolo 650**, Crocin, Azithromycin, etc.).
   - 📦 **Placed Orders**: Live tracking history of dispatched orders, delivery mode, and status.
   - 📍 **Delivery Location**: GPS destination map pin selector and address management.

5. **Hyper-Realistic 3D Tunnel Visualizer Canvas (`TunnelCanvasPanel.java` - Image 2 Exact Match)**:
   - **Overhead Cable Rope System**: Overhead steel rail track with hanging pods labeled **"MEDICINE DELIVERY"** with glowing red crosses.
   - **Left Autonomous Food Vehicle Lane**: Cyan glowing lane markers with orange futuristic pods labeled **"FOOD DELIVERY"** (Vehicle "08", "12", "05").
   - **Right Emergency Ambulance Corridor**: Red illuminated lane marked **"EMERGENCY AMBULANCE LANE"**, featuring high-tech ambulances with flashing blue/red sirens.
   - **Interactive View Slider**: Slide side-to-side perspective while vehicles dynamically move in real-time.
   - **Feature Showcase Bar**: AI Technology, Rope Delivery System, Separate Ambulance Lane, 24/7 Availability, Save Time Save Lives.

---

## 🚀 How to Run in VS Code

### Option 1: Double-Click or Run `build.bat` / `run.bat`
1. Open the project folder `lifedrop` in VS Code terminal or File Explorer.
2. Double click `build.bat` or run in terminal:
   ```cmd
   build.bat
   ```
3. The Java application will compile and open automatically!

### Option 2: VS Code Java Extension
1. Open `src/com/lifedrop/Main.java` in VS Code.
2. Press **F5** or click **Run** above the `main` method.

---

## 📁 Code Structure

```
lifedrop/
├── .vscode/
│   ├── launch.json              # VS Code Java debugger settings
│   └── tasks.json               # VS Code build tasks
├── src/
│   └── com/lifedrop/
│       ├── Main.java            # App Entry Point
│       ├── model/
│       │   ├── MedicineItem.java # Medicine data model
│       │   ├── FoodItem.java     # Food data model
│       │   ├── Order.java        # Order tracking model
│       │   └── OrderStore.java   # Central data store
│       └── gui/
│           ├── Theme.java        # Color palette & font constants
│           ├── LifeDropFrame.java# Main window frame
│           ├── LoginPanel.java   # Aesthetic Login screen
│           ├── HeaderPanel.java  # Top bar ("Welcome to LifeDrop")
│           ├── SidebarPanel.java # Left 5-option navigation bar
│           ├── OrderMachinePanel.java # Upper machine & operator area
│           ├── TunnelCanvasPanel.java# 3D Tunnel visualizer (Image 2)
│           ├── MedicinePanel.java# Medicine catalog (Paracetamol, Dolo, etc.)
│           ├── FoodPanel.java    # Restaurant selection & dishes
│           ├── EmergencyPanel.java # SOS response & ambulance call
│           ├── OrdersPanel.java  # Placed order history
│           └── LocationPanel.java# Delivery location map
├── build.bat                    # One-click Windows build & run
└── run.bat                      # Launch compiled application
```
