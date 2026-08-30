package polaris.core;
import polaris.module.misc.auction.*;
import polaris.module.misc.auction.AuctionItem;
import polaris.module.misc.auction.AuctionCategory;

import polaris.module.Module;
import polaris.event.Event;
import polaris.setting.Setting;


import polaris.module.*;
import polaris.module.combat.*;
import polaris.module.movement.*;
import polaris.module.visual.*;
import polaris.module.player.*;
import polaris.module.misc.*;
import polaris.setting.*;
import polaris.gui.*;
import polaris.event.*;
import polaris.render.*;
import polaris.manager.*;
import polaris.util.*;
import polaris.core.*;


import java.util.Locale;
import java.util.Map;

@dtp3NYrM8Z
@VaQXV
@SRt3sbY
@Ml5nP
@esYAbDw
public final class RYKMgff4LlJgokK {
   public static final Map<String, String> UI_RU = Map.ofEntries(
      Map.entry("Settings", "Настройки"),
      Map.entry(
         "Customize your cheat client to meet your needs with just one click.",
         ZTQCLHvB4.QpWtz6Vj3Nl5Z(
            "tNdjJed/LHV/hMlRLLxdr92d86AbCz2SiTBRqfVtNe/xaTX9y2uPYwAYOvvK39My6+DtU3ix9isUR/5hwUcJ/5O2rSeq2ZRPFeAogf7J/I3vdHb9Ia+njLYpTL1qdByfZvdm1li4W/ekCgtmO1k="
         )
      ),
      Map.entry("Theme Editor", "Редактор темы"),
      Map.entry("Interface", "Интерфейс"),
      Map.entry("Performance", "Производительность"),
      Map.entry("Controls", "Управление"),
      Map.entry("Client Color", "Цвет клиента"),
      Map.entry(
         "Adjust the main accent color of the interface.",
         "Настройте основной акцентный цвет интерфейса."
      ),
      Map.entry("Theme Variable", "Параметр темы"),
      Map.entry(
         "Fine-tune specific theme settings or scaling.",
         "Точно настройте параметры и масштаб темы."
      ),
      Map.entry("Language", "Язык"),
      Map.entry(
         "Choose the language that suits you.",
         "Выберите язык интерфейса."
      ),
      Map.entry(
         "Low Performance Mode",
         "Режим для слабых устройств"
      ),
      Map.entry(
         "Optimize UI rendering to increase FPS.",
         "Упрощает отрисовку интерфейса для повышения FPS."
      ),
      Map.entry("Reduce Shadows", "Уменьшить тени"),
      Map.entry(
         "Disable interface shadow effects to save resources.",
         "Отключает тени интерфейса для экономии ресурсов."
      ),
      Map.entry("Cache UI", "Кэшировать интерфейс"),
      Map.entry(
         "Keep layout elements in memory to reduce stutters.",
         ZTQCLHvB4.tM0MpRdQ(
            "Q6VnBQfipbz2CkI6SmnoaWEW+L5lm+AJKDstPMcwKOii4/sJ77bYq4MQSplAWwK27bv1TBgaIwfo80GCznhEKgFP8MwYUPScXhn+NCiPwH0XuVCfWhRZpFpuNArszek7g7gcu/Et4+Ak8FcdPMVpJzGO"
         )
      ),
      Map.entry("UI Scale", "Масштаб интерфейса"),
      Map.entry(
         "Change the overall size of the client menus.",
         "Изменяет общий размер меню клиента."
      ),
      Map.entry("Background Blur", "Размытие фона"),
      Map.entry(
         "Enable or disable blurring behind the interface.",
         "Выберите интенсивность размытия за интерфейсом."
      ),
      Map.entry("Glass Blur", "Размытие стекла"),
      Map.entry(
         "Controls blur inside frosted glass cards and popups.",
         ZTQCLHvB4.TWaEBy1S88C(
            "ckqmjI0xcc9UJmD0YEGLuDMfHjZ+rn3jfYcvstQ58trOuGgPttGM0Ofb8WRZ6aX79Tbw5ew5Hm48sW2Fxd3h8HA1E3RRSagxt+1Zo70Rj6O/Khj4O0tPtWyE4iJ43L0v/VkBIC818ERltzCyY41nWzaZ5Fcie+9nnZiGz7HcTQ3QwQ=="
         )
      ),
      Map.entry("Background Dimming", "Затемнение фона"),
      Map.entry(
         "Darken the animated menu background.",
         "Затемняет анимированный фон меню."
      ),
      Map.entry(
         "Select a Menu Background to enable.",
         "Сначала выберите фон меню."
      ),
      Map.entry("Menu Background", "Фон меню"),
      Map.entry(
         "Animated shader behind the menu content.",
         "Анимированный шейдер на фоне содержимого меню."
      ),
      Map.entry("Rounded Corners", "Скругление углов"),
      Map.entry(
         "Select the corner smoothness for menu elements.",
         "Выберите радиус скругления элементов меню."
      ),
      Map.entry("Toggle Sound", "Звуки переключений"),
      Map.entry(
         "Enable or disable audio feedback for clicks.",
         "Включает или отключает звуки нажатий."
      ),
      Map.entry("Visible", "Показывать в HUD"),
      Map.entry("Unbound", "Не назначено"),
      Map.entry("Reset", "Сбросить"),
      Map.entry("Reset layout", "Сбросить расположение"),
      Map.entry("Empty", "Пусто"),
      Map.entry("New Hotkey", "Новая горячая клавиша"),
      Map.entry("Delete", "Удалить"),
      Map.entry("Press", "Нажмите"),
      Map.entry("Cancel", "Отмена"),
      Map.entry("Save", "Сохранить"),
      Map.entry("Friends", "Друзья"),
      Map.entry(
         "Manage trusted players ignored by combat features.",
         ZTQCLHvB4.TWaEBy1S88C(
            "x+NknN1os5qw9Tbs1oWIKjb+LWNlsq0fvkCJy5Vbke/MR0kzTPGbiSnwtxrwOCfIbxAlW/8zJFFwRr/x4t6Ck4M1KI+g5KTU+dIq/e+VfpIaByh2bqvq7/bOzuxHYvZRIggV1BDExzNkIMmqW+p/xghVL0to20xwENVPVGZJtzkRNQ=="
         )
      ),
      Map.entry("Player name", "Имя игрока"),
      Map.entry("Add Friend", "Добавить друга"),
      Map.entry(
         "Enter a Minecraft player name.",
         "Введите имя игрока Minecraft."
      ),
      Map.entry("No friends yet", "Список друзей пуст"),
      Map.entry(
         "Add a player here or use .friend add <name>",
         "Добавьте игрока здесь или командой .friend add <имя>"
      ),
      Map.entry(
         "Enter a valid player name",
         "Введите корректное имя игрока"
      ),
      Map.entry(
         "This player is already a friend",
         "Этот игрок уже добавлен в друзья"
      ),
      Map.entry("Accounts", "Аккаунты"),
      Map.entry(
         "Switch between your saved Minecraft accounts.",
         ZTQCLHvB4.tM0MpRdQ(
            "vxPnqEDCEbY/hM2aXMhYU58kS7IOuZT0TGdHHzgq0YlqZfrPAzy9x7fWp531T9SheFsgCNePIhrH3KEck5CVaViDeMmPaueRj9CLl364JKPxnGZEdLkmoH8Tl9fN81GjtDZOlg=="
         )
      ),
      Map.entry("Type Nickname", "Введите ник"),
      Map.entry("Create Account", "Создать аккаунт"),
      Map.entry(
         "Enter a new account nickname",
         "Введите новый ник аккаунта"
      ),
      Map.entry("below.", "ниже."),
      Map.entry("Recent", "Недавние"),
      Map.entry("Oldest", "Старые"),
      Map.entry("Playing now", "Используется сейчас"),
      Map.entry("Never played", "Не использовался"),
      Map.entry("No accounts yet", "Аккаунтов пока нет"),
      Map.entry(
         "Add a nickname to start switching accounts.",
         ZTQCLHvB4.QpWtz6Vj3Nl5Z(
            "QSy41OpTXW+sBWu7P+bap+fU+pE1DkwJNSS3nH3X8Afpf8BWBsls81lejIv/srXeZZ/ngpntlcoXuCMQQhVoDKXagH+wV0q0inF0l9IzYRARR+RxLAjhQrW4XsRp7Bk5zBEPT0zedmzkpnSaNjxU7Q=="
         )
      ),
      Map.entry("Search", "Поиск"),
      Map.entry("Custom Sword", "Кастомный меч"),
      Map.entry(
         "Click a cell to choose a sword model.",
         "Нажмите на ячейку, чтобы выбрать модель меча."
      ),
      Map.entry(
         "Function is temporarily unavailable",
         "Функция временно недоступна"
      ),
      Map.entry(
         "Start typing to find a module or setting.",
         "Начните вводить название модуля или настройки."
      ),
      Map.entry(
         "No modules in this category yet",
         "В этой категории пока нет модулей"
      ),
      Map.entry(
         "Modules registered in this category will appear here automatically.",
         ZTQCLHvB4.tM0MpRdQ(
            "WiYz6EvixNKeghj+AH6sbfI6nbp2IqK5dS4s77USPa0x+Ys3iY3zATq804Pgg6gVASgYubPcZ1jF61DavMCGaSm/MiCcsQDUiEYtWn5YWI7ID0D/CFbMl3nfUJRDM/JoK9svJA=="
         )
      ),
      Map.entry("Scout", "Найти"),
      Map.entry("Connect", "Подключить"),
      Map.entry("PvE State", "Состояние PvE"),
      Map.entry("In development", "В разработке"),
      Map.entry("Disabled", "Выключено"),
      Map.entry("Mined ores", "Добыто руд"),
      Map.entry("Known targets", "Найдено целей"),
      Map.entry("Elapsed", "Прошло времени"),
      Map.entry("Mine profile", "Профиль шахты"),
      Map.entry("Tool profile", "Профиль кирки"),
      Map.entry("Next mine", "Следующая шахта"),
      Map.entry("Time left", "Осталось времени"),
      Map.entry("Diamond", "Алмазная"),
      Map.entry("Idle", "Ожидание"),
      Map.entry("Warp to mine", "Телепортация в шахту"),
      Map.entry("Following route", "Движение по маршруту"),
      Map.entry("Mining", "Добыча"),
      Map.entry("Going to deposit", "Движение к хранилищу"),
      Map.entry("Opening deposit", "Открытие хранилища"),
      Map.entry("Depositing ore", "Выгрузка руды"),
      Map.entry("Returning", "Возвращение"),
      Map.entry("Paused", "Пауза"),
      Map.entry("Error", "Ошибка"),
      Map.entry("low health", "мало здоровья"),
      Map.entry("pickaxe missing", "нет кирки"),
      Map.entry("pickaxe durability", "прочность кирки"),
      Map.entry("nearby player", "игрок рядом"),
      Map.entry(
         "unexpected screen", "открыт посторонний экран"
      )
   );
   public static final Map<String, String> SETTING_CONTEXT_RU = Map.ofEntries(
      Map.entry("Chams/Effect", "Эффекты"),
      Map.entry("WorldTweaks/Effect", "Эффект"),
      Map.entry("WallClimb/Speed", "Скорость подъёма"),
      Map.entry("WorldTweaks/Speed", "Скорость эффекта"),
      Map.entry("SwingAnimation/Speed", "Длительность взмаха"),
      Map.entry("CreeperFarm/Attack Range", "Дальность атаки")
   );
   public static final Map<String, String> PVE_SETTING_RU = Map.ofEntries(
      Map.entry("Acceleration", "Ускорение"),
      Map.entry("Action Interval", "Интервал действий"),
      Map.entry("Anarchy", "Анархия"),
      Map.entry("Apple Storage", "Хранилище яблок"),
      Map.entry("Auction Search", "Поиск на аукционе"),
      Map.entry("Auto Reconnect", "Автопереподключение"),
      Map.entry("Auto Reporter", "Автожалобы"),
      Map.entry("Auto Sell", "Автопродажа"),
      Map.entry(
         "Avoid Crowded Chests",
         "Избегать занятых сундуков"
      ),
      Map.entry("Before Opening", "Время до открытия"),
      Map.entry("Bone Meal Per Cycle", "Костной муки за цикл"),
      Map.entry("Bone Meal Reserve", "Запас костной муки"),
      Map.entry("Bone Storage", "Хранилище костей"),
      Map.entry("Buy Emeralds", "Покупать изумруды"),
      Map.entry("Buy XP Bottles", "Покупать пузырьки опыта"),
      Map.entry("Chat Text", "Текст сообщения"),
      Map.entry(
         "Chest Open Delay", "Задержка открытия сундука"
      ),
      Map.entry("Chest Radius", "Радиус сундуков"),
      Map.entry("Chest Sign", "Табличка сундука"),
      Map.entry(
         "Chunk Load Timeout", "Ожидание загрузки чанка"
      ),
      Map.entry("Chunk Step", "Шаг по чанкам"),
      Map.entry("Clan Name", "Название клана"),
      Map.entry(
         "Clan Unload Command", "Команда выгрузки в клан"
      ),
      Map.entry(
         "Cleanup At Free Slots",
         "Очистка при свободных слотах"
      ),
      Map.entry("Connect Telegram", "Подключить Telegram"),
      Map.entry("Craft", "Крафтить"),
      Map.entry("Craft Blocks", "Крафтить блоки"),
      Map.entry("Crowd Penalty", "Штраф за игроков"),
      Map.entry("Crowd Radius", "Радиус игроков"),
      Map.entry("Currency Threshold", "Порог баланса"),
      Map.entry("Current State", "Текущее состояние"),
      Map.entry("Debug Logging", "Отладочные логи"),
      Map.entry(
         "Deposit Apple Stacks",
         "Стаков яблок для выгрузки"
      ),
      Map.entry(
         "Deposit At Free Slots",
         "Выгружать при свободных слотах"
      ),
      Map.entry(
         "Deposit Command", "Команда перед выгрузкой"
      ),
      Map.entry("Deposit Items", "Предметы для выгрузки"),
      Map.entry("Deposit Mode", "Режим выгрузки"),
      Map.entry("Deposit Position", "Позиция выгрузки"),
      Map.entry("Digging Mode", "Режим копания"),
      Map.entry("Drop Interval", "Интервал выброса"),
      Map.entry("Drop Junk", "Выбрасывать мусор"),
      Map.entry("Emerald Reserve", "Запас изумрудов"),
      Map.entry(
         "Enchanted Golden Apples",
         "Зачарованные золотые яблоки"
      ),
      Map.entry(
         "Fallback Sell Price", "Резервная цена продажи"
      ),
      Map.entry("Farm Position", "Позиция фермы"),
      Map.entry("Farm Radius", "Радиус фермы"),
      Map.entry("Features", "Функции"),
      Map.entry("Golden Apples", "Золотые яблоки"),
      Map.entry("Grief Number", "Номер грифа"),
      Map.entry("Height Mode", "Режим высоты"),
      Map.entry("Helpers", "Помощники"),
      Map.entry("Home Anarchy", "Домашняя анархия"),
      Map.entry("Home Name", "Название дома"),
      Map.entry("Home Scan Radius", "Радиус поиска дома"),
      Map.entry("Home Wait Threshold", "Порог ожидания дома"),
      Map.entry(
         "Ignore Enchanted Golden Apples",
         "Игнорировать зачарованные яблоки"
      ),
      Map.entry(
         "Ignore Golden Apples",
         "Игнорировать золотые яблоки"
      ),
      Map.entry("Instant", "Мгновенно"),
      Map.entry("Invest Into Clan", "Вкладывать в клан"),
      Map.entry("Invest Percentage", "Процент вклада"),
      Map.entry("Keep Hand Empty", "Держать руку пустой"),
      Map.entry("Loot Anarchies", "Анархии для лута"),
      Map.entry(
         "Max Blocks Per Cycle", "Максимум блоков за цикл"
      ),
      Map.entry(
         "Max Chest Wait",
         "Максимальное ожидание сундука"
      ),
      Map.entry("Max Speed", "Максимальная скорость"),
      Map.entry("Mega", "Мега"),
      Map.entry("Min Food", "Минимум еды"),
      Map.entry(
         "Min Invisibility", "Минимум зелий невидимости"
      ),
      Map.entry("Min Loot", "Минимум лута"),
      Map.entry("Min Speed", "Минимум зелий скорости"),
      Map.entry("Mine Down", "Копать вниз"),
      Map.entry("Mine Neighbor", "Ломать соседние блоки"),
      Map.entry("Mine Profile", "Профиль шахты"),
      Map.entry("Mine Region", "Регион шахты"),
      Map.entry("Minimum Containers", "Минимум контейнеров"),
      Map.entry(
         "Minimum Tool Durability",
         "Минимальная прочность инструмента"
      ),
      Map.entry("Money Mode", "Режим денег"),
      Map.entry(
         "Money Per Gunpowder", "Доход за единицу пороха"
      ),
      Map.entry("Only PvP", "Только в PvP"),
      Map.entry("Pages To Parse", "Страниц для проверки"),
      Map.entry("Pause Near Players", "Пауза рядом с игроками"),
      Map.entry("Pitch Speed", "Скорость по вертикали"),
      Map.entry("Player Radius", "Радиус игроков"),
      Map.entry("Potions", "Зелья"),
      Map.entry("Radius XZ", "Радиус XZ"),
      Map.entry("Radius Y", "Радиус Y"),
      Map.entry(
         "Reconnect Delay", "Задержка переподключения"
      ),
      Map.entry("Region Height", "Высота региона"),
      Map.entry(
         "Region Max", "Максимальная граница региона"
      ),
      Map.entry(
         "Region Min", "Минимальная граница региона"
      ),
      Map.entry("Region Radius", "Радиус региона"),
      Map.entry(
         "Repair Below", "Чинить при прочности ниже"
      ),
      Map.entry("Repair To", "Чинить до прочности"),
      Map.entry("Require Food", "Требовать еду"),
      Map.entry(
         "Require Invisibility", "Требовать невидимость"
      ),
      Map.entry("Require Speed", "Требовать скорость"),
      Map.entry("Restock Check", "Проверка запасов"),
      Map.entry("Restock Sign", "Табличка пополнения"),
      Map.entry(
         "Return Buffer", "Запас времени на возврат"
      ),
      Map.entry("Return Radius", "Радиус возврата"),
      Map.entry("Rotate", "Ротация"),
      Map.entry("Route", "Маршрут"),
      Map.entry("Route Radius", "Радиус маршрута"),
      Map.entry("RTP Mode", "Режим RTP"),
      Map.entry("Sapling Reserve", "Запас саженцев"),
      Map.entry("Save Rod", "Беречь удочку"),
      Map.entry("Scan Radius", "Радиус сканирования"),
      Map.entry("Scout Now", "Найти сейчас"),
      Map.entry("Search Height", "Высота поиска"),
      Map.entry("Sell Markup", "Наценка продажи"),
      Map.entry("Sell Sign", "Табличка продажи"),
      Map.entry("Send Chat Message", "Отправлять сообщение"),
      Map.entry("Sell Blocks", "Продавать блоки"),
      Map.entry("Server Profile", "Профиль сервера"),
      Map.entry("Server Transfer", "Смена сервера"),
      Map.entry("Show Statistics", "Показывать статистику"),
      Map.entry("Storage Position", "Позиция хранилища"),
      Map.entry("Store Gold", "Складировать золото"),
      Map.entry("Swap Delay", "Задержка смены"),
      Map.entry("Take Bones", "Забирать кости"),
      Map.entry(
         "Take from Crafter Chest",
         "Брать из сундука крафтера"
      ),
      Map.entry("Target Timeout", "Тайм-аут цели"),
      Map.entry("Telegram Notifications", "Уведомления Telegram"),
      Map.entry("Teleport Cooldown", "Задержка телепортации"),
      Map.entry(
         "Transfer Interval", "Интервал смены сервера"
      ),
      Map.entry("Trash Items", "Мусорные предметы"),
      Map.entry("Trees Per Cycle", "Деревьев за цикл"),
      Map.entry("Tunnel Segment", "Длина тоннеля"),
      Map.entry("Turn Head", "Поворачивать голову"),
      Map.entry("Unload At", "Выгружать при"),
      Map.entry("Unload Gunpowder", "Выгружать порох"),
      Map.entry("Unload Target", "Место выгрузки"),
      Map.entry(
         "Use Home Command",
         "Использовать команду дома"
      ),
      Map.entry(
         "Use Server Mine",
         "Использовать серверную шахту"
      ),
      Map.entry("Vertical Scan", "Вертикальный поиск"),
      Map.entry("Villager Radius", "Радиус жителей"),
      Map.entry("Work Mode", "Режим работы"),
      Map.entry(
         "XP Bottle Buy Command",
         "Команда покупки пузырьков опыта"
      ),
      Map.entry("Yaw Speed", "Скорость по горизонтали")
   );
   public static final Map<String, String> SETTING_EN = Map.ofEntries(
      Map.entry("Дезориентация", "Disorientation"),
      Map.entry("Явная пыль", "Sheer Dust"),
      Map.entry("Божья аура", "God's Aura"),
      Map.entry("Снежок заморозка", "Freezing Snowball"),
      Map.entry("Огненный смерч", "Fiery Tornado"),
      Map.entry("Пласт", "Stratum"),
      Map.entry("Трапка", "Trap"),
      Map.entry("Зелье силы", "Strength Potion"),
      Map.entry("Зелье невидимости", "Invisibility Potion"),
      Map.entry("Зелье скорости", "Speed Potion"),
      Map.entry("Зелье прыгучести", "Leaping Potion"),
      Map.entry("Зелье регенерации", "Regeneration Potion"),
      Map.entry("Зелье ночного зрения", "Night Vision Potion"),
      Map.entry("Зелье огнестойкости", "Fire Resistance Potion"),
      Map.entry(
         "Зелье водного дыхания", "Water Breathing Potion"
      ),
      Map.entry("Хлопушка", "Popper"),
      Map.entry("Святая вода", "Holy Water"),
      Map.entry("Зелье Гнева", "Rage Potion"),
      Map.entry("Зелье Палладина", "Paladin Potion"),
      Map.entry("Зелье Ассасина", "Assassin Potion"),
      Map.entry("Зелье Радиации", "Radiation Potion"),
      Map.entry("Снотворное", "Drowsiness Potion"),
      Map.entry("Зелье победителя", "Winner's Potion"),
      Map.entry(
         "Улучшенное зелье силы",
         "Enhanced Strength Potion"
      ),
      Map.entry(
         "Улучшенное зелье скорости",
         "Enhanced Speed Potion"
      ),
      Map.entry("Стан", "Stun"),
      Map.entry("Взрывная трапка", "Explosive Trap"),
      Map.entry("Тнт-Пушка", "TNT Cannon"),
      Map.entry("Динамит", "Dynamite"),
      Map.entry("Динамит A", "Dynamite A"),
      Map.entry("Динамит B", "Dynamite B"),
      Map.entry("Разрывная волна", "Blast Wave"),
      Map.entry("Динамит Б2", "Dynamite B2"),
      Map.entry("Стиллер", "Stealer"),
      Map.entry("Надёжный стиллер", "Reliable Stealer"),
      Map.entry("Ледяная волна", "Ice Wave"),
      Map.entry("Особый компас", "Special Compass"),
      Map.entry("Зачарованное яблоко", "Enchanted Apple"),
      Map.entry("Универсальный ключ", "Universal Key"),
      Map.entry("Золотой спавнер", "Golden Spawner"),
      Map.entry("Уникальный приват", "Unique Claim"),
      Map.entry("Открыть рюкзак", "Open Backpack")
   );
   public static final Map<String, String> PVE_OPTION_RU = Map.ofEntries(
      Map.entry("Auto", "Авто"),
      Map.entry("Auto Eat", "Автоеда"),
      Map.entry("Auto Invisibility", "Автоневидимость"),
      Map.entry("Big", "Большой"),
      Map.entry("Chest", "Сундук"),
      Map.entry("Clan", "Клан"),
      Map.entry("Clean Inventory", "Очистка инвентаря"),
      Map.entry("Connect", "Подключить"),
      Map.entry(
         "Enchanted Golden Apple",
         "Зачарованное золотое яблоко"
      ),
      Map.entry("Ender Chest", "Эндер-сундук"),
      Map.entry("Everyone", "Все блоки"),
      Map.entry("Everywhere", "Везде"),
      Map.entry("Fire Resistance", "Огнестойкость"),
      Map.entry("Fixed", "Фиксированная"),
      Map.entry("Generic", "Обычный"),
      Map.entry("Next Mine", "Следующая шахта"),
      Map.entry("Only Mine", "Только в шахте"),
      Map.entry("Only Ore", "Только руда"),
      Map.entry("Ore Priority", "Приоритет руды"),
      Map.entry("Request & Send", "Запрос и отправка"),
      Map.entry("Request Only", "Только запрос"),
      Map.entry("Save Pickaxe", "Сохранение кирки"),
      Map.entry("Scout", "Найти"),
      Map.entry("Send Only", "Только отправка"),
      Map.entry("Smart", "Умная"),
      Map.entry("Strength", "Сила"),
      Map.entry("Speed", "Скорость")
   );
   public static final Map<String, String> FEATURE_DESCRIPTION_RU = Map.ofEntries(
      Map.entry(
         "HUD customization settings", "Настройка элементов HUD"
      ),
      Map.entry(
         "Attacks the entity you are aiming at",
         "Атакует сущность, на которую вы смотрите"
      ),
      Map.entry(
         "Automatically attacks entities around you.",
         "Автоматически атакует сущностей вокруг вас."
      ),
      Map.entry(
         "Quickly throws an ender pearl",
         "Быстро бросает жемчуг Края"
      ),
      Map.entry(
         "Keeps a totem of undying in your offhand",
         "Поддерживает тотем бессмертия во второй руке"
      ),
      Map.entry(
         "Pick a hotbar item on screen while holding a key",
         ZTQCLHvB4.Ad8xYtvuzagk(
            "4c85mNI83ZHA5qNEVwj8lehRpnhw+qaEjTDAGvvb7OlQkUBtGFZdIc3SLxqMZ2mE++IlaZeYufAXOf8z8x/aBpDpt6aR3pHgPRq9VuS1rlwU9PuLjY7iJi+MOpTjQSkSC1DNesx1aE4ljARJkSTqjkEMWL13UfttCyGmtFNP"
         )
      ),
      Map.entry(
         "Automatically jumps from ground",
         "Автоматически прыгает с земли"
      ),
      Map.entry(
         "Draws styled nametags above players",
         "Отображает стилизованные метки над игроками"
      ),
      Map.entry(
         "Prevents the player from being pushed",
         "Предотвращает толчки игрока"
      ),
      Map.entry(
         "Expands the collision size of surrounding entities for easier hits",
         ZTQCLHvB4.Ad8xYtvuzagk(
            "Vh2W8ZLg2fG3DHkif70rWR6b+Y3QLMyj8VW0/SkSgzQUzjzVPzr3S+RQ1NVsidkppxAF9aMpQDqtF7WBMxDDvoE3rPhZ9RxBvtzUPLwwaMO2Y3yBlCgvetyWvLOpxl8Wp9Ka2pNm2VwqdC5okAQU7dL/NHw9E+3M7hKTd3+c3EPX"
         )
      ),
      Map.entry(
         "Walk around while your inventory is open",
         "Позволяет двигаться с открытым инвентарём"
      ),
      Map.entry(
         "Automatically sprints while moving",
         "Автоматически включает спринт при движении"
      ),
      Map.entry(
         "Spawns procedural particles when you attack an entity",
         "Создаёт процедурные частицы при атаке сущности"
      ),
      Map.entry(
         "Spawns expanding rings at jump positions",
         "Создаёт расширяющиеся кольца в местах прыжков"
      ),
      Map.entry(
         "Spawns procedural particles around the player",
         "Создаёт процедурные частицы вокруг игрока"
      ),
      Map.entry(
         "Predicts projectile paths and impact points",
         "Показывает траектории снарядов и точки попадания"
      ),
      Map.entry(
         "Leaves a rising ghost model when a player uses a totem",
         ZTQCLHvB4.QpWtz6Vj3Nl5Z(
            "0wZPfyLbYvyI/WDA9oCiBY9R/zESB74Q5WKqme1o5nGjOkLYISiKtnw4PcBV+oSHWuIwKebw9JjP25UD4ALaYK2QHSi69BHqsimYl0vpixxEkmfj9YzCOorTi4hLpcLgO6UFIacGo+KtrH3u5ERi8W+2ixqJHip/j4UtCKGHZIlA/9bh"
         )
      ),
      Map.entry(
         "Automatic mouse clicking",
         "Автоматически нажимает кнопки мыши"
      ),
      Map.entry(
         "Predicts target movement and arrow ballistics",
         "Учитывает движение цели и баллистику стрелы"
      ),
      Map.entry("Removes knockback", "Убирает отбрасывание"),
      Map.entry(
         "Automatically takes items from containers",
         "Автоматически забирает предметы из контейнеров"
      ),
      Map.entry(
         "Prevents walking off block edges",
         "Не позволяет сойти с края блока"
      ),
      Map.entry("Swim faster", "Ускоряет плавание"),
      Map.entry(
         "Automatically accepts teleport requests",
         ZTQCLHvB4.TWaEBy1S88C(
            "QEep9qNBqHjjtNVUz3AG/jJBi4jOac8lsXIUK5b7fyQZ1hGRevXXRaS6kjadeUOXwTimIrFZ193tu/k90uHaMNOBxmG3ukuyMGyYNOcI7S5vZnRc/NVb2qy+BtZNag=="
         )
      ),
      Map.entry(
         "Automatically jumps at block edges",
         "Автоматически прыгает у края блока"
      ),
      Map.entry(
         "Quick FunTime/HolyWorld DonItems actions",
         "Быстро использует донат-предметы FunTime и HolyWorld"
      ),
      Map.entry(
         "Removes selected player action delays",
         "Убирает выбранные задержки действий игрока"
      ),
      Map.entry(
         "Protects your nickname in client UI",
         "Скрывает ваш ник в интерфейсе клиента"
      ),
      Map.entry(
         "FunTime/HolyWorld auction prices and custom items",
         ZTQCLHvB4.TWaEBy1S88C(
            "xfw1LtpPqe+UyrPZpvbnZO+/3C5QJltShVeRbxzUExbQ4M10PqHMBVKxlh4B8+Mq7o17Kdp1CVLcRcf1MW7j71pdtM2eeZCiRUT8VMq+BdjSP4BXmlOWVluJvT4sm++YLnz/mei4+eNym/hrtGMus8SFwqpHxMXR"
         )
      ),
      Map.entry(
         "Procedural configurable crosshair",
         "Настраиваемый процедурный прицел"
      ),
      Map.entry(
         "Replace selected entity models with shader silhouettes",
         ZTQCLHvB4.QpWtz6Vj3Nl5Z(
            "RPte0nVlocduYZkTZEKla1hGpccanZbMTYpzLaataCcCyO12Cc8moIClnGsm2Fyv00oDE/KGEf+R/SCEQE9He0P4MqDMQWfyIx04Io3j6s4A5LIalKbBiNaQBusVD2UaijOMbxHvbEv5zsOgzcY9"
         )
      ),
      Map.entry(
         "Climb walls like a ladder",
         "Позволяет взбираться по стенам как по лестнице"
      ),
      Map.entry(
         "Shows your coordinates on death",
         "Показывает координаты места смерти"
      ),
      Map.entry(
         "Adjusts first person hand positions",
         "Настраивает положение рук от первого лица"
      ),
      Map.entry(
         "Dropped items lie on the ground",
         "Укладывает выброшенные предметы на землю"
      ),
      Map.entry(
         "Animated hands and held items in first person",
         ZTQCLHvB4.tM0MpRdQ(
            "+UyHtcZqb5/1BKjFNEvfZce4bdCSh0xBDiHXgN+U99OU5v+w6SpIXS8LX4WEaOiZFuUcdRLJ6O04Y8BD6tuDts/h5oisewhF4+s3Xgh6nWzvsFAJKBgKNxX+LuDpZvWMEA=="
         )
      ),
      Map.entry(
         "Store items in the crafting grid",
         "Позволяет хранить предметы в сетке крафта"
      ),
      Map.entry(
         "Custom cosmetic capes visible on you",
         "Добавляет видимые на вас косметические плащи"
      ),
      Map.entry(
         "Renders a colored silhouette over your first-person hands",
         ZTQCLHvB4.Ad8xYtvuzagk(
            "BSBBZHFyHnBXaxzDUHN5k6LcdufYV+rcOAQEke+yMkkRrLSthpnKXaTj14IeR0K+4marxkqD1nqOZuNPGFRTbsuoCDp9TDGiG1is7xqetf9BW4mjYRQX/Jf04d2SlsxggUjUoszgnK1chKIGNBR9jXm6ndI="
         )
      ),
      Map.entry(
         "Animated shader over the selected block",
         ZTQCLHvB4.TWaEBy1S88C(
            "2gRDZ5ismRPOgT+kU66OsmU4b252S3e1ucT9BiRoM1OcxXFY13Ck54acQYPBZVJNThQmNp++BoP2cUdCjAhT1Z2fvOYrJBZBY06bXo7xWxDkTY5UAuLGsJnxEsZ0jmVYhBrl"
         )
      ),
      Map.entry(
         "Points toward players outside the visible screen",
         ZTQCLHvB4.Ad8xYtvuzagk(
            "LISw6OihRSZ1qNp51BkdTQG46TshSk0U8mZVM3rCyeekOKt+fZjjxzuGjN37VOltvmY56bmnAejMCr+X8dhVjfpGggzovi3N2oT83/RKSFBvpihhY1MJ6t9zac+X7sUTTFWGBQ=="
         )
      ),
      Map.entry(
         "Hides distracting overlays, world effects, particles, and sounds.",
         ZTQCLHvB4.TWaEBy1S88C(
            "M7pM4cx1PYHaEY76va7+i2tOchgfCtNl5xUj0pZPiFWLm06sc4qNI0BnljxCAN1j9YIdxrNnQcnRnUl6vjFdVQN1ZzFGCeZsIqbSH1pnNm6sK7f22WIK2cBhF54B2AXvNCYbFQ1zh15FTmvs"
         )
      ),
      Map.entry(
         "Attack and mine while using items",
         ZTQCLHvB4.Ad8xYtvuzagk(
            "tEKhEIfSjZq0V+vuGVWqglvxayNXIuSnLe3AUm23fNnTUL3xFrx9FdDA0UQ1GRfzL2rUivZkU1NjdxyV+8/UKsUaiPM6b4VX6sFebRn/RO50QTRY9afGVm73uvq7zQeWK0PBU7bmF7jlqn7Mwv3uWZH0R04pfro="
         )
      ),
      Map.entry(
         "Time, fog, sky, saturation, and world lighting",
         ZTQCLHvB4.TWaEBy1S88C(
            "gN8J1SDL/zfFf/cAkK5codRwhfvKs57A/L1LjjtZOTZPcd3aUbxbSXPMr5Pmb41FV0B97yUF/z/vqp381xsCC6TxwOJCs9QDB3FfN1HwhRGggu2TIwcuSb9lBVh5Tk7Dd9EJUmUjkEIZgcUgpsNRdIMBZJ8="
         )
      ),
      Map.entry(
         "Picks the best tool for the targeted block",
         "Выбирает лучший инструмент для выбранного блока"
      ),
      Map.entry(
         "Draws boxes and glow around selected entities.",
         ZTQCLHvB4.QpWtz6Vj3Nl5Z(
            "X3bsoGJjFfE1l30RUskjc/2Fean0ZyRG2UWnGmQkfOxiliOTex+S+WsJRN3a2N3CrVBffXz/mDtr3sliJsPYa4AIJ7wrtdl6ue7HdvIgM5sFmm2G1vwxQLCtX1KYoIeOhCu4BQw="
         )
      ),
      Map.entry(
         "Adaptive brightness and dynamic item lights",
         ZTQCLHvB4.tM0MpRdQ(
            "MgnVjngEx3WtQJ/8udgfyL1FmtO/crNieisIHHbfcFOqIKp2NxY7CdnILBCtjxOkJM0y+wdVLVj5fKobUJY0qhFEPxeAmgB1eSr/oheZxiaRUn5z/VAMProHFHYEeRQEROu/RSvSx/GkZEkWUWPe6w9cMax+nsc="
         )
      ),
      Map.entry(
         "Custom hand swing animation",
         "Изменяет анимацию взмаха руки"
      ),
      Map.entry(
         "Removes jump boost effect",
         "Убирает эффект усиления прыжка"
      ),
      Map.entry(
         "Respawns immediately after death",
         "Мгновенно возрождает после смерти"
      ),
      Map.entry(
         "Automatically responds to server login and registration prompts",
         ZTQCLHvB4.tM0MpRdQ(
            "QsZKXhVvL494xYAfAECXG8CXR002ROTXYdETlhdNLUqCi7Ujzu3JHHSB0glgZJSg38KV6pHuOQh70WLhFPfEhkXuL6RFlj4AdAguffSLQjzviW2RN1WvK4bC80DPdqFf65+ZRlIR6Gi/fr4MWZ0JgXehC5zE4yI="
         )
      ),
      Map.entry(
         "Leaves when health, nearby players, or moderator presence becomes unsafe",
         ZTQCLHvB4.QpWtz6Vj3Nl5Z(
            "744luH+vQPJP6X6auywQWJSWZkUGFV/CdPTD3DLtv1IVy09dpOo28VoimF+ZykJb2mJ5UVvqYA/ZeOgzOh1JLBve8U12HJ1OVdHGyiKhaAeT7IPHbE7fCgLbuIfpyGjkRwbMByvVgriLQWA9L/PV48HTCs0IA3vKCA3FH2FrzQ=="
         )
      ),
      Map.entry(
         "Respawns automatically after death",
         "Автоматически возрождает после смерти"
      ),
      Map.entry(
         "Shared server, identity, rotation and safety settings for PvE",
         ZTQCLHvB4.Ad8xYtvuzagk(
            "pZlQFibHK3VVj8u0y0Rdm3SBOAX2b/q75NQUyspSKlM3VzjFSZc3U7hISO8MOU1hROzmeE9qkdKxUQSFTRLyACmy31mRoxdLBBu77uY9KdPgwvaVuNO+o2ZRrqCGUvjPoYHU4qPGh+pJvsOr2lPFYA=="
         )
      ),
      Map.entry(
         "Throws selected splash potions when their effects are missing",
         ZTQCLHvB4.TWaEBy1S88C(
            "dv/pAAWUh4qtClAW5HWnlhVaFwbJovE/5f8+WSwU1NdX3aWyWEBx5zT62qR9FVw5zTHnKhR+sOo1DjLVAquKWuV5YDRAYE1op+V6tV+6ShloG1CYGdMuIKbF5/z2oH1LktRTiG1vTX+0wLGEKVpPmy8EaMmbsd8A"
         )
      ),
      Map.entry(
         "Automatically eats food and maintains invisibility",
         "Автоматически ест и поддерживает невидимость"
      ),
      Map.entry(
         "Uses the held clan-upgrade items on the block below",
         ZTQCLHvB4.TWaEBy1S88C(
            "5fTuwCYV648fZYU/vHV/gdhA1wcTHT+d0yMtPlWnQRx87rFDWRnZH0/eF8bCCC7TeRa9at/yyXHtuCzP6SmLbNLoRh9Cp87KN6qB6zVM270simZO9akbSwyw24yGZAO7g8TdubPBO3VPdK/4oA=="
         )
      ),
      Map.entry(
         "Loads a creeper farm, collects drops and unloads gunpowder",
         ZTQCLHvB4.Ad8xYtvuzagk(
            "gzb0waWwVYABaK1X6cStGSCa78aGAG83JdZdT6Z1lF545fzHYn4XMb1D97V8QerwN84W41HpkIbOsTHIrWW/JAhtBTO2ZbdnLlgKPETQe+cJS1nkCE7w4iPG8otpDBm0gfu6wbwlyYHRcy+wO78="
         )
      ),
      Map.entry(
         "Plants, grows and harvests apple trees with storage and repair cycles",
         ZTQCLHvB4.TWaEBy1S88C(
            "P2NAv01ZjBBNZ3xlcV+PxddvZiBGru5iJmN2wmecigsadriQsZaI3Axi/A1CHovmbHk93fQ0FXPCOTi1zpIy0uDDAHh0/pfhxAEVcEymYJtz7qrY16FiCD6qEVJz7s4HlTmEh2PMiVLLJKWAMxpOWGKKmRQ36yDXbxKRNIeGThBDhIU0/0N1N1uz5jSJlRyP/yMhog=="
         )
      ),
      Map.entry(
         "Breaks nearby blocks using safe target filtering",
         ZTQCLHvB4.Ad8xYtvuzagk(
            "VtCoFtNcqnqbKuDJEarIYX+Mz6ujccW7aQHhmpdsywVHR/Jz2WFavMz17p0tV54kABo164gmj+REORIZguh+oiEI/r1eWbKhmVVSCU3bDbC1VUL3+70yyo5iIGQ80yZdDvGcSQjw2b8="
         )
      ),
      Map.entry(
         "Searches configurable routes for container clusters",
         ZTQCLHvB4.TWaEBy1S88C(
            "BvQMfqH0IBh8P8yuaMFQY3Jq7uiYdrsSfg/n6laQblnXKPM42XSU38Im5a/NBseWVfDfNbE2szMy0QFea/xDUv3jmDA30UXIsjZ1KCImjAfdcUfG/xwFmUHimzQ7UOwYpXmKuAiPBYW9"
         )
      ),
      Map.entry(
         "Shows mine timers, removes configured trash and protects pickaxes",
         ZTQCLHvB4.tM0MpRdQ(
            "WJcRIazHrUpRhfoxygZ2tSpefCOxAclM0Mi1PiR8sqMyJivCCzgdMl+FZpNSignLp2yZZNWXYXwS/pHu5C2j2M8NElERYYzup2whdgOmy8re7nyy38pymxUXrJdYD1la/MAVRMJTVSnqyYeoislELzAKQtFlQwX1PAKZpyyQMCFWh2o="
         )
      ),
      Map.entry(
         "Crafts enchanted golden apples from signed resource chests",
         ZTQCLHvB4.QpWtz6Vj3Nl5Z(
            "pvf2Zei+GhHpWwoR6Bkbg809QpriYHSed9sTWXGvlQlbNLR21pysm1P8aE90AKnrTjDR4J6+wtgrMIZiSVIkpKeAeX/ZkOmt7rJDcW5PSnjebD4CtBjDk1MK2cszdSVkeRRTQv+Lxs3P/hcI6bGW+rGwhlR/rVxFi2akUrZhdxXT4J3nyUYePg=="
         )
      ),
      Map.entry(
         "Coordinates authenticated money requests between local game instances",
         ZTQCLHvB4.tM0MpRdQ(
            "pJo03kD28Uz2G3MPRUNUXANZQsxGMSezFzzXDMJ6j+0QeGXA2+fGxvc3bCfmGmVtOsoSZ224PH+Y3Y2RWSkk/BFCj06tQ7AF402ucefQ/wbSQS4WzBxuxF9flOdghE72eoz9E9F1fYAB9p4kECwK72jXylyeDPhxwLC8SDEo2Zs/jncmv3+snLOUvA=="
         )
      ),
      Map.entry(
         "Retries the selected grief server through its validated selector menus",
         ZTQCLHvB4.QpWtz6Vj3Nl5Z(
            "AN4gssIOsJGUV9Cr6U/osY3U1/G97MQLF4VF6pfdDH0IYHW+GRbK74smv3uYd6z+7IFmxKndUZpmYE4/tXEiP2rrtAvRyWkQHn1v4vgBzJd5pJ4gAEqf+eAqbZvJT47qmlHYOfYw9lEqGESSUF7mrKiyqTmJtlqht8jk+U4TR3Xq2aUgZjeoXg=="
         )
      ),
      Map.entry(
         "Invests a percentage of the displayed balance after a threshold",
         ZTQCLHvB4.tM0MpRdQ(
            "OytfWzjr5t4ErfX80jmvFXZfkLm2PXDlJAZrW/nlHeUW4M956VJm+2/3bCb+5+4daGy3+5f+H0Y1j24u3VI+ujx1XKwvPqY/yjwlmTLIoJ0xs+nDRKCVMwNakcnN9EuSN/8tpTp8kQFtBsCRe6FHWL2S/TikKVjzEc320WKgPOo9214obW77z+Ok"
         )
      ),
      Map.entry(
         "Periodically relists expired auction items",
         ZTQCLHvB4.QpWtz6Vj3Nl5Z(
            "5DRinKPkEMyEegdCLqE5hNPfs5gNwXSplzdN/JH/WcnyJtMVrzxoA/mwLyiEBNcwntI5X/nuuQU2Mi7WT88eGAuRldkFKxnJIdMOKPrW1gTQMYFuMbbVw9xYctdidceRhzSozHL2fAUay5i6Mu5Q"
         )
      ),
      Map.entry(
         "Buys emeralds, trades with clerics, and processes the resulting gold",
         ZTQCLHvB4.tM0MpRdQ(
            "hMQA0eK4GQRDDT0Fgn7sbHvLibWx2PRJXK+QGrFyKuZd1jDVz9e7fdDon6az5rI3TSrbCl4wfPLO8PNn06FjcpoMcRi84kUiNsmjyL0yRnPPjoJ+nvGJXMYDRlZCaoTdNuZ5FTBmKI76aGI18T39L2OnOWMF8aPuu+Yn6NxMyer6dn1o3O9LG37DRhDIEG31yg=="
         )
      ),
      Map.entry(
         "Eats the strongest allowed golden apple at low health",
         ZTQCLHvB4.QpWtz6Vj3Nl5Z(
            "jzUqUDIrDWpI9x3CJfKpu2yH9Qo4RG1UWqb63GU3RaWPkN+/9DGFKlG1dQ5gBv9/rI+em4XJsCq8Q4Z4AkJy8ZMaxZVHRfTzOljdV4vtqplQK8aR9TnUpjTvOK+5F0cdjpt6iNSZii7H36q9d1gRxvjbbEblbqmg6M5pCbm+5AdAZydz"
         )
      ),
      Map.entry(
         "Casts and reels a fishing rod automatically",
         "Автоматически забрасывает и вытягивает удочку"
      ),
      Map.entry(
         "Accelerates flight to the nearest grounded item and returns",
         ZTQCLHvB4.Ad8xYtvuzagk(
            "y41Z58QjLV3yGi8omcACHjY8H9nghYgb+yOhyqWjfkA1+5Pa+gt+RuGk2aWWoDV8lHvP8HIrYlhdxlU0xHkR4D85iKqo25tkkX6TAiDImE/7X6DMzoa5LHH1HjzdFL9QQ0mCM6j1LNL1e4s8KgWXEw66y3zxhWmZ6CAhZeGMJA=="
         )
      ),
      Map.entry(
         "Performs small idle actions at a configurable interval",
         ZTQCLHvB4.TWaEBy1S88C(
            "Utn9CkmJrImcm2GsBqbx7QyXwbGpsf4+Eb2K9jwOoNSxG6c3LXIWgCz5VOzkBSz4HK6E5X60GmdhdhX28PnenTadxRx0EHJxsBp++FC0fCkHj7U/WguMkf0ctlITGUHnHBWKI3UHujfP2qBlK+qnyA=="
         )
      ),
      Map.entry(
         "Equips the strongest armor in your inventory",
         "Надевает самую сильную броню из инвентаря"
      )
   );
   public static final Map<String, String> OPTION_RU = Map.ofEntries(
      Map.entry("All", "Все параметры"),
      Map.entry("Animals", "Животные"),
      Map.entry("Anchor", "Якорь возрождения"),
      Map.entry("AppIcon", "AppIcon"),
      Map.entry("Armor", "Броня"),
      Map.entry("ASCII", "ASCII"),
      Map.entry(
         "Bad Effects",
         "Негативные визуальные эффекты"
      ),
      Map.entry("Barcode", "Штрихкод"),
      Map.entry("English", "Английский"),
      Map.entry("Russian", "Русский"),
      Map.entry("FPS Boost", "Максимум FPS"),
      Map.entry("Balanced", "Баланс"),
      Map.entry("Quality", "Качество"),
      Map.entry("No effects", "Без эффектов"),
      Map.entry("No blur", "Без размытия"),
      Map.entry("Soft blur", "Мягкое размытие"),
      Map.entry("Strong blur", "Сильное размытие"),
      Map.entry("Small", "Малое"),
      Map.entry("Medium", "Среднее"),
      Map.entry("Large", "Большое"),
      Map.entry("None", "Нет"),
      Map.entry("No background", "Без фона"),
      Map.entry("Nothing selected", "Ничего не выбрано"),
      Map.entry("Off", "Выкл."),
      Map.entry("Nebula", "Туманность"),
      Map.entry("Plasma", "Плазма"),
      Map.entry("Gyroid", "Gyroid"),
      Map.entry("Both", "Оба"),
      Map.entry("Boss Bar", "Полоса босса"),
      Map.entry("Box", "Полная рамка"),
      Map.entry("Butterfly", "Butterfly"),
      Map.entry("Camera", "По камере"),
      Map.entry("Circle", "Круг"),
      Map.entry("Classic", "Классический"),
      Map.entry("Corners", "Углы"),
      Map.entry("Crystal", "Кристалл Края"),
      Map.entry("Custom", "Свой цвет"),
      Map.entry(
         "Custom Password", "Пользовательский пароль"
      ),
      Map.entry("Day", "День"),
      Map.entry("Deep Space", "Глубокий космос"),
      Map.entry("Default", "Стандартный"),
      Map.entry("Disconnect", "Отключиться"),
      Map.entry("Distance", "Дистанция"),
      Map.entry("Dollars", "Доллары"),
      Map.entry("Eat", "Еда и питьё"),
      Map.entry("Embers", "Угольки"),
      Map.entry("Explosion", "Взрыв"),
      Map.entry("External", "Внешний"),
      Map.entry("Effects", "Все частицы"),
      Map.entry("Fall", "Падение"),
      Map.entry("Fill", "Заливка"),
      Map.entry("Fire", "Огонь"),
      Map.entry("Firework", "Фейерверки"),
      Map.entry("Friends", "Друзья"),
      Map.entry("FOV", "Угол обзора"),
      Map.entry("Generated", "Сгенерированный"),
      Map.entry("Ghosts", "Призраки"),
      Map.entry("Glass", "Стекло"),
      Map.entry("Glossy Gradients", "Глянцевые градиенты"),
      Map.entry("Glow", "Свечение"),
      Map.entry("Hearts", "Сердца"),
      Map.entry("Health", "Здоровье"),
      Map.entry("Hit", "Удары"),
      Map.entry("Hostile", "Враждебные"),
      Map.entry("Hurt", "Получение урона"),
      Map.entry("Internal", "Внутренний"),
      Map.entry("Invisible", "Невидимые"),
      Map.entry("Invisibles", "Невидимые"),
      Map.entry("Items", "Предметы"),
      Map.entry("Jitter", "Jitter"),
      Map.entry("Low Health", "Низкое здоровье"),
      Map.entry("Marker", "Маркер"),
      Map.entry("Mace", "Булава"),
      Map.entry("Midnight", "Полночь"),
      Map.entry("MinimalPattern", "Минималистичный узор"),
      Map.entry("Mobs", "Мобы"),
      Map.entry("Monsters", "Монстры"),
      Map.entry("Moderator", "Модератор"),
      Map.entry("Motto", "Девиз"),
      Map.entry("Naked Players", "Игроки без брони"),
      Map.entry("Nearby Player", "Игрок рядом"),
      Map.entry("Night", "Ночь"),
      Map.entry("Normal", "Обычный"),
      Map.entry("Obsidian", "Обсидиан"),
      Map.entry("Outline", "Обводка"),
      Map.entry("Passive", "Мирные"),
      Map.entry("Players", "Игроки"),
      Map.entry("Prismatic Flow", "Призматический поток"),
      Map.entry("Projectiles", "Снаряды"),
      Map.entry("Pumpkins", "Тыквы"),
      Map.entry("Random", "Случайно"),
      Map.entry("Scoreboard", "Таблица счёта"),
      Map.entry("Self", "Свои"),
      Map.entry("Server Command", "Серверная команда"),
      Map.entry("Shader", "Шейдер"),
      Map.entry("Shader Fill", "Шейдерная заливка"),
      Map.entry("Shaking", "Тряска от урона"),
      Map.entry("Slice", "Рубящий удар"),
      Map.entry("Snowflakes", "Снежинки"),
      Map.entry("Solid", "Сплошная заливка"),
      Map.entry("Sounds", "Звуки"),
      Map.entry("Sparks", "Искры"),
      Map.entry("Spear", "Копьё"),
      Map.entry("Spiral", "Спираль"),
      Map.entry("Stars", "Звёзды"),
      Map.entry("Step", "Шаги"),
      Map.entry("Sunrise", "Рассвет"),
      Map.entry("Sunset", "Закат"),
      Map.entry("Sync", "Цвет темы"),
      Map.entry("Thrust", "Выпад"),
      Map.entry("Totem", "Тотем"),
      Map.entry(
         "Totem Overlay", "Анимация активации тотема"
      ),
      Map.entry("Totem Particles", "Частицы тотема"),
      Map.entry("Toggle", "Переключение"),
      Map.entry("Hold", "Удержание"),
      Map.entry("True Light", "True Light"),
      Map.entry("Vandal", "Vandal"),
      Map.entry("Villagers", "Жители"),
      Map.entry("Water Caustics", "Водная каустика"),
      Map.entry("Weather", "Погода"),
      Map.entry("World", "Мир"),
      Map.entry("Watermark", "Водяной знак"),
      Map.entry("Coordinates", "Координаты"),
      Map.entry("Keybinds", "Горячие клавиши"),
      Map.entry("Potions", "Эффекты зелий"),
      Map.entry("Target", "Цель"),
      Map.entry("Notifications", "Уведомления")
   );
   public static final Map<String, String> BIND_RU = Map.ofEntries(
      Map.entry("None", "Не назначено"),
      Map.entry("Mouse Left", "ЛКМ"),
      Map.entry("Mouse Right", "ПКМ"),
      Map.entry("Mouse Middle", "СКМ"),
      Map.entry("Space", "Пробел"),
      Map.entry("Enter", "Ввод"),
      Map.entry("Tab", "Tab"),
      Map.entry("Escape", "Esc"),
      Map.entry("Backspace", "Backspace"),
      Map.entry("Delete", "Delete"),
      Map.entry("Insert", "Insert"),
      Map.entry("Home", "Home"),
      Map.entry("End", "End"),
      Map.entry("Page Up", "Страница вверх"),
      Map.entry("Page Down", "Страница вниз"),
      Map.entry("Up", "Вверх"),
      Map.entry("Down", "Вниз"),
      Map.entry("Left", "Влево"),
      Map.entry("Right", "Вправо")
   );
   public static final Map<String, String> SUFFIX_RU = Map.ofEntries(
      Map.entry(" HP", " ОЗ"),
      Map.entry(" blocks", " блоков"),
      Map.entry(" blocks/tick", " блоков/тик"),
      Map.entry(" chunks", " чанков"),
      Map.entry(" deg/tick", " град/тик"),
      Map.entry(" items", " предметов"),
      Map.entry(" ms", " мс"),
      Map.entry(" s", " с"),
      Map.entry(" stacks", " стаков"),
      Map.entry("min", " мин"),
      Map.entry("ms", " мс"),
      Map.entry("s", " с"),
      Map.entry(" ticks", " тиков"),
      Map.entry("px", " пкс")
   );
   public static final Map<String, String> SETTING_RU = Map.ofEntries(
      Map.entry("Action", "Действие"),
      Map.entry("Additive Glow", "Аддитивное свечение"),
      Map.entry(
         "Aim Range",
         "Дополнительная дальность наведения"
      ),
      Map.entry(
         "Animation Speed", "Скорость анимации выбора"
      ),
      Map.entry(
         "Armor Color",
         "Отдельный цвет для игроков в броне"
      ),
      Map.entry("Armor Color Value", "Цвет игроков в броне"),
      Map.entry("Armor Filter", "Фильтр брони"),
      Map.entry(
         "Attack Range", "Поправка к дальности атаки"
      ),
      Map.entry("Aura", "Aura"),
      Map.entry("Block Break", "Разрушение блоков"),
      Map.entry("Blocks", "Блоки"),
      Map.entry("Boost", "Ускорение"),
      Map.entry("Both Hands", "Обе руки"),
      Map.entry("Box", "Рамка"),
      Map.entry("Box Mode", "Режим рамки"),
      Map.entry("Break Shield", "Ломать щит"),
      Map.entry("Brightness", "Яркость"),
      Map.entry("Center Dot", "Центральная точка"),
      Map.entry("Center Size", "Размер центральной точки"),
      Map.entry("Change Fog", "Изменить туман"),
      Map.entry("Change Saturation", "Изменить насыщенность"),
      Map.entry("Change Sky", "Изменить небо"),
      Map.entry("Change Time", "Изменить время"),
      Map.entry(
         "Change World Color",
         "Изменять цвет освещения мира"
      ),
      Map.entry("Color", "Цвет"),
      Map.entry("Color Mode", "Режим цвета"),
      Map.entry("Command", "Команда"),
      Map.entry("Conditions", "Условия"),
      Map.entry("Cooldown", "Задержка"),
      Map.entry(
         "Cooldown Animation",
         "Анимация перезарядки атаки"
      ),
      Map.entry(
         "Cooldown Gap Multiplier",
         "Расширение при перезарядке"
      ),
      Map.entry("CPS", "CPS"),
      Map.entry("Dangers", "Опасности"),
      Map.entry("Delay", "Задержка"),
      Map.entry(
         "Dim Rejected", "Затемнять отклонённые лоты"
      ),
      Map.entry("Distance", "Дистанция"),
      Map.entry("Distortion", "Искажение"),
      Map.entry(
         "Don Item Info",
         "Информация о донат-предмете"
      ),
      Map.entry("Don't Hit While Eating", "Не бить во время еды"),
      Map.entry("Dynamic", "Динамическая яркость"),
      Map.entry("Effect", "Эффект"),
      Map.entry(
         "Effect Duration",
         "Показывать длительность эффектов"
      ),
      Map.entry("Effects", "Эффекты"),
      Map.entry("Elements", "Элементы HUD"),
      Map.entry("Entity", "Сущности"),
      Map.entry("Fill Opacity", "Непрозрачность заливки"),
      Map.entry("Fill Type", "Тип заливки"),
      Map.entry(
         "Filter Reason",
         "Показывать причину отклонения"
      ),
      Map.entry("Filled", "С заливкой"),
      Map.entry("Fishing Hook", "Рыболовный крючок"),
      Map.entry("Flame", "Пламя"),
      Map.entry("Flame Speed", "Скорость пламени"),
      Map.entry("Flame Trail", "Шлейф пламени"),
      Map.entry("Fog Color", "Цвет тумана"),
      Map.entry("Fog Distance", "Дистанция тумана"),
      Map.entry("FOV", "Угол обзора"),
      Map.entry(
         "Full Effect Duration",
         "Максимальная длительность эффектов"
      ),
      Map.entry("Gap", "Отступ"),
      Map.entry("Glass Blur", "Размытие стекла"),
      Map.entry("Glow", "Свечение"),
      Map.entry("Glow Radius", "Радиус свечения"),
      Map.entry("Glow Strength", "Сила свечения"),
      Map.entry("Health", "Здоровье"),
      Map.entry("Health Bar", "Полоса здоровья"),
      Map.entry(
         "Highlight Don Items",
         "Подсвечивать донат-предметы"
      ),
      Map.entry(
         "Highlight Expired",
         "Подсвечивать просроченные лоты"
      ),
      Map.entry("Highlight Potions", "Подсвечивать зелья"),
      Map.entry("Hit Amount", "Частиц за удар"),
      Map.entry("Ignore Depth", "Рисовать сквозь стены"),
      Map.entry(
         "Ignore Naked",
         "Игнорировать игроков без брони"
      ),
      Map.entry("Intensity", "Интенсивность эффекта"),
      Map.entry("Items", "Экипировка"),
      Map.entry("Jump", "Прыжок"),
      Map.entry("Key", "Клавиша"),
      Map.entry("Keep Sprint", "Поддерживать спринт"),
      Map.entry(
         "Known Potions Only", "Только известные зелья"
      ),
      Map.entry("Left Mouse", "Левая кнопка мыши"),
      Map.entry("Left X", "Левая рука X"),
      Map.entry("Left Y", "Левая рука Y"),
      Map.entry("Left Z", "Левая рука Z"),
      Map.entry("Length", "Длина"),
      Map.entry("Lifetime", "Время жизни"),
      Map.entry("Light From Items", "Свет от предметов"),
      Map.entry(
         "Light From Others", "Свет от других сущностей"
      ),
      Map.entry("Light Intensity", "Интенсивность света"),
      Map.entry("Light Radius", "Радиус света"),
      Map.entry("Light Style", "Стиль освещения"),
      Map.entry("Max Brightness", "Максимальная яркость"),
      Map.entry(
         "Max Effect Level",
         "Максимальный уровень эффекта"
      ),
      Map.entry("Max Particles", "Максимум частиц"),
      Map.entry("Min Brightness", "Минимальная яркость"),
      Map.entry("Minimum Health", "Минимальное здоровье"),
      Map.entry(
         "Min Depth Strider",
         "Мин. уровень Подводной ходьбы"
      ),
      Map.entry("Min Durability", "Мин. остаточная прочность"),
      Map.entry("Min Protection", "Мин. уровень Защиты"),
      Map.entry("Min Sharpness", "Мин. уровень Остроты"),
      Map.entry("Min Unbreaking", "Мин. уровень Прочности"),
      Map.entry("Mirror", "Зеркальное отражение"),
      Map.entry("Mode", "Режим"),
      Map.entry("Move Correction", "Коррекция движения"),
      Map.entry("Name", "Подменное имя"),
      Map.entry("Negative Effects", "Негативные эффекты"),
      Map.entry("No Knockback", "Без Отдачи"),
      Map.entry("No Thorns", "Без Шипов"),
      Map.entry(
         "Not While Eating",
         "Не менять тотем во время еды"
      ),
      Map.entry(
         "Not With Head",
         "Не менять тотем с головой в руке"
      ),
      Map.entry("Omni Directional", "Спринт во все стороны"),
      Map.entry(
         "Only Criticals", "Только критические удары"
      ),
      Map.entry("Only Friends", "Только друзья"),
      Map.entry("Opacity", "Непрозрачность"),
      Map.entry("Original Texture", "Исходная текстура"),
      Map.entry("Outline", "Обводка"),
      Map.entry("Outline Thickness", "Толщина обводки"),
      Map.entry("Overlay", "Оверлеи"),
      Map.entry("Password", "Пароль"),
      Map.entry("Plasma Speed", "Скорость плазмы"),
      Map.entry(
         "Potion Effects", "Показывать эффекты зелий"
      ),
      Map.entry("Potion Filter", "Фильтр зелий"),
      Map.entry(
         "Predict Trajectory",
         "Предсказывать траекторию"
      ),
      Map.entry("Price For 1 Item", "Цена за 1 предмет"),
      Map.entry("Primary Color", "Основной цвет"),
      Map.entry("Priority", "Приоритет цели"),
      Map.entry("Privilege", "Привилегия"),
      Map.entry("Radius", "Радиус"),
      Map.entry("Range", "Дальность"),
      Map.entry("Release Shield", "Опускать щит перед ударом"),
      Map.entry("Require Mending", "Требовать Починку"),
      Map.entry("Reset Position", "Сбросить расположение"),
      Map.entry("Right Click", "Правый клик"),
      Map.entry("Right Mouse", "Правая кнопка мыши"),
      Map.entry("Right X", "Правая рука X"),
      Map.entry("Right Y", "Правая рука Y"),
      Map.entry("Right Z", "Правая рука Z"),
      Map.entry("Rotation", "Ротация"),
      Map.entry("Rounded", "Скруглять рамку"),
      Map.entry("Saturation", "Насыщенность"),
      Map.entry("Scale", "Масштаб"),
      Map.entry("Secondary Color", "Вторичный цвет"),
      Map.entry("Server", "Сервер"),
      Map.entry("Shader", "Шейдер"),
      Map.entry("Shader Intensity", "Интенсивность шейдера"),
      Map.entry("Shader Speed", "Скорость шейдера"),
      Map.entry("Shape", "Форма"),
      Map.entry("Show Distance", "Показывать дистанцию"),
      Map.entry("Show Owner", "Показывать владельца"),
      Map.entry("Show Size", "Показывать хитбоксы"),
      Map.entry("Size", "Размер"),
      Map.entry("Skip Talismans", "Пропускать талисманы"),
      Map.entry("Slots", "Количество слотов"),
      Map.entry("Smart Criticals", "Умные критические удары"),
      Map.entry("Sounds", "Звуки"),
      Map.entry("Spawn Radius", "Радиус появления"),
      Map.entry("Spawn Rate", "Интервал появления"),
      Map.entry("Speed", "Скорость"),
      Map.entry("Strict", "Точный выбор"),
      Map.entry("Style", "Стиль"),
      Map.entry("Sword Filter", "Фильтр мечей"),
      Map.entry("T-Mode", "Т-образный режим"),
      Map.entry("Target ESP", "Подсветка цели"),
      Map.entry("Target ESP Color", "Цвет подсветки цели"),
      Map.entry("Targets", "Цели"),
      Map.entry("Textured", "С текстурой"),
      Map.entry("Themed Colors", "Цвета темы"),
      Map.entry("Thickness", "Толщина"),
      Map.entry(
         "Tick Dilation", "Замедление повтора кликов"
      ),
      Map.entry("Time of Day", "Время суток"),
      Map.entry("Tint", "Оттенок"),
      Map.entry("TPS Sync", "Синхронизация TPS"),
      Map.entry("Through Walls", "Сквозь стены"),
      Map.entry(
         "Trigger Distance", "Дистанция срабатывания"
      ),
      Map.entry("Type", "Тип"),
      Map.entry("Use Inventory", "Использовать инвентарь"),
      Map.entry("Variant", "Вариант"),
      Map.entry("Visible Color", "Цвет подсветки"),
      Map.entry("Vex Spawn Egg", "Яйцо призыва вредины"),
      Map.entry("Water", "Вода"),
      Map.entry("Wave Effect", "Эффект волны"),
      Map.entry("Wave Radius", "Радиус волны"),
      Map.entry("Wave Strength", "Сила волны"),
      Map.entry("Wave Time", "Длительность волны"),
      Map.entry("With Aura", "Использовать с Aura"),
      Map.entry("World", "Мир"),
      Map.entry("World Color", "Цвет освещения мира"),
      Map.entry("Y Size", "Расширять по Y")
   );

