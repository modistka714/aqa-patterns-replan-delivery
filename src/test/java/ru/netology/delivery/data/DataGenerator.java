package ru.netology.delivery.data;

import com.github.javafaker.Faker;
import lombok.experimental.UtilityClass;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Random;

@UtilityClass
public class DataGenerator {
    private static final Faker FAKER = new Faker(new Locale("ru"));
    private static final Random RANDOM = new Random();
    private static final String[] VALID_CITIES = {
            "Москва", "Санкт-Петербург", "Казань", "Екатеринбург",
            "Новосибирск", "Нижний Новгород", "Вологда", "Воронеж"
    };

    public static String generateDate(int shiftDays, String pattern) {
        return LocalDate.now().plusDays(shiftDays)
                .format(DateTimeFormatter.ofPattern(pattern));
    }

    public static String generateCity() {
        return VALID_CITIES[RANDOM.nextInt(VALID_CITIES.length)];
    }

    public static String generateName() {
        String rawName = FAKER.name().lastName() + " " + FAKER.name().firstName();
        return rawName.replace('ё', 'е').replace('Ё', 'Е');
    }

    public static String generatePhone() {
        return "+7" + FAKER.numerify("##########");
    }

    @UtilityClass
    public static class Registration {
        public static UserInfo generateUser() {
            return new UserInfo(
                    DataGenerator.generateCity(),
                    DataGenerator.generateName(),
                    DataGenerator.generatePhone()
            );
        }
    }
}
