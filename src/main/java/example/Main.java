package example;

import org.springframework.beans.factory.support.DefaultListableBeanFactory;
import org.springframework.beans.factory.xml.XmlBeanDefinitionReader;
import org.springframework.core.io.ClassPathResource;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
public class Main {

    public static void main(String[] args) {

//        DefaultListableBeanFactory factory =
//                new DefaultListableBeanFactory();
//
//        XmlBeanDefinitionReader reader =
//                new XmlBeanDefinitionReader(factory);
//
//        reader.loadBeanDefinitions(
//                new ClassPathResource("beans.xml"));
//
//        Student s = factory.getBean("student", Student.class);
//
//        s.display();
    	
    	
    	ApplicationContext context =
                new ClassPathXmlApplicationContext("practical05.xml");

            Student s = context.getBean("student", Student.class);

            s.display();
            
    }
}

