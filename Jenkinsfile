pipeline {
    // Testing GitHub webhook automatic trigger
    agent any

    stages {
        stage('Checkout') {
            steps {
                git branch: 'main', url: 'https://github.com/anu-shan/CodeQuality-CI-CD-Pipeline.git'
            }
        }
        stage('Maven Build') {
            steps {
                bat 'mvn clean package'
            }
        }
        stage('Unit Test') {
            steps {
                bat 'mvn test'
            }
        }
        stage('SonarQube Analysis') {
            steps {
                withSonarQubeEnv('sonarqube') {
                    bat 'mvn sonar:sonar'
                }
                }
            }
            stage('Quality Gate') {
            steps {
                timeout(time: 1, unit: 'HOURS') {
                  waitForQualityGate abortPipeline: true
                }
                }
            }
            stage('Docker Build') {
                  steps {
        bat 'docker build -t codequality:latest .'
              }
           }
       
stage('Docker Push') {
    steps {
        withCredentials([usernamePassword(
            credentialsId: 'dockerhub-token',
            usernameVariable: 'DOCKER_USER',
            passwordVariable: 'DOCKER_PASS'
        )]) {
            bat '''
                @echo off
                echo %DOCKER_PASS% | docker login -u %DOCKER_USER% --password-stdin
                docker tag codequality:latest %DOCKER_USER%/codequalityci-cd:latest
                docker push %DOCKER_USER%/codequalityci-cd:latest
            '''
        }
    }
}

        }
    }
    


