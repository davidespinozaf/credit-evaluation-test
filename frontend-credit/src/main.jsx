import React, { useEffect, useState } from 'react';
import { createRoot } from 'react-dom/client';
import './styles.css';

const API = import.meta.env.VITE_API_URL || 'http://localhost:8080';
const empty = { cedula: '', monto: '', plazoAnios: '', salario: '' };
function App() {
    const [form, setForm] = useState(empty), [items, setItems] = useState([]), [result, setResult] = useState(null), [loading, setLoading] = useState(false), [error, setError] = useState('');
    useEffect(() => { load() }, []); async function load() { try { const r = await fetch(`${API}/v1/credit-evaluations`); if (r.ok) setItems(await r.json()) } catch (e) { setError(e.message) } }
    function change(e) { setForm({ ...form, [e.target.name]: e.target.value }) }
    async function submit(e) {
        e.preventDefault();
        setLoading(true);
        setError('');
        setResult(null);
        try {
            const r = await fetch(`${API}/v1/credit-evaluations`,
                {
                    method: 'POST',
                    headers: { 'Content-Type': 'application/json' },
                    body: JSON.stringify({
                        cedula: form.cedula,
                        monto: Number(form.monto),
                        plazoAnios: Number(form.plazoAnios),
                        salario: Number(form.salario)
                    })
                });
            const txt = await r.text(); const data = txt ? JSON.parse(txt) : {}; if (!r.ok) throw new Error(data.message || data.details || data.error || 'No se pudo procesar la evaluación'); setResult(data); setForm(empty); await load()
        } catch (e) { setError(e.message) } finally { setLoading(false) }
    }
    return
    <main className="page">
        <section className="hero">
            <p className="eyebrow">Prueba Técnica</p>
            <h1>Evaluador de Crédito</h1>
            <p>React consume un orquestador Quarkus, que valida cédula, consulta riesgos, aplica la regla y persiste en PostgreSQL.</p>
        </section>
        <section className="layout">
            <form className="card form" onSubmit={submit}>
                <h2>Nueva evaluación</h2>
                <label>Cédula<input name="cedula" value={form.cedula} onChange={change} maxLength="10" placeholder="0102030405" required /></label>
                <label>Monto<input name="monto" value={form.monto} onChange={change} type="number" min="1" step="0.01" required /></label>
                <label>Plazo en años<input name="plazoAnios" value={form.plazoAnios} onChange={change} type="number" min="1" required /></label>
                <label>Salario<input name="salario" value={form.salario} onChange={change} type="number" min="1" step="0.01" required /></label>
                <button disabled={loading}>{loading ? 'Evaluando...' : 'Evaluar crédito'}</button>
                {error && <div className="alert error">{error}</div>}
                {result && <div className={`alert ${result.aprobado ? 'approved' : 'rejected'}`}>
                    <strong>{result.aprobado ? 'Aprobado' : 'Rechazado'}</strong>
                    <span>{result.motivo}</span>
                    <small>Score: {result.score} | Deuda: ${result.deudaMensual} | Cuota: ${result.cuotaMensual}</small></div>}
            </form>
            <section className="card">
                <div className="head">
                    <h2>Evaluaciones realizadas</h2>
                    <button className="secondary" onClick={load}>Actualizar</button>
                </div>
                <table>
                    <thead>
                        <tr>
                            <th>Cédula</th>
                            <th>Score</th>
                            <th>Cuota</th>
                            <th>Deuda</th>
                            <th>Resultado</th>
                        </tr>
                    </thead>
                    <tbody>
                        {items.map(i => <tr key={i.id}><td>{i.cedula}</td><td>{i.score}</td><td>${i.cuotaMensual}</td><td>${i.deudaMensual}</td><td><span className={`badge ${i.aprobado ? 'approved' : 'rejected'}`}>{i.aprobado ? 'Aprobado' : 'Rechazado'}</span></td></tr>)}
                    </tbody>
                </table>
                {items.length === 0 && <p className="empty">Sin evaluaciones registradas.</p>}
            </section>
        </section>
    </main>
}
createRoot(document.getElementById('root')).render(<App />);
