public class NintendoDSFactory implements AbstractFactory{

    @Override
    public Coin createCoin() {
        return new NintendoDSCoin();
    }

    @Override
    public QuestionBlock createQuestionBlock() {
        return new NintendoDSBlockQuestionBlock();
    }
    
}
