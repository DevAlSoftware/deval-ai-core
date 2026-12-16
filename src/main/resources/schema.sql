CREATE TABLE IF NOT EXISTS leads (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    client_name VARCHAR(150) NOT NULL,
    company_name VARCHAR(150) NOT NULL,
    email VARCHAR(150) NOT NULL,
    service_type VARCHAR(50) NOT NULL,
    description VARCHAR(1000) NOT NULL,
    priority VARCHAR(20) NOT NULL,
    estimated_budget_usd DOUBLE NOT NULL,
    created_at TIMESTAMP NOT NULL
);

CREATE TABLE IF NOT EXISTS tenants (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    slug VARCHAR(80) NOT NULL UNIQUE,
    business_name VARCHAR(150) NOT NULL,
    niche_type VARCHAR(50) NOT NULL,
    contact_email VARCHAR(150) NOT NULL,
    google_sheet_id VARCHAR(200),
    webhook_callback_url VARCHAR(300),
    system_prompt VARCHAR(1500),
    active BOOLEAN NOT NULL,
    created_at TIMESTAMP NOT NULL
);

CREATE TABLE IF NOT EXISTS catalog_items (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    tenant_slug VARCHAR(80) NOT NULL,
    sku VARCHAR(80) NOT NULL,
    name VARCHAR(150) NOT NULL,
    item_type VARCHAR(30) NOT NULL,
    unit_price DOUBLE NOT NULL,
    stock_quantity INTEGER,
    attributes_json VARCHAR(1000),
    active BOOLEAN NOT NULL
);

CREATE TABLE IF NOT EXISTS universal_orders (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    tenant_slug VARCHAR(80) NOT NULL,
    customer_name VARCHAR(150) NOT NULL,
    customer_contact VARCHAR(80) NOT NULL,
    order_type VARCHAR(30) NOT NULL,
    items_json VARCHAR(2000) NOT NULL,
    total_amount DOUBLE NOT NULL,
    scheduled_date VARCHAR(20),
    scheduled_time VARCHAR(10),
    delivery_address VARCHAR(250),
    status VARCHAR(30) NOT NULL,
    created_at TIMESTAMP NOT NULL
);
