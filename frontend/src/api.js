export const API_BASE = '/api/v1'

export async function request(url, options, setError) {
  try {
    const res = await fetch(url, options)
    if (!res.ok) {
      const body = await res.json().catch(() => ({ message: 'Unexpected error' }))
      setError(body.message ?? 'Unexpected error')
      return null
    }
    if (res.status === 204 || res.status === 205) return true
    if (res.headers.get('Content-Type')?.includes('application/json')) {
      return await res.json()
    }
  } catch {
    setError('Server unreachable. Please try again.')
    return null
  }
  return true
}

export function toJson(body) {
  return {
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(body)
  }
}
