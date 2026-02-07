pipeline {
    agent any

    tools {
        maven 'Maven-3'
        jdk 'JDK-11'
    }

    parameters {
        choice(name: 'SUITE', choices: ['testng.xml', 'testng-smoke.xml', 'testng-regression.xml'], description: 'Select Test Suite')
        choice(name: 'BROWSER', choices: ['chrome', 'firefox', 'edge'], description: 'Select Browser')
        booleanParam(name: 'HEADLESS', defaultValue: true, description: 'Run in headless mode?')
    }

    environment {
        REPO_URL = 'https://github.com/boyallaradhika/orange_HRM_framework.git'
        BRANCH = 'main'
    }

    stages {
        stage('Checkout') {
            steps {
                echo 'Checking out code from GitHub...'
                git branch: "${BRANCH}", url: "${REPO_URL}"
            }
        }

        stage('Setup') {
            steps {
                echo 'Setting up test environment...'
                script {
                    // Update config.properties based on parameters
                    sh """
                        sed -i '' 's/browser=.*/browser=${params.BROWSER}/' src/test/resources/config/config.properties
                        sed -i '' 's/headless=.*/headless=${params.HEADLESS}/' src/test/resources/config/config.properties
                    """
                }
            }
        }

        stage('Build') {
            steps {
                echo 'Building the project...'
                sh 'mvn clean compile'
            }
        }

        stage('Run Tests') {
            steps {
                echo "Running test suite: ${params.SUITE}"
                script {
                    try {
                        sh "mvn test -DsuiteXmlFile=${params.SUITE}"
                    } catch (Exception e) {
                        currentBuild.result = 'UNSTABLE'
                        echo "Tests failed but continuing to generate reports"
                    }
                }
            }
        }

        stage('Generate Reports') {
            steps {
                echo 'Generating test reports...'
                // TestNG Report
                step([$class: 'Publisher', reportFilenamePattern: '**/testng-results.xml'])
            }
        }

        stage('Archive Artifacts') {
            steps {
                echo 'Archiving test artifacts...'
                // Archive test reports and screenshots
                archiveArtifacts artifacts: 'test-output/**/*,screenshots/**/*', allowEmptyArchive: true

                // Publish HTML Report
                publishHTML([
                    reportDir: 'test-output/extent-reports',
                    reportFiles: 'OrangeHRM-Test-Report.html',
                    reportName: 'Extent Test Report',
                    keepAll: true,
                    alwaysLinkToLastBuild: true,
                    allowMissing: false
                ])
            }
        }
    }

    post {
        always {
            echo 'Cleaning up workspace...'
            cleanWs()
        }

        success {
            echo '✅ Build completed successfully!'
            emailext(
                subject: "✅ Jenkins Build Success: ${env.JOB_NAME} #${env.BUILD_NUMBER}",
                body: """
                    Build Status: SUCCESS
                    Job: ${env.JOB_NAME}
                    Build Number: ${env.BUILD_NUMBER}
                    Test Suite: ${params.SUITE}
                    Browser: ${params.BROWSER}

                    View Results: ${env.BUILD_URL}
                    Extent Report: ${env.BUILD_URL}Extent_20Test_20Report/

                    Console Output: ${env.BUILD_URL}console
                """,
                to: 'your-email@example.com',
                attachLog: false
            )
        }

        failure {
            echo '❌ Build failed!'
            emailext(
                subject: "❌ Jenkins Build Failed: ${env.JOB_NAME} #${env.BUILD_NUMBER}",
                body: """
                    Build Status: FAILED
                    Job: ${env.JOB_NAME}
                    Build Number: ${env.BUILD_NUMBER}
                    Test Suite: ${params.SUITE}
                    Browser: ${params.BROWSER}

                    Please check the console output: ${env.BUILD_URL}console

                    View Screenshots: ${env.BUILD_URL}artifact/screenshots/
                """,
                to: 'your-email@example.com',
                attachLog: true
            )
        }

        unstable {
            echo '⚠️ Build is unstable (some tests failed)'
            emailext(
                subject: "⚠️ Jenkins Build Unstable: ${env.JOB_NAME} #${env.BUILD_NUMBER}",
                body: """
                    Build Status: UNSTABLE
                    Job: ${env.JOB_NAME}
                    Build Number: ${env.BUILD_NUMBER}
                    Test Suite: ${params.SUITE}
                    Browser: ${params.BROWSER}

                    Some tests failed. Please review:
                    Extent Report: ${env.BUILD_URL}Extent_20Test_20Report/
                    Console Output: ${env.BUILD_URL}console
                    Screenshots: ${env.BUILD_URL}artifact/screenshots/
                """,
                to: 'your-email@example.com',
                attachLog: false
            )
        }
    }
}

