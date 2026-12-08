
const form = document.querySelector("#request-form");
const message = document.querySelector("#form-message");

form.addEventListener("submit", (event) => {
  event.preventDefault();

  if (!form.checkValidity()) {
    form.reportValidity();
    return;
  }

  const data = new FormData(form);

  message.textContent =
    `Demo request received: ${data.get("title")}`;

  form.reset();
});
