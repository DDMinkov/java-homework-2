INSERT INTO worker (name, birthday, level, salary) VALUES 
('John Doe', '1990-05-12', 'Senior', 5000),
('Jane Smith', '1995-08-22', 'Middle', 3000),
('Bob Johnson', '2000-01-15', 'Junior', 1500);

INSERT INTO client (name) VALUES 
('Acme Corp'),
('Beta Industries'),
('Delta Tech');

INSERT INTO project (client_id, start_date, end_date) VALUES 
(1, '2026-01-01', '2026-06-01'),
(1, '2026-03-01', '2026-09-01'),
(2, '2026-02-15', '2026-05-15');

INSERT INTO project_worker (project_id, worker_id) VALUES 
(1, 1), (1, 2), (2, 3);