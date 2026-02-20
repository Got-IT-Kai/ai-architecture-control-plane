#!/usr/bin/env bash
# demo-kill-switch.sh — demonstrates kill switch toggle behaviour
set -euo pipefail

BASE_URL="http://localhost:8080"

REQUEST_BODY='{
  "request_id": "req_ks_demo",
  "purchase_id": "PUR-2024-99999",
  "customer_id": "CUST-00001",
  "reason": "Kill switch demo",
  "amount_cents": 1000
}'

echo "=== Step 1: Disable feature (kill switch ON — all requests blocked) ==="
curl -s -X POST "$BASE_URL/api/feature/disable" \
     -H "Content-Type: application/json" | jq .

echo ""
echo "=== Step 2: Send refund request — expect FEATURE_DISABLED ==="
curl -s -X POST "$BASE_URL/api/refund-advisor" \
     -H "Content-Type: application/json" \
     -d "$REQUEST_BODY" | jq .

echo ""
echo "=== Step 3: Enable feature (kill switch OFF — normal processing) ==="
curl -s -X POST "$BASE_URL/api/feature/enable" \
     -H "Content-Type: application/json" | jq .

echo ""
echo "=== Step 4: Send refund request — expect normal response ==="
curl -s -X POST "$BASE_URL/api/refund-advisor" \
     -H "Content-Type: application/json" \
     -d "$REQUEST_BODY" | jq .
