
// ==========================================
// CAREPLUS - LOGIN
// ==========================================

async function showLogin() {

    const email = prompt("Enter your registered email:");
    if (!email || !email.trim()) return;

    const password = prompt("Enter your password:");
    if (!password) return;

    try {

        const response = await fetch("/api/auth/login", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({
                email: email.trim(),
                password: password
            })
        });

        const text = await response.text();
        let data = {};

        try {
            data = text ? JSON.parse(text) : {};
        } catch {
            throw new Error("Invalid login response from server.");
        }

        if (!response.ok) {
            throw new Error(
                data.error || data.message || "Invalid email or password."
            );
        }

        if (!data.token || !data.role) {
            throw new Error("Token or role missing from login response.");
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

        if (role === "PATIENT") {

            if (data.patientId == null) {
                throw new Error("Patient ID was not returned by the server.");
            }

            localStorage.setItem(
                "hospitalPatientId",
                data.patientId
            );

            alert("Login successful! Welcome to CarePlus Hospital.");

            // Refresh header to show the profile icon.
            updateHeaderForLogin();

            // Keep patient on homepage if login happened there.
            if (window.location.pathname.endsWith("index.html") ||
                window.location.pathname === "/") {
                window.location.reload();
            } else {
                window.location.replace("/dashboard.html");
            }

        } else if (role === "ADMIN") {

            alert("Admin login successful!");
            window.location.replace("/admin.html");

        } else if (role === "DOCTOR") {

            alert("Doctor login successful!");
            window.location.replace("/doctor.html");

        } else {

            throw new Error("Unknown user role: " + role);

        }

    } catch (error) {

        console.error("Login error:", error);
        alert(error.message);

    }
}


// ==========================================
// REGISTER
// ==========================================

async function showRegister() {

    const fullname = prompt("Enter your full name:");
    if (!fullname || !fullname.trim()) return;

    const email = prompt("Enter your email address:");
    if (!email || !email.trim()) return;

    const password = prompt("Create your password:");
    if (!password) return;

    const phone = prompt("Enter your phone number:");
    if (!phone || !phone.trim()) return;

    const ageInput = prompt("Enter your age:");
    if (!ageInput) return;

    const age = Number(ageInput);

    if (!Number.isInteger(age) || age < 1 || age > 120) {
        alert("Please enter a valid age.");
        return;
    }

    const gender = prompt("Enter your gender (Male/Female/Other):");
    if (!gender || !gender.trim()) return;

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
            alert("Registration successful! Please login.");
        } else {
            alert("Registration failed: " + result);
        }

    } catch (error) {

        console.error("Registration error:", error);
        alert("Unable to connect to the server.");

    }
}


// ==========================================
// HEADER LOGIN / PROFILE DISPLAY
// ==========================================

function updateHeaderForLogin() {

    const guestActions = document.getElementById("guest-actions");
    const profileArea = document.getElementById("profile-area");
    const profileButton = document.getElementById("profile-button");

    if (!guestActions || !profileArea || !profileButton) {
        return;
    }

    const token = localStorage.getItem("hospitalToken");
    const role = localStorage.getItem("hospitalRole");
    const email = localStorage.getItem("hospitalEmail");

    if (token && role === "PATIENT") {

        guestActions.style.display = "none";
        profileArea.style.display = "block";

        // Display first letter of patient's email.
        const firstLetter = email && email.trim()
            ? email.trim().charAt(0).toUpperCase()
            : "S";

        profileButton.textContent = firstLetter;

    } else {

        guestActions.style.display = "block";
        profileArea.style.display = "none";

    }
}


// ==========================================
// PROFILE DROPDOWN
// ==========================================

function toggleProfileMenu() {

    const menu = document.getElementById("profile-menu");
    const button = document.getElementById("profile-button");

    if (!menu || !button) return;

    const isOpen = menu.style.display === "block";

    menu.style.display = isOpen ? "none" : "block";
    button.setAttribute("aria-expanded", String(!isOpen));
}


