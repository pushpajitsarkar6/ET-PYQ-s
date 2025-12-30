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

Below is a **structured, exam-ready explanation** of **each action-related command used in your code**, clearly linking **interfaces, classes, methods, and objects**.
(I’ll keep each point to **1–2 lines**, but still detailed.)

---

## 🔷 1. `ActionListener` (Interface)

```java
class ButtonDemo extends JFrame implements ActionListener
```

* `ActionListener` is an **event-handling interface** from `java.awt.event`.
* It is implemented to **receive and handle action events** like button clicks.

---

## 🔷 2. `ActionEvent` (Class)

```java
public void actionPerformed(ActionEvent e)
```

* `ActionEvent` is an **event object class** that stores details about the action.
* It provides information such as **event source, command, and time**.

---

## 🔷 3. `actionPerformed(ActionEvent e)` (Method)

```java
public void actionPerformed(ActionEvent e)
```

* This is the **abstract method of ActionListener**.
* It is **automatically invoked by the JVM** whenever an action occurs.

---

## 🔷 4. `addActionListener(this)` (Method)

```java
btnPlay.addActionListener(this);
btnPause.addActionListener(this);
```

* Registers the current object (`this`) as an **event listener** for the button.
* Creates a **connection between the button (source) and the handler method**.

---

## 🔷 5. `setActionCommand(String)` (Method)

```java
btnPlay.setActionCommand("Play");
btnPause.setActionCommand("Pause");
```

* Assigns a **custom command string** to an action event.
* Helps differentiate multiple components **using text instead of object references**.

---

## 🔷 6. `getActionCommand()` (Method)

```java
e.getActionCommand()
```

* Retrieves the **command string** set using `setActionCommand()`.
* Useful when **multiple buttons share the same ActionListener**.

---

## 🔷 7. `getSource()` (Method)

```java
e.getSource()
```

* Returns the **object that generated the event**.
* Used to compare the actual component (e.g., `btnPlay`, `btnPause`).

---

## 🔷 8. Action Handling Using `getActionCommand()`

```java
if (e.getActionCommand().equals("Play"))
```

* Identifies the action using the **command name**.
* Preferred when buttons are **created dynamically** or renamed.

---

## 🔷 9. Action Handling Using `getSource()`

```java
if (e.getSource().equals(btnPlay))
```

* Identifies the action using the **actual object reference**.
* Faster and safer when **components are fixed and known**.

---

## 🔷 10. Multiple Action Handling in One Listener

```java
btnPlay.addActionListener(this);
btnPause.addActionListener(this);
```

* Both buttons share **one ActionListener**.
* Logic inside `actionPerformed()` decides **which button was clicked**.

---

## 🔷 11. Event Delegation Model (Concept Used)

* Swing follows the **Event Delegation Model**.
* Source → Event Object → Listener → Handler Method.

---

## 🔶 Quick Comparison (Very Important for Exams)

| Method               | Identifies Action By |
| -------------------- | -------------------- |
| `getActionCommand()` | Command string       |
| `getSource()`        | Component object     |

---

## 🧠 One-Line Summary (Perfect Conclusion)

> This program uses the `ActionListener` interface and `ActionEvent` class to handle button click actions using both `getActionCommand()` and `getSource()` methods under the Event Delegation Model.

---
