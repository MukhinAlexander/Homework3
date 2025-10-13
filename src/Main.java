public class Main {
    public static void main(String[] args) {

        //Case №1

        byte firstVariable = - 85;
        System.out.println("Значение переменной firstVariable c типом byte равно " + firstVariable);

        short secondVariable = -12352;
        System.out.println("Значение переменной secondVariable c типом short равно " + secondVariable);

        int thirdVariable = 2386318;
        System.out.println("Значение переменной thirdVariable c типом int равно " + thirdVariable);

        long forthVariable = 9_223_372_036L;
        System.out.println("Значение переменной forthVariable c типом long равно " + forthVariable);

        float fifthVariable = 2.764287f;
        System.out.println("Значение переменной fifthVariable c типом float равно " + fifthVariable);

        double sixthVariable = 3.141593632;
        System.out.println("Значение переменной sixthVariable c типом long равно " + sixthVariable);

        //Case №2

        float numberOne = 27.12f;
        long numberTwo = 987_678_965_549L;
        double numberThree = 2.786;
        short numberFour = 569;
        short numberFive = -159;
        int numberSix = 27897;
        byte numberSeven = 67;

        System.out.println();

        //Case №3

        short classLudmilaPavlovna = 23;
        short classAnnaSergeevna = 27;
        short classEkaterinaAndreevna = 30;
        int amountSheets = 480;
        int divideSheet = amountSheets / (classLudmilaPavlovna + classAnnaSergeevna + classEkaterinaAndreevna);
        System.out.println("На каждого ученика рассчитано " + divideSheet + " листов бумаги \n");

        //Case №4

        /** Производительность машины переведём в разряд 1-ой минуты для упрощения дальнейших расчётов: 16/2 = 8. А также все заданные периоды времени сразу переведём в минуты.*/

        int machinePerfomance = 8;

        int firstWorktime = 20;

        int calculatedPerfomance = machinePerfomance * firstWorktime;
        System.out.println("За " + firstWorktime + " машина произвела " + calculatedPerfomance + " штук бутылок");

        int secondWorktime = 60; // 60 минут = 1 час

        calculatedPerfomance = machinePerfomance * secondWorktime;
        System.out.println("За " + secondWorktime + " машина произвела " + calculatedPerfomance + " штук бутылок");

        int thirdWorktime = 60*24*3; // 3 дня по 60 минут

        calculatedPerfomance = machinePerfomance * thirdWorktime;
        System.out.println("За " + thirdWorktime + " машина произвела " + calculatedPerfomance + " штук бутылок");

        int fourWorktime = 60*24*30; // не заморачиваемся, берём классический диапазон месяца - 30 дней

        calculatedPerfomance = machinePerfomance * fourWorktime;
        System.out.println("За " + fourWorktime + " машина произвела " + calculatedPerfomance + " штук бутылок \n");

        //Case №5

        int totalTins = 120;
        int whiteColorTin = 2;
        int brownColorTin = 4;
        int totalClasses = totalTins / (whiteColorTin + brownColorTin); // в школе всего 20 классов
        int totalWhiteColorTins = totalClasses * whiteColorTin;
        int totalBrownColorTins = totalClasses * brownColorTin;
        System.out.println("В школе, где " + totalClasses + " классов, нужно " + totalWhiteColorTins + " банок белой краски и " + totalBrownColorTins + " банок коричневой краски \n");

        //Case №6

        /** Так как требуется дать ответ в граммах и килограммах, то запишем значения в переменные в соответствующих значениях, не беря во внимание остальные */

        int bananas = 5*80; //5 штук по 80 грамм
        int milk = 2*105; // 100 мл = 105 грамм, требуется 200 мл
        int iceCream = 2*100; // два брикета по 100 грамм
        int eggs = 4*70; // 1 яйцо = 70 грамм, требуется 4 штуки
        double totalWeight = bananas + milk + iceCream + eggs;

        System.out.println("Вес завтрака составляет " + totalWeight + " грамм или " + totalWeight/1000 + " килограмм \n");

        //Case №7

        int excessWeight = 7000; //7кг
        int softWeightLoss = 250;
        int hardWeightLoss = 500;
        int maxTimeWeightLoss = excessWeight / softWeightLoss;
        int minTimeWeightLoss = excessWeight / hardWeightLoss;
        int averageTimeWeightLoss = (maxTimeWeightLoss + minTimeWeightLoss) / 2;

        System.out.println("Если терять по " + softWeightLoss + " грамм в день, то потребуется " + maxTimeWeightLoss + " дней, чтобы похудеть");
        System.out.println("Если терять по " + hardWeightLoss + " грамм в день, то потребуется " + minTimeWeightLoss + " дней, чтобы похудеть");
        System.out.println("В среднем потребуется " + averageTimeWeightLoss + ", чтобы сбросить вес \n");

        //Case №8

        float amountIncrease = 0.1f;
        int amountMonth = 12;
        int mashaStandardIncome = 67_760;
        int denisStandardIncome = 83_690;
        int cristineStandardIncome = 76_230;

        /** Считаем новый уровень ЗП */
        float mashaIncreasedIncome = mashaStandardIncome * amountIncrease + mashaStandardIncome;
        float denisIncreasedIncome = denisStandardIncome * amountIncrease + denisStandardIncome;
        float cristineIncreasedIncome = cristineStandardIncome * amountIncrease + cristineStandardIncome;

        /** Считаем годовой доход при стандартном окладе */
        int mashaStandardAnnualIncome = mashaStandardIncome * amountMonth;
        int denisStandardAnnualIncome = denisStandardIncome * amountMonth;
        int cristineStandardAnnualIncome = cristineStandardIncome * amountMonth;

        /** Считаем годовой доход при увеличенном окладе */
        float mashaIncreasedAnnualIncome = mashaIncreasedIncome * amountMonth;
        float denisIncreasedAnnualIncome = denisIncreasedIncome * amountMonth;
        float cristineIncreasedAnnualIncome = cristineIncreasedIncome * amountMonth;

        /** Считаем разницу между годовым доходом при увеличенном окладе и годовым доходом при стандартном окладе */

        float mashaDifferenceAnnualIncome = mashaIncreasedAnnualIncome - mashaStandardAnnualIncome;
        float denisDifferenceAnnualIncome = denisIncreasedAnnualIncome - denisStandardAnnualIncome;
        float cristineDifferenceAnnualIncome = cristineIncreasedAnnualIncome - cristineStandardAnnualIncome;

        System.out.println("Маша теперь получает " + mashaIncreasedIncome + " рублей. Годовой доход вырос на " + mashaDifferenceAnnualIncome + " рублей");
        System.out.println("Деннис теперь получает " + denisIncreasedIncome + " рублей. Годовой доход вырос на " + denisDifferenceAnnualIncome + " рублей");
        System.out.println("Кристина теперь получает " + cristineIncreasedIncome + " рублей. Годовой доход вырос на " + cristineDifferenceAnnualIncome + " рублей");

    }
    }
