(async function () {
  const body = document.getElementById("rumoursBody");
  const msg = document.getElementById("msg");

  try {
    const rumours = await apiGet("/rumours");
    body.innerHTML = rumours.map(r => `
      <tr>
        <td>${r.id}</td>
        <td><a href="rumour.html?id=${encodeURIComponent(r.id)}">${escapeHtml(r.topic)}</a></td>
        <td>${escapeHtml(r.source)}</td>
        <td>${Number(r.credibilityScore).toFixed(2)}</td>
        <td>${r.reportCount}</td>
        <td><span class="badge">${r.status}</span></td>
      </tr>
    `).join("");
  } catch (e) {
    msg.innerHTML = `<p class="error">${e.message || "โหลดข้อมูลไม่สำเร็จ"}</p>`;
  }
})();

function escapeHtml(s) {
  return String(s).replaceAll("&","&amp;").replaceAll("<","&lt;").replaceAll(">","&gt;");
}
