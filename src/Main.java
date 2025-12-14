import java.security.SecureRandom;
import java.util.Scanner;
import java.util.regex.Pattern;
import java.util.LinkedHashSet;
import java.util.Set;

public class Main {

    private static final SecureRandom КРИПТОГСЧ = new SecureRandom();

    // === Стандартные наборы символов ===
    private static final String ЛАТИНИЦА_СТРОЧНЫЕ = "abcdefghijklmnopqrstuvwxyz";
    private static final String ЛАТИНИЦА_ЗАГЛАВНЫЕ = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String КИРИЛЛИЦА_СТРОЧНЫЕ = "абвгдеёжзийклмнопрстуфхцчшщъыьэюя";
    private static final String КИРИЛЛИЦА_ЗАГЛАВНЫЕ = "АБВГДЕЁЖЗИЙКЛМНОПРСТУФХЦЧШЩЪЫЬЭЮЯ";
    private static final String ЦИФРЫ_ПО_УМОЛЧАНИЮ = "0123456789";
    private static final String СПЕЦСИМВОЛЫ_ПО_УМОЛЧАНИЮ = "!@#$%^&*()_+-=[]{}|;:,.<>?";

    // === Паттерны для проверки ввода ===
    private static final Pattern БУКВЫ_ЛАТИН_СТРОЧ = Pattern.compile("^[a-z]+$");
    private static final Pattern БУКВЫ_ЛАТИН_ЗАГЛ = Pattern.compile("^[A-Z]+$");
    private static final Pattern БУКВЫ_КИР_СТРОЧ = Pattern.compile("^[а-яё]+$");
    private static final Pattern БУКВЫ_КИР_ЗАГЛ = Pattern.compile("^[А-ЯЁ]+$");

    // === Разрешённые спецсимволы и паттерн ===
    private static final String РАЗРЕШЁННЫЕ_СПЕЦСИМВОЛЫ = "!@#$%^&*()_+-=[]{}|;:,.<>?";
    private static final Pattern РАЗРЕШЁННЫЕ_СПЕЦ_ПАТТЕРН = Pattern.compile("^[^a-zA-Z0-9]+$");

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=".repeat(70));
        System.out.println(" ГЕНЕРАЦИЯ ПАРОЛЕЙ");
        System.out.println("=".repeat(70));

        // === 1. Ввод длины с проверкой ===
        System.out.println("\n[ШАГ 1/5] Настройка длины пароля:");
        int длина = -1;
        while (длина <= 0 || длина > 1_000_000) {
            System.out.print("Введите длину пароля (1 - 1_000_000): ");
            if (scanner.hasNextInt()) {
                длина = scanner.nextInt();
                if (длина <= 0 || длина > 1_000_000) {
                    System.out.println("ОШИБКА: Длина должна быть от 1 до 1 000 000. Попробуйте снова.");
                }
            } else {
                System.out.println("ОШИБКА: Введите целое число. Попробуйте снова.");
                scanner.next(); // Считываем "неправильный" ввод
            }
        }
        System.out.println("   Выбрана длина: " + длина);

        StringBuilder алфавит = new StringBuilder();

        // === 2. Латиница ===
        System.out.println("\n[ШАГ 2/5] Настройка латиницы:");
        System.out.print("Использовать латиницу? (1 - да, 2 - нет): ");
        int использоватьЛатиницу = -1;
        while (использоватьЛатиницу != 1 && использоватьЛатиницу != 2) {
            if (scanner.hasNextInt()) {
                использоватьЛатиницу = scanner.nextInt();
                if (использоватьЛатиницу != 1 && использоватьЛатиницу != 2) {
                    System.out.print("ОШИБКА: Введите 1 (да) или 2 (нет). Попробуйте снова: ");
                }
            } else {
                System.out.print("ОШИБКА: Введите число. Попробуйте снова: ");
                scanner.next();
            }
        }

