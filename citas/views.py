from django.http import JsonResponse, HttpResponse
from .models import CitaMedica


def inicio_medicitas(request):
    html = """
    <div style="font-family: Arial; text-align: center; padding: 50px;">
        <h1> Sistema de Gestión de Citas Médicas y Telemedicina - MediCitas_ADSO (Orquestado)</h1>
        <p>GAES 1: Andres Camilo Guardia y Jhojan Stiven Silva</p>
        <p>Backend Django + MySQL 8.4 + Docker Compose funcionando en red privada.</p>
        <p>
            <a href="/api/citas/">Consultar Citas Médicas en MySQL (JSON)</a> |
            <a href="/admin/">Panel Administrativo Django</a>
        </p>
    </div>
    """
    return HttpResponse(html)


def lista_citas(request):
    citas = list(CitaMedica.objects.values(
        'id',
        'codigo_cita',
        'paciente_nombre',
        'paciente_documento',
        'especialidad',
        'medico_asignado',
        'fecha_hora_cita',
        'consultorio',
        'valor_copago',
        'estado',
    ))
    return JsonResponse({
        "motor_bd": "MySQL 8.4 Contenerizado",
        "total_registros": len(citas),
        "citas": citas
    })
