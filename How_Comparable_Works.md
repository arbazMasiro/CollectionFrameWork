# Java `Comparable` — Natural Ordering Deep Dive

---

## What is `Comparable`?

`Comparable` is used for a class to define its **natural ordering**.
It can be applied to any POJO class.

```java
class Animal implements Comparable<Animal> {
    String name;

    Animal(String name) {
        this.name = name;
    }

    @Override
    public int compareTo(Animal other) {
        return this.name.compareTo(other.name); // compare by name
    }
}

// Dog extends Animal — does NOT re-implement Comparable
class Dog extends Animal {
    Dog(String name) {
        super(name);
    }
}
```

---

## How `compareTo` Works

### The Return Value Rule

```
c1.compareTo(c2)

Returns NEGATIVE  →  c1 comes BEFORE c2  (c1 < c2)
Returns ZERO      →  c1 EQUALS c2
Returns POSITIVE  →  c1 comes AFTER c2   (c1 > c2)
```

---

## Examples

### Example 1 — Integer

```java
Integer a = 10;
Integer b = 20;

System.out.println(a.compareTo(b));  // -1  (10 < 20)
System.out.println(b.compareTo(a));  //  1  (20 > 10)
System.out.println(a.compareTo(10)); //  0  (equal)
```

Internally `Integer` does:
```java
return Integer.compare(x, y);
// which is: (x < y) ? -1 : ((x == y) ? 0 : 1)
```

---

### Example 2 — String

```java
String s1 = "Apple";
String s2 = "Banana";
String s3 = "Apple";

System.out.println(s1.compareTo(s2)); // negative  (A comes before B)
System.out.println(s2.compareTo(s1)); // positive  (B comes after A)
System.out.println(s1.compareTo(s3)); // 0         (equal)
```

String compares **character by character** using ASCII values:
```
"Apple"  vs  "Banana"
  A(65)  vs   B(66)
  65 - 66 = -1  → Apple comes first
```

---

## Internal Working — How Sort Uses `compareTo`

### Step 1 — Objects in Memory

```java
List<Dog> dogs = new ArrayList<>();
dogs.add(new Dog("Rocky"));   // Object 1
dogs.add(new Dog("Bruno"));   // Object 2
dogs.add(new Dog("Alfa"));    // Object 3
```

```
Heap Memory
───────────────────────────────
Object 1  →  Dog { name = "Rocky" }
Object 2  →  Dog { name = "Bruno" }
Object 3  →  Dog { name = "Alfa"  }
───────────────────────────────
```

### Step 2 — Sort Algorithm Picks Two Objects at a Time

```
Round 1:
  this  = Object1 (Rocky)
  other = Object2 (Bruno)
  "Rocky".compareTo("Bruno") → positive → swap!

Round 2:
  this  = Object1 (Rocky)
  other = Object3 (Alfa)
  "Rocky".compareTo("Alfa") → positive → swap!

Round 3:
  this  = Object2 (Bruno)
  other = Object3 (Alfa)
  "Bruno".compareTo("Alfa") → positive → swap!

Final: [Alfa, Bruno, Rocky]
```

### Step 3 — `this` and `other` Are Always Two Different Objects

```java
public int compareTo(Animal other) {
//                          ↑
//               Java passes a DIFFERENT object here
//               each time it needs to compare

    return this.name  .compareTo(  other.name  );
//         ─────────             ────────────
//     "Rocky"(Object1)           "Bruno"(Object2)
}
```

### Simplified Flow

```
dogs.sort(naturalOrder())
         │
         ▼
Sort Algorithm runs internally
         │
         ├── compareTo(Rocky, Bruno)  →  swap
         ├── compareTo(Rocky, Alfa)   →  swap
         └── compareTo(Bruno, Alfa)   →  swap
                    ↑           ↑
                  this        other
              (one object)  (another object)
```

---

## Full Working Example

```java
List<Dog> dogs = new ArrayList<>();
dogs.add(new Dog("Rocky"));
dogs.add(new Dog("Bruno"));
dogs.add(new Dog("Alfa"));

dogs.sort(Comparator.naturalOrder()); // ✅ Works!
System.out.println(dogs); // [Alfa, Bruno, Rocky]
```

---

## Key Takeaways

| Concept | Explanation |
|---|---|
| `Comparable<T>` | Interface to define natural ordering of a class |
| `compareTo()` | Returns negative, zero, or positive to indicate order |
| `this` | The current object being compared |
| `other` | The object passed in for comparison |
| `name` field | Every object has its **own** copy — not shared |
| `Comparator.naturalOrder()` | Uses `compareTo()` internally to sort |

> **Key Point:** `name` is not a single variable — every `Dog` object has its own `name`.
> `this.name` refers to the **current** object's name,
> `other.name` refers to the **object being compared against**.
> Java's sort passes different pairs of objects each time.