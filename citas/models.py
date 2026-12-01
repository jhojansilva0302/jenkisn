"""
Modulo de Modelo de Datos (models.py)
Define esquemas de Pydantic y adaptadores para ObjectId de MongoDB.
Nueva modificacion.
"""

from django.db import models


class CitaMedica(models.Model):
    ESPECIALIDAD_CHOICES = [
        ('Medicina General', 'Medicina General'),
        ('Odontología', 'Odontología'),
        ('Pediatría', 'Pediatría'),
        ('Optometría', 'Optometría'),
    ]

    ESTADO_CHOICES = [
        ('Programada', 'Programada'),
        ('Atendida', 'Atendida'),
        ('Cancelada', 'Cancelada'),
    ]

    codigo_cita = models.CharField(max_length=20, unique=True)
    paciente_nombre = models.CharField(max_length=150)
    paciente_documento = models.CharField(max_length=20)
    especialidad = models.CharField(max_length=30, choices=ESPECIALIDAD_CHOICES)
    medico_asignado = models.CharField(max_length=120)
    fecha_hora_cita = models.DateTimeField()
    consultorio = models.CharField(max_length=30)
    valor_copago = models.DecimalField(max_digits=10, decimal_places=2)
    estado = models.CharField(max_length=20, choices=ESTADO_CHOICES, default='Programada')

    def __str__(self):
        return f"{self.codigo_cita} - {self.paciente_nombre} ({self.estado})"
