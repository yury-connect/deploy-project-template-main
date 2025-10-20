package com.itm.space.demodeploy;

import com.itm.space.demodeploy.http.TelegramSender;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
@RequiredArgsConstructor
@Slf4j
public class DemoDeployApplication implements CommandLineRunner {

    private final TelegramSender telegramSender;

    @Value("${project-info.name}")
    String appName;

    @Value("${project-info.version}")
    private String appVersion;

    @Value("${user-info.name}")
    String appAuthor;

    @Value("${user-info.telegram}")
    String appTelegram;

    @Value("${user-info.email}")
    String appEmail;



    public static void main(String[] args) {
        SpringApplication.run(DemoDeployApplication.class, args);
    }


    @Override
    public void run(String... args) throws Exception {
        String message = formatStartupMessage();
        telegramSender.sendMessage(message);
        log.debug("Сообщение отправлено в Telegram канал!\n\n{}", message);
    }


    /*
    По заданию формат отсылаемого сообщения следующий:
        Приложение: <название приложения>
        Версия: <версия>
        Автор: <имя | ник | емейл> (любой параметр)
     */
    private String formatStartupMessage() {
        String versionMessage = appVersion + " // " + java.time.ZonedDateTime.now(java.time.ZoneId.of("Europe/Moscow"))
                .format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd_HH:mm:ss VV(OOOO)"));

        return String.format("<b>Приложение</b>: %s\n<b>Версия</b>: %s\n<b>Автор</b>: %s " +
                        "| <a href=\"https://t.me/%s\">Telegram</a> " +
                      "| <a href=\"https://mail.google.com/mail/?view=cm&fs=1&to=%s\">e-mail</a>",
//                      "| <a href=\"https://mail.google.com/mail/?view=cm&to=%s\">e-mail</a>",
//                        "| <a href=\"https://mailto.link/%s\">e-mail</a>",
                appName, versionMessage, appAuthor, appTelegram, appEmail);
    }
}
