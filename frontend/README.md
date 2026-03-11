# Computer Language

A web app that shows how computers understand
numbers, text, audio and video as binary (0s and 1s).

## Tech Stack
- Backend  : Java + Spring Boot
- Frontend : HTML, CSS, JavaScript

## Folder Structure
ComputerLanguage/
├── backend/
│   └── src/main/java/com/sanjaya/backend/
│       ├── controller/
│       │   └── BinaryController.java
│       └── BackendApplication.java
├── frontend/
│   └── index.html
└── README.md

## How to Run

### Backend
1. Open backend folder in IntelliJ
2. Run BackendApplication.java
3. Backend starts at http://localhost:8080

### Frontend
1. Open frontend folder in VS Code
2. Right click index.html
3. Click Open with Live Server
4. Frontend starts at http://localhost:5500

## API Endpoints
| Method | URL               | Description      |
|--------|-------------------|------------------|
| POST   | /convert/number   | Number to binary |
| POST   | /convert/text     | Text to binary   |
| POST   | /convert/audio    | Audio to binary  |
| POST   | /convert/video    | Video to binary  |

## Features
- Number → shows how computer stores it in binary
- Text   → shows ASCII value and binary of each character
- Audio  → shows raw bytes of audio file in binary
- Video  → shows raw bytes of video file in binary