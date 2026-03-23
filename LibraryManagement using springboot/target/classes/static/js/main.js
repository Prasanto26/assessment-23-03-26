/* ══════════════════════════════════
   LibraryX — main.js
══════════════════════════════════ */

// ── Drawer/Slide Panel ──────────────────────────
function openDrawer(id) {
  document.getElementById(id + '-overlay').classList.add('open');
  document.getElementById(id).classList.add('open');
  document.body.style.overflow = 'hidden';
}

function closeDrawer(id) {
  document.getElementById(id + '-overlay').classList.remove('open');
  document.getElementById(id).classList.remove('open');
  document.body.style.overflow = '';
}

// Close on overlay click
document.addEventListener('DOMContentLoaded', () => {
  document.querySelectorAll('.drawer-overlay').forEach(overlay => {
    overlay.addEventListener('click', () => {
      overlay.classList.remove('open');
      overlay.nextElementSibling?.classList.remove('open');
      document.body.style.overflow = '';
    });
  });
});

// ── Animated Counter ────────────────────────────
function animateCount(el, target) {
  if (!el) return;
  const duration = 900;
  const start = performance.now();
  const from = 0;

  function step(now) {
    const elapsed = now - start;
    const progress = Math.min(elapsed / duration, 1);
    // ease-out
    const eased = 1 - Math.pow(1 - progress, 3);
    el.textContent = Math.round(from + (target - from) * eased).toLocaleString();
    if (progress < 1) requestAnimationFrame(step);
  }
  requestAnimationFrame(step);
}

// Trigger stat counters on page load
document.addEventListener('DOMContentLoaded', () => {
  document.querySelectorAll('[data-count]').forEach(el => {
    animateCount(el, parseInt(el.getAttribute('data-count'), 10) || 0);
  });
});

// ── Confirm delete ───────────────────────────────
function confirmAction(formId, message) {
  if (confirm(message || 'Are you sure?')) {
    document.getElementById(formId).submit();
  }
}

// ── Auto-dismiss alerts after 4s ─────────────────
document.addEventListener('DOMContentLoaded', () => {
  document.querySelectorAll('.alert').forEach(alert => {
    setTimeout(() => {
      alert.style.transition = 'opacity 0.5s';
      alert.style.opacity = '0';
      setTimeout(() => alert.remove(), 500);
    }, 4000);
  });
});
