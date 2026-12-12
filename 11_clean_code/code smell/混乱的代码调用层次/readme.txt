我们代码一般会分dao层、service层和controller层。

dao层主要做数据持久层的工作，与数据库打交道。
service层主要负责业务逻辑处理。
controller层负责具体的业务模块流程的控制。
所以一般就是controller调用service，service调dao。如果你在代码看到controller直接调用dao，那可以考虑是否优化啦。反例如下：

@RestController("user")
public class UserController {

    Autowired
    private UserDao userDao;

    @RequestMapping("/queryUserInfo")
    public String queryUserInfo(String userName) {
        return userDao.selectByUserName(userName);
    }
}