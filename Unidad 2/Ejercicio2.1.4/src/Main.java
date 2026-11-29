public class Main {
    public static void main(String[] args) {

        // Primer acceso: aquí se crea la caché (aparece "Caché inicializada." una sola vez)
        CacheService cache1 = CacheService.getInstance();

        // Almacenar perfiles de usuario
        cache1.guardar("user1", "Ana Gómez");
        cache1.guardar("user2", "Luis Pérez");
        System.out.println("Tamaño: " + cache1.tamano());

        // Segundo acceso desde "otra parte" de la aplicación: misma instancia
        CacheService cache2 = CacheService.getInstance();
        System.out.println("¿Misma instancia? " + (cache1 == cache2));
        System.out.println("Recuperar user1: " + cache2.obtener("user1"));

        // Validación: guardar una clave que ya existe
        System.out.println("¿Se guardó user1 otra vez? " + cache2.guardar("user1", "Otro"));

        // Actualizar un dato existente
        System.out.println("¿Se actualizó user2? " + cache2.actualizar("user2", "Luis P. Actualizado"));
        System.out.println("user2 ahora: " + cache2.obtener("user2"));

        // Actualizar una clave que no existe
        System.out.println("¿Se actualizó user99? " + cache2.actualizar("user99", "X"));

        // Eliminar
        System.out.println("¿Se eliminó user1? " + cache2.eliminar("user1"));
        System.out.println("¿Existe user1? " + cache2.existe("user1"));
        System.out.println("Tamaño final: " + cache2.tamano());
    }
}