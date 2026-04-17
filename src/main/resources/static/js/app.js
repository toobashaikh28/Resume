let resumeData = {
    personal: {
        fullName: '',
        jobTitle: '',
        email: '',
        phone: '',
        location: ''
    },
    summary: '',
    experiences: [],
    educations: [],
    skills: []
};

// Initialize
document.addEventListener('DOMContentLoaded', () => {
    loadTemplate();
    attachEventListeners();
});

function attachEventListeners() {
    const inputs = ['fullName', 'jobTitle', 'email', 'phone', 'location', 'summary'];
    inputs.forEach(id => {
        document.getElementById(id).addEventListener('input', () => {
            updateResumeData();
            refreshPreview();
        });
    });
}

function updateResumeData() {
    resumeData.personal.fullName = document.getElementById('fullName').value;
    resumeData.personal.jobTitle = document.getElementById('jobTitle').value;
    resumeData.personal.email = document.getElementById('email').value;
    resumeData.personal.phone = document.getElementById('phone').value;
    resumeData.personal.location = document.getElementById('location').value;
    resumeData.summary = document.getElementById('summary').value;
}

function addExperience() {
    const title = prompt('Job Title:');
    if (!title) return;
    const organization = prompt('Company/Organization:');
    if (!organization) return;
    const description = prompt('Description:');
    
    resumeData.experiences.push({ title, organization, description });
    renderExperiences();
    refreshPreview();
}

function addEducation() {
    const degree = prompt('Degree:');
    if (!degree) return;
    const institution = prompt('Institution:');
    if (!institution) return;
    const year = prompt('Year:');
    
    resumeData.educations.push({ degree, institution, year });
    renderEducations();
    refreshPreview();
}

function addSkill() {
    const skill = document.getElementById('newSkill').value.trim();
    if (skill && !resumeData.skills.includes(skill)) {
        resumeData.skills.push(skill);
        renderSkills();
        refreshPreview();
        document.getElementById('newSkill').value = '';
    }
}

function removeExperience(index) {
    resumeData.experiences.splice(index, 1);
    renderExperiences();
    refreshPreview();
}

function removeEducation(index) {
    resumeData.educations.splice(index, 1);
    renderEducations();
    refreshPreview();
}

function removeSkill(index) {
    resumeData.skills.splice(index, 1);
    renderSkills();
    refreshPreview();
}

function renderExperiences() {
    const container = document.getElementById('experienceList');
    container.innerHTML = resumeData.experiences.map((exp, idx) => `
        <div class="experience-item">
            <button class="remove-btn" onclick="removeExperience(${idx})">×</button>
            <strong>${escapeHtml(exp.title)}</strong><br>
            ${escapeHtml(exp.organization)}<br>
            <small>${escapeHtml(exp.description)}</small>
        </div>
    `).join('');
}

function renderEducations() {
    const container = document.getElementById('educationList');
    container.innerHTML = resumeData.educations.map((edu, idx) => `
        <div class="education-item">
            <button class="remove-btn" onclick="removeEducation(${idx})">×</button>
            <strong>${escapeHtml(edu.degree)}</strong><br>
            ${escapeHtml(edu.institution)}<br>
            <small>${escapeHtml(edu.year || '')}</small>
        </div>
    `).join('');
}

function renderSkills() {
    const container = document.getElementById('skillsList');
    container.innerHTML = resumeData.skills.map((skill, idx) => `
        <span class="skill-tag">
            ${escapeHtml(skill)}
            <button onclick="removeSkill(${idx})">×</button>
        </span>
    `).join('');
}

function refreshPreview() {
    updateResumeData();
    const preview = document.getElementById('resumePreview');
    
    const skillsHtml = resumeData.skills.map(skill => 
        `<span style="display:inline-block; background:#667eea; color:white; padding:0.2rem 0.7rem; border-radius:20px; margin:0.2rem; font-size:0.8rem;">${escapeHtml(skill)}</span>`
    ).join('');
    
    preview.innerHTML = `
        <div style="font-family: 'Inter', sans-serif;">
            <h1 style="font-size:2rem; margin-bottom:0.2rem;">${escapeHtml(resumeData.personal.fullName)}</h1>
            <h3 style="color:#667eea; margin-bottom:0.5rem;">${escapeHtml(resumeData.personal.jobTitle)}</h3>
            <div style="display:flex; gap:1rem; flex-wrap:wrap; margin-bottom:1.5rem; font-size:0.85rem; color:#666;">
                <span>📧 ${escapeHtml(resumeData.personal.email)}</span>
                <span>📞 ${escapeHtml(resumeData.personal.phone)}</span>
                <span>📍 ${escapeHtml(resumeData.personal.location)}</span>
            </div>
            
            <div style="margin-bottom:1.5rem;">
                <h4 style="color:#667eea; margin-bottom:0.5rem;">Professional Summary</h4>
                <p>${escapeHtml(resumeData.summary)}</p>
            </div>
            
            <div style="margin-bottom:1.5rem;">
                <h4 style="color:#667eea; margin-bottom:0.5rem;">Work Experience</h4>
                ${resumeData.experiences.map(exp => `
                    <div style="margin-bottom:1rem;">
                        <strong>${escapeHtml(exp.title)}</strong> - ${escapeHtml(exp.organization)}<br>
                        <small>${escapeHtml(exp.description)}</small>
                    </div>
                `).join('')}
            </div>
            
            <div style="margin-bottom:1.5rem;">
                <h4 style="color:#667eea; margin-bottom:0.5rem;">Education</h4>
                ${resumeData.educations.map(edu => `
                    <div style="margin-bottom:0.5rem;">
                        <strong>${escapeHtml(edu.degree)}</strong><br>
                        ${escapeHtml(edu.institution)} ${edu.year ? `(${escapeHtml(edu.year)})` : ''}
                    </div>
                `).join('')}
            </div>
            
            <div>
                <h4 style="color:#667eea; margin-bottom:0.5rem;">Skills</h4>
                <div>${skillsHtml || 'No skills added'}</div>
            </div>
        </div>
    `;
}

function loadTemplate() {
    fetch('/api/resume/template')
        .then(res => res.json())
        .then(data => {
            resumeData = data;
            document.getElementById('fullName').value = data.personal.fullName;
            document.getElementById('jobTitle').value = data.personal.jobTitle;
            document.getElementById('email').value = data.personal.email;
            document.getElementById('phone').value = data.personal.phone;
            document.getElementById('location').value = data.personal.location;
            document.getElementById('summary').value = data.summary;
            renderExperiences();
            renderEducations();
            renderSkills();
            refreshPreview();
        });
}

function downloadPDF() {
    updateResumeData();
    
    fetch('/api/resume/generate-pdf', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json',
        },
        body: JSON.stringify(resumeData)
    })
    .then(response => response.blob())
    .then(blob => {
        const url = window.URL.createObjectURL(blob);
        const a = document.createElement('a');
        a.href = url;
        a.download = 'resume.pdf';
        document.body.appendChild(a);
        a.click();
        document.body.removeChild(a);
        window.URL.revokeObjectURL(url);
    })
    .catch(error => {
        console.error('Error:', error);
        alert('Failed to generate PDF. Please try again.');
    });
}

function escapeHtml(str) {
    if (!str) return '';
    return str.replace(/[&<>]/g, function(m) {
        if (m === '&') return '&amp;';
        if (m === '<') return '&lt;';
        if (m === '>') return '&gt;';
        return m;
    });
}