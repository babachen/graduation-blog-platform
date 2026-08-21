# Architecture (showcase)

```
Vue3 frontend (portal + admin)
        |
Spring Boot REST (/api/public /api/user /api/admin)
        |
MySQL (article, tag, comment, user)
Local disk / OSS for uploads (full version)
```

## Modules (full product)

| Module | Description |
|--------|-------------|
| Articles | CRUD, publish states, search |
| Taxonomy | Categories & tags |
| Comments | Nested replies + moderation |
| Auth | Register / login / reset password |
| Upload | Avatar, cover, editor images |

Public repo = educational excerpts only.