package com.itm.space.demodeploy;

import com.itm.space.demodeploy.http.TelegramSender;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
@RequiredArgsConstructor
@Slf4j
public class DemoDeployApplication implements CommandLineRunner {

    private final TelegramSender telegramSender;


    public static void main(String[] args) {
        SpringApplication.run(DemoDeployApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        String message = formatStartupMessage();
        telegramSender.sendMessage(message);
        log.debug("Сообщение отправлено в Telegram канал! {}", message);
    }

    /*
    По заданию формат отсылаемого сообщения следующий:
        Приложение: <название приложения>
        Версия: <версия>
        Автор: <имя | ник | емейл> (любой параметр)
     */
    private String formatStartupMessage() {
        String application = "deploy-project-template";
        String version = "1.0.1 / " + java.time.LocalDateTime.now()
                .format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd_HH:mm:ss"));
        String author = "Юрий Лапицкий";
        String telegram = "@Yury_connect";

        return String.format("Приложение: %s\nВерсия: %s\nАвтор: %s | tg:%s",
                application, version, author, telegram);
    }
}
