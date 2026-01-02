// Real-time form validation for registration form
(function () {
  const form = document.getElementById("regForm");
  if (!form) return;

  const nameInput = document.getElementById("name");
  const emailInput = document.getElementById("email");
  const yearInput = document.getElementById("year");

  function showError(el, msg) {
    const container = el.parentElement;
    let err = container.querySelector(".field-error");
    if (!err) {
      err = document.createElement("div");
      err.className = "field-error";
      container.appendChild(err);
    }
    err.textContent = msg;
    el.classList.add("invalid");
  }

  function clearError(el) {
    const container = el.parentElement;
    const err = container.querySelector(".field-error");
    if (err) err.textContent = "";
    el.classList.remove("invalid");
  }

  function validateName() {
    const v = nameInput.value.trim();
    if (!v) return "Name is required.";
    if (v.length < 2) return "Minimum 2 characters.";
    if (v.length > 100) return "Maximum 100 characters.";
    return "";
  }

  function validateEmail() {
    const v = emailInput.value.trim();
    if (!v) return "Email is required.";
    if (v.length > 100) return "Maximum 100 characters.";
    const re = /^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$/;
    if (!re.test(v)) return "Invalid email format.";
    return "";
  }

  function validateYear() {
    const v = parseInt(yearInput.value, 10);
    if (isNaN(v)) return "Please select a year.";
    if (v < 1 || v > 4) return "Year must be between 1 and 4.";
    return "";
  }

  nameInput.addEventListener("input", function () {
    const msg = validateName();
    msg ? showError(nameInput, msg) : clearError(nameInput);
  });

  emailInput.addEventListener("input", function () {
    const msg = validateEmail();
    msg ? showError(emailInput, msg) : clearError(emailInput);
  });

  yearInput.addEventListener("change", function () {
    const msg = validateYear();
    msg ? showError(yearInput, msg) : clearError(yearInput);
  });

  form.addEventListener("submit", function (e) {
    const nameErr = validateName();
    const emailErr = validateEmail();
    const yearErr = validateYear();

    if (nameErr) showError(nameInput, nameErr);
    else clearError(nameInput);
    if (emailErr) showError(emailInput, emailErr);
    else clearError(emailInput);
    if (yearErr) showError(yearInput, yearErr);
    else clearError(yearInput);

    if (nameErr || emailErr || yearErr) {
      e.preventDefault();
    }
  });
})();