        if (использоватьЛатиницу == 1) { // 1 - да
            System.out.println("   Выберите регистры:");
            System.out.println("   1 - только строчные");
            System.out.println("   2 - только заглавные");
            System.out.println("   3 - строчные и заглавные (3, 12 или 21)");
            System.out.print("Ваш выбор: ");
            int регистр = -1;
            while (регистр != 1 && регистр != 2 && регистр != 3 && регистр != 12 && регистр != 21) {
                if (scanner.hasNextInt()) {
                    регистр = scanner.nextInt();
                    if (регистр != 1 && регистр != 2 && регистр != 3 && регистр != 12 && регистр != 21) {
                        System.out.print("ОШИБКА: Введите 1, 2, 3, 12 или 21. Попробуйте снова: ");
                    }
                } else {
                    System.out.print("ОШИБКА: Введите число. Попробуйте снова: ");
                    scanner.next();
                }
            }

            if (регистр == 1) {
                String выбранныеБуквы = "";
                boolean корректныйВвод = false;
                while (!корректныйВвод) {
                    System.out.print("Введите конкретные строчные латинские буквы (или Enter для всех): ");
                    scanner.nextLine(); // Считываем оставшийся символ перевода строки
                    выбранныеБуквы = scanner.nextLine().trim();

                    if (выбранныеБуквы.isEmpty()) {
                        алфавит.append(ЛАТИНИЦА_СТРОЧНЫЕ);
                        System.out.println("   Добавлены: все строчные латинские");
                        корректныйВвод = true;
                    } else if (БУКВЫ_ЛАТИН_СТРОЧ.matcher(выбранныеБуквы).matches()) {
                        алфавит.append(выбранныеБуквы);
                        System.out.printf("   Добавлены: %s%n", выбранныеБуквы);
                        корректныйВвод = true;
                    } else {
                        System.out.println("ВНИМАНИЕ: Введены недопустимые символы (не строчные латинские). Попробуйте снова.");
                    }
                }
            } else if (регистр == 2) {
                String выбранныеБуквы = "";
                boolean корректныйВвод = false;
                while (!корректныйВвод) {
                    System.out.print("Введите конкретные заглавные латинские буквы (или Enter для всех): ");
                    scanner.nextLine();
                    выбранныеБуквы = scanner.nextLine().trim();

                    if (выбранныеБуквы.isEmpty()) {
                        алфавит.append(ЛАТИНИЦА_ЗАГЛАВНЫЕ);
                        System.out.println("   Добавлены: все заглавные латинские");
                        корректныйВвод = true;
                    } else if (БУКВЫ_ЛАТИН_ЗАГЛ.matcher(выбранныеБуквы).matches()) {
                        алфавит.append(выбранныеБуквы);
                        System.out.printf("   Добавлены: %s%n", выбранныеБуквы);
                        корректныйВвод = true;
                    } else {
                        System.out.println("ВНИМАНИЕ: Введены недопустимые символы (не заглавные латинские). Попробуйте снова.");
                    }
                }
            } else if (регистр == 3 || регистр == 12 || регистр == 21) {
                // --- Строчные ---
                String выбранныеСтрочные = "";
                boolean корректныйВводСтр = false;
                while (!корректныйВводСтр) {
                    System.out.print("Введите конкретные строчные латинские буквы (или Enter для всех): ");
                    scanner.nextLine();
                    выбранныеСтрочные = scanner.nextLine().trim();

                    if (выбранныеСтрочные.isEmpty()) {
                        алфавит.append(ЛАТИНИЦА_СТРОЧНЫЕ);
                        System.out.println("   Добавлены: все строчные латинские");
                        корректныйВводСтр = true;
                    } else if (БУКВЫ_ЛАТИН_СТРОЧ.matcher(выбранныеСтрочные).matches()) {
                        алфавит.append(выбранныеСтрочные);
                        System.out.printf("   Добавлены: %s%n", выбранныеСтрочные);
                        корректныйВводСтр = true;
                    } else {
                        System.out.println("ВНИМАНИЕ: Введены недопустимые символы (не строчные латинские). Попробуйте снова.");
                    }
                }

                // --- Заглавные ---
                String выбранныеЗаглавные = "";
                boolean корректныйВводЗагл = false;
                while (!корректныйВводЗагл) {
                    System.out.print("Введите конкретные заглавные латинские буквы (или Enter для всех): ");
                    выбранныеЗаглавные = scanner.nextLine().trim();

                    if (выбранныеЗаглавные.isEmpty()) {
                        алфавит.append(ЛАТИНИЦА_ЗАГЛАВНЫЕ);
                        System.out.println("   Добавлены: все заглавные латинские");
                        корректныйВводЗагл = true;
                    } else if (БУКВЫ_ЛАТИН_ЗАГЛ.matcher(выбранныеЗаглавные).matches()) {
                        алфавит.append(выбранныеЗаглавные);
                        System.out.printf("   Добавлены: %s%n", выбранныеЗаглавные);
                        корректныйВводЗагл = true;
                    } else {
                        System.out.println("ВНИМАНИЕ: Введены недопустимые символы (не заглавные латинские). Попробуйте снова.");
                    }
                }
            }
        } else {
            System.out.println("   Латиница не используется.");
        }

