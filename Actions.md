```
Event Handling (Java GUI)
│
├── Event Delegation Model
│   │
│   ├── Event Source (Component)
│   │   ├── JButton (btnPlay, btnPause)
│   │   │
│   │   └── Generates ActionEvent
│   │
│   ├── Event Object
│   │   └── ActionEvent
│   │       ├── getSource()
│   │       ├── getActionCommand()
│   │
│   └── Event Listener
│       └── ActionListener (Interface)
│           └── actionPerformed(ActionEvent e)
│
├── ActionListener Registration
│   │
│   ├── addActionListener(ActionListener)
│   │   └── btnPlay.addActionListener(this)
│   │   └── btnPause.addActionListener(this)
│
├── Action Identification Techniques
│   │
│   ├── Using Action Command
│   │   ├── setActionCommand(String)
│   │   └── e.getActionCommand()
│   │
│   └── Using Event Source
│       └── e.getSource()
│
└── Action Response
    │
    ├── actionPerformed() executes
    ├── if / else decision logic
    └── GUI update (label.setText())


```

---

# 🌳 **Action Event Handling – Structured in Tree Sequence**

---

## 🔷 1. Event Handling in Java GUI

* Java Swing uses **event handling** to respond to user interactions like button clicks.

---

## 🔷 2. Event Delegation Model

* Swing follows the **Event Delegation Model**.
* Events are delegated from the source to the listener via an event object.

---

## 🔷 3. Event Source (Component)

### 🔹 `JButton` (Source)

```java
JButton btnPlay, btnPause;
```

* `JButton` is the **event source**.
* When clicked, it **generates an ActionEvent**.

---

## 🔷 4. Event Object – `ActionEvent` (Class)

```java
public void actionPerformed(ActionEvent e)
```

* `ActionEvent` is the **event object** from `java.awt.event`.
* It stores details like **source, action command, and timestamp**.

---

## 🔷 5. Event Listener – `ActionListener` (Interface)

```java
class ButtonDemo extends JFrame implements ActionListener
```

* `ActionListener` is an **interface** used to handle action events.
* The listener must implement `actionPerformed()`.

---

## 🔷 6. Listener Registration – `addActionListener()`

```java
btnPlay.addActionListener(this);
btnPause.addActionListener(this);
```

* Registers the listener with the event source.
* Creates a **connection between JButton and ActionListener**.

---

## 🔷 7. Event Handling Method – `actionPerformed()`

```java
public void actionPerformed(ActionEvent e)
```

* This method is **automatically invoked by the JVM**.
* Executes when an action event occurs.

---

## 🔷 8. Action Identification Techniques

### 🔹 a) Using Action Command

#### `setActionCommand(String)`

```java
btnPlay.setActionCommand("Play");
btnPause.setActionCommand("Pause");
```

* Assigns a **unique command string** to each button.

#### `getActionCommand()`

```java
e.getActionCommand()
```

* Retrieves the command string to identify the action.

---

### 🔹 b) Using Event Source

#### `getSource()`

```java
e.getSource()
```

* Returns the **component that generated the event**.
* Compared with button objects.

---

## 🔷 9. Action Decision Logic

```java
if (e.getActionCommand().equals("Play"))
```

OR

```java
if (e.getSource().equals(btnPlay))
```

* `if–else` logic determines **which button was clicked**.
* Both techniques are valid and commonly used.

---

## 🔷 10. Multiple Components – One Listener

```java
btnPlay.addActionListener(this);
btnPause.addActionListener(this);
```

* Multiple buttons share **one ActionListener**.
* Identification logic differentiates the source.

---

## 🔷 11. Action Response (GUI Update)

```java
label.setText("Playing content");
```

* The GUI responds to the action.
* Output is shown by **updating Swing components**.

---

## 🔶 Quick Comparison (Placed After Identification)

| Method               | Identifies Action By |
| -------------------- | -------------------- |
| `getActionCommand()` | Command string       |
| `getSource()`        | Component object     |

---

## 🧠 Final One-Line Conclusion (Tree-End Summary)

> Java action events follow the Event Delegation Model where a `JButton` generates an `ActionEvent`, handled by an `ActionListener` through the `actionPerformed()` method using `getActionCommand()` or `getSource()`.


---

