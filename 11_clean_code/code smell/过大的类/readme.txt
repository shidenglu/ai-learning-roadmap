一个类做太多事情，维护了太多功能，可读性变差，性能也会下降。举个例子，订单相关的功能你放到一个类A里面，商品库存相关的也放在类A里面，积分相关的还放在类A里面...反例如下：

Class A{
    public void printOrder(){
        System.out.println("订单");
    }

    public void printGoods(){
        System.out.println("商品");
    }

    public void printPoints(){
        System.out.println("积分");
    }
}

试想一下，乱七八糟的代码块都往一个类里面塞，还谈啥可读性。应该按单一职责，使用Extract Class把代码划分开，正例如下：

Class Order{
    public void printOrder(){
        System.out.println("订单");
    }
}

Class Goods{
    public void printGoods(){
        System.out.println("商品");
    }
}
 
Class Points{   
    public void printPoints(){
        System.out.println("积分");
    }
}