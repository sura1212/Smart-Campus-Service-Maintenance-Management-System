
const API_BASE = "http://localhost:8080/api";

const state = {
  users: [],
  departments: [],
  assets: [],
  requests: [],
  updates: [],
  role: "ADMIN"
};

const $ = (id) => document.getElementById(id);

async function api(path, options = {}) {
  const response = await fetch(`${API_BASE}${path}`, {
    ...options,
    headers: {
      "Content-Type": "application/json",
      ...(options.headers || {})
    }
  });

  if (!response.ok) {
    let message = `Request failed (${response.status})`;

    try {
      const body = await response.json();
      message = body.message || body.error || message;
    } catch {}

    throw new Error(message);
  }

  if (response.status === 204) return null;

  const text = await response.text();
  return text ? JSON.parse(text) : null;
}

const asArray = value =>
  Array.isArray(value) ? value : (value?.content || value?.data || []);

const esc = value =>
  String(value ?? "").replace(/[&<>"']/g, c => ({
    "&": "&amp;",
    "<": "&lt;",
    ">": "&gt;",
    '"': "&quot;",
    "'": "&#39;"
  }[c]));

const titleCase = value =>
  String(value || "")
    .replaceAll("_", " ")
    .toLowerCase()
    .replace(/\b\w/g, c => c.toUpperCase());

const dateText = value =>
  value ? new Date(value).toLocaleDateString() : "—";

const userName = id =>
  state.users.find(u =>
    Number(u.userId ?? u.id) === Number(id)
  )?.name || `User #${id ?? "—"}`;

const assetName = id =>
  state.assets.find(a =>
    Number(a.assetId ?? a.id) === Number(id)
  )?.assetName || `Asset #${id ?? "—"}`;

const deptName = id =>
  state.departments.find(d =>
    Number(d.departmentId ?? d.id) === Number(id)
  )?.departmentName || `Department #${id ?? "—"}`;

const idOf = obj =>
  obj?.requestId ??
  obj?.assetId ??
  obj?.userId ??
  obj?.departmentId ??
  obj?.updateId ??
  obj?.id;

function toast(message) {
  const el = $("toast");

  el.textContent = message;
  el.classList.add("show");

  clearTimeout(toast.timer);

  toast.timer = setTimeout(
    () => el.classList.remove("show"),
    2800
  );
}

function setApiState(ok, message = "") {
  const el = $("apiIndicator");

  el.textContent = ok
    ? "● API connected"
    : "● API unavailable";

  el.classList.toggle("connected", ok);

  if (message) el.title = message;
}

async function loadAll() {
  try {
    const [users, departments, assets, requests, updates] =
      await Promise.all([
        api("/users"),
        api("/departments"),
        api("/assets"),
        api("/requests"),
        api("/maintenance-updates")
      ]);

    state.users = asArray(users);
    state.departments = asArray(departments);
    state.assets = asArray(assets);
    state.requests = asArray(requests);
    state.updates = asArray(updates);

    setApiState(true);
    renderAll();

  } catch (error) {
    setApiState(false, error.message);
    toast(`Could not load API data: ${error.message}`);
    renderAll();
  }
}

function renderAll() {
  renderDashboard();
  renderRequests();
  renderAssets();
  renderUsers();
  renderDepartments();
  renderUpdates();
  updateRequestOptions();
}

