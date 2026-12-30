public class OrganizadorCatalogo {

    public void ordenarPorCodigo(LoteProducto[] catalogo) {
        if (catalogo == null || catalogo.length <= 1) {
            return;
        }

        for (int i = 1; i < catalogo.length; i++) {
            LoteProducto actual = catalogo[i];
            int j = i - 1;

            while (j >= 0 && catalogo[j].compareTo(actual) > 0) {
                catalogo[j + 1] = catalogo[j];
                j--;
            }
            catalogo[j + 1] = actual;
        }
    }
    
 public int buscarPorCodigoBinaria(LoteProducto[] catalogoOrdenado, int codigoBuscado) {
        if (catalogoOrdenado == null || catalogoOrdenado.length == 0) {
            return -1;
        }

        int izquierda = 0;
        int derecha = catalogoOrdenado.length - 1;

        while (izquierda <= derecha) {
            int medio = izquierda + (derecha - izquierda) / 2;
            int codigoMedio = catalogoOrdenado[medio].getCodigo();

            if (codigoMedio == codigoBuscado) {
                return medio;
            } else if (codigoMedio < codigoBuscado) {
                izquierda = medio + 1;
            } else {
                derecha = medio - 1;
            }
        }

        return -1;
    }
}
