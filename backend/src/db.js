const { Pool } = require('pg');
// P4 CONEXIÓN API -> PostgreSQL: pool de conexiones con DATABASE_URL del .env
const pool = new Pool({
  connectionString: process.env.DATABASE_URL,
  ssl: process.env.DATABASE_SSL === 'true' ? { rejectUnauthorized: false } : false,  // Neon (BD en la nube) exige SSL
  max: 10
});
// Si la BD se cae, lo muestra en consola
pool.on('error', (err) => console.error('[db] error inesperado', err.message));
// query(): consulta con parámetros $1, $2 (evita inyección SQL)
const query = (text, params) => pool.query(text, params);
// tx(): transacción BEGIN / COMMIT, o ROLLBACK si algo falla
async function tx(fn) {
  const client = await pool.connect();
  try {
    await client.query('BEGIN');
    const result = await fn(client);
    await client.query('COMMIT');
    return result;
  } catch (err) {
    await client.query('ROLLBACK');
    throw err;
  } finally {
    client.release();
  }
}

module.exports = { pool, query, tx };
