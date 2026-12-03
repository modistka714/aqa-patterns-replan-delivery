package ru.netology.delivery.test;

import com.codeborne.selenide.Condition;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Keys;
import ru.netology.delivery.data.DataGenerator;
import ru.netology.delivery.data.UserInfo;

import java.time.Duration;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

class CardDeliveryTest {

    @BeforeEach
    void setUp() {
        open("http://localhost:9999");
    }

    private void clearAndTypeDate(String date) {
        var dateInput = $("[data-test-id=date] input");
        dateInput.sendKeys(Keys.chord(Keys.SHIFT, Keys.HOME), Keys.BACK_SPACE);
        dateInput.setValue(date);
    }

    @Test
    void shouldPlanAndReplanMeeting() {
        UserInfo validUser = DataGenerator.Registration.generateUser();
        String firstMeetingDate = DataGenerator.generateDate(4, "dd.MM.yyyy");
        String secondMeetingDate = DataGenerator.generateDate(7, "dd.MM.yyyy");

        $("[data-test-id=city] input").setValue(validUser.getCity());
        clearAndTypeDate(firstMeetingDate);
        $("[data-test-id=name] input").setValue(validUser.getName());
        $("[data-test-id=phone] input").setValue(validUser.getPhone());
        $("[data-test-id=agreement]").click();
        $("button.button").click();

        $("[data-test-id=success-notification]")
                .shouldBe(Condition.visible, Duration.ofSeconds(15))
                .shouldHave(Condition.text("Встреча успешно запланирована на " + firstMeetingDate));

        clearAndTypeDate(secondMeetingDate);
        $("button.button").click();

        $("[data-test-id=replan-notification]")
                .shouldBe(Condition.visible, Duration.ofSeconds(15))
                .shouldHave(Condition.partialText("Перепланировать?"));

        $("[data-test-id=replan-notification] button").click();

        $("[data-test-id=success-notification]")
                .shouldBe(Condition.visible, Duration.ofSeconds(15))
                .shouldHave(Condition.text("Встреча успешно запланирована на " + secondMeetingDate));
    }
}
