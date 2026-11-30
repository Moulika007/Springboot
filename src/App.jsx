
import { useState, useEffect } from "react";

import Header from "./components/Header";
import TaskStats from "./components/TaskStats";
import SearchBar from "./components/SearchBar";
import AddTask from "./components/AddTask";
import TaskFilter from "./components/TaskFilter";
import TaskList from "./components/TaskList";

import "./App.css";

function App() {

  const [tasks, setTasks] = useState(() => {
    const saved = localStorage.getItem("tasks");
    return saved ? JSON.parse(saved) : [];
  });

  const [taskInput, setTaskInput] = useState("");
  const [search, setSearch] = useState("");
  const [filter, setFilter] = useState("all");

  useEffect(() => {
    localStorage.setItem("tasks", JSON.stringify(tasks));
  }, [tasks]);

  // Statistics
  const total = tasks.length;

  const completed = tasks.filter(
    (task) => task.completed
  ).length;

  const pending = total - completed;

  // Add task
  const addTask = (e) => {
    e.preventDefault();

    if (taskInput.trim() === "") {
      alert("Please enter a task!");
      return;
    }

    const newTask = {
      id: Date.now(),
      title: taskInput.trim(),
      completed: false
    };

    setTasks([...tasks, newTask]);
    setTaskInput("");
  };

  // Complete and Undo
  const toggleTask = (id) => {
    setTasks(tasks.map((task) =>
      task.id === id
        ? { ...task, completed: !task.completed }
        : task
    ));
  };

  // Delete task
  const deleteTask = (id) => {
    setTasks(tasks.filter((task) => task.id !== id));
  };

  // Clear all
  const clearAll = () => {
    if (tasks.length === 0) return;

    if (window.confirm("Delete all tasks?")) {
      setTasks([]);
    }
  };

  // Search and filter
  const filteredTasks = tasks.filter((task) => {

    const matchesSearch = task.title
      .toLowerCase()
      .includes(search.toLowerCase());

    const matchesFilter =
      filter === "all" ||
      (filter === "completed" && task.completed) ||
      (filter === "pending" && !task.completed);

    return matchesSearch && matchesFilter;
  });

  return (
    <div className="app-container">

      <div className="todo-card">

        <Header />

        <TaskStats
          total={total}
          completed={completed}
          pending={pending}
        />

        <SearchBar
          search={search}
          setSearch={setSearch}
        />

        <AddTask
          addTask={addTask}
          taskInput={taskInput}
          setTaskInput={setTaskInput}
          clearAll={clearAll}
        />

        <TaskFilter
          filter={filter}
          setFilter={setFilter}
        />

        <TaskList
          tasks={filteredTasks}
          toggleTask={toggleTask}
          deleteTask={deleteTask}
        />

      </div>

    </div>
  );
}

export default App;
