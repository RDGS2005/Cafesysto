-- =====================================================================
-- CR-06 - Categoría de los productos (Alimento o Bebida)
-- Motor: PostgreSQL 18
--
-- Los productos registrados antes de esta migración se clasifican por
-- palabras de su nombre: si contiene alguna palabra de bebida, queda
-- como BEBIDA; en otro caso, como ALIMENTO. Después de aplicarla, el
-- personal debe revisar la clasificación y corregir los productos mal
-- clasificados (ver consultas al final del archivo).
-- =====================================================================

-- ---------------------------------------------------------------------
-- Tipo enumerado (CategoriaProducto)
-- ---------------------------------------------------------------------
CREATE TYPE categoria_producto AS ENUM ('ALIMENTO', 'BEBIDA');

-- ---------------------------------------------------------------------
-- Columna: se agrega nula, se completa y luego se vuelve obligatoria
-- ---------------------------------------------------------------------
ALTER TABLE producto ADD COLUMN categoria categoria_producto;

-- Se compara el nombre en minúsculas y sin tildes, por palabras completas
-- (\m y \M marcan el inicio y el fin de una palabra).
UPDATE producto
   SET categoria = CASE
           WHEN translate(lower(nombre), 'áéíóúü', 'aeiouu') ~
                '\m(cafe|latte|americano|expreso|espresso|capuchino|cappuccino|mocachino|moka|macchiato|frappe|te|aromatica|infusion|jugo|batido|smoothie|limonada|agua|gaseosa|cola|refresco|malteada)\M'
             OR translate(lower(nombre), 'áéíóúü', 'aeiouu') LIKE '%chocolate caliente%'
           THEN 'BEBIDA'::categoria_producto
           ELSE 'ALIMENTO'::categoria_producto
       END;

ALTER TABLE producto ALTER COLUMN categoria SET NOT NULL;

COMMENT ON COLUMN producto.categoria IS 'ALIMENTO o BEBIDA. Se define al registrar el producto y no se modifica (CR-06).';

-- ---------------------------------------------------------------------
-- Revisión posterior a la migración (ejecutar manualmente):
--
--   SELECT codigo, nombre, categoria FROM producto ORDER BY categoria, nombre;
--
-- Corrección de un producto mal clasificado:
--
--   UPDATE producto SET categoria = 'ALIMENTO' WHERE codigo = 'PRD-XXXXXX';
-- ---------------------------------------------------------------------
