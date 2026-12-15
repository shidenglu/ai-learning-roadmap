abstract class Approver {
    protected Approver next;

    public Approver setNext(Approver next) {
        this.next = next;
        return next;
    }

    public abstract void approve(int days);
}

class TeamLeader extends Approver {
    public void approve(int days) {
        if (days <= 2) System.out.println("组长批准：" + days + "天");
        else if (next != null) next.approve(days);
        else System.out.println("无人可处理");
    }
}

class Manager extends Approver {
    public void approve(int days) {
        if (days <= 5) System.out.println("经理批准：" + days + "天");
        else if (next != null) next.approve(days);
        else System.out.println("无人可处理");
    }
}

class Director extends Approver {
    public void approve(int days) {
        if (days <= 10) System.out.println("总监批准：" + days + "天");
        else System.out.println("申请天数过长，拒绝");
    }
}

public class ChainDemo {
    public static void main(String[] args) {
        Approver leader = new TeamLeader();
        leader.setNext(new Manager()).setNext(new Director());
        leader.approve(4);
}