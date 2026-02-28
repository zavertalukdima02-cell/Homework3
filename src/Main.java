public class Main {
    public static void main(String[] args) {
        System.out.println("Hello and welcome!");

        //Задание №1
        int a = 2000000000;
        System.out.println("Значение переменной a с типом равно " + a + " единиц");
        byte b = 126;
        System.out.println("Значение переменной b с типом равно " + b + " единиц");
        short c = 32000;
        System.out.println("Значение переменной c с типом равно " + c + " единиц");
        long d = 4000L;
        System.out.println("Значение переменной d с типом равно " + d + " единиц");
        float e = 45.78f;
        System.out.println("Значение переменной e с типом равно " + e + " единиц");
        double f = 68.42;
        System.out.println("Значение переменной f с типом равно " + f + " единиц");

        //Задание №2
        double z = 27.12;
        long x = 987678965549L;
        double v = 2.786;
        short k = 569;
        short p = -159;
        int l = 27897;
        short m = 67;

        //Задание №3
        int oneClass = 23;
        int twoClass = 27;
        int threeClass = 30;
        int paperCount = 480;

        int paperByStudent = paperCount / (oneClass + twoClass + threeClass);
        System.out.println("На каждого ученика рассчитано " + paperByStudent + " листов бумаги ");

        //Задание №4
        int bottleInMinute = 16 / 2;

        int time1 = 20;
        int time2 = 24 * 60;
        int time3 = 3 * time2;
        int time4 = 30 * time2;

        System.out.println("За " + time1 + " минут машина произвела " + time1 * bottleInMinute + " штук бутылок");
        System.out.println("За сутки " + time2 + " минут машина произвела " + time2 * bottleInMinute + " штук бутылок");
        System.out.println("За 3 дня " + time3 + " минут машина произвела " + time3 * bottleInMinute + " штук бутылок");
        System.out.println("За месяц " + time4 + " минут машина произвела " + time4 * bottleInMinute + " штук бутылок");

        //Задание №5
        int potTotal = 120;
        int potWhite = 2;
        int potBrown = 4;

        int classTotal = potTotal / (potWhite + potBrown);
        int whitePotTotal = classTotal * potWhite;
        int brownPotTotal = classTotal * potBrown;

        System.out.println("В школе, где " + classTotal + " классов, нужно " + whitePotTotal + " банок белой краски и "
                + brownPotTotal + " банок коричневой краски ");

        //Задание №6
        int bananaWeight = 80;
        int banaCount = 5;
        int totalBananaWeight = bananaWeight * banaCount;

        int milkWeight = 105;
        int milkCount = 2;
        int totalMilkWeight = milkWeight * milkCount;

        int iceCreamWeight = 100;
        int iceCreamCount = 2;
        int totalIceCreamWeight = iceCreamWeight * iceCreamCount;

        int eggWeight = 70;
        int eggCount = 4;
        int totalEggWeight = eggWeight * eggCount;

        int breakFeastGr = totalEggWeight + totalBananaWeight + totalIceCreamWeight + totalMilkWeight;
        float breakFeastKg = breakFeastGr / 1000f;

        System.out.println(" Завтрак спортсмена в граммах: " + breakFeastGr + " (" + breakFeastKg +  ") кг");

        //Задание №7
        int weight = 7000;
        int gramDay1 = 250;
        int gramDay2 = 500;

        int days1 = weight / gramDay1;
        int days2 = weight / gramDay2;

        System.out.println(" Спортсмен сбросит 7 кг за " + days1 + " дней, если будет сбрасывать по " + gramDay1 +
                " грамм каждый день");
        System.out.println(" Спортсмен сбросит 7 кг за " + days2 + " дней, если  будет сбрасывать по " + gramDay2 +
                " грамм каждый день");

        float gramDay3 = (gramDay1 + gramDay2) / 2f;
        float days3 = weight / gramDay3;

        System.out.println(" Среднее число дней: " + days3);

        //Задание №8
        int salaryMasha = 67_760;
        int salaryDenis = 83_690;
        int salaryKristina = 76_230;

        float bet = 1.1f;

        float newSalaryMasha = salaryMasha * bet;
        float newSalaryDenis = salaryDenis * bet;
        float newSalaryKristina = salaryKristina * bet;

        float salaryDiffMasha = 12 * newSalaryMasha - 12 * salaryMasha;
        float salaryDiffDenis = 12 * newSalaryDenis - 12 * salaryDenis;
        float salaryDiffKristina = 12 * newSalaryKristina - 12 * salaryKristina;

        System.out.println(" Маша теперь получает " + newSalaryMasha + " рублей. Годовой доход вырос на "
                + salaryDiffMasha + " рублей ");
        System.out.println(" Денис теперь получает " + newSalaryDenis + " рублей. Годовой доход вырос на "
                + salaryDiffDenis + " рублей ");
        System.out.println(" Кристина теперь получает " + newSalaryKristina + " рублей. Годовой доход вырос на "
                + salaryDiffKristina + " рублей ");






    }
}