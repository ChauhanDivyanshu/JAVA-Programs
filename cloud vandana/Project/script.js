function submitForm() {
    const firstName = document.getElementById('firstName').value;
    const lastName = document.getElementById('lastName').value;
    const dob = document.getElementById('dob').value;
    const country = document.getElementById('country').value;
    const gender = Array.from(document.querySelectorAll('input[name="gender"]:checked')).map(g => g.value);
    const profession = document.getElementById('profession').value;
    const email = document.getElementById('email').value;
    const mobile = document.getElementById('mobile').value;
  
    if (
      firstName &&
      lastName &&
      dob &&
      country &&
      gender.length > 0 &&
      profession &&
      email &&
      mobile
    ) {
      const message = `
        First Name: ${firstName}
        Last Name: ${lastName}
        Date of Birth: ${dob}
        Country: ${country}
        Gender: ${gender.join(', ')}
        Profession: ${profession}
        Email: ${email}
        Mobile Number: ${mobile}
      `;
  
      alert('Survey Data:\n\n' + message);
  
      // After displaying the popup, navigate to a new page (replace 'newpage.html' with your desired URL)
      window.location.href = 'newpage.html';
    } else {
      alert('Please fill in all the required fields.');
    }
  }
  
  function resetForm() {
    document.getElementById('surveyForm').reset();
  }
  