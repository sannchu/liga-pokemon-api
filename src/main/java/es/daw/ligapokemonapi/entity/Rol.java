package es.daw.ligapokemonapi.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "rol")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true) // con la clave natural, nombre, que es única
public class Rol {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @EqualsAndHashCode.Include
    @Column(nullable = false, unique = true, length = 20)
    private String nombre;

    // NO HAY BIDIRECCIONALIDAD CON USUARIO, POR SIMPLIFICAR
    // NUESTRA APLICACIÓN NO NECESITA OBTENER LOS USUARIOS DE UN ROL CONCRETO...
    // POR ESO NO TENGO NINGUNA LISTA DE USUARIO

//    @Override
//    public boolean equals(Object o) {
//        if (o == null || getClass() != o.getClass()) return false;
//        Rol rol = (Rol) o;
//        return Objects.equals(nombre, rol.nombre);
//    }
//
}
