#!/bin/bash
# ================================================================
# deploy-openshift.sh — Script de despliegue en Red Hat OpenShift
# ================================================================
set -e

OCP_SERVER=${OCP_SERVER:-"https://api.your-cluster.openshift.com:6443"}
OCP_TOKEN=${OCP_TOKEN:-""}
NAMESPACE="mutualista"
REGISTRY="image-registry.openshift-image-registry.svc:5000"

echo "==> Login en OpenShift"
oc login --token="$OCP_TOKEN" --server="$OCP_SERVER"

echo "==> Crear proyecto"
oc new-project $NAMESPACE 2>/dev/null || oc project $NAMESPACE

echo "==> Aplicar secrets y base de datos"
oc apply -f openshift/secrets.yaml
oc apply -f openshift/database.yaml

echo "==> Esperar que PostgreSQL esté listo"
oc rollout status deployment/mutualista-postgres -n $NAMESPACE --timeout=120s

echo "==> Build y push Backend"
oc new-build --name=mutualista-backend --binary --strategy=docker -n $NAMESPACE || true
oc start-build mutualista-backend --from-dir=backend/ --follow -n $NAMESPACE

echo "==> Build y push Frontend"
oc new-build --name=mutualista-frontend --binary --strategy=docker -n $NAMESPACE || true
oc start-build mutualista-frontend --from-dir=frontend/ --follow -n $NAMESPACE

echo "==> Desplegar aplicaciones"
oc apply -f openshift/backend-deployment.yaml
oc apply -f openshift/frontend-deployment.yaml

echo "==> Esperar deployments"
oc rollout status deployment/mutualista-backend -n $NAMESPACE --timeout=120s
oc rollout status deployment/mutualista-frontend -n $NAMESPACE --timeout=120s

echo ""
echo "=== Despliegue completado ==="
echo "Frontend URL: $(oc get route mutualista-frontend-route -n $NAMESPACE -o jsonpath='{.spec.host}')"
echo "Backend URL:  $(oc get route mutualista-backend-route -n $NAMESPACE -o jsonpath='{.spec.host}')"
echo "Swagger UI:   https://$(oc get route mutualista-backend-route -n $NAMESPACE -o jsonpath='{.spec.host}')/api/swagger-ui.html"
