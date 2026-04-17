import { useState, useEffect } from 'react'

export default function TaskRow({ task, loading, onSetDone, onRename, onDelete }) {
  const [name, setName] = useState(task.name)

  useEffect(() => { setName(task.name) }, [task.name])

  return (
    <tr>
      <td>
        <input
          type="checkbox"
          checked={task.done}
          disabled={loading}
          onChange={e => onSetDone(task.id, e.target.checked)}
        />
      </td>
      <td>
        <input
          type="text"
          value={name}
          disabled={loading}
          onChange={e => setName(e.target.value)}
          onBlur={() => onRename(task.id, name, task.name)}
        />
      </td>
      <td>{task.priority}</td>
      <td>{new Date(task.created).toLocaleString()}</td>
      <td>
        <button disabled={loading} onClick={() => onDelete(task.id)}>Delete</button>
      </td>
    </tr>
  )
}