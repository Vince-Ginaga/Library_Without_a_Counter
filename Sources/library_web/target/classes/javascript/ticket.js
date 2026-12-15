document.addEventListener("DOMContentLoaded", () => {
    const printButton = document.querySelector(".print-ticket");

    if (!printButton) {
        return;
    }

    printButton.addEventListener("click", () => {
        window.print();
    });
});
