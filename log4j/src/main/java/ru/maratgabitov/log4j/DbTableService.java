package ru.maratgabitov.log4j;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;

public class DbTableService {

    // Первым делом необходимо получить Logger.
    // Если getLogger() не передавать аргументов, то Logger будет связан с окружающим классом, в данном случае
    // с DbTableService.
    // LOGGER является потокобезопасным.
    private static final Logger LOGGER = LogManager.getLogger();

    public void truncateTableExample1(String tableName) throws IOException {

        // У логгера есть методы info(), warn(), error() и т.д.
        // Они названы в честь уровней журнала, которые они представляют.
        //
        // Сообщение журнала может содержать заполнители - {}. Они будут заменены на аргументы.
        //
        // Сообщение будет дополнено несколькими другими неявно полученными контекстными сведениями:
        // меткой времени, именем класса и метода, номером строки и т.д.
        //
        // То, что происходит со сгенерированным событием журнала, будет существенно отличаться
        // в зависимости от используемой конфигурации.
        //
        // Уровни журнала используются для классификации событий журнала по степени серьезности
        // и контроля за подробностью журналов. Наиболее распространённые: DEBUG, INFO, WARN, ERROR.
        // С их помощью вы можете отфильтровать менее важные журналы.
        LOGGER.warn("truncating table `{}`", tableName);
        truncate(tableName);
    }

    public void truncateTableExample2(String tableName) throws IOException {
        LOGGER.warn("truncating table `{}`", tableName);
        try {
            truncate(tableName);
        } catch (IOException exception) {
            // Log4j добавит последний дополнительный аргумент типа Throwable в отдельном поле
            // к сгенерированному событию журнала.
            LOGGER.error("failed truncation table `{}`", tableName, exception);
            throw new IOException("failed truncating table: " + tableName, exception);
        }
    }

    private void truncate(String tableName) throws IOException {
        // ...
    }

    public static void main(String[] args) throws IOException {
        var tableService = new DbTableService();
        tableService.truncateTableExample1("dictionary");
        tableService.truncateTableExample2("dictionary");
    }
}
