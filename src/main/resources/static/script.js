
// ==========================================
// LOGIN
// ==========================================

function showLogin() {
    const email = prompt("Enter your registered email:");

    if (!email || !email.trim()) {
        alert("Please enter your email.");
        return;
    }

    const password = prompt("Enter your password:");

    if (!password) {
        alert("Please enter your password.");
        return;
    }

    fetch("/api/auth/login", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({
            email: email.trim(),
            password: password
        })
    })
        .then(async response => {
            const text = await response.text();
            let data;

            try {
                data = text ? JSON.parse(text) : {};
            } catch {
                throw new Error("Invalid login response from server.");
            }

            if (!response.ok) {
                throw new Error(
                    data.error || data.message ||
                    "Invalid email or password."
                );
            }

            return data;
        })
        .then(data => {
            console.log("Login response:", data);

            if (!data.token || !data.role) {
                throw new Error(
                    "Token or role missing from login response."
                );
            }

            const role = String(data.role)
                .toUpperCase()
                .replace("ROLE_", "");

            localStorage.setItem("hospitalToken", data.token);
            localStorage.setItem("hospitalRole", role);
            localStorage.setItem(
                "hospitalEmail",
                data.email || email.trim()
            );

            alert("Login successful! Welcome to CarePlus Hospital.");

            if (role === "PATIENT") {
                window.location.replace("/dashboard.html");
            } else if (role === "ADMIN") {
                window.location.replace("/admin.html");
            } else if (role === "DOCTOR") {
                window.location.replace("/doctor.html");
            } else {
                alert("Unknown role: " + role);
            }
        })
        .catch(error => {
            console.error("Login error:", error);
            alert(error.message);
        });
}


// ==========================================
// REGISTER
// ==========================================
async function showRegister() {

    const fullname = prompt("Enter your full name:");
    if (!fullname) return;

    const email = prompt("Enter your email address:");
    if (!email) return;

    const password = prompt("Create your password:");
    if (!password) return;

    const phone = prompt("Enter your phone number:");
    if (!phone) return;

    const ageInput = prompt("Enter your age:");
    if (!ageInput) return;

    const age = Number(ageInput);

    if (!Number.isInteger(age) || age < 1 || age > 120) {
        alert("Please enter a valid age.");
        return;
    }

    const gender = prompt("Enter your gender (Male/Female/Other):");
    if (!gender) return;

    try {
        const response = await fetch("/api/auth/register", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({
                fullname: fullname.trim(),
                email: email.trim(),
                password: password,
                phone: phone.trim(),
                age: age,
                gender: gender.trim()
            })
        });

        const result = await response.text();
        if (response.ok) {
            alert(result);
        } else {
            alert("Registration failed: " + result);
        }


    } catch (error) {
        console.error("Registration error:", error);
        alert("Unable to connect to the server.");
    }
}

// ==========================================
// LOAD DOCTORS
// ==========================================

function loadDoctors() {

    fetch("/api/doctors", {
        method: "GET",
        headers: {
            "Accept": "application/json"
        }
    })
        .then(async response => {

            const text = await response.text();
            let data;

            try {
                data = text ? JSON.parse(text) : [];
            } catch {
                throw new Error("Invalid response from server.");
            }

            if (!response.ok) {
                throw new Error(
                    data.error || data.message ||
                    "Unable to load doctors. HTTP " + response.status
                );
            }

            return data;
        })
        .then(doctors => {

            const doctorList =
                document.getElementById("doctor-list");

            if (!doctorList) return;

            doctorList.innerHTML = "";

            if (!Array.isArray(doctors) || doctors.length === 0) {
                doctorList.innerHTML = "<p>No doctors found.</p>";
                return;
            }

            doctors.forEach(doctor => {

                const card = document.createElement("div");
                card.className = "feature-card";

                card.innerHTML = `
                    <h3>${doctor.fullname || "Doctor"}</h3>
                    <p>Specialization: ${doctor.specialization || "Not specified"}</p>
                    <p>Experience: ${doctor.experience ?? "Not specified"} years</p>
                    <p>Consultation Fee: ₹${doctor.consultationFee ?? "Not specified"}</p>
                    <p>Status: ${doctor.available ? "Available" : "Unavailable"}</p>
                    <p>Doctor ID: ${doctor.id}</p>
                `;

                doctorList.appendChild(card);
            });

        })
        .catch(error => {

            console.error("Doctor loading error:", error);

            const doctorList =
                document.getElementById("doctor-list");

            if (doctorList) {
                doctorList.innerHTML =
                    "<p>Unable to load doctors. Please try again.</p>";
            }

        });
}


