#!/usr/bin/env groovy

def buildImage(message, docker_image, docker_tag) {
    echo ">>> BUILD DOCKER IMAGE >>> ${message} - ${docker_image}:${docker_tag}"
    withDockerRegistry([credentialsId: 'c34117dc-5fa1-46f8-8ebb-f1cf0b2254c4', url: 'https://dockerhub.camara.leg.br/']) {
        script {            
            imagem = docker.build(docker_image + ':' + docker_tag, " .")
            imagem.push()
        }
    }
}

def deployRancherKube(ambiente, docker_image, tag_name) {
    echo ">>> RANCHER KUBE >>> DEPLOY - ${docker_image}:${tag_name}"
    patchKubernetes reponame: 'kubernetes-escriba',
                    branch: 'master',
                    path: "overlays/${ambiente}/verificador-ortografico",
                    file: 'deployment.yaml',
                    kind: "Deployment",
                    container: 'verificador-ortografico',
                    image: "${docker_image}",
                    tag: "${tag_name}"    
}

pipeline {

    agent any

    environment {
        DOCKER_IMAGE = 'dockerhub.camara.leg.br/coleg-seapl/verificador-ortografico'
        URL_JENKINS = 'https://jenkins2.camara.gov.br/job/verificador-ortografico' 

        COMMITTER_USER = sh (
	      script: 'git --no-pager show -s --format=\'%an\'',
	      returnStdout: true
		).trim()

        LAST_COMMIT_MESSAGE = sh (
            script: "git show -s $GIT_COMMIT --format=\"format:%s\"",
            returnStdout: true
        ).trim()       

        DIRETORIO_APP = "./"
    }

    tools {
        maven 'Maven 3.6.3'
        jdk 'JDK 21'
    }

    stages {
    	stage('Identificação de autor do build') {
            steps{
                echo "Author: ${COMMITTER_USER}"
                echo "Message: ${LAST_COMMIT_MESSAGE}"
            }
        }  

        stage('Definição de variáveis') {
            steps {
                script {
                    // A TAG da imagem será o hash do commit + build number
                    DOCKER_TAG = "${GIT_COMMIT.take(7)}-" + BUILD_NUMBER
                }
            }
        }
    
        stage('Compilação') {
            steps {
                dir("${env.DIRETORIO_APP}") {
                	sh "mvn -B -U -e -V -DskipTests clean package"
                }
            }
        }

        stage('Build Imagem Docker') {
            steps {
                script {
                    buildImage("BUILD", DOCKER_IMAGE, DOCKER_TAG)
                }
            }
        }
        
        stage('Deploy Produção') {
            steps {
            	dir("${env.DIRETORIO_APP}") {
                    script {
                        deployRancherKube("prd", DOCKER_IMAGE, DOCKER_TAG)
                    }
                }
            }
        }
    }
}