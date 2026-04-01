package spring.dao;


import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import org.hibernate.Criteria;
import org.hibernate.HibernateException;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.springframework.orm.hibernate3.HibernateCallback;
import org.springframework.orm.hibernate3.HibernateTemplate;
import spr.hib.soft.Login;
import spr.hib.soft.Question;
import spr.hib.soft.Student;

public class LogicalCode
{
    private HibernateTemplate template;

    public HibernateTemplate getTemplate()
    {
        return template;
    }

    public void setTemplate(HibernateTemplate template)
    {
        this.template = template;
    }
         public ArrayList  getQuestions(String technoName)
    {
        ArrayList  list1=new ArrayList();
        
        if(technoName.equalsIgnoreCase("JAVA"))
        {
        List<Question> list = template.find("from Question where technology=?",technoName);
        for(Question q:list)
        {
            list1.add(q.getQuestion());
        }
        }
        else if(technoName.equalsIgnoreCase("c++"))
        {
        List<Question> list = template.find("from Question where technology=?",technoName);
        for(Question q:list)
        {
            list1.add(q.getQuestion());
        }
        }
        
        
          return list1;
       
    }
    
    public List  getAnswers(String technoName)
    {
        ArrayList  list1=new ArrayList();
        
        if(technoName.equalsIgnoreCase("JAVA"))
        {
        List<Question> list = template.find("from Question where technology=?",technoName);
        for(Question q:list)
        {
            list1.add(q.getCorrectChoice());
        }
        }
        else if(technoName.equalsIgnoreCase("c++"))
        {
        List<Question> list = template.find("from Question where technology=?",technoName);
        for(Question q:list)
        {
            list1.add(q.getCorrectChoice());
        }
        }
        
        
          return list1;
         
         
    }
    public List  getFirstChoice(String technoName)
    {
      ArrayList  list1=new ArrayList();
        
        if(technoName.equalsIgnoreCase("JAVA"))
        {
        List<Question> list = template.find("from Question where technology=?",technoName);
        for(Question q:list)
        {
            list1.add(q.getChoice1());
        }
        }
        else if(technoName.equalsIgnoreCase("c++"))
        {
        List<Question> list = template.find("from Question where technology=?",technoName);
        for(Question q:list)
        {
            list1.add(q.getChoice1());
        }
        }
        
        
          return list1;
         
        
    }
    
    public List  getSecondChoice(String technoName)
    {
      ArrayList  list1=new ArrayList();
        
        if(technoName.equalsIgnoreCase("JAVA"))
        {
        List<Question> list = template.find("from Question where technology=?",technoName);
        for(Question q:list)
        {
            list1.add(q.getChoice2());
        }
        }
        else if(technoName.equalsIgnoreCase("c++"))
        {
        List<Question> list = template.find("from Question where technology=?",technoName);
        for(Question q:list)
        {
            list1.add(q.getChoice2());
        }
        }
          return list1;
    }         
        
    
    
    
    public List  getThirdChoice(String technoName)
    {
      ArrayList  list1=new ArrayList();
        
        if(technoName.equalsIgnoreCase("JAVA"))
        {
        List<Question> list = template.find("from Question where technology=?",technoName);
        for(Question q:list)
        {
            list1.add(q.getChoice3());
        }
        }
        else if(technoName.equalsIgnoreCase("c++"))
        {
        List<Question> list = template.find("from Question where technology=?",technoName);
        for(Question q:list)
        {
            list1.add(q.getChoice3());
        }
        }
          return list1;
    }         
    public List  getFourthChoice(String technoName)
    {
      ArrayList  list1=new ArrayList();
        
        if(technoName.equalsIgnoreCase("JAVA"))
        {
        List<Question> list = template.find("from Question where technology=?",technoName);
        for(Question q:list)
        {
            list1.add(q.getChoice4());
        }
        }
        else if(technoName.equalsIgnoreCase("c++"))
        {
        List<Question> list = template.find("from Question where technology=?",technoName);
        for(Question q:list)
        {
            list1.add(q.getChoice4());
        }
        }
          return list1;
    }         
   

    public boolean checkAdminLogin(String id, String password)
    {
        List<Login> list = template.find("from Login where id=? and password=?", id, password);

        if(list.isEmpty())
            return false;
        else
            return true;
    }
    
     public boolean checkStudentLogin(String id, String password)
    {
        List<Login> list = template.find("from Student where id=? and password=?", id, password);

        if(list.isEmpty())
            return false;
        else
            return true;
    }
        public boolean Verification(String id, String password)
    {
        List<Login> list = template.find("from Login where id=? and password=?", id, password);

        if(list.isEmpty())
            return false;
        else
            return true;
    }
        public void createAccount(Student student)
        {
        template.save(student);
        }
       public void createQuestion(Question question) {
    template.save(question); // replacement of insert query
}

        public void changePassword(String id, String newpassword)
        {
            List<Login>record=template.find("from Login where id=?",id);
            for(Login data:record)
            {
                data.setPassword(newpassword);
                template.update(data);
            }
        }
                public List showStudentData()
        {
            List<Student>list=template.find("from Student");
            return list;
        }
                     public List<Question> showQuestion() {
    List<Question> list = template.find("from Question");
    return list;
}
        
    public void addQuestion(Question question) {
    template.save(question); // replacement of insert query
}
        public void deleteRecord(String id) {

    List<Student> record =
            template.find("from Student where id = ?", id);

    for (Student data : record) {
        template.delete(data);
    }
}
    
