document.addEventListener('DOMContentLoaded', () => {
  const role = document.getElementById('role');
  const idLabel = document.getElementById('idLabel');
  const updateIdLabel = () => {
    if (role && idLabel) idLabel.textContent = role.value === 'STUDENT' ? 'Student ID' : 'Staff ID';
  };
  if (role) { role.addEventListener('change', updateIdLabel); updateIdLabel(); }

  document.querySelectorAll('form[data-confirm]').forEach(form => {
    form.addEventListener('submit', event => {
      if (!window.confirm(form.dataset.confirm)) event.preventDefault();
    });
  });
  document.querySelectorAll('form[data-confirm-payment]').forEach(form => {
    form.addEventListener('submit', event => {
      const amount = form.dataset.amount || 'the displayed amount';
      if (!window.confirm(`Confirm payment of ₱${amount}?`)) event.preventDefault();
    });
  });
  document.querySelectorAll('.print-ticket').forEach(button => {
    button.addEventListener('click', () => window.print());
  });
});
