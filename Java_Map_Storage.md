# Every Java Map — Internal Data Storage Table

| Map | Internal Storage | Structure | Null Key | Null Value | Ordered? | Thread Safe? |
|---|---|---|---|---|---|---|
| `HashMap` | `Node[]` array | Array + LinkedList + RedBlack Tree | ✅ 1 allowed | ✅ Yes | ❌ No | ❌ No |
| `LinkedHashMap` | `Node[]` array + DoublyLinkedList | Array + LinkedList + Tree + DLL | ✅ 1 allowed | ✅ Yes | ✅ Insertion order | ❌ No |
| `TreeMap` | `Entry` nodes | Red-Black Tree only | ❌ No | ✅ Yes | ✅ Sorted order | ❌ No |
| `Hashtable` | `Entry[]` array | Array + LinkedList | ❌ No | ❌ No | ❌ No | ✅ Yes (sync) |
| `ConcurrentHashMap` (Java 7) | `Segment[]` → `HashEntry[]` | Segment + Array + LinkedList | ❌ No | ❌ No | ❌ No | ✅ Yes (segment lock) |
| `ConcurrentHashMap` (Java 8) | `Node[]` array | Array + LinkedList + RedBlack Tree | ❌ No | ❌ No | ❌ No | ✅ Yes (CAS + sync) |
| `WeakHashMap` | `Entry[]` array | Array + LinkedList (WeakReference keys) | ✅ 1 allowed | ✅ Yes | ❌ No | ❌ No |
| `IdentityHashMap` | `Object[]` array | Flat array (key, value alternating) | ✅ Yes | ✅ Yes | ❌ No | ❌ No |
| `EnumMap` | `Object[]` array | Flat array (indexed by enum ordinal) | ❌ No | ✅ Yes | ✅ Enum order | ❌ No |
| `ConcurrentSkipListMap` | `Node` + `Index` nodes | Skip List (multiple layers) | ❌ No | ❌ No | ✅ Sorted order | ✅ Yes (CAS) |
| `Properties` | `Entry[]` (extends Hashtable) | Array + LinkedList | ❌ No | ❌ No | ❌ No | ✅ Yes (sync) |