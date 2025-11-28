package decorateur;

import composants.Boisson;

public class Chantilly extends Decorateur{

    public Chantilly(Boisson boisson) {
        super(boisson);
    }

    @Override
    public String getDescription() {
        return boisson.getDescription() + " Au Chantilly";
    }

    @Override
    public double cout() {
        return 1.2 + boisson.cout();
    }
}