// Close profile menu when clicking outside it.
document.addEventListener("click", function(event) {

    const profileArea = document.getElementById("profile-area");
    const menu = document.getElementById("profile-menu");
    const button = document.getElementById("profile-button");

    if (!profileArea || !menu || !button) return;

    if (!profileArea.contains(event.target)) {
        menu.style.display = "none";
        button.setAttribute("aria-expanded", "false");
    }

});


// ==========================================
// LOGOUT
// ==========================================

function logout() {

    localStorage.removeItem("hospitalToken");
    localStorage.removeItem("hospitalRole");
    localStorage.removeItem("hospitalEmail");
    localStorage.removeItem("hospitalPatientId");

    alert("Logged out successfully.");

    window.location.replace("/index.html");
}


// ==========================================
// LOAD DOCTORS - HOMEPAGE ONLY FOUR
// ==========================================

async function loadDoctors() {

    const doctorList = document.getElementById("doctor-list");

    if (!doctorList) return;

    try {

        const response = await fetch("/api/doctors", {
            method: "GET",
            headers: {
                "Accept": "application/json"
            }
        });

        const text = await response.text();
        let doctors = [];

        try {
            doctors = text ? JSON.parse(text) : [];
        } catch {
            throw new Error("Invalid doctor response from server.");
        }

        if (!response.ok) {
            throw new Error(
                doctors.error ||
                doctors.message ||
                "Unable to load doctors."
            );
        }

        doctorList.innerHTML = "";

        if (!Array.isArray(doctors) || doctors.length === 0) {
            doctorList.innerHTML = "<p>No doctors found.</p>";
            return;
        }

        // Show only four doctors on the homepage.
        const previewDoctors = doctors.slice(0, 4);

        previewDoctors.forEach(doctor => {

            const card = document.createElement("div");
            card.className = "feature-card";

            const photo = document.createElement("img");

            photo.alt = doctor.fullname || "Doctor";
            photo.style.width = "100%";
            photo.style.height = "190px";
            photo.style.objectFit = "cover";
            photo.style.borderRadius = "10px";
            photo.style.background = "#eee4da";

            if (doctor.photoUrl) {
                photo.src = doctor.photoUrl;
            } else {
                photo.style.display = "none";
            }

            const name = document.createElement("h3");
            name.textContent = doctor.fullname || "Doctor";

            const specialization = document.createElement("p");
            specialization.textContent =
                doctor.specialization || "Specialization not specified";

            const qualification = document.createElement("p");
            qualification.textContent =
                doctor.qualification || "Qualification not specified";

            const experience = document.createElement("p");
            experience.textContent =
                "Experience: " + (doctor.experience ?? "Not specified") + " years";

            const fee = document.createElement("p");
            fee.textContent =
                "Consultation Fee: ₹" +
                (doctor.consultationFee ?? "Not specified");

            const status = document.createElement("p");
            status.textContent = doctor.available
                ? "Available"
                : "Currently unavailable";

            const bookLink = document.createElement("a");
            bookLink.className = "secondary-btn";
            bookLink.textContent = "Book Appointment";
            bookLink.href = doctor.available
                ? "/dashboard.html?doctorId=" + encodeURIComponent(doctor.id)
                : "javascript:void(0)";

            if (!doctor.available) {
                bookLink.style.opacity = "0.5";
                bookLink.style.pointerEvents = "none";
            }

            card.appendChild(photo);
            card.appendChild(name);
            card.appendChild(specialization);
            card.appendChild(qualification);
            card.appendChild(experience);
            card.appendChild(fee);
            card.appendChild(status);
            card.appendChild(bookLink);

            doctorList.appendChild(card);

        });

    } catch (error) {

        console.error("Doctor loading error:", error);

        doctorList.innerHTML =
            "<p>Unable to load doctors. Please try again.</p>";

    }
}


// ==========================================
// BOOK APPOINTMENT
// ==========================================

const bookingForm = document.getElementById("booking-form");

