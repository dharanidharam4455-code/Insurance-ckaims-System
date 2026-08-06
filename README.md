<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Dharanidharan P | Portfolio</title>
<style>
  :root {
    --bg: #0d1117;
    --card: #161b22;
    --accent: #58a6ff;
    --accent2: #3fb950;
    --text: #e6edf3;
    --muted: #8b949e;
  }
  * { margin:0; padding:0; box-sizing:border-box; }
  body {
    font-family: 'Segoe UI', Tahoma, sans-serif;
    background: var(--bg);
    color: var(--text);
    scroll-behavior: smooth;
  }
  nav {
    position: fixed; top:0; width:100%;
    background: rgba(13,17,23,0.9);
    backdrop-filter: blur(8px);
    display:flex; justify-content:space-between; align-items:center;
    padding: 15px 40px; z-index:1000;
    border-bottom: 1px solid #21262d;
  }
  nav .logo { font-weight:bold; color:var(--accent); font-size:1.2rem; }
  nav ul { display:flex; list-style:none; gap:25px; }
  nav ul li a { color:var(--text); text-decoration:none; font-size:0.95rem; transition:.3s; }
  nav ul li a:hover { color:var(--accent); }

  section { padding: 100px 10% 60px; }

  .hero {
    display:flex; align-items:center; justify-content:space-between;
    flex-wrap: wrap; min-height: 90vh; gap:40px;
  }
  .hero-text h1 { font-size:2.8rem; }
  .hero-text h1 span { color:var(--accent); }
  .hero-text p.role { color:var(--accent2); font-size:1.3rem; margin:10px 0; }
  .hero-text p.desc { color:var(--muted); max-width:500px; line-height:1.6; margin-bottom:25px; }
  .btn {
    display:inline-block; padding:12px 28px; margin-right:10px;
    background:var(--accent); color:#0d1117; border-radius:6px;
    text-decoration:none; font-weight:600; transition:.3s;
  }
  .btn:hover { background:var(--accent2); }
  .btn.outline { background:transparent; border:1px solid var(--accent); color:var(--accent); }

  .hero-img img {
    width: 280px; height: 280px; object-fit:cover;
    border-radius:50%; border:4px solid var(--accent);
    box-shadow: 0 0 40px rgba(88,166,255,0.4);
  }

  h2.section-title {
    font-size:2rem; margin-bottom:35px; text-align:center;
    position:relative;
  }
  h2.section-title::after {
    content:''; display:block; width:60px; height:3px;
    background:var(--accent); margin:10px auto 0;
  }

  .about-text { max-width:800px; margin:0 auto; text-align:center; color:var(--muted); line-height:1.8; font-size:1.05rem; }

  .grid { display:grid; grid-template-columns: repeat(auto-fit, minmax(220px,1fr)); gap:20px; }

  .card {
    background:var(--card); padding:25px; border-radius:12px;
    border:1px solid #21262d; transition:.3s;
  }
  .card:hover { transform:translateY(-5px); border-color:var(--accent); }

  .skill-tag {
    display:inline-block; background:#21262d; color:var(--accent);
    padding:6px 14px; border-radius:20px; margin:5px 5px 0 0; font-size:0.9rem;
  }

  .timeline-item {
    background:var(--card); border-left:3px solid var(--accent);
    padding:20px; border-radius:8px; margin-bottom:20px; position:relative;
  }
  .timeline-item h3 { color:var(--accent); }
  .timeline-item .date { color:var(--muted); font-size:0.85rem; float:right; }
  .timeline-item ul { margin:10px 0 0 20px; color:var(--muted); }
  .timeline-item ul li { margin-bottom:5px; }

  .project-card h3 { color:var(--accent2); margin-bottom:10px; }
  .project-card ul { margin-left:18px; color:var(--muted); }
  .project-card ul li { margin-bottom:6px; }

  .cert-list { list-style:none; }
  .cert-list li {
    background:var(--card); padding:14px 20px; border-radius:8px;
    margin-bottom:10px; border-left:4px solid var(--accent2);
  }

  footer {
    text-align:center; padding:30px; color:var(--muted);
    border-top:1px solid #21262d; margin-top:40px;
  }
  footer a { color:var(--accent); text-decoration:none; }

  .contact-info { display:flex; justify-content:center; gap:30px; flex-wrap:wrap; margin-top:20px; }
  .contact-info a { color:var(--text); text-decoration:none; background:var(--card); padding:12px 20px; border-radius:8px; border:1px solid #21262d; }
  .contact-info a:hover { border-color:var(--accent); color:var(--accent); }

  @media(max-width:768px){
    nav ul { display:none; }
    .hero { flex-direction:column-reverse; text-align:center; }
    .hero-text p.desc { margin:0 auto 25px; }
  }
</style>
</head>
<body>

<nav>
  <div class="logo">Dharanidharan.P</div>
  <ul>
    <li><a href="#about">About</a></li>
    <li><a href="#skills">Skills</a></li>
    <li><a href="#education">Education</a></li>
    <li><a href="#internships">Internships</a></li>
    <li><a href="#projects">Projects</a></li>
    <li><a href="#certifications">Certificates</a></li>
    <li><a href="#contact">Contact</a></li>
  </ul>
</nav>

<!-- HERO -->
<section class="hero" id="home">
  <div class="hero-text">
    <h1>Hi, I'm <span>Dharanidharan P</span></h1>
    <p class="role">Computer Science Engineering Student</p>
    <p class="desc">Motivated CSE student skilled in Java, Python, HTML, CSS, and Data Structures. 
    Hands-on experience in Web Development and Cloud Computing through internships. 
    Passionate about software development, problem-solving, and building practical applications.</p>
    <a href="#projects" class="btn">View Projects</a>
    <a href="#contact" class="btn outline">Contact Me</a>
  </div>
  <div class="hero-img">
    <img src="profile.jpg" alt="Dharanidharan P">
  </div>
</section>

<!-- ABOUT -->
<section id="about">
  <h2 class="section-title">About Me</h2>
  <p class="about-text">
    I'm currently pursuing my B.E. in Computer Science and Engineering at K.S.R. College of Engineering, Tiruchengode, 
    with a CGPA of 7.6. I enjoy learning new technologies, web designing, and building real-world applications. 
    I have completed internships in Web Development and Cloud Computing, gaining practical exposure to responsive 
    design, cloud infrastructure (IaaS/PaaS/SaaS), and application development.
  </p>
</section>

<!-- SKILLS -->
<section id="skills">
  <h2 class="section-title">Core Skills</h2>
  <div class="grid">
    <div class="card">
      <h3>💻 Programming</h3>
      <span class="skill-tag">Java</span><span class="skill-tag">Python</span>
    </div>
    <div class="card">
      <h3>🌐 Web Development</h3>
      <span class="skill-tag">HTML</span><span class="skill-tag">CSS</span>
    </div>
    <div class="card">
      <h3>📊 Data Structures</h3>
      <span class="skill-tag">Arrays</span><span class="skill-tag">Linked List</span>
      <span class="skill-tag">Stack</span><span class="skill-tag">Queue</span>
      <span class="skill-tag">Tree</span>
    </div>
    <div class="card">
      <h3>🎨 UI/UX Designing</h3>
      <span class="skill-tag">Wireframing</span><span class="skill-tag">Responsive Design</span>
    </div>
  </div>
</section>

<!-- EDUCATION -->
<section id="education">
  <h2 class="section-title">Education</h2>

  <div class="timeline-item">
    <span class="date">2023 – Present</span>
    <h3>B.E. Computer Science and Engineering</h3>
    <p>K.S.R. College of Engineering, Tiruchengode</p>
    <p>CGPA: 7.6</p>
  </div>

  <div class="timeline-item">
    <span class="date">2022 – 2023</span>
    <h3>Higher Secondary Certificate</h3>
    <p>Equitas Gurukul Matric HR Sec School, Karur</p>
    <p>Percentage: 78.6%</p>
  </div>

  <div class="timeline-item">
    <span class="date">2020 – 2021</span>
    <h3>Secondary School Leaving Certificate</h3>
    <p>Equitas Gurukul Matric HR Sec School, Karur</p>
    <p>Percentage: 90%</p>
  </div>
</section>

<!-- INTERNSHIPS -->
<section id="internships">
  <h2 class="section-title">Internships</h2>

  <div class="timeline-item">
    <span class="date">July 2024</span>
    <h3>Web Development Intern – Accent Techno Soft, Coimbatore</h3>
    <ul>
      <li>Developed responsive web pages using HTML and CSS</li>
      <li>Applied responsive design for mobile-friendly websites</li>
      <li>Worked on cross-browser compatibility</li>
      <li>Assisted in testing and debugging websites</li>
      <li>Collaborated with designers to implement layouts</li>
    </ul>
  </div>

  <div class="timeline-item">
    <span class="date">June 2025</span>
    <h3>Cloud Computing Intern – Infronix, Coimbatore</h3>
    <ul>
      <li>Worked with IaaS, PaaS and SaaS concepts</li>
      <li>Managed virtual machines, storage and networking resources</li>
      <li>Implemented basic cloud security practices</li>
      <li>Monitored cloud resources and optimized performance</li>
      <li>Worked on cloud-based real-world projects</li>
    </ul>
  </div>
</section>

<!-- PROJECTS -->
<section id="projects">
  <h2 class="section-title">Projects</h2>
  <div class="grid">
    <div class="card project-card">
      <h3>🪪 Student Database for Identity Generation</h3>
      <ul>
        <li>Developed a Java application for student identity card generation</li>
        <li>Stored student information using MySQL</li>
        <li>Implemented automatic ID card generation</li>
      </ul>
    </div>
    <div class="card project-card">
      <h3>🛡️ Insurance Application</h3>
      <ul>
        <li>Viewing insurance policy details</li>
        <li>Applying for insurance and verification</li>
      </ul>
    </div>
  </div>
</section>

<!-- CERTIFICATIONS -->
<section id="certifications">
  <h2 class="section-title">Certifications</h2>
  <ul class="cert-list">
    <li>🏅 NPTEL – Sustainable Happiness</li>
    <li>🏅 MATLAB – Regression with Deep Learning</li>
    <li>🏅 MATLAB – Onramp</li>
    <li>🏅 UiPath – Diploma of Completion</li>
    <li>🏅 NPTEL – Cloud Computing</li>
  </ul>
</section>

<!-- CONTACT -->
<section id="contact">
  <h2 class="section-title">Get In Touch</h2>
  <div class="contact-info">
    <a href="mailto:dharanidharam4455@gmail.com">📧 dharanidharam4455@gmail.com</a>
    <a href="tel:9500671825">📱 9500671825</a>
    <a href="https://linkedin.com/in/dharani-dharan-94a0a6292" target="_blank">🔗 LinkedIn</a>
  </div>
</section>

<footer>
  <p>© 2025 Dharanidharan P | Built with ❤️ | Vengamedu, Karur, Tamil Nadu</p>
</footer>

</body>
</html>