function renderDashboard() {
  $("totalUsers").textContent = state.users.length;

  $("totalAssets").textContent =
    state.assets.filter(a =>
      (a.assetStatus || "").toUpperCase() === "ACTIVE"
    ).length;

  $("pendingRequests").textContent =
    state.requests.filter(r =>
      !["RESOLVED", "CLOSED"].includes(
        (r.status || "").toUpperCase()
      )
    ).length;

  $("resolvedRequests").textContent =
    state.requests.filter(r =>
      ["RESOLVED", "CLOSED"].includes(
        (r.status || "").toUpperCase()
      )
    ).length;

  $("requestNavCount").textContent = state.requests.length;

  const recent = [...state.requests]
    .sort((a, b) =>
      new Date(b.createdAt || 0) -
      new Date(a.createdAt || 0)
    )
    .slice(0, 5);

  $("recentRequestsBody").innerHTML = recent.length
    ? recent.map(r => `
      <tr>
        <td>
          <span class="request-id">#${esc(idOf(r))}</span>
        </td>
        <td>
          <span class="issue-title">${esc(r.title)}</span>
          <span class="sub-cell">${esc(assetName(r.assetId))}</span>
        </td>
        <td>${priorityBadge(r.priority)}</td>
        <td>${statusBadge(r.status)}</td>
      </tr>
    `).join("")
    : `
      <tr>
        <td colspan="4" class="empty-cell">
          No service requests found.
        </td>
      </tr>
    `;
}

function statusBadge(status) {
  const key = String(status || "OPEN").toLowerCase();

  return `
    <span class="status status-${esc(key)}">
      ${esc(titleCase(status || "OPEN"))}
    </span>
  `;
}

function priorityBadge(priority) {
  const key = String(priority || "LOW").toLowerCase();

  return `
    <span class="priority priority-${esc(key)}">
      ${esc(titleCase(priority || "LOW"))}
    </span>
  `;
}

function renderRequests() {
  const q = ($("requestSearch")?.value || "").toLowerCase();
  const status = $("statusFilter")?.value || "";
  const priority = $("priorityFilter")?.value || "";

  const rows = state.requests.filter(r =>
    (!status || r.status === status) &&
    (!priority || r.priority === priority) &&
    (
      `${r.title} ${r.description} ${r.requestId} ${assetName(r.assetId)}`
    ).toLowerCase().includes(q)
  );

  $("requestsBody").innerHTML = rows.length
    ? rows.map(r => `
      <tr>
        <td>
          <span class="request-id">#${esc(idOf(r))}</span>
        </td>
        <td>
          <span class="issue-title">${esc(r.title)}</span>
          <span class="sub-cell">${esc(assetName(r.assetId))}</span>
        </td>
        <td>${esc(userName(r.userId))}</td>
        <td>${priorityBadge(r.priority)}</td>
        <td>${statusBadge(r.status)}</td>
        <td>${dateText(r.createdAt)}</td>
        <td>${requestActions(r)}</td>
      </tr>
    `).join("")
    : `
      <tr>
        <td colspan="7" class="empty-cell">
          No matching requests.
        </td>
      </tr>
    `;
}

function requestActions(r) {
  const id = idOf(r);

  let buttons = `
    <button class="action-btn"
      data-action="history"
      data-id="${esc(id)}">
      History
    </button>
  `;

  if (state.role === "ADMIN") {
    buttons += `
      <button class="action-btn"
        data-action="assign"
        data-id="${esc(id)}">
        Assign
      </button>
    `;
  }

  if (
    state.role === "ADMIN" ||
    state.role === "TECHNICIAN"
  ) {
    buttons += `
      <button class="action-btn"
        data-action="status"
        data-id="${esc(id)}">
        Update
      </button>
    `;
  }

  if (state.role === "ADMIN") {
    buttons += `
      <button class="action-btn action-danger"
        data-action="delete-request"
        data-id="${esc(id)}">
        Delete
      </button>
    `;
  }

  return buttons;
}

