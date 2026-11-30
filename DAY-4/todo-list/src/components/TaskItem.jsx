
function TaskItem({ task, index, toggleTask, deleteTask }) {
  return (
    <li className="task-item">

      <span className={task.completed ? "completed-text" : ""}>
        {task.title}
      </span>

      <div className="task-actions">

        <button
          className={task.completed ? "undo-btn" : "complete-btn"}
          onClick={() => toggleTask(task.id)}
        >
          {task.completed ? "Undo" : "Completed"}
        </button>

        <button
          className="delete-btn"
          onClick={() => deleteTask(task.id)}
        >
          Delete
        </button>

      </div>

    </li>
  );
}

export default TaskItem;
