package approach;

public class ApproachFactory {

    public Approach criarApproach(String temperatura) throws Exception {

        String nome = temperatura.toLowerCase();

        String nomeClasse = "approach.Approach"
                + nome.substring(0, 1).toUpperCase()
                + nome.substring(1);

        return (Approach) Class.forName(nomeClasse)
                .getDeclaredConstructor()
                .newInstance();
    }
}