        public void updateProfile(String id,String Name,String Course, String Contact,
                           String Country, String City,String Address) {

    List<Student> record =
            template.find("from Student where id = ?", id);

    for (Student data : record) {
        data.setName(Name);
        data.setCourse(Course);
        data.setContact(Contact);
        data.setCountry(Country);
        data.setCity(City);
        data.setAddress(Address);
 
        template.update(data);
    }
}
    public List<Student> callUserRecord(String id) {

    List<Student> list =
            template.find("from Student where id = ?", id);

    return list;
}

    
     
    public void deleteQuestion(String SerialNo) {

    List<Question> record =
            template.find("from Question where SerialNo = ?", SerialNo);

    for (Question data : record) {
        template.delete(data);
    }
    }

    
    public List<Question> callQuestion(String serialNo) {

    List<Question> list =
            template.find("from Question where serialNo = ?", serialNo);

    return list;
} 

public void updateQuestion(int serialNo,String techId, String technology, String question, String choice1, String choice2, String choice3, String choice4, String correctChoice) {

    List<Question> list =
            template.find("from Question where SerialNo = ?", serialNo);

    for (Question data : list) {
       
        data.setTechId(techId);
        data.setTechnology(technology);
        data.setQuestion(question);
        data.setChoice1(choice1);
        data.setChoice2(choice2);
        data.setChoice3(choice3);
        data.setChoice4(choice4);
        data.setCorrectChoice(correctChoice);
 
        template.update(data);
    }
        }
    
//    public void createBank(Bank bank)
//    {
//        template.save(bank);   // replacement of insert query
//    System.out.println("bank created!!!!");
//
//    // IOR by anonymous inner class
//    template.execute(new HibernateCallback<Object>()
//    {
//        @Override
//        public Object doInHibernate(Session session) throws HibernateException, SQLException
//        {
//            session.save(bank);
//            return null;
//        }
//    });
//    }
//
//    public void deleteBank(int registrationNo)
//    {
//        List<Bank> record =
//            template.find("from Bank where regNo=?", registrationNo);
//
//    if (record.isEmpty())
//    {
//        System.out.println("no record found");
//    }
//    else
//    {
//        for (Bank data : record)
//        {
//            template.delete(data);
//        }
//        System.out.println("record deleted....");
//
//        // IOR
//        template.execute(new HibernateCallback<Object>()
//        {
//            @Override
//            public Object doInHibernate(Session session)
//                    throws HibernateException, SQLException
//            {
//                Bank bank =
//                        (Bank) session.get(Bank.class, registrationNo);
//
//                if (bank == null)
//                {
//                    System.out.println("no record found");
//                }
//                else
//                {
//                   session.delete(bank);
//                   System.out.println("record deleted.....");
//                }
//                return null;
//            }
//        });
//    }
//    }
//
//    public void updateBank()
//    {
//       Scanner sc = new Scanner(System.in);
//
//    System.out.println("Enter registration no to update");
//    int registrationNo = sc.nextInt();
//
//    List<Bank> record =
//            template.find("from Bank where regNo=?", registrationNo);
//
//    if (record.isEmpty())
//    {
//        System.out.println("no record found");
//    }
//    else
//    {
//        System.out.println("Enter new bank name");
//        String bankName = sc.next();
//
//        System.out.println("Enter new services");
//        String services = sc.next();
//
//        for (Bank bank : record)
//        {
//            bank.setBankName(bankName);
//            bank.setServices(services);
//
//            template.update(bank);
//        }
//
//        System.out.println("record updated....");
//
//        // or
//        template.execute(new HibernateCallback<Object>()
//        {
//            @Override
//            public Object doInHibernate(Session session)
//                    throws HibernateException, SQLException
//            {
//                Bank bank =
//                        (Bank) session.get(Bank.class, registrationNo);
//
//                if (bank == null)
//                {
//                    System.out.println("no record found");
//                }
//                else
//                {
//                    bank.setBankName(bankName);
//                    bank.setServices(services);
//
//                    session.update(bank);
//                }
//                return null;
//            }
//        });
//    }
//    }
//    public void searchBank()
//    {
//        Scanner sc = new Scanner(System.in);
//
//    System.out.println("Enter registration no to search");
//    int registrationNo = sc.nextInt();
//
//    List<Bank> record =
//            template.find("from Bank where regNo=?", registrationNo);
//
//    if (record.isEmpty())
//    {
//        System.out.println("no record found");
//    }
//    else
//    {
//        for (Bank bank : record)
//        {
//            System.out.println(bank);
//        }
//
//        // or
//        template.execute(new HibernateCallback<Object>()
//        {
//            @Override
//            public Object doInHibernate(Session session)
//                    throws HibernateException, SQLException
//            {
//                Bank bank =(Bank) session.get(Bank.class, registrationNo);
//
//                if (bank == null)
//                {
//                    System.out.println("no record found");
//                }
//                else
//                {
//            
//                     System.out.println(bank.getRegNo() + " " + bank.getBankName() + " " +bank.getServices());
//        }
//                return null;
//            }
//        });
//    }
//    }
//    public void showAllBank()
//    {
//        List<Bank> record = template.find("from Bank");
//
//    if (record.isEmpty())
//    {
//        System.out.println("no records found");
//    }
//    else
//    {
//        for (Bank bank : record)
//        {
//            System.out.println(bank);
//        }
//
//        // OR
//        template.execute(new HibernateCallback<Object>()
//        {
//           @Override
//            public Object doInHibernate(Session session)
//                    throws HibernateException, SQLException
//            {
//               Query q = session.createQuery("from Bank");
//                List<Bank> data = q.list();
//
//                if (data.isEmpty())
//                {
//                    System.out.println("no records found");
//                }
//                else
//                {
//                    for (Bank bank : data)
//                    {
//                        System.out.println(bank);
//                    }
//                }
//                return null;
//            }
//        });
//    }
//    }
    
}