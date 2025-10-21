CREATE TABLE IF NOT EXISTS students (
  id VARCHAR(36) PRIMARY KEY,
  name VARCHAR(100) NOT NULL,
  email VARCHAR(100) NOT NULL UNIQUE,
  phone VARCHAR(20) NOT NULL,
  password_hash VARCHAR(100) NOT NULL,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS cycles (
  id VARCHAR(36) PRIMARY KEY,
  owner_id VARCHAR(36) NOT NULL,
  model VARCHAR(100) NOT NULL,
  description TEXT,
  location VARCHAR(100) NOT NULL,
  available BOOLEAN NOT NULL DEFAULT TRUE,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (owner_id) REFERENCES students(id)
);

CREATE TABLE IF NOT EXISTS borrow_records (
  id VARCHAR(36) PRIMARY KEY,
  cycle_id VARCHAR(36) NOT NULL,
  borrower_id VARCHAR(36) NOT NULL,
  borrowed_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  returned_at TIMESTAMP NULL,
  status VARCHAR(20) NOT NULL,
  FOREIGN KEY (cycle_id) REFERENCES cycles(id),
  FOREIGN KEY (borrower_id) REFERENCES students(id)
);

CREATE INDEX IF NOT EXISTS idx_cycles_owner ON cycles(owner_id);
CREATE INDEX IF NOT EXISTS idx_cycles_available ON cycles(available);
CREATE INDEX IF NOT EXISTS idx_borrow_records_borrower ON borrow_records(borrower_id);
CREATE INDEX IF NOT EXISTS idx_borrow_records_cycle ON borrow_records(cycle_id);
