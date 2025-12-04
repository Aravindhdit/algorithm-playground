# Algorithm Playground - Windows Guide

Complete guide for setting up and running Algorithm Playground on Windows.

---

## 🪟 Windows Batch Files Included

Your project now includes three convenient `.bat` files:

1. **build.bat** - Compiles the entire project
2. **run.bat** - Runs the compiled application
3. **clean.bat** - Removes compiled files

---

## 🚀 Quick Start (3 Steps)

### Step 1: Install Java (if not already installed)

1. Download Java JDK from: https://adoptium.net/
2. Choose: **Temurin 21 (LTS)** → **Windows** → **x64** → **JDK** → **.msi**
3. Run the installer
4. ✅ Check "Set JAVA_HOME variable" and "Add to PATH"
5. Restart Command Prompt after installation

**Verify installation:**
```cmd
java -version
javac -version
```

### Step 2: Build the Project

**Double-click** `build.bat` or run in Command Prompt:
```cmd
build.bat
```

### Step 3: Run the Application

**Double-click** `run.bat` or run:
```cmd
run.bat
```

---

## 📝 Detailed Instructions

### Option 1: Using Windows Explorer (Easy)

1. **Navigate** to the `algorithm-playground` folder
2. **Double-click** `build.bat`
   - A window will open showing compilation progress
   - Wait for "Compilation successful!"
   - Type `Y` when asked to run
3. **Use the interactive menu** to explore algorithms
4. To run again later, just **double-click** `run.bat`

### Option 2: Using Command Prompt

1. **Open Command Prompt**:
   - Press `Win + R`
   - Type `cmd`
   - Press Enter

2. **Navigate to project**:
   ```cmd
   cd C:\path\to\algorithm-playground
   ```

3. **Build**:
   ```cmd
   build.bat
   ```

4. **Run**:
   ```cmd
   run.bat
   ```

### Option 3: Using PowerShell

1. **Open PowerShell**:
   - Press `Win + X`
   - Select "Windows PowerShell"

2. **Navigate to project**:
   ```powershell
   cd C:\path\to\algorithm-playground
   ```

3. **Build**:
   ```powershell
   .\build.bat
   ```

4. **Run**:
   ```powershell
   .\run.bat
   ```

---

## 🛠️ Batch File Reference

### build.bat

**What it does:**
- Checks if Java is installed
- Creates `bin` directory
- Compiles all `.java` files
- Offers to run the application

**Usage:**
```cmd
build.bat
```

**Output:**
```
╔════════════════════════════════════════╗
║  Algorithm Playground Build Script    ║
║           Windows Version              ║
╚════════════════════════════════════════╝

✓ Java is installed
✓ Java compiler is installed

Compiling Java files...

✓ Compilation successful!

Would you like to run the application now? (Y/N):
```

---

### run.bat

**What it does:**
- Checks if project is compiled
- Runs the Algorithm Playground application

**Usage:**
```cmd
run.bat
```

**Requirements:**
- Project must be compiled first (run `build.bat`)
- Java must be installed

---

### clean.bat

**What it does:**
- Removes the `bin` directory
- Cleans up temporary files
- Useful before rebuilding

**Usage:**
```cmd
clean.bat
```

**When to use:**
- Before rebuilding from scratch
- When troubleshooting compilation issues
- To save disk space

---

## 🎮 Using the Application

After running, you'll see:

```
╔════════════════════════════════════════╗
║   Welcome to Algorithm Playground!    ║
║   Educational Algorithm Demonstrations ║
╚════════════════════════════════════════╝

========================================
         ALGORITHM CATEGORIES
========================================
1. Sorting Algorithms
2. Searching Algorithms
3. Graph Algorithms
4. Dynamic Programming
5. Tree Algorithms
6. String Algorithms
0. Exit

Enter your choice:
```

**Navigate by:**
- Type a number (1-6)
- Press Enter
- Follow the submenus
- Type `0` to go back or exit

---

## 🐛 Troubleshooting

### Problem 1: "Java is not recognized"

**Solution:**
1. Install Java JDK from https://adoptium.net/
2. After installation, restart Command Prompt
3. Verify: `java -version`

If still not working:
1. Press `Win + R`, type `sysdm.cpl`, press Enter
2. Go to "Advanced" tab → "Environment Variables"
3. Check if `JAVA_HOME` exists in System Variables
4. Check if `%JAVA_HOME%\bin` is in `Path` variable

---

### Problem 2: "javac is not recognized"

