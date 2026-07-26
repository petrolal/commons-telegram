# Commons Telegram Bot

Reusable Spring Boot library / starter for Telegram Bot integration.

## Features

- Spring Boot AutoConfiguration (`TelegramAutoConfiguration`)
- `TelegramSenderPort` interface and `TelegramAdapter` implementation
- Externalized properties via `@ConfigurationProperties(prefix = "telegram")`
- Support for Markdown parsing and custom message requests

## Configuration

In your Spring Boot `application.yaml`:

```yaml
telegram:
  bot-token: "YOUR_BOT_TOKEN"
  chat-id: "YOUR_CHAT_ID"
```

## Usage

Inject `TelegramSenderPort` in your Spring service or use-case:

```java
@Service
public class NotificationService {

    private final TelegramSenderPort telegramSenderPort;

    public NotificationService(TelegramSenderPort telegramSenderPort) {
        this.telegramSenderPort = telegramSenderPort;
    }

    public void notify(String message) {
        telegramSenderPort.sendNotification(message);
    }
}
```
