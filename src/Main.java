//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Уважаемый наставник представляю Вашему вниманию домашнее задание " + "к уроку за " +
                "24 февраля 2026г. ");
        System.out.println();

        System.out.println("Задача №1 ");
        int firstFriday = 3;
        int i;
        for (i = 1; i < 32; i++) {
            if ((i - firstFriday) % 7 == 0) {
                System.out.println("Сегодня пятница, " + i + "-е число. Необходимо подготовить отчет");
            }
        }

        System.out.println();
        System.out.println("Задача №2 ");
        System.out.println("Вариант 1 ");
        int distanceTraveled = 0;
        do {
            distanceTraveled = distanceTraveled + 500;
            if ((42195 - distanceTraveled) > 0) {
                System.out.println("Держитесь! Осталось " + (42195 - distanceTraveled) + " меторв.");
            }
        } while (distanceTraveled <= 42195);

        System.out.println();
        System.out.println("Вариант 2 ");
        for (distanceTraveled = 500; distanceTraveled <= 42195; distanceTraveled = distanceTraveled + 500) {
            System.out.println("Держитесь! Осталось " + (42195 - distanceTraveled) + " меторв.");
        }

        System.out.println();
        System.out.println("Задача №3 (Вар.1) ");
        int money = 1200;
        int daysParking = 1;
        int remainingMoney = money - 100;
        while (remainingMoney > 0) {
            daysParking++;
            if (daysParking % 5 == 0) {
                continue;
            }
            remainingMoney = remainingMoney - 100;
        }
        if (money % 400 == 0) {
            daysParking = daysParking + 1;
        }
        System.out.println(money + " Рублей вам хватит на " + daysParking + " дней парковки");

        System.out.println();
        System.out.println("Задача №3 (Вар.2) ");
        daysParking = 1;
        remainingMoney = money - 100;
        for (; remainingMoney > 0; ) {
            daysParking++;
            if (daysParking % 5 == 0) {
                continue;
            }
            remainingMoney = remainingMoney - 100;
        }
        if (money % 400 == 0) {
            daysParking = daysParking + 1;
        }
        System.out.println(money + " Рублей вам хватит на " + daysParking + " дней парковки");

        System.out.println();
        System.out.println("Задача №4 ");
        int month = 0;
        int total = 0;
        while (true) {
            month = month + 1;
            total = total + 15000;
            if (month % 6 == 0) {
                total = total + total * 7 / 100;
            }
            System.out.println("Прошло " + month + " на Вашем счете " + total + " рублей");
            if (total > 12_000_000) {
                break;
            }
        }

        System.out.println();
        System.out.println("Задача №5 ");
        int charge = 20;
        int minute = 0;
        int overheats = 0;
        while (charge <= 100 && overheats < 4 ) {
            minute ++;
            if (minute % 10 == 0) {
                overheats ++;
                minute = minute + 2;
                System.out.println(" Ваш аккумулятор перегрелся");
                if (overheats == 3) {
                    break;
                }
                continue;
            }

            charge = charge + 2;
        }
        System.out.println("Время зарядки составило " +minute +" минут(ы). Ваш аккумулятор зарядился до " + charge + "%");

    }
}