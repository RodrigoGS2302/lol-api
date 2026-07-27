package com.br.lolapi.models.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "champion", schema = "lolapi")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Champion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private Integer hp;

    @Column(name = "hp_per_level")
    private Integer hpPerLevel;


    private Integer mp;

    @Column(name = "mp_per_level")
    private Integer mpPerLevel;


    @Column(name = "move_speed")
    private  Integer moveSpeed;

    private Integer armor;


    @Column(name = "armor_per_level")
    private Double armorPerLevel;


    @Column(name = "spell_block")
    private Integer spellBlock;


    @Column(name = "spell_block_per_level")
    private Double spellBlockPerLevel;


    @Column(name = "attack_range")
    private Integer attackRange;


    @Column(name = "hp_regen")
    private Double hpRegen;


    @Column(name = "hp_regen_per_level")
    private Double hpRegenPerLevel;


    @Column(name = "mp_regen")
    private Integer mpRegen;


    @Column(name = "mp_regen_per_level")
    private Double mpRegenPerLevel;


    private Integer crit;


    @Column(name = "crit_per_level")
    private Integer critPerLevel;


    @Column(name = "attack_damage")
    private Integer attackDamage;


    @Column(name = "attack_damage_per_level")
    private Integer attackDamagePerLevel;


    @Column(name = "attack_speed_per_level")
    private Double attackSpeedPerLevel;

    @Column(name = "attack_speed")
    private Double attackSpeed;

    private Boolean deleted;

}
