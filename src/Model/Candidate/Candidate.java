package Model.Candidate;

public abstract class Candidate implements CandidateInterface {

    protected int id;
    protected String name;
    protected String path;
    protected int writing;
    protected int coding;
    protected int interview;

    public Candidate(
            String name,
            String path,
            int writing,
            int coding,
            int interview
    ){
        this.name = name;
        this.path = path;
        this.writing = writing;
        this.coding = coding;
        this.interview = interview;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPath() {
        return path;
    }

    public int getWriting() {
        return writing;
    }

    public int getCoding() {
        return coding;
    }

    public int getInterview() {
        return interview;
    }

    @Override
    public float calculateScore() {
        return (float) ((writing + coding + interview) / 3.00);
    }

    @Override
    public String getStatus() {
        if (calculateScore() >= 85) {
            return "Diterima";
        } else {
            return "Tidak diterima";
        }
    }
}
