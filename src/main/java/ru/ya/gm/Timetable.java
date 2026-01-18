package ru.ya.gm;

import java.util.*;

public class Timetable {
    private Map<DayOfWeek, TreeMap<TimeOfDay, List<TrainingSession>>> timetable;
    private Map<DayOfWeek, HashMap<TimeOfDay, List<TrainingSession>>> fastTimetable;

    public Timetable() {
        timetable = new HashMap<>();
        for (DayOfWeek day : DayOfWeek.values()) {
            timetable.put(day, new TreeMap<>());
        }

        fastTimetable = new HashMap<>();
        for (DayOfWeek day : DayOfWeek.values()) {
            fastTimetable.put(day, new HashMap<>());
        }
    }

    public void addNewTrainingSession(TrainingSession trainingSession) {
        TreeMap<TimeOfDay, List<TrainingSession>> trainingSessionsPerDay = timetable.get(trainingSession.getDayOfWeek());
        HashMap<TimeOfDay, List<TrainingSession>> trainingSessionsPerDayQuickAccess = fastTimetable.get(trainingSession
                .getDayOfWeek());

        TimeOfDay time = trainingSession.getTimeOfDay();
        List<TrainingSession> trainingSessionsAtTime = trainingSessionsPerDay.get(time);

        if (trainingSessionsAtTime == null) {
            trainingSessionsAtTime = new ArrayList<>();
            trainingSessionsPerDay.put(time, trainingSessionsAtTime);
            trainingSessionsPerDayQuickAccess.put(time, trainingSessionsAtTime);
        }

        trainingSessionsAtTime.add(trainingSession);
    }

    public NavigableMap<TimeOfDay, List<TrainingSession>> getTrainingSessionsForDay(DayOfWeek dayOfWeek) {
        return Collections.unmodifiableNavigableMap(timetable.get(dayOfWeek));
    }

    public Collection<TrainingSession> getTrainingSessionsForDayAndTime (DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
        return Collections.unmodifiableCollection(fastTimetable
                .get(dayOfWeek)
                .getOrDefault(timeOfDay, Collections.emptyList())
        );
    }


    public Collection<CounterOfTrainings> getCountByCoaches() {
        HashMap<Coach, Integer> countByCoaches = new HashMap<>();

        for (DayOfWeek day : DayOfWeek.values()) {
            Map<TimeOfDay, List<TrainingSession>> trainingSessionsPerDay = fastTimetable.get(day);

            for (List<TrainingSession> trainingSessionsAtTime : trainingSessionsPerDay.values()) {

                for (TrainingSession trainingSession : trainingSessionsAtTime) {
                    Coach coach = trainingSession.getCoach();

                    int currentCount = countByCoaches.getOrDefault(coach, 0);
                    countByCoaches.put(coach, currentCount + 1);
                }
            }
        }

        List<CounterOfTrainings> counterOfTrainingSessions = new ArrayList<>();

        countByCoaches.forEach((coach, count) -> {
            CounterOfTrainings counterOfTrainings = new CounterOfTrainings(coach, count);
            counterOfTrainingSessions.add(counterOfTrainings);
        });

        counterOfTrainingSessions.sort(Collections.reverseOrder());

        return counterOfTrainingSessions;
    }
}