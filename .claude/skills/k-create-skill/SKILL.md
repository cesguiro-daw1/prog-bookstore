---
name: k-create-skill
description: Define cómo escribir una skill (nombre, frontmatter, description y cuerpo). Úsala cuando vayas a crear, revisar o mejorar una skill.
---

# Cómo escribir una skill

## Estructura

- Una carpeta por skill: `.claude/skills/<nombre>/SKILL.md`.
- El nombre de la carpeta y el campo `name` son idénticos.
- Recursos extra (plantillas, ejemplos) van en la misma carpeta y se referencian desde `SKILL.md`.

## Nombre

- Solo minúsculas, números y guiones (kebab-case). Máximo 64 caracteres.
- Toda skill lleva el prefijo `k-` (conocimiento que se carga en la conversación).
- El prefijo `do-` se reserva para los agentes: no se usa en skills.
- El nombre dice qué es: `k-domain`, no `k-reglas-2`.

## Frontmatter

```yaml
---
name: k-nombre
description: Qué hace + cuándo usarla.
---
```

- `name` y `description` son obligatorios.
- La `description` tiene como máximo 1024 caracteres.

## La description

- Indica qué hace la skill y cuándo usarla.
- Incluye un verbo disparador: "Úsala cuando crees...", "Úsala cuando revises...".
- Menciona las palabras que el alumnado usaría al pedirlo (capa, repositorio, DTO...).
- Si es demasiado genérica, la herramienta no sabrá cuándo activarla.

## Cuerpo

- Instrucciones concretas y operativas: reglas, nombres, rutas, comandos.
- Mejor una lista de reglas comprobables que párrafos explicativos.
- Incluye un ejemplo mínimo cuando ayude y una sección de errores a evitar.
- Corto: solo lo que la IA no sabría por sí sola.

## Seguridad

- Nunca incluyas secretos (claves, tokens, contraseñas) ni datos personales.
- La skill es código del proyecto: se versiona en git y la ve todo el equipo.

## Antes de dar la skill por buena

- La carpeta y el `name` coinciden.
- La `description` dice cuándo usarla.
- Cada regla del cuerpo se puede comprobar.
