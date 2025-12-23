package org.example.Entities;

import java.util.LinkedHashSet;
import java.util.Set;

public class Dev {

    private String name;
    private double meuXp;
    private Set<BootCamp> bootCampsInscritos = new LinkedHashSet<>();
    private Set<BootCamp> bootCampsConcluidos = new LinkedHashSet<>();

}
