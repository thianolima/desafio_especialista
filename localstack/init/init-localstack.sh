#!/bin/bash

echo "Iniciando criação das filas..."

echo "Filas do motor..."

awslocal sqs create-queue --queue-name sqs-comando-analiserisco-motor-dlq

awslocal sqs create-queue --queue-name sqs-retorno-analiserisco-motor-dlq

awslocal sqs create-queue \
  --queue-name sqs-comando-analiserisco-motor \
  --attributes '{"RedrivePolicy":"{\"deadLetterTargetArn\":\"arn:aws:sqs:us-east-1:000000000000:sqs-comando-analiserisco-motor-dlq\",\"maxReceiveCount\":\"3\"}"}'

awslocal sqs create-queue \
  --queue-name sqs-retorno-analiserisco-motor \
  --attributes '{"RedrivePolicy":"{\"deadLetterTargetArn\":\"arn:aws:sqs:us-east-1:000000000000:sqs-retorno-analiserisco-motor-dlq\",\"maxReceiveCount\":\"3\"}"}'

echo "Filas da lista..."

awslocal sqs create-queue --queue-name sqs-comando-analiserisco-lista-dlq

awslocal sqs create-queue --queue-name sqs-retorno-analiserisco-lista-dlq

awslocal sqs create-queue \
  --queue-name sqs-comando-analiserisco-lista \
  --attributes '{"RedrivePolicy":"{\"deadLetterTargetArn\":\"arn:aws:sqs:us-east-1:000000000000:sqs-comando-analiserisco-lista-dlq\",\"maxReceiveCount\":\"3\"}"}'

awslocal sqs create-queue \
  --queue-name sqs-retorno-analiserisco-lista \
  --attributes '{"RedrivePolicy":"{\"deadLetterTargetArn\":\"arn:aws:sqs:us-east-1:000000000000:sqs-retorno-analiserisco-lista-dlq\",\"maxReceiveCount\":\"3\"}"}'

echo "Filas criadas."



TABLE_NAME="AnaliseRisco"

echo "Criando tabela ${TABLE_NAME}..."

awslocal dynamodb create-table \
  --table-name ${TABLE_NAME} \
  --attribute-definitions \
    AttributeName=analiseId,AttributeType=S \
    AttributeName=dataHoraEvento,AttributeType=S \
  --key-schema \
    AttributeName=analiseId,KeyType=HASH \
    AttributeName=dataHoraEvento,KeyType=RANGE \
  --billing-mode PAY_PER_REQUEST

echo "Configurando TTL..."

awslocal dynamodb update-time-to-live \
  --table-name $TABLE_NAME \
  --time-to-live-specification \
    "Enabled=true,AttributeName=expiracao"




TABLE_NAME="ListaPermissivaRestritiva"

echo "Criando tabela ${TABLE_NAME}..."

awslocal dynamodb create-table \
  --table-name $TABLE_NAME \
  --attribute-definitions \
    AttributeName=id,AttributeType=S \
    AttributeName=tipoLista,AttributeType=S \
  --key-schema \
    AttributeName=id,KeyType=HASH \
    AttributeName=tipoLista,KeyType=RANGE \
  --billing-mode PAY_PER_REQUEST

echo "Configurando TTL..."

awslocal dynamodb update-time-to-live \
  --table-name $TABLE_NAME \
  --time-to-live-specification \
    "Enabled=true,AttributeName=expiracao"

echo "Inserindo registros..."

# CPF presente nas duas listas

awslocal dynamodb put-item \
  --table-name $TABLE_NAME \
  --item '{
    "id": { "S": "CPF#12345678901" },
    "tipoLista": { "S": "PERMISSIVA" },
    "expiracao": { "N": "1798761600" },
    "criacao": { "S": "2026-08-01T21:00:00Z" }
  }'

awslocal dynamodb put-item \
  --table-name $TABLE_NAME \
  --item '{
    "id": { "S": "CPF#12345678901" },
    "tipoLista": { "S": "RESTRITIVA" },
    "expiracao": { "N": "1798761600" },
    "criacao": { "S": "2026-08-01T21:00:00Z" }
  }'

# CPF apenas na PERMISSIVAlist

awslocal dynamodb put-item \
  --table-name $TABLE_NAME \
  --item '{
    "id": { "S": "CPF#98765432100" },
    "tipoLista": { "S": "PERMISSIVA" },
    "expiracao": { "N": "1798761600" },
    "criacao": { "S": "2026-08-01T21:00:00Z" }
  }'

# IP bloqueado

awslocal dynamodb put-item \
  --table-name $TABLE_NAME \
  --item '{
    "id": { "S": "IP#192.168.1.10" },
    "tipoLista": { "S": "RESTRITIVA" },
    "expiracao": { "N": "1798761600" },
    "criacao": { "S": "2026-08-01T21:00:00Z" }
  }'

# Device bloqueado

awslocal dynamodb put-item \
  --table-name $TABLE_NAME \
  --item '{
    "id": { "S": "DEVICE#661e7c95-3106-4e61-ba55-26bfbf9c9a8b" },
    "tipoLista": { "S": "RESTRITIVA" },
    "expiracao": { "N": "1798761600" },
    "criacao": { "S": "2026-08-01T21:00:00Z" }
  }'

echo "Tabela ${TABLE_NAME} criada com sucesso!"