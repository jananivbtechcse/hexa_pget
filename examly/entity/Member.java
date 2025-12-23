package examly.entity;

public class Member {
    private int id;
    private String name;
    private int age;
    private String membershipType;
    private int trainerId;

    public Member() {}

    public Member(int id, String name, int age, String membershipType,int trainerId) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.membershipType = membershipType;
        this.trainerId = trainerId;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getMembershipType() { return membershipType; }
    public void setMembershipType(String membershipType) { this.membershipType = membershipType; }

    public int getTrainerId(){
        return trainerId;
    }
    public void setTrainerId(int trainerId){
        this.trainerId = trainerId;
    }
    @Override
    public String toString() {
        return id + " | " + name + " | " + age + " | " + membershipType;
    }
}
