from django.contrib import admin
from django.urls import path
from citas.views import inicio_medicitas, lista_citas

urlpatterns = [
    path('admin/', admin.site.urls),
    path('', inicio_medicitas),
    path('api/citas/', lista_citas),
]
