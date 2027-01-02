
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
            headers: { "Content-Type": "application/json" },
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
        localStorage.setItem("hospitalEmail", data.email || email.trim());

        if (role === "PATIENT") {
            if (data.patientId == null) {
                throw new Error("Patient ID was not returned by the server.");
            }

            localStorage.setItem("hospitalPatientId", data.patientId);

            alert("Login successful! Welcome to CarePlus Hospital.");

            if (
                window.location.pathname.endsWith("index.html") ||
                window.location.pathname === "/"
            ) {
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
            headers: { "Content-Type": "application/json" },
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

    if (!guestActions || !profileArea || !profileButton) return;

    const token = localStorage.getItem("hospitalToken");
    const role = localStorage.getItem("hospitalRole");
    const email = localStorage.getItem("hospitalEmail");

    if (token && role === "PATIENT") {
        guestActions.style.display = "none";
        profileArea.style.display = "block";

        profileButton.textContent =
            email && email.trim()
                ? email.trim().charAt(0).toUpperCase()
                : "S";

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
// LOAD DOCTORS - HOMEPAGE ONLY THREE
// ==========================================

async function loadDoctors() {
    const doctorList = document.getElementById("doctor-list");

    if (!doctorList) return;

    try {
        const response = await fetch("/api/doctors", {
            method: "GET",
            headers: { "Accept": "application/json" }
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

        doctors.slice(0, 3).forEach(doctor => {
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
                "Experience: " +
                (doctor.experience ?? "Not specified") + " years";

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

            bookLink.textContent = doctor.available
                ? "Book Appointment"
                : "Currently Unavailable";

            bookLink.href = doctor.available
                ? "/dashboard.html?doctorId=" +
                encodeURIComponent(doctor.id)
                : "javascript:void(0)";

            if (!doctor.available) {
                bookLink.style.opacity = "0.5";
                bookLink.style.pointerEvents = "none";
            }

            [
                photo,
                name,
                specialization,
                qualification,
                experience,
                fee,
                status,
                bookLink
            ].forEach(element => card.appendChild(element));

            doctorList.appendChild(card);
        });

    } catch (error) {
        console.error("Doctor loading error:", error);
        doctorList.innerHTML =
            "<p>Unable to load doctors. Please try again.</p>";
    }
}


// ==========================================
// BOOK APPOINTMENT + DEMO PAYMENT
// ==========================================

let pendingAppointment = null;


// ==========================================
// CREATE APPOINTMENT AFTER PAYMENT
// ==========================================

async function createAppointment(paymentMethod) {

    if (!pendingAppointment) {
        throw new Error(
            "Appointment details are missing. Please submit the form again."
        );
    }

    const token = localStorage.getItem("hospitalToken");

    if (!token) {
        throw new Error("Please login before booking your appointment.");
    }

    const {
        patientId,
        email,
        doctorId,
        appointment
    } = pendingAppointment;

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

    const paymentMessage =
        document.getElementById("payment-message");

    if (paymentMessage) {
        paymentMessage.style.color = "#287A45";

        paymentMessage.textContent =
            paymentMethod === "CASH"
                ? "Appointment booked. Please pay the consultation fee at the hospital."
                : "Demo payment successful. Appointment booked. No real money was transferred.";
    }

    alert(
        paymentMethod === "CASH"
            ? "Appointment booked! Please pay at the hospital."
            : "Demo payment successful! Appointment booked. No real money was transferred."
    );

    console.log("Appointment details:", data);

    const form = document.getElementById("booking-form");

    if (form) {
        form.reset();
    }

    const patientIdInput = document.getElementById("patientId");
    const patientEmailInput = document.getElementById("patientEmail");
    const doctorIdInput = document.getElementById("doctorId");

    if (patientIdInput) {
        patientIdInput.value = patientId;
    }

    if (patientEmailInput) {
        patientEmailInput.value = email;
    }

    if (doctorIdInput) {
        doctorIdInput.value = doctorId;
    }

    const paymentSection =
        document.getElementById("payment-section");

    if (paymentSection) {
        paymentSection.style.display = "none";
    }

    pendingAppointment = null;
}


// ==========================================
// INITIALIZE BOOKING AND PAYMENT
// ==========================================

function initializeBookingAndPayment() {

    const bookingForm = document.getElementById("booking-form");

    if (!bookingForm) return;

    const patientIdInput = document.getElementById("patientId");
    const patientEmailInput = document.getElementById("patientEmail");
    const doctorIdInput = document.getElementById("doctorId");

    const savedPatientId =
        localStorage.getItem("hospitalPatientId");

    const savedEmail =
        localStorage.getItem("hospitalEmail");

    if (patientIdInput && savedPatientId) {
        patientIdInput.value = savedPatientId;
    }

    if (patientEmailInput && savedEmail) {
        patientEmailInput.value = savedEmail;
    }

    const queryDoctorId =
        new URLSearchParams(window.location.search).get("doctorId");

    if (doctorIdInput && queryDoctorId) {
        doctorIdInput.value = queryDoctorId;
    }

    const paymentMethod =
        document.getElementById("payment-method");

    const upiPayment =
        document.getElementById("upi-payment");

    const cardPayment =
        document.getElementById("cardPayment") ||
        document.getElementById("card-payment");

    const demoQR =
        document.getElementById("demo-qr");

    const feeElement =
        document.getElementById("consultation-fee");

    const paymentSection =
        document.getElementById("payment-section");

    const paymentMessage =
        document.getElementById("payment-message");

    const paymentSuccessButton =
        document.getElementById("payment-success");

    const paymentFailedButton =
        document.getElementById("payment-failed");


    // ==========================================
    // STEP 1: SUBMIT APPOINTMENT DETAILS
    // ==========================================

    bookingForm.addEventListener("submit", async function(event) {

        event.preventDefault();

        const token = localStorage.getItem("hospitalToken");

        if (!token) {
            alert("Please login before booking your appointment.");
            return;
        }

        const patientId = patientIdInput
            ? patientIdInput.value.trim()
            : "";

        const email = patientEmailInput
            ? patientEmailInput.value.trim()
            : "";

        const doctorId = doctorIdInput
            ? doctorIdInput.value.trim()
            : "";

        const appointmentDate =
            document.getElementById("appointmentDate")?.value;

        const appointmentTime =
            document.getElementById("appointmentTime")?.value;

        const reason =
            document.getElementById("reason")?.value.trim();

        if (
            !patientId ||
            !email ||
            !doctorId ||
            !appointmentDate ||
            !appointmentTime ||
            !reason
        ) {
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

            // Fetch doctor information.

            const doctorResponse = await fetch("/api/doctors", {
                method: "GET",
                headers: { "Accept": "application/json" }
            });

            const doctorText = await doctorResponse.text();
            let doctors = [];

            try {
                doctors = doctorText ? JSON.parse(doctorText) : [];
            } catch {
                throw new Error("Invalid doctor response from server.");
            }

            if (!doctorResponse.ok || !Array.isArray(doctors)) {
                throw new Error("Unable to retrieve doctor details.");
            }

            const selectedDoctor = doctors.find(
                doctor => String(doctor.id) === String(doctorId)
            );

            if (!selectedDoctor) {
                throw new Error("Selected doctor was not found.");
            }

            if (selectedDoctor.available === false) {
                throw new Error("This doctor is currently unavailable.");
            }

            const fee = Number(selectedDoctor.consultationFee);

            if (!Number.isFinite(fee) || fee < 0) {
                throw new Error(
                    "Consultation fee is not available for this doctor."
                );
            }

            pendingAppointment = {
                patientId: patientId,
                email: email,
                doctorId: doctorId,
                appointment: appointment,
                fee: fee
            };

            if (!feeElement || !paymentSection || !paymentMethod) {
                throw new Error(
                    "Payment section was not found. Check dashboard.html."
                );
            }

            feeElement.textContent = "₹" + fee.toFixed(2);

            paymentMethod.value = "";

            if (upiPayment) {
                upiPayment.style.display = "none";
            }

            if (cardPayment) {
                cardPayment.style.display = "none";
            }

            if (demoQR) {
                demoQR.innerHTML = "";
            }

            if (paymentMessage) {
                paymentMessage.textContent = "";
                paymentMessage.style.color = "";
            }

            if (paymentSuccessButton) {
                paymentSuccessButton.textContent = "Simulate Paid";
            }

            if (paymentFailedButton) {
                paymentFailedButton.style.display = "block";
            }

            paymentSection.style.display = "block";

            paymentSection.scrollIntoView({
                behavior: "smooth",
                block: "start"
            });

        } catch (error) {
            console.error("Appointment preparation error:", error);
            alert(error.message);
        }
    });


    // ==========================================
    // STEP 2: SELECT PAYMENT METHOD
    // ==========================================

    if (paymentMethod) {

        paymentMethod.addEventListener("change", function() {

            const method = paymentMethod.value;

            if (upiPayment) {
                upiPayment.style.display = "none";
            }

            if (cardPayment) {
                cardPayment.style.display = "none";
            }

            if (demoQR) {
                demoQR.innerHTML = "";
            }

            if (paymentMessage) {
                paymentMessage.textContent = "";
                paymentMessage.style.color = "";
            }

            if (method === "CASH") {

                if (paymentSuccessButton) {
                    paymentSuccessButton.textContent =
                        "Confirm Booking - Pay at Hospital";
                }

                if (paymentFailedButton) {
                    paymentFailedButton.style.display = "none";
                }

            } else {

                if (paymentSuccessButton) {
                    paymentSuccessButton.textContent = "Simulate Paid";
                }

                if (paymentFailedButton) {
                    paymentFailedButton.style.display = "block";
                }

                if (method === "UPI") {

                    if (upiPayment) {
                        upiPayment.style.display = "block";
                    }

                    if (demoQR) {

                        if (typeof QRCode !== "undefined") {

                            new QRCode(demoQR, {
                                text: "CAREPLUS-DEMO-PAYMENT-NOT-REAL",
                                width: 190,
                                height: 190
                            });

                        } else {

                            demoQR.textContent =
                                "QR generator unavailable. This is a demo only.";
                        }
                    }

                } else if (method === "CARD") {

                    if (cardPayment) {
                        cardPayment.style.display = "block";
                    }
                }
            }
        });
    }

    // ==========================================
// CARD DETAILS VALIDATION (DEMO ONLY)
// ==========================================

    const cardHolder = document.getElementById("cardHolder");
    const cardNumber = document.getElementById("cardNumber");
    const cardExpiry = document.getElementById("cardExpiry");
    const cardCVV = document.getElementById("cardCVV");
    const cardError = document.getElementById("cardError");

// Format card number into groups of 4
    if (cardNumber) {
        cardNumber.addEventListener("input", function() {

            let value = cardNumber.value.replace(/\D/g, "").slice(0, 19);

            cardNumber.value = value.replace(/(.{4})/g, "$1 ").trim();

        });
    }

// Format expiry as MM/YY
    if (cardExpiry) {
        cardExpiry.addEventListener("input", function() {

            let value = cardExpiry.value.replace(/\D/g, "").slice(0, 4);

            if (value.length >= 3) {
                value = value.slice(0, 2) + "/" + value.slice(2);
            }

            cardExpiry.value = value;

        });
    }

// Allow only numbers in CVV
    if (cardCVV) {
        cardCVV.addEventListener("input", function() {
            cardCVV.value = cardCVV.value.replace(/\D/g, "").slice(0, 4);
        });
    }

    // ==========================================
    // STEP 3: PAYMENT SUCCESS
    // ==========================================

    if (paymentSuccessButton) {

        paymentSuccessButton.addEventListener("click", async function() {

            const method = paymentMethod ? paymentMethod.value : "";

            if (!pendingAppointment) {
                if (paymentMessage) {
                    paymentMessage.textContent =
                        "Please submit your appointment details first.";
                }
                return;
            }

            if (!method) {
                if (paymentMessage) {
                    paymentMessage.textContent =
                        "Please select a payment method.";
                }
                return;
            }

            // Demo-only format checks. Never enter real payment-card details.
            if (method === "CARD") {

                if (!cardHolder || !cardNumber || !cardExpiry || !cardCVV || !cardError) {
                    if (paymentMessage) {
                        paymentMessage.textContent =
                            "Card form is incomplete. Please check dashboard.html.";
                        paymentMessage.style.color = "#B83B3B";
                    }
                    return;
                }

                const name = cardHolder.value.trim();
                const number = cardNumber.value.replace(/\s/g, "");
                const expiry = cardExpiry.value.trim();
                const cvv = cardCVV.value.trim();

                if (!name) {
                    cardError.textContent = "Enter cardholder name.";
                    return;
                }

                if (!/^\d{16}$/.test(number)) {
                    cardError.textContent = "Enter a 16-digit fictional demo number.";
                    return;
                }

                if (!/^(0[1-9]|1[0-2])\/\d{2}$/.test(expiry)) {
                    cardError.textContent = "Enter expiry in MM/YY format.";
                    return;
                }

                if (!/^\d{3,4}$/.test(cvv)) {
                    cardError.textContent = "Enter a 3 or 4-digit fictional demo CVV.";
                    return;
                }

                cardError.textContent = "";
            }

            paymentSuccessButton.disabled = true;

            if (paymentFailedButton) {
                paymentFailedButton.disabled = true;
            }

            paymentSuccessButton.textContent = "Processing...";

            if (paymentMessage) {
                paymentMessage.textContent = "Processing...";
                paymentMessage.style.color = "";
            }

            try {
                await createAppointment(method);
            } catch (error) {
                console.error("Booking error:", error);

                if (paymentMessage) {
                    paymentMessage.textContent = error.message;
                    paymentMessage.style.color = "#B83B3B";
                }

                alert(error.message);
            } finally {
                paymentSuccessButton.disabled = false;

                if (paymentFailedButton) {
                    paymentFailedButton.disabled = false;
                }

                if (pendingAppointment) {
                    paymentSuccessButton.textContent = method === "CASH"
                        ? "Confirm Booking - Pay at Hospital"
                        : "Simulate Paid";
                }
            }
        });
    }


    // ==========================================
    // STEP 4: PAYMENT FAILURE
    // ==========================================

    if (paymentFailedButton) {

        paymentFailedButton.addEventListener("click", function() {

            if (!pendingAppointment) {

                if (paymentMessage) {
                    paymentMessage.textContent =
                        "Please submit your appointment details first.";
                }

                return;
            }

            if (paymentMethod && paymentMethod.value === "CASH") {
                return;
            }

            if (paymentMessage) {
                paymentMessage.textContent =
                    "Payment Failed! Your appointment has not been booked. Please try again.";

                paymentMessage.style.color = "#B83B3B";
            }

            alert("Payment Failed! No appointment was created.");

        });
    }
}
// ==========================================
// LOAD APPOINTMENT SLOTS
// ==========================================

async function loadAppointmentSlots() {

    const doctorId = document.getElementById("doctorId")?.value;
    const date = document.getElementById("appointmentDate")?.value;

    const slotsContainer = document.getElementById("appointment-slots");
    const appointmentTime = document.getElementById("appointmentTime");

    if (!doctorId || !date || !slotsContainer) {
        return;
    }

    if (appointmentTime) {
        appointmentTime.value = "";
    }
    slotsContainer.innerHTML = "<p>Loading slots...</p>";

    try {

        const response = await fetch(
            `/api/appointments/available?doctorid=${encodeURIComponent(doctorId)}&date=${encodeURIComponent(date)}`
        );

        if (!response.ok) {
            throw new Error("Unable to load appointment slots.");
        }

        const slots = await response.json();

        if (!Array.isArray(slots)) {
            throw new Error("Invalid appointment slot response.");
        }

        slotsContainer.innerHTML = "";

        slots.forEach(slot => {

            const button = document.createElement("button");
            button.type = "button";
            button.textContent = slot.time.substring(0, 5);
            button.classList.add("slot-button");

            if (slot.available) {

                button.classList.add("available");

                button.addEventListener("click", function () {

                    if (appointmentTime) {
                        appointmentTime.value = slot.time.substring(0, 5);
                    }

                    document.querySelectorAll(".slot-button")
                        .forEach(btn => btn.classList.remove("selected"));

                    button.classList.add("selected");
                });

            } else {

                button.classList.add("booked");
                button.disabled = true;
                button.textContent += " - Booked";
            }

            slotsContainer.appendChild(button);
        });

    } catch (error) {

        console.error("Slot loading error:", error);

        slotsContainer.innerHTML =
            "<p>Unable to load slots. Please try again.</p>";
    }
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

            if (!Array.isArray(appointments) || appointments.length === 0) {
                appointmentList.innerHTML =
                    "<p>No appointments found.</p>";
                return;
            }

            appointments.forEach(appointment => {

                const card = document.createElement("div");
                card.className = "feature-card";

                const heading = document.createElement("h3");
                heading.textContent =
                    "Appointment #" + appointment.id;

                const date = document.createElement("p");
                date.textContent =
                    "Date: " + appointment.appointmentDate;

                const time = document.createElement("p");

                const formattedTime = new Date(
                    "2000-01-01T" + appointment.appointmentTime
                ).toLocaleTimeString("en-IN", {
                    hour: "2-digit",
                    minute: "2-digit",
                    hour12: true
                });

                time.textContent = "Time: " + formattedTime;

                const status = document.createElement("p");
                status.textContent =
                    "Status: " + appointment.status;

                const reason = document.createElement("p");
                reason.textContent =
                    "Reason: " + appointment.reason;

                [
                    heading,
                    date,
                    time,
                    status,
                    reason
                ].forEach(element => card.appendChild(element));

                appointmentList.appendChild(card);
            });
        })

        .catch(error => {
            console.error("Appointment history error:", error);
            alert(error.message);
        });
}


// ==========================================
// LOAD SPECIALITY DOCTOR COUNTS
// ==========================================

async function loadDepartmentCounts() {

    const countElements = document.querySelectorAll(
        ".department-count[data-speciality]"
    );

    if (countElements.length === 0) return;

    try {

        const response = await fetch("/api/doctors");

        if (!response.ok) {
            throw new Error("Unable to load doctors.");
        }

        const doctors = await response.json();

        if (!Array.isArray(doctors)) {
            throw new Error("Invalid doctor list.");
        }

        countElements.forEach(element => {

            const speciality =
                element.dataset.speciality.trim().toLowerCase();

            const count = doctors.filter(doctor =>
                doctor.specialization &&
                doctor.specialization.trim().toLowerCase() === speciality
            ).length;

            element.textContent =
                count + (count === 1
                    ? " doctor available"
                    : " doctors available");
        });

    } catch (error) {

        console.error("Speciality count error:", error);

        countElements.forEach(element => {
            element.textContent = "Doctor count unavailable";
        });
    }
}


// ==========================================
// PAGE INITIALIZATION
// ==========================================

document.addEventListener("DOMContentLoaded", function() {

    updateHeaderForLogin();

    if (document.getElementById("doctor-list")) {
        loadDoctors();
    }

    if (document.getElementById("booking-form")) {

        initializeBookingAndPayment();

        const doctorIdInput = document.getElementById("doctorId");
        const appointmentDateInput = document.getElementById("appointmentDate");

        if (doctorIdInput) {
            doctorIdInput.addEventListener("change", loadAppointmentSlots);
        }

        if (appointmentDateInput) {
            appointmentDateInput.addEventListener("change", loadAppointmentSlots);
        }

        if (doctorIdInput?.value && appointmentDateInput?.value) {
            loadAppointmentSlots();
        }
    }

    loadDepartmentCounts();

});
