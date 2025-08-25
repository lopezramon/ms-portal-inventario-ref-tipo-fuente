package ve.com.telefonica.infrastructure.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.time.ZoneId;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
@Entity
@Table(name = "ref_tipo_fuentes")
public class RefTypeSourceEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id", nullable = false, unique = true)
    Long id;

    @Column(name = "etiqueta", nullable = false, unique = true)
    String label;

    @Column(name = "nombre", nullable = false, unique = true)
    String name;

    @Column(name = "estatus", columnDefinition = "integer default 1")
    Integer status;

    @Column(name = "usuario_modificacion", length = 50)
    String updatedBy;

    @Column(name = "fecha_modificacion")
    LocalDateTime updatedAt;

    @Column(name = "usuario_creacion", length = 50)
    String createdBy;

    @Column(name = "fecha_creacion")
    LocalDateTime createdAt;

    @PrePersist
    public void onPrePersist() {
        this.setCreatedAt(LocalDateTime.now(ZoneId.of("UTC")));
        this.setUpdatedAt(LocalDateTime.now(ZoneId.of("UTC")));
    }

    @PreUpdate
    public void onPreUpdate() {
        this.setUpdatedAt(LocalDateTime.now(ZoneId.of("UTC")));
    }
}
