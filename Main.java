public class Main {
    public static void main(String[] args) {
        AbstractFactory factoryNintendoDS = new NintendoDSFactory();
        AbstractFactory factoryGameBoy =  new GameBoyFactory();

        factoryNintendoDS.createCoin().getCoins();
        factoryNintendoDS.createQuestionBlock().getQuestionBlock();

        factoryGameBoy.createCoin().getCoins();
        factoryGameBoy.createCoin().getCoins();




    }
}
