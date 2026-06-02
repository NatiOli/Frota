#!/bin/bash
# TOPICO 3: Script para configurar as chaves de API no HashiCorp Vault
# Execute apos subir o docker-compose: bash vault-init.sh

export VAULT_ADDR="http://localhost:8200"
export VAULT_TOKEN="frota-token-dev"

echo "Configurando chaves de API no Vault..."
vault kv put secret/frota api.chaves-validas="cco123,azul123,frota2026"

echo "Verificando..."
vault kv get secret/frota

echo ""
echo "Chaves salvas! Para usar no Spring, adicione ao pom.xml:"
echo "  spring-cloud-starter-vault-config"
echo "E no bootstrap.properties:"
echo "  spring.cloud.vault.token=frota-token-dev"
echo "  spring.cloud.vault.host=localhost"
echo "  spring.cloud.vault.port=8200"
