# Tiempo con Propósito · rama de pruebas

Esta rama es donde se integra y se prueba el trabajo del equipo. **Nadie hace merge directo a `main`.**

Aquí solo está el frontend que llevamos: `index.html`, `inicioSesion.html`, `registro.html`, `style.css`, `cuenta.php` e `img/`.

## Ramas de cada integrante

| Integrante | Rama | Carpeta del backend |
|---|---|---|
| Samuel | `equipo/samuel` | `integrantes/samuel/springboots` |
| Laura | `equipo/laura` | `integrantes/laura/springboots` |
| Nicolás | `equipo/nicolas` | `integrantes/nicolas/springboots` |
| Matías | `equipo/matias` | `integrantes/matias/springboots` |
| Felipe | `equipo/felipe` | `integrantes/felipe/springboots` |

Cada quien trabaja **solo dentro de su carpeta** `integrantes/<nombre>/`. Nada de archivos en la raíz ni en una carpeta `backend/` suelta.

## Cómo integrar

1. Sube tus cambios a tu rama: `git push origin equipo/<nombre>`
2. En GitHub abre un pull request con **base: `pruebas`** y **compare: `equipo/<nombre>`**. Revisa que la base no sea `main`.
3. Cuando todo funcione en `pruebas`, el equipo decide juntos si pasa a `main`.

Para traer a tu rama lo que ya se integró: `git fetch origin` y luego `git merge origin/pruebas` estando en tu rama.
