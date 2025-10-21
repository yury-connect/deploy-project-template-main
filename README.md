# Документация:

---
Формат выводимого **в Telegram** - канал сообщения:
```text
Приложение: <название приложения>
Версия: <версия>
Автор: <имя | ник | емейл> (любой параметр)
```

**Где**:  
- **`Приложение` - Название приложения.**  
> Используется переменная `CI_PROJECT_NAME` _(Имя проекта)_.  
> **По умолчанию**, т.е. если переменная с сервера не получена - она заменяется заглушкой "`default_projectName`";  

- **`Версия` - Версия приложения.**  
> Данное полезаполняется следующим образом:  
> Используется переменная `CI_COMMIT_TAG` _(Тег коммита)_, 
> к которому добавлена **дата**, **время** и **часовой пояс** на момент запуска приложения.  
> **По умолчанию**, т.е. если переменная с сервера не получена - она заменяется заглушкой "`default_projectName`";

- **`Автор` - Автор приложения.**  
> Данное поле заполняется следующим образом:
> Используется переменная `GITLAB_USER_NAME` _(полное имя автора)_  
> **По умолчанию**, т.е. если переменная с сервера не получена - она заменяется заглушкой "`default_userName`";  
> К нему добавляется ник автора в _Telegram_ (_прописан жестко в `application.yaml`_),  
> затем к нему добавляется _e-mail_ автора, для получения которого используется переменная `GITLAB_USER_EMAIL`  
> **По умолчанию**, т.е. если переменная с сервера не получена - она заменяется заглушкой "`default_user@email.ru`";

---

### Общая информация:   
[Ссылка на оригинальный репозиторий](https://git.it-mentor.tech/onboarding/deploy-project-template)  
- [Clone with SSH](git@git.it-mentor.tech:onboarding/deploy-project-template.git)  
- [Clone with HTTPS](https://git.it-mentor.tech/onboarding/deploy-project-template.git)  

[Ссылка на мой репозиторий](https://git.it-mentor.tech/yury.connect/deploy-project-template-main)  
- [Clone with SSH](git@git.it-mentor.tech:yury.connect/deploy-project-template-main.git)  
- [Clone with HTTPS](https://git.it-mentor.tech/yury.connect/deploy-project-template-main.git)  

---
## Раздел **HELP**:
- [Установка **GitLab-Runner** на _Windows 10_](help_gitlab-runner.md)
- [Работа с тэгами](help_tags.md)
- [Создать своего бота](help_create-your-own-bot.md)

---
