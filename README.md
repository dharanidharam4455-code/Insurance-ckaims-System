<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Insurance Claim System</title>

<style>
    * {
        margin: 0;
        padding: 0;
        box-sizing: border-box;
        font-family: "Segoe UI", Arial, sans-serif;
    }

    body {
        background: #f3f7fc;
        color: #1e293b;
        overflow-x: hidden;
    }

    /* ---------- HEADER ---------- */

    header {
        height: 70px;
        background: linear-gradient(135deg, #0f4c81, #1677b8);
        color: white;
        display: flex;
        align-items: center;
        justify-content: space-between;
        padding: 0 6%;
        box-shadow: 0 4px 15px rgba(0,0,0,.12);
        position: sticky;
        top: 0;
        z-index: 100;
    }

    .logo {
        font-size: 22px;
        font-weight: bold;
        display: flex;
        align-items: center;
        gap: 10px;
    }

    .logo-icon {
        width: 38px;
        height: 38px;
        border-radius: 50%;
        background: white;
        color: #1677b8;
        display: flex;
        justify-content: center;
        align-items: center;
        font-size: 20px;
    }

    nav {
        display: flex;
        gap: 25px;
    }

    nav a {
        color: white;
        text-decoration: none;
        font-size: 14px;
        opacity: .9;
        transition: .3s;
    }

    nav a:hover {
        opacity: 1;
        transform: translateY(-2px);
    }

    /* ---------- HERO ---------- */

    .hero {
        min-height: 420px;
        padding: 70px 8%;
        background: linear-gradient(120deg, #eaf6ff, #ffffff);
        display: flex;
        justify-content: space-between;
        align-items: center;
        overflow: hidden;
        position: relative;
    }

    .hero-text {
        max-width: 550px;
        animation: slideLeft 1s ease;
        z-index: 2;
    }

    .hero-text h1 {
        font-size: 48px;
        line-height: 1.1;
        color: #123b5d;
        margin-bottom: 20px;
    }

    .hero-text h1 span {
        color: #1685c7;
    }

    .hero-text p {
        font-size: 17px;
        line-height: 1.7;
        color: #64748b;
        margin-bottom: 28px;
    }

    .btn {
        border: none;
        padding: 14px 25px;
        border-radius: 8px;
        background: #1685c7;
        color: white;
        cursor: pointer;
        font-size: 15px;
        transition: .3s;
        box-shadow: 0 8px 20px rgba(22,133,199,.25);
    }

    .btn:hover {
        transform: translateY(-3px) scale(1.03);
        background: #0f6da7;
    }

    /* ---------- ANIMATED SHIELD ---------- */

    .hero-art {
        width: 330px;
        height: 330px;
        position: relative;
        display: flex;
        justify-content: center;
        align-items: center;
        animation: float 4s ease-in-out infinite;
    }

    .shield {
        width: 190px;
        height: 220px;
        background: linear-gradient(145deg, #1685c7, #0c5790);
        clip-path: polygon(
            50% 0,
            92% 15%,
            88% 62%,
            70% 82%,
            50% 100%,
            30% 82%,
            12% 62%,
            8% 15%
        );
        display: flex;
        justify-content: center;
        align-items: center;
        color: white;
        font-size: 80px;
        box-shadow: 0 20px 50px rgba(15,76,129,.3);
        position: relative;
        z-index: 2;
    }

    .circle {
        position: absolute;
        border: 2px solid rgba(22,133,199,.2);
        border-radius: 50%;
        animation: pulse 3s infinite;
    }

    .circle:nth-child(1) {
        width: 240px;
        height: 240px;
    }

    .circle:nth-child(2) {
        width: 300px;
        height: 300px;
        animation-delay: .7s;
    }

    /* ---------- STATS ---------- */

    .stats {
        padding: 40px 8%;
        display: grid;
        grid-template-columns: repeat(4, 1fr);
        gap: 20px;
        margin-top: -30px;
        position: relative;
        z-index: 5;
    }

    .stat-card {
        background: white;
        border-radius: 15px;
        padding: 25px;
        box-shadow: 0 8px 30px rgba(15,50,80,.08);
        transition: .3s;
        animation: fadeUp .8s ease backwards;
    }

    .stat-card:nth-child(2) {
        animation-delay: .15s;
    }

    .stat-card:nth-child(3) {
        animation-delay: .3s;
    }

    .stat-card:nth-child(4) {
        animation-delay: .45s;
    }

    .stat-card:hover {
        transform: translateY(-8px);
    }

    .stat-icon {
        font-size: 25px;
        margin-bottom: 10px;
    }

    .stat-number {
        font-size: 30px;
        font-weight: bold;
        color: #0f4c81;
    }

    .stat-label {
        color: #64748b;
        font-size: 14px;
    }

    /* ---------- CLAIM SECTION ---------- */

    .container {
        width: 84%;
        margin: 30px auto 80px;
    }

    .section-title {
        text-align: center;
        margin-bottom: 35px;
    }

    .section-title h2 {
        font-size: 30px;
        color: #123b5d;
    }

    .section-title p {
        color: #64748b;
        margin-top: 8px;
    }

    .claim-layout {
        display: grid;
        grid-template-columns: 1fr 1.3fr;
        gap: 25px;
    }

    /* ---------- CLAIM FORM ---------- */

    .claim-form,
    .claim-status {
        background: white;
        border-radius: 18px;
        padding: 30px;
        box-shadow: 0 8px 30px rgba(15,50,80,.08);
    }

    .claim-form h3,
    .claim-status h3 {
        margin-bottom: 22px;
        color: #123b5d;
    }

    .form-group {
        margin-bottom: 17px;
    }

    .form-group label {
        display: block;
        margin-bottom: 7px;
        font-size: 13px;
        font-weight: 600;
        color: #475569;
    }

    .form-group input,
    .form-group select,
    .form-group textarea {
        width: 100%;
        padding: 12px;
        border: 1px solid #dbe5ef;
        border-radius: 8px;
        outline: none;
        transition: .3s;
    }

    .form-group textarea {
        height: 80px;
        resize: none;
    }

    .form-group input:focus,
    .form-group select:focus,
    .form-group textarea:focus {
        border-color: #1685c7;
        box-shadow: 0 0 0 3px rgba(22,133,199,.1);
    }

    /* ---------- STATUS ---------- */

    .claim-id {
        background: #eef8ff;
        padding: 12px 15px;
        border-radius: 8px;
        margin-bottom: 35px;
        color: #0f6da7;
        font-weight: 600;
    }

    .timeline {
        position: relative;
        margin-left: 15px;
    }

    .timeline::before {
        content: "";
        position: absolute;
        left: 16px;
        top: 15px;
        width: 3px;
        height: 80%;
        background: #dceaf4;
    }

    .step {
        display: flex;
        gap: 20px;
        margin-bottom: 35px;
        position: relative;
        opacity: .4;
        transition: .5s;
    }

    .step.active {
        opacity: 1;
    }

    .step.completed {
        opacity: 1;
    }

    .step-icon {
        width: 35px;
        height: 35px;
        background: #e4edf5;
        border-radius: 50%;
        display: flex;
        justify-content: center;
        align-items: center;
        z-index: 2;
        transition: .5s;
    }

    .step.active .step-icon,
    .step.completed .step-icon {
        background: #1685c7;
        color: white;
        box-shadow: 0 0 0 6px rgba(22,133,199,.1);
    }

    .step-info h4 {
        color: #334155;
        margin-bottom: 4px;
    }

    .step-info p {
        font-size: 13px;
        color: #94a3b8;
    }

    .status-badge {
        display: inline-block;
        margin-top: 5px;
        padding: 4px 10px;
        border-radius: 20px;
        font-size: 11px;
        background: #eaf6ff;
        color: #1685c7;
    }

    /* ---------- PROCESS ---------- */

    .process {
        padding: 70px 8%;
        background: #0f4c81;
        color: white;
    }

    .process h2 {
        text-align: center;
        margin-bottom: 45px;
    }

    .process-grid {
        display: grid;
        grid-template-columns: repeat(4, 1fr);
        gap: 30px;
    }

    .process-card {
        text-align: center;
        position: relative;
    }

    .process-number {
        width: 65px;
        height: 65px;
        margin: auto auto 15px;
        border-radius: 50%;
        background: rgba(255,255,255,.12);
        border: 2px solid rgba(255,255,255,.3);
        display: flex;
        align-items: center;
        justify-content: center;
        font-size: 22px;
        font-weight: bold;
        animation: glow 2s infinite alternate;
    }

    .process-card h3 {
        margin-bottom: 8px;
    }

    .process-card p {
        font-size: 13px;
        color: #c9e5f7;
        line-height: 1.6;
    }

    /* ---------- FOOTER ---------- */

    footer {
        text-align: center;
        padding: 25px;
        color: #64748b;
        background: white;
        font-size: 13px;
    }

    /* ---------- TOAST ---------- */

    .toast {
        position: fixed;
        right: 25px;
        bottom: 25px;
        background: #123b5d;
        color: white;
        padding: 15px 20px;
        border-radius: 10px;
        box-shadow: 0 10px 30px rgba(0,0,0,.2);
        transform: translateX(150%);
        transition: .5s;
        z-index: 200;
    }

    .toast.show {
        transform: translateX(0);
    }

    /* ---------- ANIMATIONS ---------- */

    @keyframes slideLeft {
        from {
            opacity: 0;
            transform: translateX(-50px);
        }
        to {
            opacity: 1;
            transform: translateX(0);
        }
    }

    @keyframes fadeUp {
        from {
            opacity: 0;
            transform: translateY(30px);
        }
        to {
            opacity: 1;
            transform: translateY(0);
        }
    }

    @keyframes float {
        0%, 100% {
            transform: translateY(0);
        }
        50% {
            transform: translateY(-15px);
        }
    }

    @keyframes pulse {
        0% {
            transform: scale(.8);
            opacity: 0;
        }
        50% {
            opacity: 1;
        }
        100% {
            transform: scale(1.2);
            opacity: 0;
        }
    }

    @keyframes glow {
        from {
            box-shadow: 0 0 5px rgba(255,255,255,.1);
        }
        to {
            box-shadow: 0 0 25px rgba(255,255,255,.3);
        }
    }

    /* ---------- RESPONSIVE ---------- */

    @media(max-width: 900px) {

        .hero {
            flex-direction: column;
            text-align: center;
            gap: 40px;
        }

        .hero-text h1 {
            font-size: 38px;
        }

        .stats {
            grid-template-columns: repeat(2, 1fr);
        }

        .claim-layout {
            grid-template-columns: 1fr;
        }

        .process-grid {
            grid-template-columns: repeat(2, 1fr);
        }

        nav {
            display: none;
        }
    }

    @media(max-width: 550px) {

        .stats {
            grid-template-columns: 1fr;
        }

        .process-grid {
            grid-template-columns: 1fr;
        }

        .hero-art {
            transform: scale(.8);
        }

        .container {
            width: 92%;
        }
    }
</style>
</head>

<body>

<!-- HEADER -->

<header>
    <div class="logo">
        <div class="logo-icon">🛡️</div>
        InsureFlow
    </div>

    <nav>
        <a href="#home">Home</a>
        <a href="#claims">Claims</a>
        <a href="#process">Process</a>
        <a href="#contact">Support</a>
    </nav>
</header>


<!-- HERO -->

<section class="hero" id="home">

    <div class="hero-text">

        <h1>
            Smart & Simple
            <span>Insurance Claims</span>
        </h1>

        <p>
            Submit your insurance claim, upload your documents,
            track approval status and receive updates — all from
            one simple platform.
        </p>

        <button class="btn" onclick="scrollToClaims()">
            Start a Claim →
        </button>

    </div>

    <div class="hero-art">

        <div class="circle"></div>
        <div class="circle"></div>

        <div class="shield">
            ✓
        </div>

    </div>

</section>


<!-- STATISTICS -->

<section class="stats">

    <div class="stat-card">
        <div class="stat-icon">📋</div>
        <div class="stat-number" data-target="1284">0</div>
        <div class="stat-label">Total Claims</div>
    </div>

    <div class="stat-card">
        <div class="stat-icon">⏳</div>
        <div class="stat-number" data-target="186">0</div>
        <div class="stat-label">Claims Processing</div>
    </div>

    <div class="stat-card">
        <div class="stat-icon">✅</div>
        <div class="stat-number" data-target="967">0</div>
        <div class="stat-label">Approved Claims</div>
    </div>

    <div class="stat-card">
        <div class="stat-icon">💰</div>
        <div class="stat-number" data-target="84">0</div>
        <div class="stat-label">₹ Lakhs Paid</div>
    </div>

</section>


<!-- CLAIM SYSTEM -->

<section class="container" id="claims">

    <div class="section-title">

        <h2>Insurance Claim System</h2>

        <p>
            Submit a new claim or track an existing claim
        </p>

    </div>


    <div class="claim-layout">

        <!-- FORM -->

        <div class="claim-form">

            <h3>📄 Submit New Claim</h3>

            <form id="claimForm">

                <div class="form-group">

                    <label>Policy Number</label>

                    <input
                        type="text"
                        id="policy"
                        placeholder="Example: POL-2026-001"
                        required
                    >

                </div>


                <div class="form-group">

                    <label>Claim Type</label>

                    <select id="claimType" required>

                        <option value="">Select Claim Type</option>
                        <option>Vehicle Accident</option>
                        <option>Health Insurance</option>
                        <option>Property Damage</option>
                        <option>Travel Insurance</option>

                    </select>

                </div>


                <div class="form-group">

                    <label>Incident Date</label>

                    <input
                        type="date"
                        id="incidentDate"
                        required
                    >

                </div>


                <div class="form-group">

                    <label>Estimated Amount</label>

                    <input
                        type="number"
                        id="amount"
                        placeholder="₹ Amount"
                        required
                    >

                </div>


                <div class="form-group">

                    <label>Description</label>

                    <textarea
                        id="description"
                        placeholder="Describe what happened..."
                        required
                    ></textarea>

                </div>


                <button class="btn" type="submit">
                    Submit Claim 🚀
                </button>

            </form>

        </div>


        <!-- STATUS -->

        <div class="claim-status">

            <h3>🔎 Claim Tracking</h3>

            <div class="claim-id">
                Claim ID: <strong id="claimID">CLM-2026-4821</strong>
            </div>


            <div class="timeline">

                <div class="step completed">

                    <div class="step-icon">✓</div>

                    <div class="step-info">
                        <h4>Claim Submitted</h4>
                        <p>Documents received successfully</p>
                        <span class="status-badge">Completed</span>
                    </div>

                </div>


                <div class="step active">

                    <div class="step-icon">🔍</div>

                    <div class="step-info">
                        <h4>Under Review</h4>
                        <p>Our team is verifying your claim</p>
                        <span class="status-badge">Processing</span>
                    </div>

                </div>


                <div class="step">

                    <div class="step-icon">✓</div>

                    <div class="step-info">
                        <h4>Claim Approved</h4>
                        <p>Approval decision will appear here</p>
                    </div>

                </div>


                <div class="step">

                    <div class="step-icon">₹</div>

                    <div class="step-info">
                        <h4>Payment Released</h4>
                        <p>Payment will be transferred</p>
                    </div>

                </div>

            </div>

        </div>

    </div>

</section>


<!-- PROCESS -->

<section class="process" id="process">

    <h2>How Insurance Claims Work</h2>

    <div class="process-grid">

        <div class="process-card">

            <div class="process-number">01</div>

            <h3>Submit</h3>

            <p>
                Submit your claim with policy and incident details.
            </p>

        </div>


        <div class="process-card">

            <div class="process-number">02</div>

            <h3>Verify</h3>

            <p>
                Our claim team verifies documents and incident details.
            </p>

        </div>


        <div class="process-card">

            <div class="process-number">03</div>

            <h3>Approve</h3>

            <p>
                The claim is reviewed and an approval decision is made.
            </p>

        </div>


        <div class="process-card">

            <div class="process-number">04</div>

            <h3>Payment</h3>

            <p>
                Approved claim amounts are transferred to the customer.
            </p>

        </div>

    </div>

</section>


<!-- FOOTER -->

<footer id="contact">

    © 2026 InsureFlow — Insurance Claim Management System

</footer>


<!-- TOAST -->

<div class="toast" id="toast">
    Claim submitted successfully! 🎉
</div>


<script>

    /* ---------- COUNTER ANIMATION ---------- */

    const counters = document.querySelectorAll(".stat-number");

    counters.forEach(counter => {

        const target = Number(counter.dataset.target);

        let current = 0;

        const increment = target / 80;

        const updateCounter = () => {

            current += increment;

            if (current < target) {

                counter.textContent =
                    Math.floor(current).toLocaleString();

                requestAnimationFrame(updateCounter);

            } else {

                counter.textContent =
                    target.toLocaleString();

            }

        };

        updateCounter();

    });


    /* ---------- SCROLL ---------- */

    function scrollToClaims() {

        document.getElementById("claims")
            .scrollIntoView({
                behavior: "smooth"
            });

    }


    /* ---------- CLAIM SUBMISSION ---------- */

    const form = document.getElementById("claimForm");

    form.addEventListener("submit", function(event) {

        event.preventDefault();

        const policy =
            document.getElementById("policy").value;

        const claimType =
            document.getElementById("claimType").value;

        /* Generate random claim ID */

        const randomNumber =
            Math.floor(1000 + Math.random() * 9000);

        const claimID =
            "CLM-2026-" + randomNumber;

        document.getElementById("claimID")
            .textContent = claimID;


        /* Show notification */

        const toast =
            document.getElementById("toast");

        toast.classList.add("show");

        setTimeout(() => {

            toast.classList.remove("show");

        }, 3500);


        /* Reset form */

        form.reset();


        /* Animate claim status */

        animateClaim();

    });


    /* ---------- CLAIM STATUS ANIMATION ---------- */

    function animateClaim() {

        const steps =
            document.querySelectorAll(".step");

        steps.forEach(step => {

            step.classList.remove("active");

        });


        steps[0].classList.add("completed");


        setTimeout(() => {

            steps[1].classList.add("active");

        }, 500);


        setTimeout(() => {

            steps[2].classList.add("active");

        }, 2500);


        setTimeout(() => {

            steps[3].classList.add("active");

        }, 4500);

    }


    /* ---------- SCROLL REVEAL ---------- */

    const cards =
        document.querySelectorAll(".stat-card, .claim-form, .claim-status");

    const observer =
        new IntersectionObserver(entries => {

            entries.forEach(entry => {

                if (entry.isIntersecting) {

                    entry.target.style.animation =
                        "fadeUp .7s ease forwards";

                }

            });

        }, {
            threshold: .2
        });


    cards.forEach(card => observer.observe(card));

</script>

</body>
</html>