        // === 3. Кириллица ===
        System.out.println("\n[ШАГ 3/5] Настройка кириллицы:");
        System.out.print("Использовать кириллицу? (1 - да, 2 - нет): ");
        int использоватьКириллицу = -1;
        while (использоватьКириллицу != 1 && использоватьКириллицу != 2) {
            if (scanner.hasNextInt()) {
                использоватьКириллицу = scanner.nextInt();
                if (использоватьКириллицу != 1 && использоватьКириллицу != 2) {
                    System.out.print("ОШИБКА: Введите 1 (да) или 2 (нет). Попробуйте снова: ");
                }
            } else {
                System.out.print("ОШИБКА: Введите число. Попробуйте снова: ");
                scanner.next();
            }
        }

        if (использоватьКириллицу == 1) { // 1 - да
            System.out.println("   Выберите регистры:");
            System.out.println("   1 - только строчные");
            System.out.println("   2 - только заглавные");
            System.out.println("   3 - строчные и заглавные (3, 12 или 21)");
            System.out.print("Ваш выбор: ");
            int регистр = -1;
            while (регистр != 1 && регистр != 2 && регистр != 3 && регистр != 12 && регистр != 21) {
                if (scanner.hasNextInt()) {
                    регистр = scanner.nextInt();
                    if (регистр != 1 && регистр != 2 && регистр != 3 && регистр != 12 && регистр != 21) {
                        System.out.print("ОШИБКА: Введите 1, 2, 3, 12 или 21. Попробуйте снова: ");
                    }
                } else {
                    System.out.print("ОШИБКА: Введите число. Попробуйте снова: ");
                    scanner.next();
                }
            }

            if (регистр == 1) {
                String выбранныеБуквы = "";
                boolean корректныйВвод = false;
                while (!корректныйВвод) {
                    System.out.print("Введите конкретные строчные кириллические буквы (или Enter для всех): ");
                    scanner.nextLine();
                    выбранныеБуквы = scanner.nextLine().trim();

                    if (выбранныеБуквы.isEmpty()) {
                        алфавит.append(КИРИЛЛИЦА_СТРОЧНЫЕ);
                        System.out.println("   Добавлены: все строчные кириллические");
                        корректныйВвод = true;
                    } else if (БУКВЫ_КИР_СТРОЧ.matcher(выбранныеБуквы).matches()) {
                        алфавит.append(выбранныеБуквы);
                        System.out.printf("   Добавлены: %s%n", выбранныеБуквы);
                        корректныйВвод = true;
                    } else {
                        System.out.println("ВНИМАНИЕ: Введены недопустимые символы (не строчные кириллические). Попробуйте снова.");
                    }
                }
            } else if (регистр == 2) {
                String выбранныеБуквы = "";
                boolean корректныйВвод = false;
                while (!корректныйВвод) {
                    System.out.print("Введите конкретные заглавные кириллические буквы (или Enter для всех): ");
                    scanner.nextLine();
                    выбранныеБуквы = scanner.nextLine().trim();

                    if (выбранныеБуквы.isEmpty()) {
                        алфавит.append(КИРИЛЛИЦА_ЗАГЛАВНЫЕ);
                        System.out.println("   Добавлены: все заглавные кириллические");
                        корректныйВвод = true;
                    } else if (БУКВЫ_КИР_ЗАГЛ.matcher(выбранныеБуквы).matches()) {
                        алфавит.append(выбранныеБуквы);
                        System.out.printf("   Добавлены: %s%n", выбранныеБуквы);
                        корректныйВвод = true;
                    } else {
                        System.out.println("ВНИМАНИЕ: Введены недопустимые символы (не заглавные кириллические). Попробуйте снова.");
                    }
                }
            } else if (регистр == 3 || регистр == 12 || регистр == 21) {
                // --- Строчные ---
                String выбранныеСтрочные = "";
                boolean корректныйВводСтр = false;
                while (!корректныйВводСтр) {
                    System.out.print("Введите конкретные строчные кириллические буквы (или Enter для всех): ");
                    scanner.nextLine();
                    выбранныеСтрочные = scanner.nextLine().trim();

                    if (выбранныеСтрочные.isEmpty()) {
                        алфавит.append(КИРИЛЛИЦА_СТРОЧНЫЕ);
                        System.out.println("   Добавлены: все строчные кириллические");
                        корректныйВводСтр = true;
                    } else if (БУКВЫ_КИР_СТРОЧ.matcher(выбранныеСтрочные).matches()) {
                        алфавит.append(выбранныеСтрочные);
                        System.out.printf("   Добавлены: %s%n", выбранныеСтрочные);
                        корректныйВводСтр = true;
                    } else {
                        System.out.println("ВНИМАНИЕ: Введены недопустимые символы (не строчные кириллические). Попробуйте снова.");
                    }
                }

                // --- Заглавные ---
                String выбранныеЗаглавные = "";
                boolean корректныйВводЗагл = false;
                while (!корректныйВводЗагл) {
                    System.out.print("Введите конкретные заглавные кириллические буквы (или Enter для всех): ");
                    выбранныеЗаглавные = scanner.nextLine().trim();

                    if (выбранныеЗаглавные.isEmpty()) {
                        алфавит.append(КИРИЛЛИЦА_ЗАГЛАВНЫЕ);
                        System.out.println("   Добавлены: все заглавные кириллические");
                        корректныйВводЗагл = true;
                    } else if (БУКВЫ_КИР_ЗАГЛ.matcher(выбранныеЗаглавные).matches()) {
                        алфавит.append(выбранныеЗаглавные);
                        System.out.printf("   Добавлены: %s%n", выбранныеЗаглавные);
                        корректныйВводЗагл = true;
                    } else {
                        System.out.println("ВНИМАНИЕ: Введены недопустимые символы (не заглавные кириллические). Попробуйте снова.");
                    }
                }
            }
        } else {
            System.out.println("   Кириллица не используется.");
        }