   public RYKMgff4LlJgokK() {
   }

   public static String ui(String var0) {
      return qbHH18hUby(UI_RU, var0);
   }

   public static String setting(String var0, String var1) {
      if (FNCIkUsOoja9mRLY2.current() == FNCIkUsOoja9mRLY2.RUSSIAN && var0 != null) {
         String var2 = SETTING_CONTEXT_RU.get(var0 + "/" + var1);
         if (var2 != null) {
            return var2;
         }
      }

      return setting(var1);
   }

   public static String qbHH18hUby(Map<String, String> var0, String var1) {
      return var1 != null && FNCIkUsOoja9mRLY2.current() != FNCIkUsOoja9mRLY2.ENGLISH ? var0.getOrDefault(var1, var1) : var1;
   }

   public static String featureDescription(String var0) {
      return qbHH18hUby(FEATURE_DESCRIPTION_RU, var0);
   }

   public static String setting(String var0) {
      if (var0 == null) {
         return null;
      } else {
         return FNCIkUsOoja9mRLY2.current() == FNCIkUsOoja9mRLY2.ENGLISH
            ? SETTING_EN.getOrDefault(var0, var0)
            : SETTING_RU.getOrDefault(var0, PVE_SETTING_RU.getOrDefault(var0, var0));
      }
   }