**Solution:**
- You have JRE (Java Runtime) but need JDK (Java Development Kit)
- Download and install **JDK** from https://adoptium.net/
- JDK includes the compiler (`javac`)

---

### Problem 3: Build fails with errors

**Solution:**
```cmd
REM Clean and rebuild
clean.bat
build.bat
```

If errors persist:
- Check if all `.java` files are present in `src` folder
- Ensure no files are corrupted
- Try manual compilation (see below)

---

### Problem 4: Permission denied

**Solution:**
- Run Command Prompt as Administrator
- Right-click Command Prompt → "Run as administrator"

---

### Problem 5: "Cannot find Main.class"

**Solution:**
```cmd
REM Rebuild the project
clean.bat
build.bat
```

---

## 🔧 Manual Compilation (If batch files don't work)

### Step 1: Create bin directory
```cmd
mkdir bin
```

### Step 2: Create sources list
```cmd
dir /s /B src\*.java > sources.txt
```

### Step 3: Compile
```cmd
javac -d bin -sourcepath src @sources.txt
```

### Step 4: Run
```cmd
java -cp bin com.algorithms.Main
```

### Step 5: Cleanup
```cmd
del sources.txt
```

---

## 📂 File Structure After Building

```
algorithm-playground\
├── build.bat          ← Build script (NEW!)
├── run.bat            ← Run script (NEW!)
├── clean.bat          ← Clean script (NEW!)
├── README.md
├── COMPILATION.md
├── bin\               ← Compiled .class files (created after build)
│   └── com\
│       └── algorithms\
│           ├── Main.class
│           ├── sorting\
│           ├── searching\
│           └── ...
└── src\
    └── com\
        └── algorithms\
            ├── Main.java
            └── ...
```

---

## 💻 IDE Setup (Optional)

### Eclipse

1. Open Eclipse
2. File → Import → Existing Projects into Workspace
3. Browse to `algorithm-playground` folder
4. Select the project → Finish
5. Right-click `Main.java` → Run As → Java Application

### IntelliJ IDEA

1. Open IntelliJ IDEA
2. File → Open
3. Select `algorithm-playground` folder
4. Wait for indexing
5. Right-click `Main.java` → Run 'Main.main()'

### VS Code

1. Install "Extension Pack for Java"
2. Open `algorithm-playground` folder
3. Open `Main.java`
4. Click "Run" button or press F5

---

## 🎯 Quick Command Reference

```cmd
REM First time setup
build.bat

REM Run application
run.bat

REM Clean and rebuild
clean.bat
build.bat

REM Manual run
java -cp bin com.algorithms.Main
```

---

## ✅ Verification Checklist

Before running, ensure:
- [x] Java JDK 11+ installed
- [x] In `algorithm-playground` directory
- [x] Can see `build.bat`, `run.bat`, `clean.bat`
- [x] `src` folder exists with Java files

After building:
- [x] `bin` folder created
- [x] No error messages
- [x] "Compilation successful!" message

---

## 🎓 Windows Keyboard Shortcuts

While using the application:
- **Ctrl + C** - Stop/exit program
- **Enter** - Select menu option
- **Arrow keys** - Not needed, just type numbers

---

## 📱 Windows Terminal (Modern)

If you have Windows Terminal installed:

1. Open Windows Terminal
2. Navigate to project:
   ```powershell
   cd C:\path\to\algorithm-playground
   ```
3. Run:
   ```powershell
   .\build.bat
   .\run.bat
   ```

---

## 🔄 Updating the Project

After making changes to `.java` files:

```cmd
REM Rebuild
build.bat

REM Or clean first
clean.bat
build.bat
```

---

## 📊 Performance Tips

For large datasets:
1. Open Command Prompt with more buffer:
   - Right-click title bar → Properties
   - Layout → Screen Buffer Size → Height: 9999

2. Run with more memory (if needed):
   ```cmd
   java -Xmx512m -cp bin com.algorithms.Main
   ```

---

## 🎉 Success!

You're now ready to:
- ✅ Build the project with one click
- ✅ Run algorithms interactively
- ✅ Explore all 24+ algorithms
- ✅ Learn and experiment

**Quick Start:**
1. Double-click `build.bat`
2. Type `Y` to run
3. Explore the menus!

---

## 📞 Additional Resources

- **Java Download**: https://adoptium.net/
- **Project Documentation**: See `README.md`
- **Algorithm Details**: See `docs\ALGORITHMS.md`
- **Quick Reference**: See `QUICK_REFERENCE.md`

---

**Happy Coding on Windows!** 🪟✨
