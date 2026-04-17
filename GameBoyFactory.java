public class GameBoyFactory implements AbstractFactory {

    @Override
    public Coin createCoin() {
        return new GameBoyCoin();
    }

    @Override
    public QuestionBlock createQuestionBlock() {
        return new GameBoyQuestionBlock();
    }
    
}