        // === 4. Цифры ===
        System.out.println("\n[ШАГ 4/5] Настройка цифр:");
        System.out.print("Использовать цифры? (1 - да, 2 - нет): ");
        int использоватьЦифры = -1;
        while (использоватьЦифры != 1 && использоватьЦифры != 2) {
            if (scanner.hasNextInt()) {
                использоватьЦифры = scanner.nextInt();
                if (использоватьЦифры != 1 && использоватьЦифры != 2) {
                    System.out.print("ОШИБКА: Введите 1 (да) или 2 (нет). Попробуйте снова: ");
                }
            } else {
                System.out.print("ОШИБКА: Введите число. Попробуйте снова: ");
                scanner.next();
            }
        }

        if (использоватьЦифры == 1) { // 1 - да
            scanner.nextLine(); // Считываем оставшийся символ перевода строки
            String введённыеЦифры = "";
            boolean корректныйВвод = false;
            while (!корректныйВвод) {
                System.out.print("Какие цифры использовать? (введите или Enter для всех): ");
                введённыеЦифры = scanner.nextLine().trim();

                if (введённыеЦифры.isEmpty()) {
                    алфавит.append(ЦИФРЫ_ПО_УМОЛЧАНИЮ);
                    System.out.println("   Добавлены: все цифры (0-9)");
                    корректныйВвод = true;
                } else {
                    if (введённыеЦифры.matches("\\d+")) {
                        алфавит.append(введённыеЦифры);
                        System.out.printf("   Добавлены: %s%n", введённыеЦифры);
                        корректныйВвод = true;
                    } else {
                        System.out.println("ВНИМАНИЕ: Введены недопустимые символы (не цифры). Попробуйте снова.");
                    }
                }
            }
        } else {
            System.out.println("   Цифры не используются.");
        }