function renderAssets() {
  const q = ($("assetSearch")?.value || "").toLowerCase();
  const status = $("assetStatusFilter")?.value || "";

  const rows = state.assets.filter(a =>
    (!status || a.assetStatus === status) &&
    `${a.assetName} ${a.assetCode} ${a.assetType} ${a.location}`
      .toLowerCase()
      .includes(q)
  );

  $("assetsBody").innerHTML = rows.length
    ? rows.map(a => `
      <tr>
        <td><span class="issue-title">${esc(a.assetName)}</span></td>
        <td>${esc(a.assetCode)}</td>
        <td>${esc(titleCase(a.assetType))}</td>
        <td>${esc(deptName(a.departmentId))}</td>
        <td>${esc(a.location)}</td>
        <td>${statusBadge(a.assetStatus)}</td>
        <td>
          ${
            state.role === "ADMIN"
              ? `
                <button class="action-btn"
                  data-action="edit-asset"
                  data-id="${esc(idOf(a))}">
                  Edit
                </button>
                <button class="action-btn action-danger"
                  data-action="delete-asset"
                  data-id="${esc(idOf(a))}">
                  Delete
                </button>
              `
              : "—"
          }
        </td>
      </tr>
    `).join("")
    : `
      <tr>
        <td colspan="7" class="empty-cell">No assets found.</td>
      </tr>
    `;
}

function renderUsers() {
  const q = ($("userSearch")?.value || "").toLowerCase();
  const role = $("userRoleFilter")?.value || "";

  const rows = state.users.filter(u =>
    (!role || u.role === role) &&
    `${u.name} ${u.email} ${u.phone}`
      .toLowerCase()
      .includes(q)
  );

  $("usersBody").innerHTML = rows.length
    ? rows.map(u => `
      <tr>
        <td><span class="issue-title">${esc(u.name)}</span></td>
        <td>${esc(u.email)}</td>
        <td>${esc(u.phone)}</td>
        <td>${statusBadge(u.role)}</td>
        <td>${esc(u.departmentId ?? "—")}</td>
        <td>
          ${
            state.role === "ADMIN"
              ? `
                <button class="action-btn"
                  data-action="edit-user"
                  data-id="${esc(idOf(u))}">
                  Edit
                </button>
                <button class="action-btn action-danger"
                  data-action="delete-user"
                  data-id="${esc(idOf(u))}">
                  Delete
                </button>
              `
              : "—"
          }
        </td>
      </tr>
    `).join("")
    : `
      <tr>
        <td colspan="6" class="empty-cell">No users found.</td>
      </tr>
    `;
}

function renderDepartments() {
  $("departmentsBody").innerHTML = state.departments.length
    ? state.departments.map(d => `
      <tr>
        <td>
          <span class="issue-title">${esc(d.departmentName)}</span>
        </td>
        <td>${esc(d.building)}</td>
        <td>${esc(d.floor)}</td>
        <td>
          ${
            state.role === "ADMIN"
              ? `
                <button class="action-btn"
                  data-action="edit-department"
                  data-id="${esc(idOf(d))}">
                  Edit
                </button>
                <button class="action-btn action-danger"
                  data-action="delete-department"
                  data-id="${esc(idOf(d))}">
                  Delete
                </button>
              `
              : "—"
          }
        </td>
      </tr>
    `).join("")
    : `
      <tr>
        <td colspan="4" class="empty-cell">
          No departments found.
        </td>
      </tr>
    `;
}

function renderUpdates() {
  $("updatesBody").innerHTML = state.updates.length
    ? [...state.updates]
        .sort((a, b) =>
          new Date(b.updatedAt || 0) -
          new Date(a.updatedAt || 0)
        )
        .map(u => `
          <tr>
            <td>
              <span class="request-id">#${esc(idOf(u))}</span>
            </td>
            <td>#${esc(u.requestId)}</td>
            <td>${esc(userName(u.technicianId))}</td>
            <td style="white-space:normal;min-width:230px">
              ${esc(u.updateDescription)}
            </td>
            <td>${statusBadge(u.updatedStatus)}</td>
            <td>${dateText(u.updatedAt)}</td>
          </tr>
        `).join("")
    : `
      <tr>
        <td colspan="6" class="empty-cell">
          No maintenance updates found.
        </td>
      </tr>
    `;
}

