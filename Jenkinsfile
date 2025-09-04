
pipeline {
  agent any

  tools {
    jdk 'jdk17'          // Configure this name in Jenkins Global Tool Configuration
    maven 'maven3'       // Configure Maven (3.9+) with this name
  }

  options {
    buildDiscarder(logRotator(numToKeepStr: '20'))
    timestamps()
    ansiColor('xterm')
  }

  stages {
    stage('Checkout') {
      steps {
        checkout scm
      }
    }
    stage('Build & Test') {
      steps {
        withEnv(["JAVA_TOOL_OPTIONS=--enable-preview"]) {
          sh 'mvn -B -V -e -DskipTests=false clean verify'
        }
      }
      post {
        always {
          junit allowEmptyResults: true, testResults: 'target/surefire-reports/*.xml'
        }
      }
    }
    stage('Package WAR') {
      steps {
        sh 'mvn -B -DskipTests package'
      }
      post {
        success {
          archiveArtifacts artifacts: 'target/*.war', fingerprint: true
        }
      }
    }
  }

  post {
    success {
      echo 'Build successful!'
    }
    failure {
      echo 'Build failed.'
    }
  }
}