        // === 5. Спецсимволы ===
        System.out.println("\n[ШАГ 5/5] Настройка спецсимволов:");
        System.out.print("Использовать спецсимволы? (1 - да, 2 - нет): ");
        int использоватьСпец = -1;
        while (использоватьСпец != 1 && использоватьСпец != 2) {
            if (scanner.hasNextInt()) {
                использоватьСпец = scanner.nextInt();
                if (использоватьСпец != 1 && использоватьСпец != 2) {
                    System.out.print("ОШИБКА: Введите 1 (да) или 2 (нет). Попробуйте снова: ");
                }
            } else {
                System.out.print("ОШИБКА: Введите число. Попробуйте снова: ");
                scanner.next();
            }
        }

        if (использоватьСпец == 1) { // 1 - да
            scanner.nextLine(); // Считываем оставшийся символ перевода строки
            String введённыеСпецСимволы = "";
            boolean корректныйВвод = false;
            while (!корректныйВвод) {
                System.out.print("Какие спецсимволы использовать? (введите или Enter для стандартных): ");
                введённыеСпецСимволы = scanner.nextLine();

                if (введённыеСпецСимволы.isEmpty()) {
                    алфавит.append(СПЕЦСИМВОЛЫ_ПО_УМОЛЧАНИЮ);
                    System.out.println("   Добавлены: стандартные спецсимволы");
                    корректныйВвод = true;
                } else {
                    // Проверка, что все введённые символы — разрешённые спецсимволы
                    if (РАЗРЕШЁННЫЕ_СПЕЦ_ПАТТЕРН.matcher(введённыеСпецСимволы).matches()) {
                        boolean все_символы_разрешены = true;
                        for (char c : введённыеСпецСимволы.toCharArray()) {
                            if (РАЗРЕШЁННЫЕ_СПЕЦСИМВОЛЫ.indexOf(c) == -1) {
                                все_символы_разрешены = false;
                                break;
                            }
                        }
                        if (все_символы_разрешены) {
                            алфавит.append(введённыеСпецСимволы);
                            System.out.printf("   Добавлены: %s%n", введённыеСпецСимволы);
                            корректныйВвод = true;
                        } else {
                            System.out.println("ВНИМАНИЕ: Введены недопустимые символы (не спецсимволы). Попробуйте снова.");
                        }
                    } else {
                        System.out.println("ВНИМАНИЕ: Введены недопустимые символы (не спецсимволы). Попробуйте снова.");
                    }
                }
            }
        } else {
            System.out.println("   Спецсимволы не используются.");
        }

