package org.apache.log4j.jmx;

import java.io.InterruptedIOException;
import java.lang.reflect.InvocationTargetException;
import javax.management.JMException;
import javax.management.MBeanServer;
import javax.management.MBeanServerFactory;
import javax.management.ObjectName;
import org.apache.log4j.Logger;

/* JADX INFO: loaded from: classes7.dex */
public class Agent {
    static Logger log = Logger.getLogger(Agent.class);

    private static Object createServer() {
        try {
            return Class.forName("com.sun.jdmk.comm.HtmlAdapterServer").newInstance();
        } catch (ClassNotFoundException e10) {
            throw new RuntimeException(e10.toString());
        } catch (IllegalAccessException e11) {
            throw new RuntimeException(e11.toString());
        } catch (InstantiationException e12) {
            throw new RuntimeException(e12.toString());
        }
    }

    private static void startServer(Object obj) {
        try {
            obj.getClass().getMethod("start", null).invoke(obj, null);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException(e10.toString());
        } catch (NoSuchMethodException e11) {
            throw new RuntimeException(e11.toString());
        } catch (InvocationTargetException e12) {
            Throwable targetException = e12.getTargetException();
            if (targetException instanceof RuntimeException) {
                throw ((RuntimeException) targetException);
            }
            if (targetException == null) {
                throw new RuntimeException();
            }
            if ((targetException instanceof InterruptedException) || (targetException instanceof InterruptedIOException)) {
                Thread.currentThread().interrupt();
            }
            throw new RuntimeException(targetException.toString());
        }
    }

    public void start() {
        MBeanServer mBeanServerCreateMBeanServer = MBeanServerFactory.createMBeanServer();
        Object objCreateServer = createServer();
        try {
            log.info("Registering HtmlAdaptorServer instance.");
            mBeanServerCreateMBeanServer.registerMBean(objCreateServer, new ObjectName("Adaptor:name=html,port=8082"));
            log.info("Registering HierarchyDynamicMBean instance.");
            mBeanServerCreateMBeanServer.registerMBean(new HierarchyDynamicMBean(), new ObjectName("log4j:hiearchy=default"));
            startServer(objCreateServer);
        } catch (RuntimeException e10) {
            log.error("Problem while registering MBeans instances.", e10);
        } catch (JMException e11) {
            log.error("Problem while registering MBeans instances.", e11);
        }
    }
}