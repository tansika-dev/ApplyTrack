

// CSRF Protected API Request

async function apiFetch(url, options = {}) {

    const csrfResponse = await fetch("/api/auth/csrf", {
        credentials: "same-origin"
    });

    if (!csrfResponse.ok) {
        throw new Error("Unable to get security token.");
    }

    const csrfData = await csrfResponse.json();

    const headers = {
        ...(options.headers || {}),
        "X-XSRF-TOKEN": csrfData.token
    };

    return fetch(url, {
        ...options,
        headers,
        credentials: "same-origin"
    });
}



//User Registration

const registerForm = document.getElementById("registerForm");

if (registerForm) {

    registerForm.addEventListener("submit", async function(event) {

        event.preventDefault();

        const user = {

            name: document.getElementById("name").value,

            email: document.getElementById("email").value,

            password: document.getElementById("password").value

        };

        try {

            const response = await apiFetch("/api/auth/register",{

                method: "POST",

                headers: {

                    "Content-Type": "application/json"

                },

                body: JSON.stringify(user)

            });

            const result = await response.text();

            if (response.ok) {

                alert("Registration successful! Please login.");

                window.location.href = "index.html";

            } else {

                alert(result);

            }

        } catch (error) {

            alert("Unable to connect to server.");

        }

    });


}	

	// User Login

	const loginForm = document.getElementById("loginForm");

	if (loginForm) {

	    loginForm.addEventListener("submit", async function(event) {

	        event.preventDefault();

	        const user = {

	            email: document.getElementById("email").value,

	            password: document.getElementById("password").value

	        };

	        try {

	            const response = await apiFetch("/api/auth/login", {

	                method: "POST",

	                headers: {

	                    "Content-Type": "application/json"

	                },

	                body: JSON.stringify(user)

	            });

	            if (response.ok) {

	                alert("Login successful!");

	                window.location.href = "dashboard.html";

	            } else {

	                alert("Invalid email or password.");

	            }

	        } catch (error) {

	            alert("Unable to connect to server.");

	        }

	    });

}


// User Logout

async function logout() {

    try {

        const response = await apiFetch("/api/auth/logout",{

            method: "POST",

            credentials: "same-origin"

        });

        if (response.ok) {

            alert("Logged out successfully!");

            window.location.href = "index.html";

        } else {

            alert("Logout failed. Please try again.");

        }

    } catch (error) {

        alert("Unable to connect to server.");

    }

}


// Dashboard Data

async function loadDashboard() {

    try {

        const response = await fetch("/api/dashboard");

        if (!response.ok) {

            if (response.status === 401) {

                window.location.href = "index.html";

                return;

            }

            alert("Unable to load dashboard.");

            return;

        }

        const data = await response.json();

        document.getElementById("totalApplications").textContent =

            data.totalApplications;

        document.getElementById("applied").textContent =

            data.applied;

        document.getElementById("shortlisted").textContent =

            data.shortlisted;

        document.getElementById("interviews").textContent =

            data.interviews;

        document.getElementById("selected").textContent =

            data.selected;

        document.getElementById("rejected").textContent =

            data.rejected;

    } catch (error) {

        alert("Unable to connect to server.");

    }

}

if (document.getElementById("totalApplications")) {

    loadDashboard();

}

// Load Job Applications

async function loadApplications() {

    try {

        const response = await fetch("/api/applications", {

            credentials: "same-origin"

        });

        if (response.status === 401) {

            window.location.href = "index.html";

            return;

        }

        if (!response.ok) {

            alert("Unable to load applications.");

            return;

        }

        const applications = await response.json();

        const table = document.getElementById("applicationTable");

        const tbody = table.querySelector("tbody");

        tbody.innerHTML = "";

        if (applications.length === 0) {

            tbody.innerHTML = `

                <tr>

                    <td colspan="6">No applications found</td>

                </tr>

            `;

            return;

        }

        applications.forEach(app => {

            const row = document.createElement("tr");

            const values = [

                app.companyName,

                app.jobTitle,

                app.location || "-",

                app.applicationDate || "-",

                app.status

            ];

            values.forEach(value => {

                const cell = document.createElement("td");

                cell.textContent = value;

                row.appendChild(cell);

            });


			const actionCell = document.createElement("td");

			const deleteButton = document.createElement("button");

			deleteButton.textContent = "Delete";

			deleteButton.style.background = "#dc2626";

			deleteButton.addEventListener("click", () => {

			    deleteApplication(app.id);

			});

			actionCell.appendChild(deleteButton);

			const editButton = document.createElement("button");

			editButton.textContent = "Edit";

			editButton.style.background = "#16a34a";

			editButton.addEventListener("click", () => {

			    editApplication(app);

			});

			actionCell.appendChild(editButton);

			row.appendChild(actionCell);


            tbody.appendChild(row);

        });

    } catch (error) {

        alert("Unable to connect to server.");

    }

}

