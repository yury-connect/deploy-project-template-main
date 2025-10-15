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
        // Форматируем сообщение по заданию
        String message = formatStartupMessage();
        telegramSender.sendMessage(message);
        log.debug("Сообщение отправлено в Telegram канал!");
//        System.out.println("Сообщение отправлено в Telegram канал!");
    }

    private String formatStartupMessage() {
        return String.format(
                "🚀 Приложение 'deploy-project-template' запущено!%n%n" +
//                        "📅 Время запуска: %s%n" +
//                        "🖥️ Порт: 9999%n" +
//                        "📊 Статус: ✅ Активно%n%n" +
//                        "Версия: v0.0.1%n" +
//                        "Автор: Лапицкий Юрий%n" +
                        "Приложение успешно развернуто и готово к работе!",
                java.time.LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss"))
        );
    }
}