function updateRequestOptions() {
  const users = state.users.filter(u =>
    ["STUDENT", "FACULTY", "ADMIN"].includes(u.role)
  );

  $("requestUserSelect").innerHTML =
    `<option value="">Select user</option>` +
    users.map(u => `
      <option value="${esc(idOf(u))}">
        ${esc(u.name)} (${esc(u.role)})
      </option>
    `).join("");

  const assets = state.assets.filter(a =>
    a.assetStatus === "ACTIVE"
  );

  $("requestAssetSelect").innerHTML =
    `<option value="">Select an active asset</option>` +
    assets.map(a => `
      <option value="${esc(idOf(a))}">
        ${esc(a.assetName)} — ${esc(a.assetCode)}
      </option>
    `).join("");
}

function showPage(page) {
  document.querySelectorAll(".page-view").forEach(p =>
    p.classList.toggle("active", p.id === `page-${page}`)
  );

  document.querySelectorAll(".nav-link").forEach(b =>
    b.classList.toggle("active", b.dataset.page === page)
  );

  $("breadcrumbTitle").textContent = ({
    dashboard: "Overview",
    requests: "Service requests",
    assets: "Assets",
    users: "Users & technicians",
    departments: "Departments",
    updates: "Maintenance history"
  })[page] || "Overview";

  $("sidebar").classList.remove("open");
}

function openRequestModal() {
  $("formError").textContent = "";
  $("requestForm").reset();
  updateRequestOptions();
  $("modalBackdrop").classList.add("show");
}

function closeRequestModal() {
  $("modalBackdrop").classList.remove("show");
}

function findById(collection, id) {
  return collection.find(x => String(idOf(x)) === String(id));
}

async function createSimpleResource(type) {
  const definitions = {
    asset: {
      title: "Register asset",
      path: "/assets",
      fields: [
        ["assetName", "Asset name"],
        ["assetCode", "Asset code"],
        ["assetType", "Asset type (e.g. COMPUTER)"],
        ["departmentId", "Department ID"],
        ["location", "Location"],
        ["purchaseDate", "Purchase date (YYYY-MM-DD)"],
        ["assetStatus", "Status (ACTIVE/INACTIVE)"]
      ]
    },

    user: {
      title: "Add user",
      path: "/users",
      fields: [
        ["name", "Full name"],
        ["email", "Email"],
        ["password", "Temporary password"],
        ["phone", "Phone"],
        ["role", "Role (STUDENT/FACULTY/TECHNICIAN/ADMIN)"],
        ["departmentId", "Department ID"]
      ]
    },

    department: {
      title: "Add department",
      path: "/departments",
      fields: [
        ["departmentName", "Department name"],
        ["building", "Building"],
        ["floor", "Floor number"]
      ]
    }
  };

  const def = definitions[type];
  const payload = {};

  for (const [key, label] of def.fields) {
    const value = prompt(`${label}:`);

    if (value === null) return;

    if (value.trim() === "") {
      toast(`${label} is required`);
      return;
    }

    payload[key] = ["departmentId", "floor"].includes(key)
      ? Number(value)
      : value.trim();
  }

  try {
    await api(def.path, {
      method: "POST",
      body: JSON.stringify(payload)
    });

    toast(`${def.title} successful`);
    await loadAll();

  } catch (e) {
    toast(e.message);
  }
}

async function editResource(type, id) {
  const config = {
    asset: {
      items: state.assets,
      path: "/assets",
      fields: [
        "assetName",
        "assetCode",
        "assetType",
        "departmentId",
        "location",
        "purchaseDate",
        "assetStatus"
      ]
    },

    user: {
      items: state.users,
      path: "/users",
      fields: [
        "name",
        "email",
        "phone",
        "role",
        "departmentId"
      ]
    },

    department: {
      items: state.departments,
      path: "/departments",
      fields: [
        "departmentName",
        "building",
        "floor"
      ]
    }
  }[type];

  const item = findById(config.items, id);

  if (!item) return;

  const payload = {};

  for (const key of config.fields) {
    const value = prompt(
      `${key} (current: ${item[key] ?? ""})`,
      item[key] ?? ""
    );

    if (value === null) return;

    if (value.trim() === "") {
      toast(`${key} cannot be empty`);
      return;
    }

    payload[key] = ["departmentId", "floor"].includes(key)
      ? Number(value)
      : value;
  }

  try {
    await api(`${config.path}/${id}`, {
      method: "PUT",
      body: JSON.stringify(payload)
    });

    toast("Record updated");
    await loadAll();

  } catch (e) {
    toast(e.message);
  }
}

