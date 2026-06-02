# Quick Test Script for Employee 103 Insertion
Write-Host "======================================"
Write-Host "Employee 103 Diagnostic Test"
Write-Host "======================================"

# Step 1: Check if app is running
Write-Host "`n[Step 1] Testing connection to Spring Boot app..."
try {
    $response = Invoke-WebRequest -Uri "http://localhost:8080/api/employees" -Method Get -ErrorAction Stop
    Write-Host "✓ Spring Boot is running"
    $employees = $response.Content | ConvertFrom-Json
    Write-Host "✓ Current employees: $($employees.Count)"
    $employees | ForEach-Object { Write-Host "  - empId: $($_.empId)" }
} catch {
    Write-Host "✗ ERROR: Cannot connect to Spring Boot app"
    Write-Host "  Solution: Run 'mvn spring-boot:run' in the project directory"
    exit 1
}

# Step 2: Check MongoDB connection
Write-Host "`n[Step 2] Checking MongoDB connection..."
try {
    $response = Invoke-WebRequest -Uri "http://localhost:8080/api/employees/count" -Method Get -ErrorAction Stop
    $count = $response.Content | ConvertFrom-Json
    Write-Host "✓ MongoDB is connected"
    Write-Host "✓ Total employee documents in MongoDB: $count"
} catch {
    Write-Host "✗ ERROR: Cannot connect to MongoDB"
    Write-Host "  Solution: Make sure MongoDB (mongod) is running"
    exit 1
}

# Step 3: Insert Employee 103
Write-Host "`n[Step 3] Inserting Employee 103..."
$body = @{
    empId = 103
    name = @{
        first = "Charlie"
        last = "Davis"
    }
    title = "DevOps Engineer"
    department = "Operations"
    salary = 90000
    hireDate = "2023-06-20T00:00:00Z"
    contact = @{
        email = "charlie.d@example.com"
        phone = "555-0125"
    }
    skills = @("Kubernetes", "Docker", "AWS")
    address = @{
        city = "Austin"
        state = "TX"
        zip = "78701"
    }
    isActive = $true
} | ConvertTo-Json

try {
    $response = Invoke-WebRequest -Uri "http://localhost:8080/api/employees" `
        -Method Post `
        -Headers @{"Content-Type" = "application/json"} `
        -Body $body `
        -ErrorAction Stop
    Write-Host "✓ POST successful - Status Code: $($response.StatusCode)"
    $savedEmployee = $response.Content | ConvertFrom-Json
    Write-Host "✓ Saved with ID: $($savedEmployee.id)"
} catch {
    Write-Host "✗ ERROR: POST failed"
    Write-Host "  Error: $_"
    exit 1
}

# Step 4: Verify insertion
Write-Host "`n[Step 4] Verifying Employee 103 was saved..."
try {
    $response = Invoke-WebRequest -Uri "http://localhost:8080/api/employees/empid/103" -Method Get -ErrorAction Stop
    $employee = $response.Content | ConvertFrom-Json
    Write-Host "✓ Employee 103 found!"
    Write-Host "  ID: $($employee.id)"
    Write-Host "  Name: $($employee.name.first) $($employee.name.last)"
    Write-Host "  Department: $($employee.department)"
    Write-Host "  Salary: $($employee.salary)"
} catch {
    Write-Host "✗ ERROR: Employee 103 not found"
    Write-Host "  Error: $_"
}

# Step 5: Final count
Write-Host "`n[Step 5] Final employee count..."
$response = Invoke-WebRequest -Uri "http://localhost:8080/api/employees/count" -Method Get
$count = $response.Content | ConvertFrom-Json
Write-Host "✓ Total employees: $count (should be 3 if insertion was successful)"

Write-Host "`n======================================"
Write-Host "Test Complete!"
Write-Host "======================================"
Write-Host "`nNow in MongoDB Compass:"
Write-Host "1. Refresh the employees collection (F5)"
Write-Host "2. Search for empId 103"
Write-Host "3. You should see the new employee"

