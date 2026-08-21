<template>
  <div class="article-list">
    <h1>公开文章列表（展示）</h1>
    <input v-model="q" placeholder="搜索" @keyup.enter="load" />
    <ul>
      <li v-for="a in items" :key="a.id">
        <strong>{{ a.title }}</strong>
        <p>{{ a.summary }}</p>
      </li>
    </ul>
  </div>
</template>
<script setup>
import { ref, onMounted } from "vue"
import axios from "axios"
const q = ref("")
const items = ref([])
async function load() {
  const { data } = await axios.get("/api/public/articles", { params: { q: q.value } })
  items.value = data?.data?.items || []
}
onMounted(load)
</script>