async function deleteResource(path, id, label) {
  if (!confirm(
    `Delete ${label} #${id}? This action cannot be undone.`
  )) return;

  try {
    await api(`${path}/${id}`, {
      method: "DELETE"
    });

    toast(`${label} deleted`);
    await loadAll();

  } catch (e) {
    toast(e.message);
  }
}

async function assignTechnician(id) {
  const techs = state.users.filter(u =>
    u.role === "TECHNICIAN"
  );

  if (!techs.length) {
    toast("No technician users are available.");
    return;
  }

  const choice = prompt(
    "Enter technician ID:\n" +
    techs.map(t => `${idOf(t)} — ${t.name}`).join("\n")
  );

  if (choice === null) return;

  if (!techs.some(t => String(idOf(t)) === choice.trim())) {
    toast("Select a valid technician ID.");
    return;
  }

  try {
    await api(
      `/requests/${id}/assign/${choice.trim()}`,
      { method: "PUT" }
    );

    toast("Technician assigned");
    await loadAll();

  } catch (e) {
    toast(e.message);
  }
}

async function updateRequestStatus(id) {
  const options = [
    "OPEN",
    "ASSIGNED",
    "IN_PROGRESS",
    "RESOLVED",
    "CLOSED"
  ];

  const status = prompt(
    `Enter new status:\n${options.join(" / ")}`,
    "IN_PROGRESS"
  );

  if (status === null) return;

  const value = status.trim().toUpperCase();

  if (!options.includes(value)) {
    toast("Invalid status");
    return;
  }

  try {
    await api(`/requests/${id}/status/${value}`, {
      method: "PUT"
    });

    if (state.role === "TECHNICIAN") {
      const note = prompt("Add a short work note (optional):");

      if (note && note.trim()) {
        const technicianId = prompt(
          "Enter your technician user ID:"
        );

        if (technicianId) {
          await api("/maintenance-updates", {
            method: "POST",
            body: JSON.stringify({
              requestId: Number(id),
              technicianId: Number(technicianId),
              updateDescription: note.trim(),
              updatedStatus: value
            })
          });
        }
      }
    }

    toast("Request status updated");
    await loadAll();

  } catch (e) {
    toast(e.message);
  }
}

async function showHistory(id) {
  try {
    const records = asArray(
      await api(`/maintenance-updates/request/${id}`)
    );

    alert(
      records.length
        ? records.map(u =>
            `${dateText(u.updatedAt)} | ${u.updatedStatus}\n` +
            `${u.updateDescription}\n` +
            `Technician: ${userName(u.technicianId)}`
          ).join("\n\n")
        : "No repair history for this request."
    );

  } catch (e) {
    toast(e.message);
  }
}

// Navigation
document.querySelectorAll(".nav-link").forEach(b =>
  b.addEventListener("click", () =>
    showPage(b.dataset.page)
  )
);

document.querySelectorAll("[data-goto]").forEach(b =>
  b.addEventListener("click", () =>
    showPage(b.dataset.goto)
  )
);

// Request modal
$("dashboardCreateBtn").addEventListener(
  "click",
  openRequestModal
);

$("quickRequest").addEventListener(
  "click",
  openRequestModal
);

$("newRequestBtn").addEventListener(
  "click",
  openRequestModal
);

$("closeModal").addEventListener(
  "click",
  closeRequestModal
);

$("cancelModal").addEventListener(
  "click",
  closeRequestModal
);

$("modalBackdrop").addEventListener("click", e => {
  if (e.target === $("modalBackdrop")) {
    closeRequestModal();
  }
});

