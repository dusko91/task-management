import { useState } from 'react'
import { API_BASE, request, toJson } from './api'

const TaskPriority = {
  LOW: 'LOW',
  NORMAL: 'NORMAL',
  URGENT: 'URGENT'
}

export default function TaskCreateForm({ onCreated, onError }) {
  const [name, setName] = useState('')
  const [priority, setPriority] = useState(TaskPriority.NORMAL)
  const [loading, setLoading] = useState(false)

  async function createTask() {
    onError('')
    const res = await request(`${API_BASE}/tasks`, {
      method: 'POST',
      ...toJson({ name, priority })
    }, onError)
    return res !== null
  }

  async function handleSubmit(e) {
    e.preventDefault()
    setLoading(true)
    try {
      const ok = await createTask()
      if (ok) {
        setName('')
        setPriority(TaskPriority.NORMAL)
        onCreated()
      }
    } finally {
      setLoading(false)
    }
  }

  return (
    <form onSubmit={handleSubmit}>
      <input
        value={name}
        disabled={loading}
        onChange={e => setName(e.target.value)}
        placeholder="New task..."
        required
        autoFocus
      />
      <select value={priority} disabled={loading} onChange={e => setPriority(e.target.value)}>
        {Object.values(TaskPriority).map(p => <option key={p}>{p}</option>)}
      </select>
      <button type="submit" disabled={loading}>Add</button>
    </form>
  )
}