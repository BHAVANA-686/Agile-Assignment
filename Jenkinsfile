pipeline {

    agent any

    stages {

        stage('Banking') {
            steps {
                dir('Banking') {
                    bat 'javac LoanProcessingSystem.java LoanProcessingQA.java'
                    bat 'java LoanProcessingQA'
                }
            }
        }

        stage('E-Commerce') {
            steps {
                dir('ECommerce') {
                    bat 'javac OrderManagement.java OrderManagementQA.java'
                    bat 'java OrderManagementQA'
                }
            }
        }

        stage('Hospital') {
            steps {
                dir('Hospital') {
                    bat 'javac HospitalManagement.java HospitalManagementQA.java'
                    bat 'java HospitalManagementQA'
                }
            }
        }

        stage('Airline') {
            steps {
                dir('Airline') {
                    bat 'javac AirlineReservation.java AirlineReservationQA.java'
                    bat 'java AirlineReservationQA'
                }
            }
        }

        stage('Parking') {
            steps {
                dir('Parking') {
                    bat 'javac ParkingManagement.java ParkingQA.java'
                    bat 'java ParkingQA'
                }
            }
        }
    }

    post {
        success {
            echo 'ALL FIVE PROGRAMS PASSED SUCCESSFULLY'
        }

        failure {
            echo 'ONE OR MORE PROGRAMS FAILED'
        }
    }
}