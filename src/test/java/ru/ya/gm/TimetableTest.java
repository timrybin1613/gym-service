package ru.ya.gm;

import org.junit.Assert;
import org.junit.Test;
import java.util.*;

public class TimetableTest {

    @Test
    public void testGetTrainingSessionsForDaySingleSession() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession singleTrainingSession = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(singleTrainingSession);

        Assert.assertEquals(1, timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY).size());
        Assert.assertEquals(0, timetable.getTrainingSessionsForDay(DayOfWeek.SATURDAY).size());
    }

    @Test
    public void testGetTrainingSessionsForDayMultipleSessions() {
        Timetable timetable = new Timetable();

        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");

        Group groupAdult = new Group("Акробатика для взрослых", Age.ADULT, 90);
        TrainingSession thursdayAdultTrainingSession = new TrainingSession(groupAdult, coach,
                DayOfWeek.THURSDAY, new TimeOfDay(20, 0));

        timetable.addNewTrainingSession(thursdayAdultTrainingSession);

        Group groupChild = new Group("Акробатика для детей", Age.CHILD, 60);
        TrainingSession mondayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));
        TrainingSession thursdayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.THURSDAY, new TimeOfDay(13, 0));
        TrainingSession saturdayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.SATURDAY, new TimeOfDay(10, 0));

        timetable.addNewTrainingSession(mondayChildTrainingSession);
        timetable.addNewTrainingSession(thursdayChildTrainingSession);
        timetable.addNewTrainingSession(saturdayChildTrainingSession);

        Assert.assertEquals(1, timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY).size());

        NavigableMap<TimeOfDay, List<TrainingSession>> timeOfDayListTreeMap = timetable.getTrainingSessionsForDay(DayOfWeek.THURSDAY);
        Assert.assertEquals(2, timeOfDayListTreeMap.size());
        Assert.assertEquals(new TimeOfDay(13, 0), timeOfDayListTreeMap.firstKey());
        Assert.assertEquals(new TimeOfDay(20, 0), timeOfDayListTreeMap.lastKey());

        Assert.assertEquals(0, timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY).size());
    }

    @Test
    public void testGetTrainingSessionsForDayAndTime() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession singleTrainingSession = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(singleTrainingSession);

        Assert.assertEquals(1, timetable.
                getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY, new TimeOfDay(13, 0)).size());
        Assert.assertEquals(0, timetable.
                getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY, new TimeOfDay(14, 0)).size());
    }

    @Test
    public void testGetCountByCoachesSeveralTrainersInOneGroup() {

        Group group = new Group("Акробатика для детей", Age.ADULT, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        Coach coach1 = new Coach("Петров", "Сидор", "Иванович");
        Coach coach2 = new Coach("Викторов", "Кукумбер", "Валерьянович");

        TrainingSession trainingSession = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));
        TrainingSession trainingSession1 = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(14, 0));
        TrainingSession trainingSession2 = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(14, 0));
        TrainingSession trainingSession3 = new TrainingSession(group, coach1,
                DayOfWeek.MONDAY, new TimeOfDay(16, 0));
        TrainingSession trainingSession4 = new TrainingSession(group, coach2,
                DayOfWeek.MONDAY, new TimeOfDay(15, 0));
        TrainingSession trainingSession5 = new TrainingSession(group, coach2,
                DayOfWeek.MONDAY, new TimeOfDay(15, 0));

        Timetable timetable = new Timetable();
        timetable.addNewTrainingSession(trainingSession);
        timetable.addNewTrainingSession(trainingSession1);
        timetable.addNewTrainingSession(trainingSession2);
        timetable.addNewTrainingSession(trainingSession3);
        timetable.addNewTrainingSession(trainingSession4);
        timetable.addNewTrainingSession(trainingSession5);

        List<CounterOfTrainings> listOfCounterOfTrainingSessions = new ArrayList<>(timetable.getCountByCoaches());

        Assert.assertEquals(3, listOfCounterOfTrainingSessions.size());

        Assert.assertEquals(coach, listOfCounterOfTrainingSessions.get(0).getCoach());
        Assert.assertEquals(3, listOfCounterOfTrainingSessions.get(0).getTrainingSessionCount());

        Assert.assertEquals(coach1, listOfCounterOfTrainingSessions.get(2).getCoach());
        Assert.assertEquals(1, listOfCounterOfTrainingSessions.get(2).getTrainingSessionCount());

        Assert.assertEquals(coach2, listOfCounterOfTrainingSessions.get(1).getCoach());
        Assert.assertEquals(2, listOfCounterOfTrainingSessions.get(1).getTrainingSessionCount());
    }

    @Test
    public void testGetCountByCoachesEmptyTimetable() {
        Timetable timetable = new Timetable();

        Collection<CounterOfTrainings> result = timetable.getCountByCoaches();

        Assert.assertTrue(result.isEmpty());
    }

    @Test
    public void testGetCountByCoachesSingleCoachSingleTraining() {
        Timetable timetable = new Timetable();

        Coach coach = new Coach("Иванов", "Иван", "Иванович");
        Group group = new Group("Акробатика для лилипутов", Age.CHILD, 30);

        timetable.addNewTrainingSession(
                new TrainingSession(group, coach, DayOfWeek.MONDAY, new TimeOfDay(10, 0))
        );

        Collection<CounterOfTrainings> result = timetable.getCountByCoaches();

        Assert.assertEquals(1, result.size());
        Assert.assertEquals(coach, result.iterator().next().getCoach());
    }
}