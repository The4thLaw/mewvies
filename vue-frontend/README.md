# vue-frontend

## Project setup
```
npm install
```

### Compiles and hot-reloads for development
```
npm run serve
```
You will need a backend server.

### Option 1 (recommended): Spring Boot backend
```
cd ../backend
mvn spring-boot:run
```
The development proxy will take care of redirecting requests to `http://localhost:8080/api/` to the backend.

### Option 2: json-server
```
npm run fake-api
```
You need to set VUE_APP_API_FALLBACK_ENDPOINT to `http://localhost:3000/api/` in `.env.local` or `.env`.

### Compiles and minifies for production
```
npm run build
```

### Run your tests
```
npm run test
```

### Lints and fixes files
```
npm run lint
```