if (bookingForm) {

    const patientIdInput = document.getElementById("patientId");
    const patientEmailInput = document.getElementById("patientEmail");

    const savedPatientId = localStorage.getItem("hospitalPatientId");
    const savedEmail = localStorage.getItem("hospitalEmail");

    if (patientIdInput && savedPatientId) {
        patientIdInput.value = savedPatientId;
    }

    if (patientEmailInput && savedEmail) {
        patientEmailInput.value = savedEmail;
    }

    bookingForm.addEventListener("submit", async function(event) {

        event.preventDefault();

        const token = localStorage.getItem("hospitalToken");

        if (!token) {
            alert("Please login before booking your appointment.");
            return;
        }

        const patientId = patientIdInput.value.trim();
        const email = patientEmailInput.value.trim();
        const doctorId = document.getElementById("doctorId").value.trim();

        const appointmentDate =
            document.getElementById("appointmentDate").value;

        const appointmentTime =
            document.getElementById("appointmentTime").value;

        const reason =
            document.getElementById("reason").value.trim();

        if (!patientId || !email || !doctorId ||
            !appointmentDate || !appointmentTime || !reason) {

            alert("Please fill in all appointment details.");
            return;
        }

        const formattedTime = appointmentTime.length === 5
            ? appointmentTime + ":00"
            : appointmentTime;

        const appointment = {
            appointmentDate: appointmentDate,
            appointmentTime: formattedTime,
            reason: reason
        };

        try {

            const response = await fetch(
                `/api/appointments?patientid=${encodeURIComponent(patientId)}&email=${encodeURIComponent(email)}&doctorid=${encodeURIComponent(doctorId)}`,
                {
                    method: "POST",
                    headers: {
                        "Content-Type": "application/json",
                        "Authorization": "Bearer " + token
                    },
                    body: JSON.stringify(appointment)
                }
            );

            const responseText = await response.text();
            let data = {};

            try {
                data = responseText ? JSON.parse(responseText) : {};
            } catch {
                throw new Error("Invalid booking response from server.");
            }

            if (!response.ok) {
                throw new Error(
                    data.error ||
                    data.message ||
                    "Booking failed. HTTP " + response.status
                );
            }

            alert("Appointment booked successfully!");

            console.log("Appointment details:", data);

            bookingForm.reset();

            patientIdInput.value = patientId;
            patientEmailInput.value = email;
            document.getElementById("doctorId").value = doctorId;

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

    const token = localStorage.getItem("hospitalToken");
    const patientId = localStorage.getItem("hospitalPatientId");

    if (!token) {
        alert("Please login first.");
        window.location.href = "/index.html";
        return;
    }

    if (!patientId) {
        alert("Patient ID not found. Please login again.");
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
                throw new Error("Invalid appointment response from server.");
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

            if (!Array.isArray(appointments) || appointments.length === 0) {
                appointmentList.innerHTML = "<p>No appointments found.</p>";
                return;
            }

            appointments.forEach(appointment => {

                const card = document.createElement("div");
                card.className = "feature-card";

                const heading = document.createElement("h3");
                heading.textContent = "Appointment #" + appointment.id;

                const date = document.createElement("p");
                date.textContent = "Date: " + appointment.appointmentDate;

                const time = document.createElement("p");
                time.textContent = "Time: " + appointment.appointmentTime;

                const status = document.createElement("p");
                status.textContent = "Status: " + appointment.status;

                const reason = document.createElement("p");
                reason.textContent = "Reason: " + appointment.reason;

                card.appendChild(heading);
                card.appendChild(date);
                card.appendChild(time);
                card.appendChild(status);
                card.appendChild(reason);

                appointmentList.appendChild(card);

            });

        })
        .catch(error => {

            console.error("Appointment history error:", error);
            alert(error.message);

        });

}


// ==========================================
// PAGE INITIALIZATION
// ==========================================

document.addEventListener("DOMContentLoaded", function() {

    updateHeaderForLogin();

    if (document.getElementById("doctor-list")) {
        loadDoctors();
    }

});