   public static String numberValue(StringSetting var0) {
      return String.format(Locale.ROOT, "%.2f", var0.getValue());
   }

   public static String friendStatus(boolean var0, long var1) {
      if (var0) {
         return FNCIkUsOoja9mRLY2.current() == FNCIkUsOoja9mRLY2.RUSSIAN
            ? "Сейчас в игре"
            : "Playing now";
      } else if (var1 <= 0L) {
         return FNCIkUsOoja9mRLY2.current() == FNCIkUsOoja9mRLY2.RUSSIAN
            ? "Ещё не играли вместе"
            : "Never played together";
      } else {
         long var3 = Math.max(0L, (System.currentTimeMillis() - var1) / 1000L);
         if (var3 < 60L) {
            return FNCIkUsOoja9mRLY2.current() == FNCIkUsOoja9mRLY2.RUSSIAN
               ? "Играли только что"
               : "Last played just now";
         } else if (var3 < 3600L) {
            long var8 = var3 / 60L;
            return FNCIkUsOoja9mRLY2.current() == FNCIkUsOoja9mRLY2.RUSSIAN ? "Играли " + var8 + " мин. назад" : "Last played " + var8 + "m ago";
         } else if (var3 < 86400L) {
            long var7 = var3 / 3600L;
            return FNCIkUsOoja9mRLY2.current() == FNCIkUsOoja9mRLY2.RUSSIAN ? "Играли " + var7 + " ч назад" : "Last played " + var7 + "h ago";
         } else {
            long var5 = var3 / 86400L;
            return FNCIkUsOoja9mRLY2.current() == FNCIkUsOoja9mRLY2.RUSSIAN ? "Играли " + var5 + " дн. назад" : "Last played " + var5 + "d ago";
         }
      }
   }

