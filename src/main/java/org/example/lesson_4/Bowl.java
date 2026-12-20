package org.example.lesson_4;

public class Bowl {
    int bowlFood;

    public Bowl(int bowlFood) {
        this.bowlFood = bowlFood;
    }

    public boolean eatCat(int wantEat) {
        if (wantEat > bowlFood) {
            return false;
        } else {
            bowlFood -= wantEat;
            return true;
        }
    }

    public void addFood(int adding) {
        if (adding > 0) {
            bowlFood += adding;
            System.out.println("The bowl has added by new food");
        }
    }

}
