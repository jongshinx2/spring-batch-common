package io.github.spring.batch.common.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@Entity
public class ManufactureBackup {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long originId;

    private String name;
    private long price;

    @Builder
    public ManufactureBackup(Manufacture manufacture) {
        this.originId = manufacture.getId();
        this.name = manufacture.getName();
        this.price = manufacture.getPrice();
    }
}
