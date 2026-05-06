#!/bin/bash

# GCP Cloud Run Deployment Script for Spring Boot Backend

# Configuration
PROJECT_ID="YOUR_PROJECT_ID"  # Replace with your GCP project ID
REGION="us-central1"          # Replace with your preferred region
SERVICE_NAME="shop-backend"   # Cloud Run service name
DB_NAME="shopdb"              # Cloud SQL database name
DB_INSTANCE="shop-instance"   # Cloud SQL instance name

echo "Deploying Spring Boot backend to Cloud Run..."

# Step 1: Build the JAR file
echo "Step 1: Building JAR file..."
mvnw.cmd clean package -DskipTests

# Step 2: Build Docker image
echo "Step 2: Building Docker image..."
docker build -t gcr.io/$PROJECT_ID/$SERVICE_NAME:latest .

# Step 3: Push to Google Container Registry
echo "Step 3: Pushing to Google Container Registry..."
docker push gcr.io/$PROJECT_ID/$SERVICE_NAME:latest

# Step 4: Deploy to Cloud Run
echo "Step 4: Deploying to Cloud Run..."
gcloud run deploy $SERVICE_NAME \
  --image=gcr.io/$PROJECT_ID/$SERVICE_NAME:latest \
  --platform=managed \
  --region=$REGION \
  --allow-unauthenticated \
  --set-env-vars=SPRING_PROFILES_ACTIVE=prod \
  --set-env-vars=DB_NAME=$DB_NAME \
  --set-env-vars=DB_USER=postgres \
  --set-env-vars=DB_PASSWORD=YOUR_DB_PASSWORD \
  --set-env-vars=CLOUD_SQL_CONNECTION_NAME=$PROJECT_ID:$REGION:$DB_INSTANCE \
  --set-env-vars=ALLOWED_ORIGINS=https://YOUR_PROJECT_ID.web.app \
  --memory=512Mi \
  --cpu=1 \
  --max-instances=10 \
  --min-instances=0

echo "Deployment completed!"
echo "Service URL will be displayed above."
