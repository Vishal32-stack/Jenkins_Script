pipeline {
    agent any

    stages {
        stage('Pull') {
            steps {
                git branch: 'main', url: 'https://github.com/Vishal32-stack/Jenkins_Script.git'
            }
        }
        stage('Build') {
            steps {
                echo 'Building..'
            }
        }
        stage('Test') {
            steps {
                sh 'test -f index.html && test -f style.css'
            }
        }
        stage('Deploy') {
            steps {
                sh 'rsync -av --delete --exclude=.git --exclude=sample-script.groovy ./ /var/www/html/'
            }
        }
    }
}