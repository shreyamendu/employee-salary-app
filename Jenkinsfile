pipeline {
 
    agent any
 
    
    stages {
 
        // ==========================================
        // STAGE 1: GITHUB CHECKOUT
        // ==========================================
 
        stage('Git Checkout') {
 
            steps {
 
                echo 'Checking out source code from GitHub'
 
                checkout scm
 
                sh 'git log -1 --oneline'
 
            }
        }
 
 
        // ==========================================
        // STAGE 2: MAVEN COMPILATION
        // ==========================================
 
        stage('Maven Compile') {
 
            steps {
 
                echo 'Compiling Java application'
 
                sh 'mvn clean compile'
 
            }
        }
 
 
        // ==========================================
        // STAGE 3: JUNIT TESTING
        // ==========================================
 
        stage('JUnit Testing') {
 
    steps {
 
        echo 'Executing JUnit test cases'
 
        sh 'mvn clean test'
 
        echo 'Checking JUnit report directory'
 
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
 
        // ==========================================
        // STAGE 4: JACOCO CODE COVERAGE
        // ==========================================
 
        stage('JaCoCo Code Coverage') {
 
            steps {
 
                echo 'Generating JaCoCo code coverage report'
 
                sh 'mvn verify'
 
                sh 'ls -l target/site/jacoco/'
 
                sh 'test -f target/site/jacoco/jacoco.xml'
 
            }
        }
 
 
        // ==========================================
        // STAGE 5: SONARQUBE ANALYSIS
        // ==========================================
 
        stage('SonarQube Analysis') {
 
            steps {
 
                echo 'Starting SonarQube code analysis'
 
                withSonarQubeEnv('SonarQubeServer') {
 
                    sh '''
                        mvn sonar:sonar \
                        -Dsonar.projectKey=employee-salary-app \
                        -Dsonar.projectName=employee-salary-app \
                        -Dsonar.coverage.jacoco.xmlReportPaths=target/site/jacoco/jacoco.xml
                    '''
 
                }
            }
        }
 
 
        // ==========================================
        // STAGE 6: SONARQUBE QUALITY GATE
        // ==========================================
 
        stage('Quality Gate') {
 
            steps {
 
                echo 'Waiting for SonarQube Quality Gate result'
 
                timeout(time: 10, unit: 'MINUTES') {
 
                    waitForQualityGate abortPipeline: true
 
                }
            }
        }
 
 
        // ==========================================
        // STAGE 7: MAVEN PACKAGE
        // ==========================================
 
        stage('Maven Package') {
 
            steps {
 
                echo 'Generating application JAR file'
 
                sh 'mvn package -DskipTests'
 
                sh 'ls -lh target/*.jar'
 
            }
        }
 
 
        // ==========================================
        // STAGE 8: JFROG ARTIFACTORY UPLOAD
        // ==========================================
 
        stage('JFrog Upload') {
 
            steps {
 
                echo 'Checking JFrog connectivity'
 
                jf 'rt ping'
 
                echo 'Uploading JAR to JFrog Artifactory'
 
                jf 'rt u "target/*.jar" "java-ci-local/employee-salary-app/"'
 
                echo 'Publishing JFrog build information'
 
                jf 'rt build-publish'
 
            }
        }
    }
 
 
    // ==========================================
    // POST BUILD ACTIONS
    // ==========================================
 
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
