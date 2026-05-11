package sumdu.edu.ua;

import java.util.UUID;

/**
 * Інтерфейс для об'єктів які мають UUID.
 */
public interface Identifiable {

    /**
     * Повертає ідентифікатор об'єкта.
     *
     * @return UUID об'єкта
     */
    UUID getUuid();
}