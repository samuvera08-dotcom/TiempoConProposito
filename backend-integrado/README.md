# Backend integrado

Este proyecto reúne los avances publicados de Materia y Tema, Plan de estudio, Evento, Sesión de estudio, Área de tiempo y Presupuesto semanal. Los archivos originales y las ramas individuales se conservan.

## Cómo ejecutarlo

1. Importar planificador_estudio.sql desde la raíz del repositorio en MariaDB de XAMPP.
2. Iniciar MySQL.
3. Importar esta carpeta en Spring Tools como proyecto Maven con Java 21.
4. Ejecutar TiempoConPropositoApplication.

El puerto es 8081. La base predeterminada es planificador_estudio con usuario root y contraseña vacía. Las variables DB_URL, DB_USER y DB_PASSWORD permiten cambiar la conexión.

Las rutas existentes de cada integrante se mantienen. Se añadieron exploración del paquete co.edu.ue y soporte de validación para los módulos incorporados. En la copia integrada de PlanEstudio se habilitó la generación del ID, se corrigió la inyección del repositorio y se retiraron temporalmente las relaciones Java a Entregable, ObjetivoPlan y Tarea porque esas clases no estaban publicadas. El esquema SQL conserva esas tablas.

Los archivos de Tema incluyen un avance: faltan PUT y DELETE en TemaController y completar la validación. El servicio de sesión y el de plan aún requieren revisión y pruebas de datos y permisos. La compilación fue satisfactoria; no se ejecutaron pruebas de API ni de base de datos. La autenticación compartida aún no está integrada, por lo que los IDs de usuario enviados en las rutas no verifican la identidad.