if (document.getElementById("applicationTable")) {

    loadApplications();

}

// Save Job Application

const applicationForm = document.getElementById("applicationForm");

if (applicationForm) {

    applicationForm.addEventListener("submit", async function(event) {

        event.preventDefault();

        const application = {

            companyName: document.getElementById("companyName").value,

            jobTitle: document.getElementById("jobTitle").value,

            location: document.getElementById("location").value,

            jobType: document.getElementById("jobType").value,

            applicationDate: document.getElementById("applicationDate").value,

            applicationUrl: document.getElementById("applicationUrl").value,

            salary: document.getElementById("salary").value,

            status: document.getElementById("status").value,

            notes: document.getElementById("notes").value

        };

        try {

            const response = await apiFetch("/api/applications", {

                method: "POST",

                credentials: "same-origin",

                headers: {

                    "Content-Type": "application/json"

                },

                body: JSON.stringify(application)

            });

            if (response.ok) {

                alert("Job application saved successfully!");

                window.location.href = "dashboard.html";

            } else if (response.status === 401) {

                alert("Please login first.");

                window.location.href = "index.html";

            } else {

                const error = await response.text();

                alert("Unable to save: " + error);

            }

        } catch (error) {

            alert("Unable to connect to server.");

        }

    });

}

// Search and Status Filter

const searchInput = document.getElementById("searchInput");

const statusFilter = document.getElementById("statusFilter");

function filterApplications() {

    const searchText = searchInput.value.toLowerCase().trim();

    const selectedStatus = statusFilter.value;

    const rows = document.querySelectorAll(

        "#applicationTable tbody tr"

    );

    rows.forEach(row => {

        if (row.querySelector("td[colspan]")) {

            return;

        }

        const companyName = row.cells[0].textContent.toLowerCase();

        const status = row.cells[4].textContent;

        const matchesSearch = companyName.includes(searchText);

        const matchesStatus =

            selectedStatus === "" || status === selectedStatus;

        row.style.display =

            matchesSearch && matchesStatus ? "" : "none";

    });

}

if (searchInput && statusFilter) {

    searchInput.addEventListener("input", filterApplications);

    statusFilter.addEventListener("change", filterApplications);

}

async function deleteApplication(id) {

    if (!confirm("Are you sure you want to delete this application?")) {

        return;

    }

    try {

        const response = await apiFetch(`/api/applications/${id}`, {

            method: "DELETE",

            credentials: "same-origin"

        });

        if (response.ok) {

            alert("Application deleted successfully!");

            await loadApplications();

            await loadDashboard();

        } else {

            alert("Unable to delete application.");

        }

    } catch (error) {

        alert("Unable to connect to server.");

    }

}

async function editApplication(app) {

    const companyName = prompt("Company Name:", app.companyName);

    if (companyName === null) return;

    const jobTitle = prompt("Job Title:", app.jobTitle);

    if (jobTitle === null) return;

    const location = prompt("Location:", app.location || "");

    if (location === null) return;

    const jobType = prompt("Job Type:", app.jobType || "");

    if (jobType === null) return;

    const applicationDate = prompt(

        "Application Date (YYYY-MM-DD):",

        app.applicationDate

    );

    if (applicationDate === null) return;

    const applicationUrl = prompt("Application URL:", app.applicationUrl || "");

    if (applicationUrl === null) return;

    const salary = prompt("Salary:", app.salary || "");

    if (salary === null) return;

    const status = prompt(

        "Status (APPLIED, SHORTLISTED, INTERVIEW_SCHEDULED, ASSESSMENT, SELECTED, REJECTED):",

        app.status

    );

    if (status === null) return;

    const notes = prompt("Notes:", app.notes || "");

    if (notes === null) return;

    const updatedApplication = {

        companyName,

        jobTitle,

        location,

        jobType,

        applicationDate,

        applicationUrl,

        salary,

        status: status.trim().toUpperCase(),

        notes

    };

    try {

        const response = await apiFetch(`/api/applications/${app.id}`, {

            method: "PUT",

            credentials: "same-origin",

            headers: {

                "Content-Type": "application/json"

            },

            body: JSON.stringify(updatedApplication)

        });

        if (response.ok) {

            alert("Application updated successfully!");

            await loadApplications();

            await loadDashboard();

        } else {

            alert("Unable to update application. Check the entered details.");

        }

    } catch (error) {

        alert("Unable to connect to server.");

    }

}