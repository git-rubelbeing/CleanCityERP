# Phase 1 implementation plan

## Goal
Deliver a small but reliable pilot for two Android phones, with an office phone acting as the local hub. Baseline data target: 500 buildings/service records.

## Phase 1 sequence
1. Confirm business rules, roles, billing mode and receipt fields.
2. Implement Room database, migrations and repository layer.
3. Implement login, device registration and role-based permissions.
4. Implement areas, buildings, units, customers and service accounts.
5. Implement monthly invoices, partial payments, allocations, receipts and reversal audit.
6. Implement collection schedules, assignments, task outcomes and missed-collection reporting.
7. Implement office hub API, local network discovery/manual address and sync queue.
8. Implement basic office dashboard and reports.
9. Add encrypted backup/restore, audit trail and acceptance tests.
10. Pilot with two phones; verify offline capture, retry and duplicate prevention.

## Required pilot acceptance checks
- Import 500 records.
- Create a building with 20 units and support building-wise or unit-wise billing.
- Record partial payment and carry forward the remaining due.
- Capture a payment while offline and sync it without duplication.
- Preserve two legitimate offline payments from separate devices.
- Record collection outcomes including No Waste separately from Missed.
- Record attendance and view a basic daily report.
- Reverse an erroneous payment without deleting its history.
- Restore a verified database backup.
- Enforce role permissions.

## Architecture constraints
- Office hub is an Android 10+ device; long-running local server needs a foreground service and persistent notification.
- Staff devices retain local data and queued events while disconnected.
- The hub is a central operational database, not a backup destination: export independent backups to separate storage.
- Offline receipts should be visibly marked pending confirmation until the hub acknowledges them.
- Do not assume instant cross-device visibility while devices are disconnected.
