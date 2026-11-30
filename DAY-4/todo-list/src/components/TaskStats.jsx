
function TaskStats({ total, completed, pending }) {
  return (
    <div className="stats">

      <div className="stat-box total">
        <h3>Total Tasks</h3>
        <h2>{total}</h2>
      </div>

      <div className="stat-box completed">
        <h3>Total Completed Tasks</h3>
        <h2>{completed}</h2>
      </div>

      <div className="stat-box pending">
        <h3>Total Pending Tasks</h3>
        <h2>{pending}</h2>
      </div>

    </div>
  );
}

export default TaskStats;
