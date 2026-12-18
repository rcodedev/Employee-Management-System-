const API_URL = "http://localhost:8080/api/employees";

let currentPage = 0;
const pageSize = 5;
let totalPages = 0;
let currentEmployees = [];

const form = document.getElementById("employeeForm");
const tableBody = document.getElementById("employeeTableBody");
const message = document.getElementById("message");

// Get all employees with pagination
async function loadEmployees() {
    try {
        const response = await fetch(
            `${API_URL}/paginated?page=${currentPage}&size=${pageSize}&sortBy=id&direction=asc`
        );

        if (!response.ok) {
            throw new Error("Unable to load employees");
        }

        const data = await response.json();

        currentEmployees = data.employees;
        totalPages = data.pagination.totalPages;

        displayEmployees(currentEmployees);

        document.getElementById("pageInfo").textContent =
            `Page ${totalPages === 0 ? 0 : currentPage + 1} of ${totalPages}`;

        document.getElementById("prevBtn").disabled =
            currentPage === 0;

        document.getElementById("nextBtn").disabled =
            currentPage >= totalPages - 1;

    } catch (error) {
        message.textContent = error.message;
    }
}

// Display employees in HTML table
function displayEmployees(employees) {
    tableBody.innerHTML = "";

    if (employees.length === 0) {
        tableBody.innerHTML =
            `<tr><td colspan="7">No employees found</td></tr>`;
        return;
    }

    employees.forEach(employee => {
        const row = document.createElement("tr");

        const values = [
            employee.id,
            employee.firstName,
            employee.lastName,
            employee.email,
            employee.department,
            employee.salary
        ];

        values.forEach(value => {
            const cell = document.createElement("td");
            cell.textContent = value;
            row.appendChild(cell);
        });

        const actionCell = document.createElement("td");

        const editButton = document.createElement("button");
        editButton.textContent = "Edit";
        editButton.className = "edit-btn";
        editButton.addEventListener("click", () => editEmployee(employee));

        const deleteButton = document.createElement("button");
        deleteButton.textContent = "Delete";
        deleteButton.className = "delete-btn";
        deleteButton.addEventListener("click", () =>
            deleteEmployee(employee.id)
        );

        actionCell.append(editButton, deleteButton);
        row.appendChild(actionCell);

        tableBody.appendChild(row);
    });
}

// Add or update employee
form.addEventListener("submit", async function(event) {
    event.preventDefault();

    const id = document.getElementById("employeeId").value;

    const employee = {
        firstName: document.getElementById("firstName").value.trim(),
        lastName: document.getElementById("lastName").value.trim(),
        email: document.getElementById("email").value.trim(),
        department: document.getElementById("department").value.trim(),
        salary: Number(document.getElementById("salary").value)
    };

    try {
        const response = await fetch(
            id ? `${API_URL}/${id}` : API_URL,
            {
                method: id ? "PUT" : "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify(employee)
            }
        );

        if (!response.ok) {
            throw new Error("Unable to save employee. Check your input.");
        }

        message.textContent = id
            ? "Employee updated successfully!"
            : "Employee added successfully!";

        form.reset();
        resetEditMode();
        currentPage = 0;
        await loadEmployees();

    } catch (error) {
        message.textContent = error.message;
    }
});

// Edit employee
function editEmployee(employee) {
    document.getElementById("employeeId").value = employee.id;
    document.getElementById("firstName").value = employee.firstName;
    document.getElementById("lastName").value = employee.lastName;
    document.getElementById("email").value = employee.email;
    document.getElementById("department").value = employee.department;
    document.getElementById("salary").value = employee.salary;

    document.getElementById("formTitle").textContent = "Update Employee";
    document.getElementById("submitBtn").textContent = "Update Employee";
    document.getElementById("cancelBtn").hidden = false;

    window.scrollTo({ top: 0, behavior: "smooth" });
}

// Delete employee
async function deleteEmployee(id) {
    if (!confirm("Are you sure you want to delete this employee?")) {
        return;
    }

    try {
        const response = await fetch(`${API_URL}/${id}`, {
            method: "DELETE"
        });

        if (!response.ok) {
            throw new Error("Unable to delete employee");
        }

        message.textContent = "Employee deleted successfully!";

        if (currentPage > 0 && currentEmployees.length === 1) {
            currentPage--;
        }

        await loadEmployees();

    } catch (error) {
        message.textContent = error.message;
    }
}

// Reset edit mode
function resetEditMode() {
    document.getElementById("employeeId").value = "";
    document.getElementById("formTitle").textContent = "Add Employee";
    document.getElementById("submitBtn").textContent = "Add Employee";
    document.getElementById("cancelBtn").hidden = true;
}

document.getElementById("cancelBtn").addEventListener("click", () => {
    form.reset();
    resetEditMode();
});

// Previous page
document.getElementById("prevBtn").addEventListener("click", () => {
    if (currentPage > 0) {
        currentPage--;
        loadEmployees();
    }
});

// Next page
document.getElementById("nextBtn").addEventListener("click", () => {
    if (currentPage < totalPages - 1) {
        currentPage++;
        loadEmployees();
    }
});

// Search employee
document.getElementById("searchBtn").addEventListener("click", async () => {
    const name = document.getElementById("searchInput").value.trim();

    if (!name) {
        loadEmployees();
        return;
    }

    try {
        const response = await fetch(
            `${API_URL}/search?name=${encodeURIComponent(name)}`
        );

        if (!response.ok) {
            throw new Error("Search failed");
        }

        const employees = await response.json();
        displayEmployees(employees);

    } catch (error) {
        message.textContent = error.message;
    }
});

// Filter by department
document.getElementById("departmentFilter").addEventListener("change",
    async function() {
        const department = this.value;

        if (!department) {
            currentPage = 0;
            loadEmployees();
            return;
        }

        try {
            const response = await fetch(
                `${API_URL}/department?department=${encodeURIComponent(department)}`
            );

            if (!response.ok) {
                throw new Error("Department filter failed");
            }

            const employees = await response.json();
            displayEmployees(employees);

        } catch (error) {
            message.textContent = error.message;
        }
    }
);

// Reset search and department filter
document.getElementById("resetBtn").addEventListener("click", () => {
    document.getElementById("searchInput").value = "";
    document.getElementById("departmentFilter").value = "";
    currentPage = 0;
    message.textContent = "";
    loadEmployees();
});

// Load employees when page opens
loadEmployees();
