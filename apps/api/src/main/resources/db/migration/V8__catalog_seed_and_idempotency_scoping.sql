-- Phase 06: Catalog seed + Provisioning idempotency scoping (V8)
CREATE EXTENSION IF NOT EXISTS pgcrypto;
-- Part 1: Seed all 22 canonical category parent records from the category deep dive.
-- Deterministic seed: only inserts when the slug does not already exist.

INSERT INTO category (id, name, slug, description, created_at)
SELECT gen_random_uuid(), 'Domains, DNS & Internet Services', 'domains-dns-internet-services',
       'Domain search/availability, registration/renewal/transfer, DNS zones/records, certificates', now()
WHERE NOT EXISTS (SELECT 1 FROM category WHERE slug = 'domains-dns-internet-services');

INSERT INTO category (id, name, slug, description, created_at)
SELECT gen_random_uuid(), 'Web Hosting, Application Hosting & Compute', 'web-hosting-app-hosting-compute',
       'Shared/reseller hosting, managed CMS, static sites, app/runtime hosting, VPS/dedicated compute', now()
WHERE NOT EXISTS (SELECT 1 FROM category WHERE slug = 'web-hosting-app-hosting-compute');

INSERT INTO category (id, name, slug, description, created_at)
SELECT gen_random_uuid(), 'Cloud Infrastructure & Virtualization', 'cloud-infrastructure-virtualization',
       'VM, bare metal, GPU, VPC/network, block/object storage, images, snapshots, firewall, load balancer', now()
WHERE NOT EXISTS (SELECT 1 FROM category WHERE slug = 'cloud-infrastructure-virtualization');

INSERT INTO category (id, name, slug, description, created_at)
SELECT gen_random_uuid(), 'Containers, Kubernetes & Runtime', 'containers-kubernetes-runtime',
       'Registry, build/cache, container runtime, managed container apps, Kubernetes clusters, ingress, GitOps', now()
WHERE NOT EXISTS (SELECT 1 FROM category WHERE slug = 'containers-kubernetes-runtime');

INSERT INTO category (id, name, slug, description, created_at)
SELECT gen_random_uuid(), 'Networking & Connectivity', 'networking-connectivity',
       'VPC/VNet, subnet/IPAM, firewall/security groups, VPN, private links, load balancing, traffic management', now()
WHERE NOT EXISTS (SELECT 1 FROM category WHERE slug = 'networking-connectivity');

INSERT INTO category (id, name, slug, description, created_at)
SELECT gen_random_uuid(), 'Database Services', 'database-services',
       'Managed database products by engine/version/topology, provisioning, migration, backup/PITR, DBA service', now()
WHERE NOT EXISTS (SELECT 1 FROM category WHERE slug = 'database-services');

INSERT INTO category (id, name, slug, description, created_at)
SELECT gen_random_uuid(), 'Storage, Backup & Disaster Recovery', 'storage-backup-disaster-recovery',
       'Object/block/file/archive storage, lifecycle tiers, immutable backup, replication, restore orchestration, DR planning', now()
WHERE NOT EXISTS (SELECT 1 FROM category WHERE slug = 'storage-backup-disaster-recovery');

INSERT INTO category (id, name, slug, description, created_at)
SELECT gen_random_uuid(), 'Email Infrastructure', 'email-infrastructure',
       'Business mailbox, domain setup, transactional API/SMTP, campaigns, inbound security, archive/retention', now()
WHERE NOT EXISTS (SELECT 1 FROM category WHERE slug = 'email-infrastructure');

INSERT INTO category (id, name, slug, description, created_at)
SELECT gen_random_uuid(), 'SMS, Voice & Omnichannel Communication', 'sms-voice-omnichannel-communication',
       'SMS/OTP, transactional/bulk SMS, sender IDs, voice/IVR, WhatsApp Business, unified routing/reporting', now()
WHERE NOT EXISTS (SELECT 1 FROM category WHERE slug = 'sms-voice-omnichannel-communication');

INSERT INTO category (id, name, slug, description, created_at)
SELECT gen_random_uuid(), 'Payment Infrastructure, Billing & Fintech Integrations', 'payment-infrastructure-billing-fintech',
       'Provider integrations, checkout, payment intents, invoices/receipts, subscriptions, control numbers', now()
WHERE NOT EXISTS (SELECT 1 FROM category WHERE slug = 'payment-infrastructure-billing-fintech');

INSERT INTO category (id, name, slug, description, created_at)
SELECT gen_random_uuid(), 'Developer Tools & API Infrastructure', 'developer-tools-api-infrastructure',
       'API catalogue, workspaces/projects, gateway, credentials/scopes, sandbox, webhook console, SDK/CLI, docs', now()
WHERE NOT EXISTS (SELECT 1 FROM category WHERE slug = 'developer-tools-api-infrastructure');

INSERT INTO category (id, name, slug, description, created_at)
SELECT gen_random_uuid(), 'Software Development, DevOps & Deployment', 'software-development-devops-deployment',
       'Repository integration, CI/build/test, runners, preview environments, deployments, IaC, artifact registry', now()
