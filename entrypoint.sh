#!/bin/sh

echo "Generando archivos de migración..."
python manage.py makemigrations --noinput

echo "Esperando conexión con MySQL y aplicando migraciones..."
until python manage.py migrate --noinput; do
  echo "MySQL aún no está listo, reintentando en 2 segundos..."
  sleep 2
done

echo "Recolectando archivos estáticos..."
python manage.py collectstatic --noinput

echo "Iniciando servidor Gunicorn en puerto 8000..."
exec gunicorn --bind 0.0.0.0:8000 --workers 3 medicitas_core.wsgi:application
