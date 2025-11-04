HM-App Backend (minimal starter)
Run with: mvn spring-boot:run
Endpoints:
- POST /api/auth/register {email,password,name}
- POST /api/auth/login {email,password}
- POST /api/admin/liegenschaft (body: {name,address})
- POST /api/public/submit-report {token,title,ort,description}
- POST /api/time/create (TimeEntry JSON)
- GET  /api/reports/all
