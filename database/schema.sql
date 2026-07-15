CREATE TABLE IF NOT EXISTS Patients (
                                        patient_id TEXT PRIMARY KEY,
                                        patient_name TEXT NOT NULL,
                                        age INTEGER NOT NULL,
                                        disease TEXT NOT NULL
);

CREATE TABLE IF NOT EXISTS Doctors (
                                       doctor_id TEXT PRIMARY KEY,
                                       doctor_name TEXT NOT NULL,
                                       specialization TEXT NOT NULL,
                                       schedule TEXT NOT NULL
);

CREATE TABLE IF NOT EXISTS Appointments (
                                            appointment_id TEXT PRIMARY KEY,
                                            patient_id TEXT NOT NULL,
                                            doctor_id TEXT NOT NULL,
                                            appointment_date TEXT NOT NULL,
                                            FOREIGN KEY(patient_id) REFERENCES Patients(patient_id),
    FOREIGN KEY(doctor_id) REFERENCES Doctors(doctor_id)
    );

CREATE TABLE IF NOT EXISTS Invoices (
                                        invoice_id TEXT PRIMARY KEY,
                                        patient_id TEXT NOT NULL,
                                        consultation_fee REAL NOT NULL,
                                        tax REAL NOT NULL,
                                        total_amount REAL NOT NULL,
                                        FOREIGN KEY(patient_id) REFERENCES Patients(patient_id)
    );