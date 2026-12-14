import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.Scanner;

public class ChineseZodiacCalculator {

    // Arrays storing the zodiac animals and their descriptions in 12-year cycle order (starting from Rat, year 1900 baseline)
    private static final String[] ANIMALS = {
        "Rat", "Ox", "Tiger", "Rabbit", "Dragon", "Snake", 
        "Horse", "Goat", "Monkey", "Rooster", "Dog", "Pig"
    };

    private static final String[] DESCRIPTIONS = {
        "Rat (1900, 1912, 1924, 1936, 1948, 1960, 1972, 1984, 1996, 2008, 2020)\n" +
        "Traits: Quick-witted, resourceful, versatile, and kind. Rats have great acute intelligence and rich imaginations, though they can sometimes be overly cautious.",
        
        "Ox (1901, 1913, 1925, 1937, 1949, 1961, 1973, 1985, 1997, 2009, 2021)\n" +
        "Traits: Diligent, dependable, strong, and determined. Oxen value honesty and hard work, often acting as steadfast pillars of strength for those around them.",
        
        "Tiger (1902, 1914, 1926, 1938, 1950, 1962, 1974, 1986, 1998, 2010, 2022)\n" +
        "Traits: Brave, confident, competitive, and unpredictable. Tigers are natural born leaders who love a challenge and possess a magnetic, charismatic personality.",
        
        "Rabbit (1903, 1915, 1927, 1939, 1951, 1963, 1975, 1987, 1999, 2011, 2023)\n" +
        "Traits: Quiet, elegant, kind, and responsible. Rabbits are peace-loving and diplomatic, possessing a refined taste and a deeply empathetic nature.",
        
        "Dragon (1904, 1916, 1928, 1940, 1952, 1964, 1976, 1988, 2000, 2012, 2024)\n" +
        "Traits: Confident, intelligent, enthusiastic, and powerful. Dragons are natural trailblazers who are not afraid of risks and strive for perfection in everything they do.",
        
        "Snake (1905, 1917, 1929, 1941, 1953, 1965, 1977, 1989, 2001, 2013, 2025)\n" +
        "Traits: Enigmatic, intelligent, wise, and intuitive. Snakes prefer to act behind the scenes and are deep thinkers with a sophisticated view of the world.",
        
        "Horse (1906, 1918, 1930, 1942, 1954, 1966, 1978, 1990, 2002, 2014, 2026)\n" +
        "Traits: Animated, active, energetic, and freedom-loving. Horses thrive in social environments, bringing boundless optimism and a love for adventure wherever they go.",
        
        "Goat (1907, 1919, 1931, 1943, 1955, 1967, 1979, 1991, 2003, 2015, 2027)\n" +
        "Traits: Calm, gentle, sympathetic, and creative. Goats are artistic souls who prefer tranquil environments and value deep emotional connections.",
        
        "Monkey (1908, 1920, 1932, 1944, 1956, 1968, 1980, 1992, 2004, 2016, 2028)\n" +
        "Traits: Sharp, smart, curious, and mischievous. Monkeys are master problem solvers with a great sense of humor and a knack for innovation.",
        
        "Rooster (1909, 1921, 1933, 1945, 1957, 1969, 1981, 1993, 2005, 2017, 2029)\n" +
        "Traits: Observant, hardworking, courageous, and talented. Roosters are extremely organized, punctual, and take great pride in their appearance and accomplishments.",
        
        "Dog (1910, 1922, 1934, 1946, 1958, 1970, 1982, 1994, 2006, 2018, 2030)\n" +
        "Traits: Loyal, honest, prudent, and reliable. Dogs are fiercely protective of their loved ones and possess a strong sense of justice and duty.",
        
        "Pig (1911, 1923, 1935, 1947, 1959, 1971, 1983, 1995, 2007, 2019, 2031)\n" +
        "Traits: Compassionate, generous, diligent, and sincere. Pigs have a wonderful capacity for enjoyment and are known for their warm hearts and peaceful demeanor."
    };

    // Arrays storing additional Chinese traditions
    private static final String[] TRADITION_TITLES = {
        "Chinese New Year (Spring Festival)",
        "The Five Elements (Wu Xing)",
        "Mid-Autumn Festival (Mooncake Festival)",
        "Dragon Boat Festival (Duanwu Festival)",
        "Traditional Tea Culture (Gongfu Tea)",
        "Chinese Calligraphy & Painting"
    };