// Create service request
$("requestForm").addEventListener("submit", async e => {
  e.preventDefault();

  $("formError").textContent = "";

  const form = new FormData(e.currentTarget);

  const userId = Number(form.get("userId"));
  const assetId = Number(form.get("assetId"));

  const asset = state.assets.find(a =>
    Number(idOf(a)) === assetId
  );

  if (!asset || asset.assetStatus !== "ACTIVE") {
    $("formError").textContent =
      "Choose a valid active asset.";
    return;
  }

  const payload = {
    title: form.get("title").trim(),
    description: form.get("description").trim(),
    priority: form.get("priority"),
    userId,
    assetId
  };

  const button = $("submitRequestBtn");

  button.disabled = true;
  button.textContent = "Submitting…";

  try {
    await api("/requests", {
      method: "POST",
      body: JSON.stringify(payload)
    });

    closeRequestModal();
    toast("Service request created");

    await loadAll();
    showPage("requests");

  } catch (err) {
    $("formError").textContent = err.message;

  } finally {
    button.disabled = false;
    button.textContent = "Submit request";
  }
});

// Request actions
$("requestsBody").addEventListener("click", async e => {
  const b = e.target.closest("[data-action]");

  if (!b) return;

  const { action, id } = b.dataset;

  if (action === "assign") {
    await assignTechnician(id);
  }

  if (action === "status") {
    await updateRequestStatus(id);
  }

  if (action === "history") {
    await showHistory(id);
  }

  if (action === "delete-request") {
    await deleteResource("/requests", id, "request");
  }
});

// Asset actions
$("assetsBody").addEventListener("click", e => {
  const b = e.target.closest("[data-action]");

  if (!b) return;

  if (b.dataset.action === "edit-asset") {
    editResource("asset", b.dataset.id);
  }

  if (b.dataset.action === "delete-asset") {
    deleteResource("/assets", b.dataset.id, "asset");
  }
});

// User actions
$("usersBody").addEventListener("click", e => {
  const b = e.target.closest("[data-action]");

  if (!b) return;

  if (b.dataset.action === "edit-user") {
    editResource("user", b.dataset.id);
  }

  if (b.dataset.action === "delete-user") {
    deleteResource("/users", b.dataset.id, "user");
  }
});

// Department actions
$("departmentsBody").addEventListener("click", e => {
  const b = e.target.closest("[data-action]");

  if (!b) return;

  if (b.dataset.action === "edit-department") {
    editResource("department", b.dataset.id);
  }

  if (b.dataset.action === "delete-department") {
    deleteResource("/departments", b.dataset.id, "department");
  }
});

// Create records
$("newAssetBtn").addEventListener(
  "click",
  () => createSimpleResource("asset")
);

$("newUserBtn").addEventListener(
  "click",
  () => createSimpleResource("user")
);

$("newDepartmentBtn").addEventListener(
  "click",
  () => createSimpleResource("department")
);

// Search and filters
["requestSearch", "statusFilter", "priorityFilter"]
  .forEach(id =>
    $(id).addEventListener("input", renderRequests)
  );

["assetSearch", "assetStatusFilter"]
  .forEach(id =>
    $(id).addEventListener("input", renderAssets)
  );

["userSearch", "userRoleFilter"]
  .forEach(id =>
    $(id).addEventListener("input", renderUsers)
  );

// Refresh
$("refreshBtn").addEventListener("click", loadAll);

// Role selector
$("roleSelect").addEventListener("change", e => {
  state.role = e.target.value;

  $("roleLabel").textContent = titleCase(state.role);
  $("welcomeRole").textContent = titleCase(state.role);

  document.querySelectorAll(".admin-only").forEach(el =>
    el.classList.toggle(
      "hidden",
      state.role !== "ADMIN"
    )
  );

  renderRequests();
  renderAssets();
  renderUsers();
  renderDepartments();
});

// Mobile menu
$("mobileMenu").addEventListener("click", () =>
  $("sidebar").classList.toggle("open")
);

// Initial API loading
loadAll();
