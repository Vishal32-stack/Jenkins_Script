pipeline {
    agent any

    stages {
        stage('Pull') {
            steps {
                git branch: 'main', credentialsId: 'github', url: 'https://github.com/Vishal32-stack/aws-cloudwatch-sentinel.git'
            }
        }
        stage('Build') {
            steps {
                echo 'Building..'
            }
        }
        stage('Test') {
            steps {
                echo 'Testing..'
            }
        }
        stage('Deploy') {
            steps {
                echo 'Deploying....'
            }
        }
    }
}