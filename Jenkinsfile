```groovy
pipeline {
    agent any

    tools {
        jfrog 'jfrog-cli'
    }

    environment {
        SONAR_ORGANIZATION = 'shreyamendu'
    }

    stages {
        stage('Git Checkout') {
            steps {
                echo 'Checking out source code from GitHub'
                checkout scm
                sh 'git log -1 --oneline'
            }
        }

        stage('Maven Compile') {
            steps {
                echo 'Compiling Java application'
                sh 'mvn clean compile'
            }
        }

        stage('JUnit Testing') {
            steps {
                echo 'Executing JUnit test cases'
                sh 'mvn clean test'
                sh '''
                    echo "Current directory:"
                    pwd
                    echo "JUnit report files:"
                    find . -name "TEST-*.xml" -print
                '''
            }
            post {
                always {
                    junit(
                        testResults: '**/target/surefire-reports/TEST-*.xml',
                        allowEmptyResults: false
                    )
                }
            }
        }

        stage('JaCoCo Code Coverage') {
            steps {
                echo 'Generating JaCoCo code coverage report'
                sh 'mvn verify'
                sh 'ls -l target/site/jacoco/'
                sh 'test -f target/site/jacoco/jacoco.xml'
            }
        }

        stage('SonarQube Analysis') {
            steps {
                echo 'Starting SonarQube Cloud code analysis'
                withSonarQubeEnv('SonarQubeServer') {
                    sh '''
                        set -eu
                        echo "Configured SonarQube URL: ${SONAR_HOST_URL:-not-set}"

                        if [ -z "${SONAR_AUTH_TOKEN:-}" ]; then
                            echo 'ERROR: SonarQube Cloud token is missing'
                            exit 1
                        fi

                        if [ -z "${SONAR_ORGANIZATION:-}" ]; then
                            echo 'ERROR: SONAR_ORGANIZATION is missing'
                            exit 1
                        fi

                        mvn sonar:sonar \
                          -Dsonar.host.url=https://sonarcloud.io \
                          -Dsonar.token="$SONAR_AUTH_TOKEN" \
                          -Dsonar.organization="$SONAR_ORGANIZATION" \
                          -Dsonar.projectKey=employee-salary-app \
                          -Dsonar.projectName=employee-salary-app \
                          -Dsonar.coverage.jacoco.xmlReportPaths=target/site/jacoco/jacoco.xml
                    '''
                }
            }
        }

        stage('Quality Gate') {
            steps {
                echo 'Waiting for SonarQube Quality Gate result'
                timeout(time: 10, unit: 'MINUTES') {
                    waitForQualityGate abortPipeline: true
                }
            }
        }

        stage('Maven Package') {
            steps {
                echo 'Generating application JAR file'
                sh 'mvn package -DskipTests'
                sh 'ls -lh target/*.jar'
            }
        }

        stage('JFrog Upload') {
            steps {
                echo 'Checking JFrog connectivity'

                jf 'rt ping'

                echo 'Uploading JAR to JFrog Artifactory'

                jf 'rt u "target/*.jar" "libs-snapshot-local/employee-salary-app/"'

                echo 'Publishing JFrog build information'

                jf 'rt build-publish'
            }
        }
    }

    post {
        success {
            echo '===================================='
            echo 'CI PIPELINE COMPLETED SUCCESSFULLY'
            echo '===================================='
        }

        failure {
            echo '===================================='
            echo 'CI PIPELINE FAILED'
            echo 'CHECK JENKINS CONSOLE OUTPUT'
            echo '===================================='
        }

        always {
            archiveArtifacts(
                artifacts: 'target/*.jar',
                allowEmptyArchive: true,
                fingerprint: true
            )
            echo 'Pipeline execution completed'
        }
    }
}
```
