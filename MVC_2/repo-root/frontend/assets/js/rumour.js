const API = "http://localhost:8080/api"; // ปรับตามพอร์ต backend คุณ

function qs(name) {
  return new URLSearchParams(window.location.search).get(name);
}

function showMsg(text, isErr=false) {
  const el = document.getElementById("msg");
  el.textContent = text || "";
  el.style.color = isErr ? "crimson" : "green";
}

async function fetchJson(url, opt) {
  const res = await fetch(url, opt);
  const text = await res.text();
  let data = null;
  try { data = text ? JSON.parse(text) : null; } catch { /* ignore */ }

  if (!res.ok) {
    const message = (data && (data.message || data.error)) ? (data.message || data.error) : text;
    throw new Error(message || `HTTP ${res.status}`);
  }
  return data;
}

async function load() {
  const id = qs("id");
  if (!id) {
    showMsg("missing rumour id in URL (?id=XXXXXXXX)", true);
    return;
  }

  // 1) load rumour detail
  const rumour = await fetchJson(`${API}/rumours/${id}`);
  document.getElementById("title").textContent = rumour.title || "Rumour";

  const meta = [
    `ID: ${rumour.id}`,
    `Source: ${rumour.source}`,
    `Created: ${rumour.createdAt}`,
    `Credibility: ${rumour.credibilityScore}`,
    `Reports: ${rumour.reportCount}`,
    `Status: ${rumour.status}`,
    `Verified: ${rumour.verificationResult || "UNVERIFIED"}`
  ];
  document.getElementById("meta").innerHTML = "<pre>" + meta.join("\n") + "</pre>";

  // 2) load users for dropdowns (ต้องมี /api/users)
  const users = await fetchJson(`${API}/users`);
  const reporterSelect = document.getElementById("reporterSelect");
  const checkerSelect  = document.getElementById("checkerSelect");

  reporterSelect.innerHTML = "";
  checkerSelect.innerHTML  = "";

  users.forEach(u => {
    const opt = document.createElement("option");
    opt.value = u.id;
    opt.textContent = `${u.name} (${u.role})`;

    if (u.role === "USER") reporterSelect.appendChild(opt.cloneNode(true));
    if (u.role === "CHECKER") checkerSelect.appendChild(opt);
  });

  // disable report if verified already
  const isVerified = rumour.verificationResult && rumour.verificationResult !== "UNVERIFIED";
  if (isVerified) {
    document.getElementById("reportForm").querySelector("button").disabled = true;
    showMsg("This rumour is verified already → reporting is disabled.");
  }

  // 3) bind report submit
  document.getElementById("reportForm").addEventListener("submit", async (e) => {
    e.preventDefault();
    try {
      showMsg("");
      const body = {
        reporterId: reporterSelect.value,
        reportType: document.getElementById("reportTypeSelect").value
      };
      await fetchJson(`${API}/rumours/${id}/reports`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(body)
      });
      showMsg("Reported!");
      await load(); // reload
    } catch (err) {
      showMsg(err.message, true);
    }
  });

  // 4) bind verify submit
  document.getElementById("verifyForm").addEventListener("submit", async (e) => {
    e.preventDefault();
    try {
      showMsg("");
      const body = {
        checkerId: checkerSelect.value,
        result: document.getElementById("verifyResultSelect").value
      };
      await fetchJson(`${API}/rumours/${id}/verify`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(body)
      });
      showMsg("Verified!");
      await load();
    } catch (err) {
      showMsg(err.message, true);
    }
  });
}

load().catch(err => showMsg(err.message, true));
