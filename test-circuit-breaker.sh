#!/usr/bin/env bash
set -euo pipefail

BASE_URL="${BASE_URL:-http://localhost:8080}"
USER_URL="${BASE_URL}/api/users/1"
STATE_URL="${BASE_URL}/api/circuit-breaker/state"
METRICS_URL="${BASE_URL}/api/circuit-breaker/metrics"

call_user() {
  curl -s "$USER_URL"
  echo
}

state() {
  curl -s "$STATE_URL"
  echo
}

echo "Initial circuit breaker state:"
state

echo "Driving five failing calls to trip the breaker:"
for i in 1 2 3 4 5; do
  echo "Call ${i}:"
  call_user
done

echo "State after failures:"
state

echo "Metrics after failures:"
curl -s "$METRICS_URL"
echo

echo "Waiting for half-open transition..."
sleep 11

echo "Call after wait should succeed and close the breaker:"
call_user

echo "Final circuit breaker state:"
state
