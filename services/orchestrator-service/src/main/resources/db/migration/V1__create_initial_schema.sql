-- Professional Schema Setup
CREATE TYPE task_status AS ENUM ('PENDING', 'PROCESSED', 'FAILED');

CREATE TABLE producers (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    hostname VARCHAR(255) NOT NULL,
    ip_address VARCHAR(45),
    os_version VARCHAR(100),
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE task_logs (
    id BIGSERIAL PRIMARY KEY,
    producer_id UUID REFERENCES producers(id),
    payload JSONB NOT NULL,
    status task_status DEFAULT 'PENDING',
    retries INT DEFAULT 0,
    error_message TEXT,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    processed_at TIMESTAMP WITH TIME ZONE
);

-- Index for performance on task filtering
CREATE INDEX idx_task_status ON task_logs(status);
CREATE INDEX idx_producer_id ON task_logs(producer_id);