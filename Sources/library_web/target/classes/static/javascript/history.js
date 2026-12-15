document.addEventListener("DOMContentLoaded", () => {
    const returnForms = document.querySelectorAll("form[data-confirm]");
    const paymentForms = document.querySelectorAll("form[data-confirm-payment]");

    returnForms.forEach((form) => {
        form.addEventListener("submit", (event) => {
            const message = form.dataset.confirm;

            if (message && !window.confirm(message)) {
                event.preventDefault();
            }
        });
    });

    paymentForms.forEach((form) => {
        form.addEventListener("submit", (event) => {
            const amount = form.dataset.amount || "the displayed amount";
            const message = `Confirm payment of ₱${amount}?`;

            if (!window.confirm(message)) {
                event.preventDefault();
            }
        });
    });
});
