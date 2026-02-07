(async function () {
  const msg = document.getElementById("msg");
  const panicEl = document.getElementById("panic");
  const trueEl = document.getElementById("true");
  const falseEl = document.getElementById("false");

  try {
    const s = await apiGet("/summary");

    panicEl.innerHTML = (s.panicRumours || []).map(r =>
      `<li><a href="rumour.html?id=${encodeURIComponent(r.id)}">${escapeHtml(r.topic)}</a> (${r.reportCount} reports)</li>`
    ).join("");

    trueEl.innerHTML = (s.verifiedTrue || []).map(r =>
      `<li><a href="rumour.html?id=${encodeURIComponent(r.id)}">${escapeHtml(r.topic)}</a></li>`
    ).join("");

    falseEl.innerHTML = (s.verifiedFalse || []).map(r =>
      `<li><a href="rumour.html?id=${encodeURIComponent(r.id)}">${escapeHtml(r.topic)}</a></li>`
    ).join("");

  } catch (e) {
    msg.innerHTML = `<p class="error">${e.message || "โหลดสรุปไม่สำเร็จ"}</p>`;
  }
})();

function escapeHtml(s) {
  return String(s).replaceAll("&","&amp;").replaceAll("<","&lt;").replaceAll(">","&gt;");
}
