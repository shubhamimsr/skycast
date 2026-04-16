CREATE TABLE IF NOT EXISTS weather_alert (
    id              BIGSERIAL PRIMARY KEY,
    city            VARCHAR(100)     NOT NULL,
    alert_type      VARCHAR(50)      NOT NULL,
    threshold_value DOUBLE PRECISION NOT NULL,
    current_value   DOUBLE PRECISION NOT NULL,
    message         TEXT             NOT NULL,
    triggered_at    TIMESTAMP        NOT NULL DEFAULT NOW(),
    acknowledged    BOOLEAN          NOT NULL DEFAULT FALSE
);

CREATE INDEX idx_alert_city      ON weather_alert (city);
CREATE INDEX idx_alert_triggered ON weather_alert (triggered_at DESC);
CREATE INDEX idx_alert_unacked   ON weather_alert (acknowledged) WHERE acknowledged = FALSE;