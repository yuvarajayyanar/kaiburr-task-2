# Kaiburr Project: Task 2 - Kubernetes Deployment

This repository contains the solution for **Task 2** of the Kaiburr assessment.

This project takes the Java REST API from Task 1, packages it into a **Docker** container, and deploys both the application and its **MongoDB** database to **Kubernetes**.

The key requirement for this task was modifying the `PUT /tasks/{id}/execute` endpoint. Instead of mocking the execution, the Java application now **programmatically creates a new Kubernetes pod** (using the `busybox` image) to run the task's command, captures the output, and then deletes the pod.

---

## Project Details

* **Candidate:** Yuvaraj Ayyanar
* **Institution:** Amrita Vishwa Vidyapeetham, Coimbatore

---

## How to Deploy and Run

### 1. Prerequisites
* Docker Desktop (with Kubernetes enabled)
* `kubectl` command-line tool
* An internet connection (to pull the Docker images)
* The application image must be available publicly on Docker Hub (this repo assumes `sannntho/kaiburr-task-2:latest`).

### 2. Deployment Steps
1.  Ensure your Kubernetes cluster (from Docker Desktop) is running.
2.  Open a terminal in the root folder of this project (`kaiburr-task-2-kubernetes`).
3.  Apply the Kubernetes manifests:
    ```bash
    # Deploy MongoDB (Database, Storage, Service)
    kubectl apply -f k8s/mongo-deployment.yaml
    
    # Deploy the Java Application (Deployment, Service)
    kubectl apply -f k8s/app-deployment.yaml
    ```

### 3. Check the Status
1.  Wait for the pods to become ready. You can watch their status:
    ```bash
    kubectl get pods -w 
    ```
    Wait until both `mongo-deployment-...` and `kaiburr-app-deployment-...` show `Running`. Then press `Ctrl + C`.

2.  Verify the application service is exposed:
    ```bash
    kubectl get services
    ```
    Look for `kaiburr-app-service`. The `EXTERNAL-IP` should be `localhost`.

### 4. Access the Application
The REST API is now running inside Kubernetes and is accessible from your host machine at:
`http://localhost:8080`

You can use Postman to interact with the API endpoints (GET /tasks, PUT /tasks, etc.) just like in Task 1.

---

## Screenshots (Proof of Work)

### 1. Pods Running in Kubernetes
This screenshot shows the output of `kubectl get pods`, confirming both the MongoDB and the application pods are running successfully.
![Kubernetes pods running](image.png)

### 2. Testing the Execute Endpoint
This screenshot shows the Postman result for the `PUT /tasks/{id}/execute` endpoint. The output (`Hello from Kubernetes Pod!\n`) confirms that the command was executed inside a dynamically created Kubernetes pod.
![Postman execute endpoint result](image-1.png)