        if (алфавит.length() == 0) {
            System.out.println("\nОШИБКА: Не выбрано ни одного набора символов.");
            System.out.println("Программа завершена.");
            scanner.close();
            return;
        }

        // === Удаление дубликатов из алфавита (с сохранением порядка) ===
        Set<Character> уникальные = new LinkedHashSet<>();
        for (char c : алфавит.toString().toCharArray()) {
            уникальные.add(c);
        }
        StringBuilder уникальныйАлфавит = new StringBuilder();
        for (Character c : уникальные) {
            уникальныйАлфавит.append(c);
        }
        алфавит = уникальныйАлфавит;

        // === Цикл генерации ===
        boolean генерироватьЕщё = true;
        while (генерироватьЕщё) {
            System.out.println("\nГенерируем пароль...");

            long старт = System.nanoTime();
            char[] пароль = сгенерироватьПароль(длина, алфавит.toString());
            long наноСек = System.nanoTime() - старт;
            double секунд = наноСек / 1_000_000_000.0;

            // === Вывод результатов ===
            System.out.println("=".repeat(70));
            System.out.println(" РЕЗУЛЬТАТЫ:");
            System.out.printf("   Длина пароля: %,d символов%n", длина);
            System.out.printf("   Размер алфавита: %d символов%n", алфавит.length());

            // --- Формирование детализации на основе уникального алфавита ---
            System.out.println("   Использованные наборы (детализация):");

            String алфавитСтр = алфавит.toString();

            // Латиница строчные
            boolean все_лат_стр = true;
            for (char c : ЛАТИНИЦА_СТРОЧНЫЕ.toCharArray()) {
                if (алфавит.indexOf(String.valueOf(c)) == -1) {
                    все_лат_стр = false;
                    break;
                }
            }
            if (все_лат_стр) {
                System.out.println("      Латиница (строчные): все (a-z)");
            } else {
                StringBuilder лат_стр = new StringBuilder();
                for (char c : ЛАТИНИЦА_СТРОЧНЫЕ.toCharArray()) {
                    if (алфавит.indexOf(String.valueOf(c)) != -1) {
                        лат_стр.append(c);
                    }
                }
                if (лат_стр.length() > 0) {
                    System.out.println("      Латиница (строчные): " + лат_стр);
                }
            }

            // Латиница заглавные
            boolean все_лат_загл = true;
            for (char c : ЛАТИНИЦА_ЗАГЛАВНЫЕ.toCharArray()) {
                if (алфавит.indexOf(String.valueOf(c)) == -1) {
                    все_лат_загл = false;
                    break;
                }
            }
            if (все_лат_загл) {
                System.out.println("      Латиница (заглавные): все (A-Z)");
            } else {
                StringBuilder лат_загл = new StringBuilder();
                for (char c : ЛАТИНИЦА_ЗАГЛАВНЫЕ.toCharArray()) {
                    if (алфавит.indexOf(String.valueOf(c)) != -1) {
                        лат_загл.append(c);
                    }
                }
                if (лат_загл.length() > 0) {
                    System.out.println("      Латиница (заглавные): " + лат_загл);
                }
            }

            // Кириллица строчные
            boolean все_кир_стр = true;
            for (char c : КИРИЛЛИЦА_СТРОЧНЫЕ.toCharArray()) {
                if (алфавит.indexOf(String.valueOf(c)) == -1) {
                    все_кир_стр = false;
                    break;
                }
            }
            if (все_кир_стр) {
                System.out.println("      Кириллица (строчные): все (а-яё)");
            } else {
                StringBuilder кир_стр = new StringBuilder();
                for (char c : КИРИЛЛИЦА_СТРОЧНЫЕ.toCharArray()) {
                    if (алфавит.indexOf(String.valueOf(c)) != -1) {
                        кир_стр.append(c);
                    }
                }
                if (кир_стр.length() > 0) {
                    System.out.println("      Кириллица (строчные): " + кир_стр);
                }
            }

            // Кириллица заглавные
            boolean все_кир_загл = true;
            for (char c : КИРИЛЛИЦА_ЗАГЛАВНЫЕ.toCharArray()) {
                if (алфавит.indexOf(String.valueOf(c)) == -1) {
                    все_кир_загл = false;
                    break;
                }
            }
            if (все_кир_загл) {
                System.out.println("      Кириллица (заглавные): все (А-ЯЁ)");
            } else {
                StringBuilder кир_загл = new StringBuilder();
                for (char c : КИРИЛЛИЦА_ЗАГЛАВНЫЕ.toCharArray()) {
                    if (алфавит.indexOf(String.valueOf(c)) != -1) {
                        кир_загл.append(c);
                    }
                }
                if (кир_загл.length() > 0) {
                    System.out.println("      Кириллица (заглавные): " + кир_загл);
                }
            }

            // Цифры
            boolean все_цифры = true;
            for (char c : ЦИФРЫ_ПО_УМОЛЧАНИЮ.toCharArray()) {
                if (алфавит.indexOf(String.valueOf(c)) == -1) {
                    все_цифры = false;
                    break;
                }
            }
            if (все_цифры) {
                System.out.println("      Цифры: все (0-9)");
            } else {
                StringBuilder цифры = new StringBuilder();
                for (char c : ЦИФРЫ_ПО_УМОЛЧАНИЮ.toCharArray()) {
                    if (алфавит.indexOf(String.valueOf(c)) != -1) {
                        цифры.append(c);
                    }
                }
                if (цифры.length() > 0) {
                    System.out.println("      Цифры: " + цифры);
                }
            }

            // Спецсимволы
            boolean все_спец = true;
            for (char c : СПЕЦСИМВОЛЫ_ПО_УМОЛЧАНИЮ.toCharArray()) {
                if (алфавит.indexOf(String.valueOf(c)) == -1) {
                    все_спец = false;
                    break;
                }
            }
            if (все_спец) {
                System.out.println("      Спецсимволы: стандартные (!@#...)");
            } else {
                StringBuilder спец = new StringBuilder();
                for (char c : СПЕЦСИМВОЛЫ_ПО_УМОЛЧАНИЮ.toCharArray()) {
                    if (алфавит.indexOf(String.valueOf(c)) != -1) {
                        спец.append(c);
                    }
                }
                if (спец.length() > 0) {
                    System.out.println("      Спецсимволы: " + спец);
                }
            }
            // ---


            double энтропия = длина * Math.log(алфавит.length()) / Math.log(2);
            System.out.printf("   Энтропия: %.2f бит%n", энтропия);
            System.out.printf("   Время генерации: %.4f с%n", секунд);

            // === Вывод пароля (всегда) ===
            System.out.println("   Сгенерированный пароль: \"" + new String(пароль) + "\"");

            // === Повтор ===
            System.out.print("\nСгенерировать ещё один пароль с теми же параметрами? (1 - да, 2 - нет): ");
            int ответ = -1;
            while (ответ != 1 && ответ != 2) {
                if (scanner.hasNextInt()) {
                    ответ = scanner.nextInt();
                    if (ответ != 1 && ответ != 2) {
                        System.out.print("ОШИБКА: Введите 1 (да) или 2 (нет). Попробуйте снова: ");
                    }
                } else {
                    System.out.print("ОШИБКА: Введите число. Попробуйте снова: ");
                    scanner.next();
                }
            }
            генерироватьЕщё = (ответ == 1);
        }

        System.out.println("\nПрограмма завершена.");
        scanner.close();
    }

    // === Генерация ===
    public static char[] сгенерироватьПароль(int длина, String алфавит) {
        char[] пароль = new char[длина];
        int размер = алфавит.length();
        for (int i = 0; i < длина; i++) {
            пароль[i] = алфавит.charAt(КРИПТОГСЧ.nextInt(размер));
        }
        return пароль;
    }
}