<script setup lang="ts">
// geen extra logic nodig
</script>

<template>
  <section class="grid">
    <div class="hero">
      <h1>Welkom bij Het Kies Loket </h1>
      <p class="sub">  Blijf op de hoogte van de <strong>nieuwste verkiezingsuitslagen</strong>
        en ontdek alles over de deelnemende partijen.
        Deel je mening, vergelijk standpunten en neem een kijkje in het forum. </p>
      <div class="links">
        <RouterLink to="/uitslagen" class="btn">Nieuwe Uitslagen</RouterLink>
        <RouterLink to="/partijen" class="btn">Partijen</RouterLink>
        <RouterLink to="/forum" class="btn">Forum</RouterLink>
        <RouterLink to="/keuzehelper" class="btn">Keuzehelper</RouterLink>
        <RouterLink to="/form-container" class="btn">Posten</RouterLink>
      </div>
    </div>

    <aside class="news">
      <h2>Laatste uitslagen</h2>
      <p>
        <li><strong>29 sept:</strong> Nieuwe peiling: Partij A 32 zetels, Partij B 28.</li>
        <li><strong>28 sept:</strong> Debatavond aangekondigd op NPO1, 3 oktober 20:00.</li>
        <li><strong>27 sept:</strong> Nieuwe partij 'Groen Vooruit' officieel geregistreerd.</li>
      </p>
    </aside>
  </section>
</template>

<style scoped>
.grid {
  display:grid;
  grid-template-columns: 1.2fr 1fr;
  gap: 2rem;
  align-items:center;
}
@media (max-width: 900px) { .grid { grid-template-columns: 1fr; } }

.hero {
  background:dodgerblue; color:white; border-radius:16px;
  padding: 2rem; box-shadow: 0 8px 24px rgba(0,0,0,.08);
}
.hero h1 { line-height:1.2; margin:0 0 .5rem; font-size: clamp(28px, 4vw, 44px); }
.sub { opacity:.95; margin: 0 0 1rem; }

.links { display:flex; flex-wrap:wrap; gap:.5rem; margin-top:.5rem; }
.btn {
  background: white; color:dodgerblue; text-decoration:none; font-weight:600;
  padding:.5rem .9rem; border-radius:999px; border:1px solid rgba(0,0,0,.06);
}
.btn:hover { transform: translateY(-1px); }

.news { text-align:left; }
.news h2 { margin:0 0 .5rem; font-size: clamp(22px, 3vw, 32px); }
.news p { opacity:.85; line-height:1.6; }
</style>
