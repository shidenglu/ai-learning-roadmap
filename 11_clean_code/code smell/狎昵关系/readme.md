# 介绍

如果两个类过于亲密，过分狎昵，你中有我，我中有你，两个类彼此使用对方的私有的东西，就是一种坏代码味道。我们称之为Inappropriate Intimacy（狎昵关系）

![alt text](image.png)

建议尽量把有关联的方法或属性抽离出来，放到公共类，以减少关联。

![alt text](image-1.png)