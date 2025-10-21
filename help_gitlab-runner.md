## Установка **`GitLab-Runner`** на _Windows 10_

---
### **Шаг 1: Остановить и удалить службу runner**
```powershell
# Откройте PowerShell как Администратор
cd C:\GitLab-Runner

# Остановить службу
.\gitlab-runner.exe stop

# Удалить службу
.\gitlab-runner.exe uninstall
```

### **Шаг 2: Удалить конфигурационный файл**
```powershell
# Удалить config файл
Remove-Item C:\GitLab-Runner\config.toml -Force
```

### **Шаг 3: Удалить runner из GitLab (через UI)**
1. Зайдите в **GitLab** → ваш проект
2. **Settings → CI/CD → Runners**
3. В секции "Specific runners" найдите ваш runner
4. Нажмите **🛑 (Remove runner)**

## **Чистая установка с тегом DIND**

### **Шаг 1: Установить службу**
```powershell
cd C:\GitLab-Runner
.\gitlab-runner.exe install
.\gitlab-runner.exe start
```

### **Шаг 2: Зарегистрировать с тегом DIND**
```powershell
.\gitlab-runner.exe register
```

**Введите данные:**
```text
URL: https://git.it-mentor.tech/ <берется из проекта GitLab, раздел `CI/CD` → `Runners` → `Register the runner with this URL`>
Token: <берется из проекта GitLab, раздел `CI/CD` → `Runners` → `And this registration token`> 
Description: <имя_машины>_windows-runner
Tags: DIND,windows,docker  # ← ВАЖНО!
Maintenance note for the runner: [Enter]
Executor: docker # ← ВВЕДИТЕ "docker"
Default Docker image: alpine:latest
```
> **Что делает executor `docker`:**
> - ✅ Запускает каждый `job` в отдельном `Docker` контейнере
> - ✅ Полная изоляция сред выполнения
> - ✅ Поддержка `DIND` (*Docker-in-Docker*)
> - ✅ Использует `Docker Desktop` на вашей `Windows 10`
### **Шаг 3: Проверить установку**
```powershell
.\gitlab-runner.exe status
.\gitlab-runner.exe list
```

---
## **Если runner не появляется в GitLab:**
### **Проверьте конфиг файл:**
```powershell
notepad C:\GitLab-Runner\config.toml
```

Убедитесь, что есть строка с тегами:
```toml
[[runners]]
  name = "windows-dind-runner"
  url = "https://gitlab.com/"
  token = "YOUR_TOKEN"
  executor = "docker"
  tags = ["DIND", "windows", "docker"]  # ← ЭТА СТРОКА ДОЛЖНА БЫТЬ ОБЯЗАТЕЛЬНО
```

### **Перезапустите runner:**
```powershell
.\gitlab-runner.exe restart
```




---
## **Если нужно получить новый токен:**
1. **GitLab** → ваш проект → **Settings → CI/CD → Runners**
2. В секции "Set up a specific runner manually" скопируйте токен:
```text
gitlab-runner register --url https://gitlab.com/ --registration-token GR1348941XXXXX
```    
3. Используйте этот токен при регистрации

---
