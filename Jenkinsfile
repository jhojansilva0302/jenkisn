pipeline {
    agent any

    environment {
        NOMBRE_PROYECTO = "MediCitas_ADSO"
    }

    stages {
        stage('Checkout') {
            steps {
                echo "-------- 1. CHECKOUT Y AUDITORÍA DE CÓDIGO (${NOMBRE_PROYECTO}) --------"
                checkout scm
                sh '''
                    ls -la
                    test -d "selenium-tests"
                    test -f "selenium-tests/pom.xml"
                    echo "Repositorio y suite Selenium verificados correctamente."
                '''
            }
        }

        stage('Backend Unit Tests') {
            steps {
                echo "-------- 2. PRUEBAS UNITARIAS Y SINTAXIS DE BACKEND --------"
                sh '''
                    if [ -f "manage.py" ]; then
                        python3 -m venv venv_ci
                        . venv_ci/bin/activate
                        pip install --quiet -r requirements.txt
                        python manage.py test
                    else
                        echo "Validando sintaxis de archivos Python del proyecto..."
                        find . -name "*.py" -not -path "./.git/*" -exec python3 -m py_compile {} +
                        echo "Validación de sintaxis Python superada."
                    fi
                '''
            }
        }

        stage('Selenium E2E Tests') {
            steps {
                echo "-------- 3. EJECUCIÓN DESATENDIDA DE SELENIUM (HEADLESS MODE) --------"
                sh '''
                    cd selenium-tests
                    mvn clean test
                '''
            }
        }
    }

    post {
        success {
            echo "[QUALITY GATE SUPERADO]: Las pruebas de backend y Selenium E2E pasaron en VERDE."
        }
        failure {
            echo "[QUALITY GATE FALLIDO]: Se detectó un error. Integración abortada."
        }
        always {
            echo "Guardando registros y reportes de JUnit/Maven (Post Actions)..."
            sh '''
                mkdir -p reportes_ci
                echo "Build #${BUILD_NUMBER} | Proyecto: ${NOMBRE_PROYECTO} | Rama: ${GIT_BRANCH}" > reportes_ci/resumen_ejecucion.txt
            '''
            archiveArtifacts artifacts: 'reportes_ci/*, selenium-tests/target/surefire-reports/**', allowEmptyArchive: true
        }
    }
}
