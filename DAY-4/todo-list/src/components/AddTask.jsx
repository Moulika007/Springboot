
function AddTask({ addTask, taskInput, setTaskInput, clearAll }) {
  return (
    <form className="add-section" onSubmit={addTask}>

      <input
        type="text"
        placeholder="Enter a task"
        value={taskInput}
        onChange={(e) => setTaskInput(e.target.value)}
      />

      <button type="submit">Add</button>

      <button type="button" onClick={clearAll}>
        Clear All
      </button>

    </form>
  );
}

export default AddTask;
