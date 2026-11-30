
import TaskItem from "./TaskItem";

function TaskList({ tasks, toggleTask, deleteTask }) {
  return (
    <div className="task-list">

      <ul>
        {tasks.map((task, index) => (
          <TaskItem
            key={task.id}
            task={task}
            index={index}
            toggleTask={toggleTask}
            deleteTask={deleteTask}
          />
        ))}
      </ul>

      {tasks.length === 0 && (
        <p className="empty-message">No tasks found!</p>
      )}

    </div>
  );
}

export default TaskList;
