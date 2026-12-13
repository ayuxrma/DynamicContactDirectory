const STORAGE_KEY = "dynamic_contact_directory";

let contacts = JSON.parse(localStorage.getItem(STORAGE_KEY)) || [];
let activeCategory = "All";

const contactForm = document.getElementById("contactForm");
const nameInput = document.getElementById("name");
const phoneInput = document.getElementById("phone");
const categoryInput = document.getElementById("category");
const messageEl = document.getElementById("message");
const searchInput = document.getElementById("searchInput");
const sortSelect = document.getElementById("sortSelect");
const tableBody = document.getElementById("contactTableBody");
const emptyState = document.getElementById("emptyState");
const contactCount = document.getElementById("contactCount");
const categoryTabs = document.getElementById("categoryTabs");

function saveContacts() {
  localStorage.setItem(STORAGE_KEY, JSON.stringify(contacts));
}

function getNextId() {
  if (contacts.length === 0) return 1;
  return Math.max(...contacts.map((c) => c.id)) + 1;
}

function showMessage(text, type) {
  messageEl.textContent = text;
  messageEl.className = `message ${type}`;
}

function getInitials(name) {
  const parts = name.trim().split(/\s+/);
  if (parts.length === 1) return parts[0].charAt(0).toUpperCase();
  return (parts[0].charAt(0) + parts[parts.length - 1].charAt(0)).toUpperCase();
}

function getBadgeClass(category) {
  switch (category.toLowerCase()) {
    case "family":
      return "badge badge-family";
    case "college":
      return "badge badge-college";
    case "work":
      return "badge badge-work";
    default:
      return "badge badge-general";
  }
}

function renderContacts() {
  const query = searchInput.value.trim().toLowerCase();
  const sortOrder = sortSelect.value;

  let filtered = contacts.filter((c) => {
    const matchesCategory =
      activeCategory === "All" ||
      c.category.toLowerCase() === activeCategory.toLowerCase();
    const matchesQuery =
      c.name.toLowerCase().includes(query) ||
      c.phone.toLowerCase().includes(query) ||
      c.category.toLowerCase().includes(query);
    return matchesCategory && matchesQuery;
  });

  if (sortOrder === "asc") {
    filtered.sort((a, b) => a.name.localeCompare(b.name));
  } else if (sortOrder === "desc") {
    filtered.sort((a, b) => b.name.localeCompare(a.name));
  }

  contactCount.textContent = filtered.length;
  tableBody.innerHTML = "";

  if (filtered.length === 0) {
    emptyState.style.display = "block";
    return;
  }

  emptyState.style.display = "none";

  filtered.forEach((contact) => {
    const row = document.createElement("tr");
    row.innerHTML = `
      <td class="id-cell">#${contact.id}</td>
      <td>
        <div class="contact-cell">
          <span class="avatar">${escapeHtml(getInitials(contact.name))}</span>
          <span>${escapeHtml(contact.name)}</span>
        </div>
      </td>
      <td class="phone-cell">${escapeHtml(contact.phone)}</td>
      <td><span class="${getBadgeClass(contact.category)}">${escapeHtml(contact.category)}</span></td>
      <td class="text-right">
        <button class="delete-btn" onclick="deleteContact(${contact.id})">Delete</button>
      </td>
    `;
    tableBody.appendChild(row);
  });
}

function escapeHtml(text) {
  const div = document.createElement("div");
  div.textContent = text;
  return div.innerHTML;
}

contactForm.addEventListener("submit", (e) => {
  e.preventDefault();

  const name = nameInput.value.trim();
  const phone = phoneInput.value.trim();
  const category = categoryInput.value;

  if (!name || !phone) {
    showMessage("Please enter both name and phone number.", "error");
    return;
  }

  const duplicate = contacts.some(
    (c) => c.phone.toLowerCase() === phone.toLowerCase()
  );
  if (duplicate) {
    showMessage("This phone number already exists in your directory.", "error");
    return;
  }

  contacts.push({
    id: getNextId(),
    name,
    phone,
    category,
  });

  saveContacts();
  contactForm.reset();
  showMessage("Contact added successfully.", "success");
  renderContacts();
});

function deleteContact(id) {
  contacts = contacts.filter((c) => c.id !== id);
  saveContacts();
  renderContacts();
}

categoryTabs.addEventListener("click", (e) => {
  const btn = e.target.closest(".tab");
  if (!btn) return;

  document.querySelectorAll(".tab").forEach((t) => t.classList.remove("active"));
  btn.classList.add("active");
  activeCategory = btn.dataset.category;
  renderContacts();
});

searchInput.addEventListener("input", renderContacts);
sortSelect.addEventListener("change", renderContacts);

renderContacts();