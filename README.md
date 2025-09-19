# Java Calculator

A simple yet powerful calculator application built with Java Swing that performs basic arithmetic operations with a clean, user-friendly interface.

## Features

- **Basic Operations**: Addition, Subtraction, Multiplication, Division
- **Advanced Functions**: Square root, Sign change (±)
- **Memory Functions**: Clear (C), Clear Entry (CE)
- **User-Friendly Interface**: Clean GUI with intuitive button layout
- **Error Handling**: Proper handling of division by zero and invalid operations
- **Continuous Calculations**: Support for chaining multiple operations

## Project Structure

```
calculator-project/
├── src/
│   └── com/
│       └── calculator/
│           ├── Calculator.java          # Core calculator logic
│           ├── CalculatorUI.java        # GUI implementation
│           ├── Main.java               # Application entry point
│           └── operations/
│               ├── Operation.java      # Operation interface
│               ├── Addition.java       # Addition operation
│               ├── Subtraction.java    # Subtraction operation
│               ├── Multiplication.java # Multiplication operation
│               └── Division.java       # Division operation
├── bin/                                # Compiled class files
├── lib/                                # External libraries (empty)
└── README.md                          # This file
```

## Requirements

- **Java Development Kit (JDK) 8 or higher**
- No external dependencies required

## Installation

1. **Clone or download** the project files
2. **Navigate** to the project directory:
   ```bash
   cd calculator-project
   ```

## Compilation

Compile all Java source files:

```bash
javac -d bin src/com/calculator/*.java src/com/calculator/operations/*.java
```

## Running the Application

### GUI Version (Recommended)
```bash
java -cp bin com.calculator.Main
```

### Console Version
```bash
java -cp bin com.calculator.Main console
```

## How to Use

### Basic Operations:
1. Click number buttons to enter values
2. Click an operation button (+, -, *, /)
3. Enter the second number
4. Click "=" to see the result

### Special Functions:
- **C**: Clear all - resets the calculator completely
- **CE**: Clear Entry - clears the current input
- **±**: Change sign - toggles between positive and negative
- **√**: Square root - calculates square root of current number
- **.**: Decimal point - adds decimal to current number

### Keyboard Shortcuts:
- Numbers: 0-9 keys
- Operations: +, -, *, / keys
- Equals: Enter or = key
- Clear: Escape key
- Decimal: . key

## Supported Operations

| Operation         | Symbol | Example | Result |
|-------------------|--------|---------|--------|
| Addition          |   +    |  5 + 3  |   8    |
| Subtraction       |   -    | 10 - 4  |   6    |
| Multiplication    |   *    |  6 * 7  |   42   |
| Division          |   /    | 15 / 3  |   5    |
| Square Root       |   √    |   √9    |   3    |
| Sign Change       |   ±    |   ±5    |  -5    |

## Error Handling

The calculator gracefully handles:
- ❌ Division by zero
- ❌ Invalid operations
- ❌ Negative square roots
- ❌ Multiple decimal points

## Code Architecture

The application follows the **Model-View-Controller** pattern:

- **Model**: `Calculator.java` and operation classes - handles business logic
- **View**: `CalculatorUI.java` - handles user interface
- **Controller**: Button event handlers - mediates between view and model

### Key Design Patterns:
- **Strategy Pattern**: Each operation implements the `Operation` interface
- **Factory Pattern**: Operations are created and managed by the Calculator class
- **Observer Pattern**: GUI components observe user interactions

## Extending the Calculator

To add new operations:

1. Create a new class in the `operations` package that implements `Operation`
2. Add the operation to the `operations` map in `Calculator.java`
3. Add a corresponding button in `CalculatorUI.java`

Example for adding a power operation:
```java
// Power.java
public class Power implements Operation {
    @Override
    public double calculate(double a, double b) {
        return Math.pow(a, b);
    }
    
    @Override
    public String getOperationSymbol() {
        return "^";
    }
}

// In Calculator.java initializeOperations():
operations.put("^", new Power());
```

## Troubleshooting

### Common Issues:

1. **"javac not found"**: Ensure JDK is installed and PATH is set
2. **"Class not found"**: Check that compilation was successful and class files are in bin/
3. **GUI not appearing**: Ensure you're running the GUI version without "console" argument

### Solutions:
- Verify Java installation: `java -version`
- Check compilation: Ensure no errors during `javac` command
- Clean and recompile: Delete `bin/` directory and recompile

## License

This project is open source and available under the MIT License.

## Contributing

Feel free to:
- Report bugs
- Suggest new features
- Submit pull requests
- Improve documentation

## Future Enhancements

Potential features for future versions:
- 📊 Scientific calculator functions
- 📋 Calculation history
- 🎨 Themes and customization
- 💾 Memory functions (M+, M-, MR, MC)
- 📱 Responsive design for different screen sizes

---
