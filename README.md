# Magical Container Enchantment (JavaBasics_Task_118_V0.1)

## 📖 Description
This project demonstrates the nuances of Java's "Pass-by-Value" mechanism for object references. It proves that while a method can successfully modify the fields of a passed object, it cannot reassign the original caller's reference to a new object instance.

## 📋 Requirements Compliance
**Verify object reference behavior and field mutation.**

**Requirements:**
- Application entry: `MagicApp`.
- Custom Class: `MagicalContainer` with a public `int magicValue`.
- Initialization: Set initial `magicValue` to 15.
- Logic: `attemptToEnchantContainer` changes value to 99, then attempts reassignment to 42.
- Expected Result: Final value must be 99.
- Architecture: Multi-package structure (`runner`, `init`, `logic`, `format`, `print`).

## 🚀 Architectural Stack
- **Reference Analysis**: Demonstrating the difference between heap-object modification and stack-reference reassignment.
- **Service Layering**: Using `MagicService` to orchestrate enchantment attempts.

## 🏗️ Implementation Details
- **Memory Logic**: The value 99 is stored in the original object's memory. The value 42 is stored in a temporary object that is lost once the method scope ends.
- **Strict Single Responsibility Principle**: Each component (Init, Logic, Format, Print) handles exactly one stage of the magical lifecycle.

## 📋 Expected result
```text
Final Magic Value: 99
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    ├── runner/
                    │    └── MagicApp.java          # Entry Point
                    ├── init/
                    │    └── MagicalContainer.java   # Object Definition
                    ├── logic/
                    │    └── MagicService.java       # Enchantment Logic
                    ├── format/
                    │    └── ResultFormatter.java    # Output Formatting
                    └── print/
                         └── ConsolePrinter.java     # System Output

Code
```java
package com.yurii.pavlenko.logic;

import com.yurii.pavlenko.init.MagicalContainer;
import com.yurii.pavlenko.format.ResultFormatter;

public class MagicService {

    public static void attemptToEnchantContainer(MagicalContainer container) {
        container.magicValue = 99;
        container = new MagicalContainer();
        container.magicValue = 42;
    }

    public static void verifyEnchantment(MagicalContainer chest) {
        ResultFormatter.showMagicLevel(chest.magicValue);
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
