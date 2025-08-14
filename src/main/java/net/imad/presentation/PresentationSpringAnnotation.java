package net.imad.presentation;

import net.imad.metier.IMetier;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class PresentationSpringAnnotation {
    public static void main(String[] args) {
        ApplicationContext applicationContext = new AnnotationConfigApplicationContext("net.imad.dao",
                "net.imad.metier");
        IMetier metier = applicationContext.getBean(IMetier.class);
        System.out.println("RES=" + metier.calcul());
    }
}
