<div class="stat-card">
    <div class="stat-icon">📋</div>
    <div class="stat-number">1284</div>
    <div class="stat-label">Total Claims</div>
</div>

<div class="stat-card">
    <div class="stat-icon">⏳</div>
    <div class="stat-number">186</div>
    <div class="stat-label">Claims Processing</div>
</div>

<div class="stat-card">
    <div class="stat-icon">✅</div>
    <div class="stat-number">967</div>
    <div class="stat-label">Approved Claims</div>
</div>

<div class="stat-card">
    <div class="stat-icon">💰</div>
    <div class="stat-number">84</div>
    <div class="stat-label">₹ Lakhs Paid</div>
</div>
/* ---------- ANIMATED STATISTICS ---------- */

const statNumbers = document.querySelectorAll(".stat-number");

function animateNumbers() {

    statNumbers.forEach(stat => {

        const target = parseInt(stat.textContent);

        let current = 1;

        // Start from 1
        stat.textContent = current;

        // Calculate speed based on target
        const duration = 2000; // 2 seconds
        const increment = Math.max(1, Math.ceil(target / 100));

        const timer = setInterval(() => {

            current += increment;

            if (current >= target) {

                current = target;
                clearInterval(timer);

            }

            stat.textContent = current;

        }, duration / 100);

    });

}


/* Start animation when statistics section is visible */

const statsSection = document.querySelector(".stats");

const observer = new IntersectionObserver((entries) => {

    entries.forEach(entry => {

        if (entry.isIntersecting) {

            animateNumbers();

            observer.unobserve(statsSection);

        }

    });

}, {
    threshold: 0.3
});


observer.observe(statsSection);
