package com.gt;

import com.gt.cfgs.AppConfig;
import com.gt.sbeans.Crickter;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;


public class App 
{
    public static void main( String[] args )
    {
        System.out.println("DependencyInjection.main()");
        AnnotationConfigApplicationContext ctx=new AnnotationConfigApplicationContext(AppConfig.class);

        Crickter c1=ctx.getBean("crickter",Crickter.class);
        c1.runs();

        System.out.println("DependencyInjection.stop()");
        ctx.close();

    }
}