WHERE NOT EXISTS (SELECT 1 FROM category WHERE slug = 'software-development-devops-deployment');

INSERT INTO category (id, name, slug, description, created_at)
SELECT gen_random_uuid(), 'Cybersecurity & Information Security', 'cybersecurity-information-security',
       'Posture assessment, vulnerability management, authorized penetration testing, WAF, SIEM, managed detection/response', now()
WHERE NOT EXISTS (SELECT 1 FROM category WHERE slug = 'cybersecurity-information-security');

INSERT INTO category (id, name, slug, description, created_at)
SELECT gen_random_uuid(), 'Monitoring, Observability & SRE', 'monitoring-observability-sre',
       'Metrics/logs/traces, synthetic checks, uptime, alerts, incidents, SLO/error budgets, status page, managed SRE', now()
WHERE NOT EXISTS (SELECT 1 FROM category WHERE slug = 'monitoring-observability-sre');

INSERT INTO category (id, name, slug, description, created_at)
SELECT gen_random_uuid(), 'AI, ML & Automation Infrastructure', 'ai-ml-automation-infrastructure',
       'Model gateway/catalogue, inference, embeddings/RAG, training/fine-tuning, evaluation, agent/workflow runtime', now()
WHERE NOT EXISTS (SELECT 1 FROM category WHERE slug = 'ai-ml-automation-infrastructure');

INSERT INTO category (id, name, slug, description, created_at)
SELECT gen_random_uuid(), 'Media, Video & Realtime Infrastructure', 'media-video-realtime-infrastructure',
       'Upload/processing, image transforms, VOD/live, CDN, WebRTC rooms, TURN/SFU, recording/transcription/captions', now()
WHERE NOT EXISTS (SELECT 1 FROM category WHERE slug = 'media-video-realtime-infrastructure');

INSERT INTO category (id, name, slug, description, created_at)
SELECT gen_random_uuid(), 'Data Engineering & Analytics', 'data-engineering-analytics',
       'Connectors, batch/stream/CDC, transforms, orchestration, warehouse/lake, data quality, catalogue/lineage, governed BI', now()
WHERE NOT EXISTS (SELECT 1 FROM category WHERE slug = 'data-engineering-analytics');

INSERT INTO category (id, name, slug, description, created_at)
SELECT gen_random_uuid(), 'Business Applications & Digital Productivity', 'business-applications-digital-productivity',
       'CRM/ERP/HRM/project/collaboration/document workflows, managed SaaS integrations', now()
WHERE NOT EXISTS (SELECT 1 FROM category WHERE slug = 'business-applications-digital-productivity');

INSERT INTO category (id, name, slug, description, created_at)
SELECT gen_random_uuid(), 'IT Consulting, Managed IT & Professional Services', 'it-consulting-managed-it-professional-services',
       'Discovery/architecture, software delivery, cloud/network operations, managed IT, security advisory, migration', now()
WHERE NOT EXISTS (SELECT 1 FROM category WHERE slug = 'it-consulting-managed-it-professional-services');

INSERT INTO category (id, name, slug, description, created_at)
SELECT gen_random_uuid(), 'IoT, Smart Systems & Connected Infrastructure', 'iot-smart-systems-connected-infrastructure',
       'Device registry/onboarding, MQTT, fleet, telemetry, OTA, rules/automation, digital twins', now()
WHERE NOT EXISTS (SELECT 1 FROM category WHERE slug = 'iot-smart-systems-connected-infrastructure');

INSERT INTO category (id, name, slug, description, created_at)
SELECT gen_random_uuid(), 'Digital Trust, Compliance & Identity', 'digital-trust-compliance-identity',
       'Customer/workforce IAM, SSO/MFA, privileged access, verification integrations, PKI/certificates, signing', now()
WHERE NOT EXISTS (SELECT 1 FROM category WHERE slug = 'digital-trust-compliance-identity');

INSERT INTO category (id, name, slug, description, created_at)
SELECT gen_random_uuid(), 'Licensing, Software Distribution & Digital Products', 'licensing-software-distribution-digital-products',
       'Publisher onboarding, package/download distribution, trials, subscription/perpetual/seat licensing, activation', now()
WHERE NOT EXISTS (SELECT 1 FROM category WHERE slug = 'licensing-software-distribution-digital-products');

-- Part 2: Scope provisioning idempotency key to resource_id so the same key
-- can be reused across different resources and operation types.
-- The V6 constraint on idempotency_key alone is too broad; it prevents
-- legitimate reuse of the same idempotency key on a different resource.

ALTER TABLE provisioning_operation
    DROP CONSTRAINT IF EXISTS provisioning_operation_idempotency_unique;

ALTER TABLE provisioning_operation
    ADD CONSTRAINT provisioning_operation_idempotency_unique
    UNIQUE (resource_id, idempotency_key);
