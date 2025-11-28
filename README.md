

# Decorator Pattern — Coffee Example (Java)

# ![Decorator Pattern Diagram](assets/DecoratorPattern.png) 

- **Project**: `Decorator_Pattern` (example implementation in `src/main/java`)
- **Files**: `Boisson.java`, concrete components (`Deca.java`, `Espresso.java`, `Sumatra.java`), `Decorateur.java`, concrete decorators (`Caramel.java`, `Chocolat.java`, `Chantilly.java`, `Noisette.java`), `Test.java`

**What Is The Decorator Pattern?**
- **Definition**: The Decorator pattern attaches additional responsibilities to an object dynamically. Decorators provide a flexible alternative to subclassing for extending functionality.
- **Intent**: Add behavior to individual objects without affecting other objects from the same class.

**UML / Text Diagram**
- Component: `Boisson` (abstract)
- Concrete Components: `Sumatra`, `Deca`, `Espresso`
- Decorator (abstract): `Decorateur` extends `Boisson` and holds a reference to a `Boisson`
- Concrete Decorators: `Caramel`, `Chocolat`, `Chantilly`, `Noisette`

Textual UML (simple):

    Boisson (abstract)
    + getDescription(): String
    + cout(): double
           ^
           |
    -------------------------
    |                       |
    Sumatra                 Decorateur (abstract)
    Deca                    - boisson: Boisson
    Espresso                + getDescription(): String (abstract)
                            + cout(): double (possibly abstract)
                            ^
                            |
                -----------------------------
                |       |         |          |
             Caramel  Chocolat  Chantilly  Noisette
             (decorator implementations wrapping a Boisson)

**Objectives of the Pattern**
- Attach extra behavior (e.g., add-ons like syrup, whipped cream) to objects at runtime.
- Avoid a combinatorial explosion of subclasses (e.g., `EspressoWithCaramelAndNoisette`).
- Keep responsibilities separated and composable.

**How The Provided Code Works**
- `Boisson` is the abstract component class with a `description` string and an abstract `cout()` method that returns the price.
- `Sumatra`, `Deca`, `Espresso` are concrete `Boisson` implementations that set `description` and implement `cout()`.
- `Decorateur` is an abstract decorator that extends `Boisson` and wraps another `Boisson` instance. It enforces that concrete decorators override `getDescription()`.
- Concrete decorators (e.g., `Caramel`) accept a `Boisson` in their constructor, call `boisson.cout()` to compute the wrapped price and extend the description via `getDescription()`.

**Example Usage (from `Test.java`)**

    Boisson boisson = new Sumatra();
    System.out.println(boisson.getDescription()); // "Sumatra"
    System.out.println(boisson.cout()); // 6.0

    boisson = new Deca();
    System.out.println(boisson.getDescription()); // "Deca"
    System.out.println(boisson.cout()); // 8.0

    // Wrap a Deca with Chocolate then Caramel
    boisson = new Chocolat(boisson);
    boisson = new Caramel(boisson);
    System.out.println(boisson.getDescription()); // "Deca Au Chocolat Au Caramel"
    System.out.println(boisson.cout()); // 8.0 + 1.2 + 0.8 = 10.0

**Expected Output (approx.)**

    Sumatra
    6.0
    Deca
    8.0
    --------------------
    Deca Au Chocolat
    9.2
    --------------------
    Deca Au Chocolat Au Caramel
    10.0

**Advantages**
- Flexible: Add or remove responsibilities at runtime.
- Avoids many subclasses: composition over inheritance.
- Decorators can be combined in any order.

**Disadvantages**
- More objects in the system; can complicate debugging and understanding the final object composition.
- Can be harder to configure compared to simple subclassing if decorators become numerous.



