package ru.ya.gm;

public class CounterOfTrainings implements Comparable<CounterOfTrainings> {
    private Coach coach;
    private int trainingSessionCount;

    public CounterOfTrainings(Coach coach, int trainingSessionCount) {
        this.coach = coach;
        this.trainingSessionCount = trainingSessionCount;
    }

    public Coach getCoach() {
        return coach;
    }

    public int getTrainingSessionCount() {
        return trainingSessionCount;
    }

    @Override
    public int compareTo(CounterOfTrainings o) {
        return Integer.compare(this.trainingSessionCount, o.trainingSessionCount);
    }

    @Override
    public String toString() {
       return "Тренер - " + this.coach.getSurname() + " " + this.coach.getName() + " " + this.coach.getMiddleName()
               + ". Количество тренировок за неделю - " + this.trainingSessionCount;
    }
}
