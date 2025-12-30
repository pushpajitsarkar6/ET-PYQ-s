
---

## ✅ **1. Same Package – Subclass**

**Access to superclass members:**

* `public` → ✔
* `protected` → ✔
* *default* (package-private) → ✔
* `private` → ✘

**Reason:** Being in the same package already gives access to *default*, and being a subclass also allows `protected`.

---

## ✅ **2. Same Package – Non-Subclass**

**Access to superclass members:**

* `public` → ✔
* `protected` → ✔ (because protected also allows same-package access)
* *default* → ✔
* `private` → ✘

**Reason:** Same package gives access to everything except `private`. Subclass is not required.

---

## ✅ **3. Different Package – Subclass**

**Access to superclass members:**

* `public` → ✔
* `protected` → ✔ (but *only through inheritance*, i.e., via subclass reference, not via superclass object)
* *default* → ✘
* `private` → ✘

**Reason:** Different package removes default access. Protected is accessible only because it's a subclass.

---

## ❌ **4. Different Package – Non-Subclass**

**Access to superclass members:**

* `public` → ✔
* `protected` → ✘
* *default* → ✘
* `private` → ✘

**Reason:** No subclass + different package = only `public` is accessible.

---

# ⭐ **Super-Short Summary Table**

| Scenario                         | public | protected | default | private |
| -------------------------------- | ------ | --------- | ------- | ------- |
| Same package – subclass          | ✔      | ✔         | ✔       | ✘       |
| Same package – non-subclass      | ✔      | ✔         | ✔       | ✘       |
| Different package – subclass     | ✔      | ✔*        | ✘       | ✘       |
| Different package – non-subclass | ✔      | ✘         | ✘       | ✘       |

*protected: only via inheritance (e.g., `this.member`), not via `superObj.member`.

---


Here are **minimal code skeletons** that show the structure only (not functionality).

---

# ✅ **Case 1: Same Package – Subclass**

```
package pkg1;

class A {
    int x;              // default
    protected int y;
    public int z;
    private int p;
}

class B extends A {     // Same package + subclass
    void test() {
        x = 1;   // ✔ allowed (default)
        y = 2;   // ✔ allowed (protected)
        z = 3;   // ✔ allowed (public)
        // p = 4; // ✘ private not allowed
    }
}
```

---

# ✅ **Case 2: Same Package – Non-Subclass**

```
package pkg1;

class A {
    int x;
    protected int y;
    public int z;
    private int p;
}

class C {              // Same package + NOT a subclass
    void test() {
        A a = new A();
        a.x = 1;   // ✔ default
        a.y = 2;   // ✔ protected (same package)
        a.z = 3;   // ✔ public
        // a.p = 4; // ✘ private
    }
}
```

---

# ✅ **Case 3: Different Package – Subclass**

```
package pkg1;

public class A {
    int x;
    protected int y;
    public int z;
    private int p;
}
```

```
package pkg2;

import pkg1.A;

class D extends A {     // Different package + subclass
    void test() {
        // x = 1;  // ✘ default not allowed
        y = 2;      // ✔ protected (but ONLY through inheritance)
        z = 3;      // ✔ public
        // p = 4;  // ✘ private
    }
}
```

---

# ❌ **Case 4: Different Package – Non-Subclass**

```
package pkg1;

public class A {
    int x;
    protected int y;
    public int z;
    private int p;
}
```

```
package pkg2;

import pkg1.A;

class E {              // Different package + NOT a subclass
    void test() {
        A a = new A();
        // a.x = 1; // ✘ default not allowed
        // a.y = 2; // ✘ protected not allowed (not a subclass)
        a.z = 3;     // ✔ public
        // a.p = 4; // ✘ private
    }
}
```

---

# ⭐ **What This Shows Structurally**

* **Same package** → `default` and `protected` are accessible.
* **Subclass** → protected allowed across packages but *only via inheritance*.
* **Different package + non subclass** → only `public` works.
* **Private** → never accessible.

---
