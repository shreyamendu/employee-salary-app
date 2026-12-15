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
                sh 'test -f target/site/jacoco/j
