// ================= NAVBAR ACTIVE LINK =================
let links = document.querySelectorAll(".navbar a");

links.forEach(link => {
    if (link.href === window.location.href) {
        link.style.color = "#ffd369";
    }
});

// ================= SMOOTH SCROLL =================
function scrollToSection(id) {
    document.getElementById(id).scrollIntoView({
        behavior: "smooth"
    });
}

// ================= PRICING TOGGLE =================
function setMonthly() {
    let standard = document.getElementById("standardPrice");
    let premium = document.getElementById("premiumPrice");

    if (standard && premium) {
        standard.innerText = "₹499";
        premium.innerText = "₹999";
    }
}

function setYearly() {
    let standard = document.getElementById("standardPrice");
    let premium = document.getElementById("premiumPrice");

    if (standard && premium) {
        standard.innerText = "₹3999/year";
        premium.innerText = "₹7999/year";
    }
}

// ================= PAYMENT POPUP =================
function buyPlan(plan) {
    let popup = document.getElementById("popup");
    let planName = document.getElementById("planName");

    if (popup && planName) {
        popup.style.display = "block";
        planName.innerText = "Plan: " + plan;
    }
}

function confirmPayment() {
    alert("Payment Successful 🎉");
    document.getElementById("popup").style.display = "none";
}

// ================= FIND LIBRARY =================
function searchLibrary() {
    let input = document.getElementById("cityInput");
    let results = document.getElementById("results");

    if (!input || !results) return;

    let city = input.value;

    if (!city) {
        alert("Enter city name");
        return;
    }

    let libraries = [
        { name: "Central Library", location: city },
        { name: "Study Zone", location: city },
        { name: "Knowledge Hub", location: city }
    ];

    results.innerHTML = "";

    libraries.forEach(lib => {
        results.innerHTML += `
            <div class="library-card">
                <h3>${lib.name}</h3>
                <p>📍 ${lib.location}</p>
                <button class="btn">View</button>
            </div>
        `;
    });
}

// ================= SIMPLE ANIMATION =================
window.onload = () => {
    document.body.style.opacity = 0;
    setTimeout(() => {
        document.body.style.transition = "1s";
        document.body.style.opacity = 1;
    }, 100);
};