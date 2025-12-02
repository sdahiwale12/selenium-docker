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
                bat "docker build -t=sdahiwale/seleniumdocker:latest ."
            }
        }

        stage('Push Image'){
            steps{
                bat "docker push sdahiwale/seleniumdocker:latest"
                bat "docker tag sdahiwale/seleniumdocker:latest sdahiwale/seleniumdocker:%env.BUILD_NUMBER%"
                bat "docker push sdahiwale/seleniumdocker:%env.BUILD_NUMBER%"
            }
        }

    }
}