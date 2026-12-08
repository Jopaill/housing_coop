CREATE TABLE IF NOT EXISTS users (
    username VARCHAR(50) NOT NULL PRIMARY KEY,
    password VARCHAR(500) NOT NULL,
    enabled  BOOLEAN NOT NULL
);

CREATE TABLE IF NOT EXISTS authorities (
    username  VARCHAR(50) NOT NULL,
    authority VARCHAR(50) NOT NULL,
    CONSTRAINT fk_authorities_users FOREIGN KEY (username) REFERENCES users(username)
);
CREATE UNIQUE INDEX IF NOT EXISTS ix_auth_username ON authorities (username, authority);

CREATE TABLE IF NOT EXISTS password_reset_tokens (
    id         BIGSERIAL PRIMARY KEY,
    token_hash VARCHAR(255) NOT NULL UNIQUE,
    username   VARCHAR(50) NOT NULL,
    expires_at TIMESTAMP NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    used       BOOLEAN NOT NULL DEFAULT FALSE,
    CONSTRAINT fk_prt_users FOREIGN KEY (username) REFERENCES users(username)
);

CREATE TABLE IF NOT EXISTS persons (
    person_id  BIGSERIAL PRIMARY KEY,
    username   VARCHAR(50),
    first_name VARCHAR(50) NOT NULL,
    last_name  VARCHAR(50) NOT NULL,
    phone      VARCHAR(18),
    is_member  BOOLEAN NOT NULL DEFAULT TRUE,
    has_email  BOOLEAN NOT NULL DEFAULT TRUE,
    CONSTRAINT fk_person_users FOREIGN KEY (username) REFERENCES users(username)
);
CREATE UNIQUE INDEX IF NOT EXISTS person_name_unique ON persons (first_name, last_name);

CREATE TABLE IF NOT EXISTS apartments (
    apartment_id BIGSERIAL PRIMARY KEY,
    civic_number VARCHAR(8) NOT NULL
);

CREATE TABLE IF NOT EXISTS person_apartment (
    person_id    BIGINT NOT NULL,
    apartment_id BIGINT NOT NULL,
    CONSTRAINT fk_pap_person_id FOREIGN KEY (person_id) REFERENCES persons(person_id),
    CONSTRAINT fk_pap_apartment_id FOREIGN KEY (apartment_id) REFERENCES apartments(apartment_id),
    PRIMARY KEY (person_id, apartment_id)
);

CREATE TABLE IF NOT EXISTS admins (
    admin_id   BIGSERIAL PRIMARY KEY,
    admin_name VARCHAR(30) NOT NULL
);
CREATE UNIQUE INDEX IF NOT EXISTS admins_unique ON admins (admin_name);

CREATE TABLE IF NOT EXISTS admin_person (
    admin_id  BIGINT NOT NULL,
    person_id BIGINT NOT NULL,
    CONSTRAINT fk_ap_admin_id FOREIGN KEY (admin_id) REFERENCES admins(admin_id),
    CONSTRAINT fk_ap_person_id FOREIGN KEY (person_id) REFERENCES persons(person_id),
    PRIMARY KEY (admin_id, person_id)
);

CREATE TABLE IF NOT EXISTS committees (
    committee_id   BIGSERIAL PRIMARY KEY,
    committee_name VARCHAR(50) NOT NULL
);
CREATE UNIQUE INDEX IF NOT EXISTS committees_unique ON committees (committee_name);

CREATE TABLE IF NOT EXISTS person_committee (
    person_id    BIGINT NOT NULL,
    committee_id BIGINT NOT NULL,
    CONSTRAINT fk_pc_person_id FOREIGN KEY (person_id) REFERENCES persons(person_id),
    CONSTRAINT fk_pc_committee_id FOREIGN KEY (committee_id) REFERENCES committees(committee_id),
    PRIMARY KEY (person_id, committee_id)
);

CREATE TABLE IF NOT EXISTS responsibilities (
    responsibility_id   BIGSERIAL PRIMARY KEY,
    responsibility_name VARCHAR(50) NOT NULL,
    committee_id        BIGINT,
    CONSTRAINT fk_r_committee_id FOREIGN KEY (committee_id) REFERENCES committees(committee_id)
);
CREATE UNIQUE INDEX IF NOT EXISTS responsibilities_unique ON responsibilities (responsibility_name);

CREATE TABLE IF NOT EXISTS person_responsibility (
    person_id         BIGINT NOT NULL,
    responsibility_id BIGINT NOT NULL,
    CONSTRAINT fk_pr_person_id FOREIGN KEY (person_id) REFERENCES persons(person_id),
    CONSTRAINT fk_pr_responsibility_id FOREIGN KEY (responsibility_id) REFERENCES responsibilities(responsibility_id),
    PRIMARY KEY (person_id, responsibility_id)
);

CREATE TABLE IF NOT EXISTS announcements (
    announcement_id BIGSERIAL PRIMARY KEY,
    published_at    DATE NOT NULL,
    author_name     VARCHAR(100) NOT NULL,
    author_email    VARCHAR(100) NOT NULL,
    title           VARCHAR(255) NOT NULL,
    body_markdown   TEXT NOT NULL
);

CREATE TABLE IF NOT EXISTS contacts (
    contact_id          BIGSERIAL PRIMARY KEY,
    contact_name        VARCHAR(100) NOT NULL,
    contact_description VARCHAR(200) NOT NULL,
    contact_email       VARCHAR(50)
);
