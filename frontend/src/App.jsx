import TaskCreateForm from './TaskCreateForm'
import TaskRow from './TaskRow'
import { useTaskApi } from './useTaskApi'

export default function App() {
  const { tasks, error, loading, setError, loadTasks, setDone, rename, deleteTask } = useTaskApi()

  return (
    <main>
      <h1>Tasks</h1>

      {error && <div>{error}</div>}

      <TaskCreateForm onCreated={loadTasks} onError={setError} />

      <table>
        <thead>
          <tr>
            <th>Done</th>
            <th>Name</th>
            <th>Priority</th>
            <th>Created</th>
            <th></th>
          </tr>
        </thead>
        <tbody>
          {tasks.map(task => (
            <TaskRow
              key={task.id}
              task={task}
              loading={loading}
              onSetDone={setDone}
              onRename={rename}
              onDelete={deleteTask}
            />
          ))}
        </tbody>
      </table>
    </main>
  )
}