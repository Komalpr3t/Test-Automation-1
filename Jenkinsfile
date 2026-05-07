pipeline {
    agent any

    stages {

        stage('Clone') {
            steps {
                echo 'Code cloned from GitHub'
            }
        }

        stage('Build Docker Image') {
            steps {
                bat 'docker build -t test-automation-1 .'
            }
        }

        stage('Run Container') {
            steps {
                bat 'docker run test-automation-1'
            }
        }
    }
}