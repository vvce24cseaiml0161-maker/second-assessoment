
pipeline {
    agent any

    tools {
		jdk 'JDK 25'
    maven 'Maven-3.10'
        
    }

    stages {
        stage('Git Checkout') {
            steps {
                git branch: 'main',
                    url: 'https://github.com/vvce24cseaiml0161-maker/second-assessoment.git'
            }
        }

        stage('Build') {
            steps {
                bat 'mvn clean compile'
            }
        }

        stage('Test') {
            steps {
                bat 'mvn test'
            }
        }

        stage('SonarQube Analysis') {
            steps {
                withSonarQubeEnv('SonarQube') {
                    bat 'mvn sonar:sonar -Dsonar.projectKey=second-assessoment -Dsonar.projectName=second-assessoment -Dsonar.token=%SONAR_AUTH_TOKEN%'
                }
            }
        }
    }

    post {
        success {
            echo 'Second Assessment CI Pipeline Successful!'
        }
        failure {
            echo 'Pipeline Failed. Check Console Output.'
        }
    }
}