// ==========================================
// LOGOUT
// ==========================================

function logout() {

    localStorage.removeItem("hospitalToken");
    localStorage.removeItem("hospitalRole");
    localStorage.removeItem("hospitalEmail");

    alert("Logged out successfully.");

    window.location.replace("/index.html");
}


// ==========================================
// BOOK APPOINTMENT
// PUBLIC BOOKING - NO LOGIN REQUIRED
// ==========================================

const bookingForm =
    document.getElementById("booking-form");

if (bookingForm) {

    bookingForm.addEventListener("submit", async function(event) {

        event.preventDefault();

        const patientId =
            document.getElementById("patientId").value.trim();

        const email =
            document.getElementById("patientEmail").value.trim();

        const doctorId =
            document.getElementById("doctorId").value.trim();

        const appointmentDate =
            document.getElementById("appointmentDate").value;

        const appointmentTime =
            document.getElementById("appointmentTime").value;

        const reason =
            document.getElementById("reason").value.trim();


        // Validate form fields
        if (!patientId || !email || !doctorId ||
            !appointmentDate || !appointmentTime || !reason) {

            alert("Please fill in all appointment details.");
            return;
        }


        // Format time as HH:mm:ss
        const formattedTime =
            appointmentTime.length === 5
                ? appointmentTime + ":00"
                : appointmentTime;


        const appointment = {
            appointmentDate: appointmentDate,
            appointmentTime: formattedTime,
            reason: reason
        };


        try {

            // Email is now included in the request URL
            const response = await fetch(
                `/api/appointments?patientid=${encodeURIComponent(patientId)}&email=${encodeURIComponent(email)}&doctorid=${encodeURIComponent(doctorId)}`,
                {
                    method: "POST",

                    headers: {
                        "Content-Type": "application/json"
                    },

                    body: JSON.stringify(appointment)
                }
            );


            const responseText = await response.text();

            let data = {};

            try {
                data = responseText
                    ? JSON.parse(responseText)
                    : {};
            } catch {
                throw new Error(
                    "Invalid booking response from server."
                );
            }


            if (!response.ok) {

                console.error(
                    "Booking error:",
                    response.status,
                    data
                );

                throw new Error(
                    "Booking failed (HTTP " +
                    response.status +
                    "): " +
                    (data.error ||
                        data.message ||
                        "Unknown server error")
                );
            }


            alert("Appointment booked successfully!");

            console.log("Appointment details:", data);

            bookingForm.reset();


            // Refresh appointment history only when logged in
            if (localStorage.getItem("hospitalToken")) {
                loadMyAppointments();
            }

        } catch (error) {

            console.error("Booking error:", error);

            alert(error.message);
        }

    });

}


// ==========================================
// LOAD MY APPOINTMENTS
// ==========================================

function loadMyAppointments() {

    const token =
        localStorage.getItem("hospitalToken");

    const patientId =
        document.getElementById("patientId")?.value.trim();


    if (!token) {

        alert("Please login first.");

        window.location.href = "/index.html";

        return;
    }


    if (!patientId) {

        alert(
            "Enter your Patient ID in the booking section first."
        );

        return;
    }


    fetch(
        `/api/appointments/patient/${encodeURIComponent(patientId)}`,
        {
            method: "GET",

            headers: {
                "Authorization": "Bearer " + token
            }
        }
    )
        .then(async response => {

            const text = await response.text();

            let data;

            try {
                data = text ? JSON.parse(text) : [];
            } catch {
                throw new Error(
                    "Invalid appointment response from server."
                );
            }

            if (!response.ok) {

                throw new Error(
                    data.error ||
                    data.message ||
                    "Unable to load appointments."
                );
            }

            return data;
        })
        .then(appointments => {

            const appointmentList =
                document.getElementById("appointment-list");

            if (!appointmentList) return;

            appointmentList.innerHTML = "";

            if (!Array.isArray(appointments) ||
                appointments.length === 0) {

                appointmentList.innerHTML =
                    "<p>No appointments found.</p>";

                return;
            }

            appointments.forEach(appointment => {

                const card = document.createElement("div");

                card.className = "feature-card";

                card.innerHTML = `
                    <h3>Appointment #${appointment.id}</h3>
                    <p>Date: ${appointment.appointmentDate}</p>
                    <p>Time: ${appointment.appointmentTime}</p>
                    <p>Status: ${appointment.status}</p>
                    <p>Reason: ${appointment.reason}</p>
                `;

                appointmentList.appendChild(card);
            });

        })
        .catch(error => {

            console.error(
                "Appointment history error:",
                error
            );

            alert(error.message);
        });

}
