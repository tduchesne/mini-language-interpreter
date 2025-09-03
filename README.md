# Mini Language Interpreter

Academic project implementing a complete interpreter for a simple programming language from provided framework.

## Features
- **Lexical analysis** with custom tokenizer and regex-based parsing
- **Abstract Syntax Tree** construction with recursive descent parsing
- **Variable scoping system** with nested scope management
- **Control structures** (if/else, while loops) with condition evaluation
- **Expression evaluation** with proper operator precedence handling
- **Error handling** with custom syntax error reporting

## Language Syntax
The interpreter supports a simple C-like syntax:

```java
// Example code.txt content
{
    x = 5 + 3;
    y = x * 2;
    
    if (x == 8) then {
        print("x equals 8");
        if (y != 16) then {
            print("Something's wrong!");
        } else {
            print("Math works!");
        }
    }
    
    counter = 0;
    while (counter < 3) then {
        print("Counter: ");
        print(counter);
        counter = counter + 1;
    }
    
    read("Enter your name: ", name);
    print("Hello, ");
    print(name);
}
```

## Architecture
- **`tokens/`** - Tokenization and lexical analysis
    - Token hierarchy with factory pattern
    - Support for identifiers, numbers, strings, operators, keywords
- **`ast/`** - Abstract Syntax Tree nodes and builders
    - Expression nodes with unary/binary operations
    - Statement nodes for assignments, conditions, loops
    - Block nodes with scope management
- **`types/`** - Value system and type handling
- **`exceptions/`** - Custom error handling


## How to Run
1. Create a `code.txt` file with your program
2. Run `Main.java`
3. The interpreter will parse and build the AST, reporting "Tree successfully created" on success

## Technologies Used
- **Java** - Core implementation
- **Design Patterns** - Factory, Builder concepts
- **Compiler Theory** - Lexical analysis, parsing, AST construction
