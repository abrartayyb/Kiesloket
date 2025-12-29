<script setup lang="ts">

</script>

<template>
<footer class="footer">
  <div class="footer-content">
    <div class="brand">
      <h3>Het Kiesloket</h3>
        <p>Uw stem, uw keuze</p>
    </div>

    <nav class="links">
      <a href="/">Home</a>
      <a href="/profilePage">Profiel</a>
      <a href="/about">about</a>
    </nav>
  </div>

  <div class="copyright">
    © {{ new Date().getFullYear() }} Het Kiesloket. Alle rechten voorbehouden.
  </div>
</footer>
</template>

<style scoped>
.footer {
  background-color: #0058A8;
  color: white;
  padding: 2.5rem 1rem 1.5rem;
  margin-bottom: auto;
  box-shadow: 0 -4px 12px rgba(0, 0, 0, 0.2);
}


.footer-content{
  max-width: 1100px;
  margin: 0 auto;
  display: flex;
  justify-content: space-between;
  flex-wrap: wrap;
  gap: 2rem;
}

.brand h3{
  margin: 0;
  font-size: 1.3rem;
}

.brand p {
  margin-top: .5rem;
  font-size: 0.9rem;
  opacity: 0.8;
}

.links {
  display: flex;
  gap: 1.5rem;
}

.links a {
  color: #ffffff;
  text-decoration: none;
  font-weight: 500;
}

.links a:hover {
  text-decoration: underline;
}

.copyright{
  font-size: 0.85rem;
  text-align: center;
  opacity:0.7;
  margin-top: 2rem;
}
</style>
