package pers.reid.bigdata.www.dga.governance.assessor;

import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.lang.NonNull;
import org.springframework.lang.NonNullApi;
import org.springframework.stereotype.Component;


@Component
public class GetAssessor implements ApplicationContextAware {

    private static ApplicationContext context;

    public static BaseAssessor get(String assessorType) {
        return context.getBean(assessorType, BaseAssessor.class);
    }

    @Override
    public void setApplicationContext(@NonNull ApplicationContext applicationContext) throws BeansException {
        context = applicationContext;
    }
}