   public static String bindCombination(String var0) {
      if (var0 != null && FNCIkUsOoja9mRLY2.current() != FNCIkUsOoja9mRLY2.ENGLISH && var0.contains(" + ")) {
         String[] var1 = var0.split(" \\+ ");
         StringBuilder var2 = new StringBuilder(var0.length());

         for (String var6 : var1) {
            if (!var2.isEmpty()) {
               var2.append(" + ");
            }

            var2.append(bind(var6));
         }

         return var2.toString();
      } else {
         return bind(var0);
      }
   }

   public static String bind(String var0) {
      if (var0 != null && FNCIkUsOoja9mRLY2.current() != FNCIkUsOoja9mRLY2.ENGLISH) {
         String var1 = BIND_RU.get(var0);
         if (var1 != null) {
            return var1;
         } else if (var0.startsWith("Mouse ")) {
            return "Мышь " + var0.substring("Mouse ".length());
         } else {
            return var0.startsWith("Key ")
               ? "Клавиша " + var0.substring("Key ".length())
               : var0;
         }
      } else {
         return var0;
      }
   }

   public static String option(String var0) {
      return var0 != null && FNCIkUsOoja9mRLY2.current() != FNCIkUsOoja9mRLY2.ENGLISH
         ? OPTION_RU.getOrDefault(var0, PVE_OPTION_RU.getOrDefault(var0, var0))
         : var0;
   }

   public static String friendCount(int var0) {
      if (FNCIkUsOoja9mRLY2.current() == FNCIkUsOoja9mRLY2.ENGLISH) {
         return var0 + (var0 == 1 ? " Friend" : " Friends");
      }

      int var1 = Math.floorMod(var0, 100);
      int var2 = Math.floorMod(var0, 10);
      String var3 = var1 >= 11 && var1 <= 14
         ? " друзей"
         : (
            var2 == 1
               ? " друг"
               : (var2 >= 2 && var2 <= 4 ? " друга" : " друзей")
         );
      return var0 + var3;
   }
}