    private static final String[] TRADITION_DETAILS = {
        "Chinese New Year (Spring Festival):\n" +
        "Celebrated on the first new moon of the lunar calendar, this 15-day festival centers on family reunions, honoring ancestors, and welcoming good fortune. Key customs include hanging red lanterns, setting off firecrackers, lion and dragon dances, and gifting red envelopes (Hongbao) containing money to symbolize luck and prosperity.",

        "The Five Elements (Wu Xing):\n" +
        "Alongside the 12 zodiac animals, traditional Chinese astrology pairs each year with one of five elements: Wood, Fire, Earth, Metal, or Water. This creates a 60-year cycle. The elements represent dynamic forces of nature and are believed to further shape a person's temperament, compatibility, and fortune.",

        "Mid-Autumn Festival (Mooncake Festival):\n" +
        "Held on the 15th day of the 8th lunar month under the brightest full moon of the year, this harvest celebration symbolizes family unity and gratitude. Families gather to admire the full moon, light decorative lanterns, and share round pastries called mooncakes filled with lotus seed paste, red bean, or salted egg yolks.",

        "Dragon Boat Festival (Duanwu Festival):\n" +
        "Observed on the 5th day of the 5th lunar month, this festival commemorates the ancient poet and patriot Qu Yuan. Traditions include thrilling races in long, intricately carved dragon-shaped canoes synchronized to drumbeats, and eating Zongzi—sticky rice dumplings wrapped in bamboo leaves.",

        "Traditional Tea Culture (Gongfu Tea):\n" +
        "Tea holds a central place in Chinese hospitality, medicine, and philosophy. The Gongfu tea ceremony emphasizes mindfulness, water temperature, and precision brewing using clay teapots. Offering tea to elders or guests is a foundational gesture of respect, gratitude, and apology.",

        "Chinese Calligraphy & Painting:\n" +
        "Regarded as one of the highest forms of visual art in China, calligraphy (Shufa) uses a bamboo brush, ink stick, inkstone, and Xuan paper—known together as the 'Four Treasures of the Study.' Brushstrokes are valued not just for legibility, but for expressing the artist's inner spirit, rhythm, and balance."
    };

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Chinese Zodiac Finder ===");

        int day = 0;
        int month = 0;
        int year = 0;
        boolean validBirthday = false;

        while (!validBirthday) {
            System.out.print("Enter your birthday (format D/M/Y, e.g., 15/08/1995): ");
            String input = scanner.nextLine().trim();

            try {
                // Split the input string by '/'
                String[] parts = input.split("/");
                if (parts.length != 3) {
                    System.out.println("invaild");
                    continue;
                }

                day = Integer.parseInt(parts[0].trim());
                month = Integer.parseInt(parts[1].trim());
                year = Integer.parseInt(parts[2].trim());

                // Validates calendar rules (e.g., rejects Feb 30, Apr 31, or Feb 29 on non-leap years)
                LocalDate.of(year, month, day);
                validBirthday = true;

            } catch (NumberFormatException | DateTimeException e) {
                System.out.println("invaild");
            }
        }

        // 1900 was the Year of the Rat (index 0)
        // The zodiac operates on a 12-year repeating cycle.
        int zodiacIndex = (year - 1900) % 12;

        // Handle negative modulus if someone enters a year before 1900
        if (zodiacIndex < 0) {
            zodiacIndex += 12;
        }

        System.out.println("\n----------------------------------------");
        System.out.println("Birthday Received: " + day + "/" + month + "/" + year);
        System.out.println("Your Chinese Zodiac Animal is: **" + ANIMALS[zodiacIndex] + "**");
        System.out.println("----------------------------------------");
        System.out.println("Meaning & Traits:\n" + DESCRIPTIONS[zodiacIndex]);

        // Launch the new Chinese traditions explorer
        exploreChineseTraditions(scanner);

        scanner.close();
    }

    /**
     * Interactive menu allowing users to learn about other Chinese traditions.
     */
    private static void exploreChineseTraditions(Scanner scanner) {
        while (true) {
            System.out.println("\n========================================");
            System.out.println("Explore More Chinese Traditions:");
            for (int i = 0; i < TRADITION_TITLES.length; i++) {
                System.out.println((i + 1) + ". " + TRADITION_TITLES[i]);
            }
            System.out.println((TRADITION_TITLES.length + 1) + ". View All Traditions");
            System.out.println("0. Exit");
            System.out.print("Select an option (0-" + (TRADITION_TITLES.length + 1) + "): ");

            String choiceInput = scanner.nextLine().trim();

            try {
                int choice = Integer.parseInt(choiceInput);

                if (choice == 0) {
                    System.out.println("Thank you for exploring Chinese Zodiac & Traditions. Goodbye!");
                    break;
                } else if (choice >= 1 && choice <= TRADITION_TITLES.length) {
                    System.out.println("\n----------------------------------------");
                    System.out.println(TRADITION_DETAILS[choice - 1]);
                    System.out.println("----------------------------------------");
                } else if (choice == TRADITION_TITLES.length + 1) {
                    System.out.println("\n----------------------------------------");
                    for (int i = 0; i < TRADITION_DETAILS.length; i++) {
                        System.out.println(TRADITION_DETAILS[i]);
                        if (i < TRADITION_DETAILS.length - 1) {
                            System.out.println("\n---");
                        }
                    }
                    System.out.println("----------------------------------------");
                } else {
                    System.out.println("Please enter a valid number from the menu.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
            }
        }
    }
}