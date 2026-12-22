import { useEffect, useState } from 'react';

function App() {
  const [status, setStatus] = useState('Connecting to backend...');

  useEffect(() => {
    fetch('http://localhost:8080/api/health')
      .then((res) => res.json())
      .then((data) => setStatus(`${data.status} — ${data.message}`))
      .catch((err) => setStatus(`Error: ${err.message}`));
  }, []);

  return (
    <div style={{ padding: '2rem', fontFamily: 'sans-serif' }}>
      <h1>☕ Coffee Shop Finder</h1>
      <p><strong>Backend Status:</strong> {status}</p>
    </div>
  );
}

export default App;