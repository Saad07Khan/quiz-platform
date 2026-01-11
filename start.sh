#!/bin/bash

echo "🚀 Starting MINE Quiz Platform..."
echo ""

# Check if GEMINI_API_KEY is set
if [ -z "$GEMINI_API_KEY" ]; then
    echo "⚠️  Warning: GEMINI_API_KEY environment variable is not set!"
    echo "Please set it with: export GEMINI_API_KEY=your-api-key"
    echo ""
    read -p "Enter your Gemini API key now (or press Enter to skip): " api_key
    if [ ! -z "$api_key" ]; then
        export GEMINI_API_KEY=$api_key
    fi
fi

# Start backend
echo "📦 Starting backend server..."
cd backend
mvn spring-boot:run > ../backend.log 2>&1 &
BACKEND_PID=$!
cd ..

echo "✅ Backend started (PID: $BACKEND_PID)"
echo "📝 Backend logs: backend.log"
echo ""

# Wait for backend to be ready
echo "⏳ Waiting for backend to be ready..."
sleep 10

# Start frontend
echo "🎨 Starting frontend server..."
cd frontend
npm run dev > ../frontend.log 2>&1 &
FRONTEND_PID=$!
cd ..

echo "✅ Frontend started (PID: $FRONTEND_PID)"
echo "📝 Frontend logs: frontend.log"
echo ""
echo "🎉 MINE Quiz Platform is running!"
echo ""
echo "📍 Frontend: http://localhost:3000"
echo "📍 Backend:  http://localhost:8080"
echo "📍 H2 Console: http://localhost:8080/h2-console"
echo ""
echo "To stop the servers, run: kill $BACKEND_PID $FRONTEND_PID"
echo ""

# Save PIDs to file for easy stopping
echo "$BACKEND_PID" > .backend.pid
echo "$FRONTEND_PID" > .frontend.pid

# Keep script running
echo "Press Ctrl+C to stop all servers..."
wait
