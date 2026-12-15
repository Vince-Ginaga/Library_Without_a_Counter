document.addEventListener("DOMContentLoaded", () => {
    const roleSelect = document.getElementById("role");
    const idLabel = document.getElementById("idLabel");

    if (!roleSelect || !idLabel) {
        return;
    }

    const updateIdLabel = () => {
        idLabel.textContent = roleSelect.value === "STUDENT"
            ? "Student ID"
            : "Staff ID";
    };

    roleSelect.addEventListener("change", updateIdLabel);
    updateIdLabel();
});
