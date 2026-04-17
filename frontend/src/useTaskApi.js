import { useState, useEffect, useCallback } from 'react'
import { API_BASE, request, toJson } from './api'

export function useTaskApi() {
  const [tasks, setTasks] = useState([])
  const [error, setError] = useState('')
  const [loading, setLoading] = useState(false)

  const loadTasks = useCallback(async () => {
    const tasksRes = await request(`${API_BASE}/tasks`, {}, setError)
    if (Array.isArray(tasksRes)) setTasks(tasksRes)
  }, [setError])

  useEffect(() => { void loadTasks() }, [loadTasks])

  async function setDone(id, done) {
    setError('')
    setLoading(true)
    try {
      const taskRes = await request(`${API_BASE}/tasks/${id}/done`, {
        method: 'PATCH',
        ...toJson({ done })
      }, setError)
      if (taskRes) await loadTasks()
    } finally {
      setLoading(false)
    }
  }

  async function rename(id, newName, originalName) {
    if (newName === originalName) return
    setError('')
    setLoading(true)
    try {
      const taskRes = await request(`${API_BASE}/tasks/${id}/rename`, {
        method: 'PATCH',
        ...toJson({ name: newName })
      }, setError)
      if (taskRes) await loadTasks()
    } finally {
      setLoading(false)
    }
  }

  async function deleteTask(id) {
    setError('')
    setLoading(true)
    try {
      const taskRes = await request(`${API_BASE}/tasks/${id}`, { method: 'DELETE' }, setError)
      if (taskRes) await loadTasks()
    } finally {
      setLoading(false)
    }
  }

  return { tasks, error, loading, setError, loadTasks, setDone, rename, deleteTask }
}