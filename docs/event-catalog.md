# Catálogo de Eventos (v1)

## Tópicos Kafka
- news.posts.v1
- news.users.v1

## Eventos

### PostCreated (v1)
Tópico: news.posts.v1  
Quando: post criado (DRAFT)  
Payload: postId, authorId, title, status

### PostPublished (v1)
Tópico: news.posts.v1  
Quando: post publicado  
Payload: postId, slug, editorId, publishedAt

### UserRoleChanged (v1)
Tópico: news.users.v1  
Quando: admin altera role  
Payload: userId, oldRole, newRole
