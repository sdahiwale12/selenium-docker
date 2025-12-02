pipeline{

    agent any

    stages{

        stage('Build jar'){
            steps{
                bat "mvn clean package -DskipTests"
            }
        }

        stage('Build Image'){
            steps{
                bat "docker build -t=sdahiwale/seleniumdocker ."
            }
        }

        stage('Push Image'){
            steps{
                bat "docker push sdahiwale/seleniumdocker"
            }
        }

    }
}