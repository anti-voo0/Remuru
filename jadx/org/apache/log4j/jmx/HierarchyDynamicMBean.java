package org.apache.log4j.jmx;

import android.support.v4.media.c;
import androidx.appcompat.view.g;
import com.sand.airdroid.d;
import java.util.Vector;
import javax.management.Attribute;
import javax.management.AttributeNotFoundException;
import javax.management.InstanceAlreadyExistsException;
import javax.management.InvalidAttributeValueException;
import javax.management.JMException;
import javax.management.ListenerNotFoundException;
import javax.management.MBeanAttributeInfo;
import javax.management.MBeanConstructorInfo;
import javax.management.MBeanException;
import javax.management.MBeanInfo;
import javax.management.MBeanNotificationInfo;
import javax.management.MBeanOperationInfo;
import javax.management.MBeanParameterInfo;
import javax.management.MBeanRegistrationException;
import javax.management.NotCompliantMBeanException;
import javax.management.Notification;
import javax.management.NotificationBroadcaster;
import javax.management.NotificationBroadcasterSupport;
import javax.management.NotificationFilter;
import javax.management.NotificationFilterSupport;
import javax.management.NotificationListener;
import javax.management.ObjectName;
import javax.management.ReflectionException;
import javax.management.RuntimeOperationsException;
import org.apache.log4j.Appender;
import org.apache.log4j.Category;
import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;
import org.apache.log4j.helpers.OptionConverter;
import org.apache.log4j.spi.HierarchyEventListener;
import org.apache.log4j.spi.LoggerRepository;
import org.objectweb.asm.signature.b;

/* JADX INFO: loaded from: classes7.dex */
public class HierarchyDynamicMBean extends AbstractDynamicMBean implements HierarchyEventListener, NotificationBroadcaster {
    static final String ADD_APPENDER = "addAppender.";
    static final String THRESHOLD = "threshold";
    private static Logger log = Logger.getLogger(HierarchyDynamicMBean.class);
    private MBeanConstructorInfo[] dConstructors = new MBeanConstructorInfo[1];
    private MBeanOperationInfo[] dOperations = new MBeanOperationInfo[1];
    private Vector vAttributes = new Vector();
    private String dClassName = getClass().getName();
    private String dDescription = "This MBean acts as a management facade for org.apache.log4j.Hierarchy.";
    private NotificationBroadcasterSupport nbs = new NotificationBroadcasterSupport();
    private LoggerRepository hierarchy = LogManager.getLoggerRepository();

    public HierarchyDynamicMBean() {
        buildDynamicMBeanInfo();
    }

    private void buildDynamicMBeanInfo() {
        this.dConstructors[0] = new MBeanConstructorInfo("HierarchyDynamicMBean(): Constructs a HierarchyDynamicMBean instance", getClass().getConstructors()[0]);
        this.vAttributes.add(new MBeanAttributeInfo("threshold", "java.lang.String", "The \"threshold\" state of the hiearchy.", true, true, false));
        this.dOperations[0] = new MBeanOperationInfo("addLoggerMBean", "addLoggerMBean(): add a loggerMBean", new MBeanParameterInfo[]{new MBeanParameterInfo("name", "java.lang.String", "Create a logger MBean")}, "javax.management.ObjectName", 1);
    }

    @Override // org.apache.log4j.spi.HierarchyEventListener
    public void addAppenderEvent(Category category, Appender appender) {
        log.debug("addAppenderEvent called: logger=" + category.getName() + ", appender=" + appender.getName());
        StringBuilder sb2 = new StringBuilder("addAppender.");
        sb2.append(category.getName());
        Notification notification = new Notification(sb2.toString(), this, 0L);
        notification.setUserData(appender);
        log.debug("sending notification.");
        this.nbs.sendNotification(notification);
    }

    public ObjectName addLoggerMBean(String str) {
        Logger loggerExists = LogManager.exists(str);
        if (loggerExists != null) {
            return addLoggerMBean(loggerExists);
        }
        return null;
    }

    public void addNotificationListener(NotificationListener notificationListener, NotificationFilter notificationFilter, Object obj) {
        this.nbs.addNotificationListener(notificationListener, notificationFilter, obj);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.management.AttributeNotFoundException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.management.RuntimeOperationsException */
    public Object getAttribute(String str) throws MBeanException, AttributeNotFoundException, ReflectionException, RuntimeOperationsException {
        String str2;
        if (str == null) {
            throw new RuntimeOperationsException(new IllegalArgumentException("Attribute name cannot be null"), c.a(new StringBuilder("Cannot invoke a getter of "), this.dClassName, " with null attribute name"));
        }
        log.debug("Called getAttribute with [" + str + "].");
        if (str.equals("threshold")) {
            return this.hierarchy.getThreshold();
        }
        if (str.startsWith("logger")) {
            int iIndexOf = str.indexOf("%3D");
            if (iIndexOf > 0) {
                str2 = String.valueOf(str.substring(0, iIndexOf)) + b.f117579d + str.substring(iIndexOf + 3);
            } else {
                str2 = str;
            }
            try {
                return new ObjectName("log4j:" + str2);
            } catch (RuntimeException unused) {
                d.a("Could not create ObjectName", str2, log);
            } catch (JMException unused2) {
                d.a("Could not create ObjectName", str2, log);
            }
        }
        StringBuilder sbA = g.a("Cannot find ", str, " attribute in ");
        sbA.append(this.dClassName);
        throw new AttributeNotFoundException(sbA.toString());
    }

    @Override // org.apache.log4j.jmx.AbstractDynamicMBean
    protected Logger getLogger() {
        return log;
    }

    public MBeanInfo getMBeanInfo() {
        MBeanAttributeInfo[] mBeanAttributeInfoArr = new MBeanAttributeInfo[this.vAttributes.size()];
        this.vAttributes.toArray(mBeanAttributeInfoArr);
        return new MBeanInfo(this.dClassName, this.dDescription, mBeanAttributeInfoArr, this.dConstructors, this.dOperations, new MBeanNotificationInfo[0]);
    }

    public MBeanNotificationInfo[] getNotificationInfo() {
        return this.nbs.getNotificationInfo();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.management.ReflectionException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.management.RuntimeOperationsException */
    public Object invoke(String str, Object[] objArr, String[] strArr) throws MBeanException, ReflectionException, RuntimeOperationsException {
        if (str == null) {
            throw new RuntimeOperationsException(new IllegalArgumentException("Operation name cannot be null"), "Cannot invoke a null operation in " + this.dClassName);
        }
        if (str.equals("addLoggerMBean")) {
            return addLoggerMBean((String) objArr[0]);
        }
        NoSuchMethodException noSuchMethodException = new NoSuchMethodException(str);
        StringBuilder sbA = g.a("Cannot find the operation ", str, " in ");
        sbA.append(this.dClassName);
        throw new ReflectionException(noSuchMethodException, sbA.toString());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.management.InstanceAlreadyExistsException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.management.MBeanRegistrationException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.management.NotCompliantMBeanException */
    @Override // org.apache.log4j.jmx.AbstractDynamicMBean
    public void postRegister(Boolean bool) throws InstanceAlreadyExistsException, NotCompliantMBeanException, MBeanRegistrationException {
        log.debug("postRegister is called.");
        this.hierarchy.addHierarchyEventListener(this);
        addLoggerMBean(this.hierarchy.getRootLogger());
    }

    @Override // org.apache.log4j.spi.HierarchyEventListener
    public void removeAppenderEvent(Category category, Appender appender) {
        log.debug("removeAppenderCalled: logger=" + category.getName() + ", appender=" + appender.getName());
    }

    public void removeNotificationListener(NotificationListener notificationListener) throws ListenerNotFoundException {
        this.nbs.removeNotificationListener(notificationListener);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.management.RuntimeOperationsException */
    public void setAttribute(Attribute attribute) throws InvalidAttributeValueException, MBeanException, AttributeNotFoundException, ReflectionException, RuntimeOperationsException {
        if (attribute == null) {
            throw new RuntimeOperationsException(new IllegalArgumentException("Attribute cannot be null"), c.a(new StringBuilder("Cannot invoke a setter of "), this.dClassName, " with null attribute"));
        }
        String name = attribute.getName();
        Object value = attribute.getValue();
        if (name == null) {
            throw new RuntimeOperationsException(new IllegalArgumentException("Attribute name cannot be null"), c.a(new StringBuilder("Cannot invoke the setter of "), this.dClassName, " with null attribute name"));
        }
        if (name.equals("threshold")) {
            this.hierarchy.setThreshold(OptionConverter.toLevel((String) value, this.hierarchy.getThreshold()));
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.management.InstanceAlreadyExistsException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.management.MBeanRegistrationException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.management.NotCompliantMBeanException */
    ObjectName addLoggerMBean(Logger logger) throws InstanceAlreadyExistsException, NotCompliantMBeanException, MBeanRegistrationException {
        RuntimeException runtimeException;
        Throwable th;
        LoggerDynamicMBean loggerDynamicMBean;
        ObjectName objectName;
        String name = logger.getName();
        ObjectName objectName2 = null;
        try {
            loggerDynamicMBean = new LoggerDynamicMBean(logger);
            objectName = new ObjectName("log4j", "logger", name);
        } catch (JMException e10) {
            th = e10;
        } catch (RuntimeException e11) {
            runtimeException = e11;
        }
        try {
            if (this.server.isRegistered(objectName)) {
                return objectName;
            }
            registerMBean(loggerDynamicMBean, objectName);
            NotificationFilterSupport notificationFilterSupport = new NotificationFilterSupport();
            notificationFilterSupport.enableType("addAppender." + logger.getName());
            log.debug("---Adding logger [" + name + "] as listener.");
            this.nbs.addNotificationListener(loggerDynamicMBean, notificationFilterSupport, (Object) null);
            this.vAttributes.add(new MBeanAttributeInfo("logger=" + name, "javax.management.ObjectName", "The " + name + " logger.", true, true, false));
            return objectName;
        } catch (JMException e12) {
            th = e12;
            objectName2 = objectName;
            log.error("Could not add loggerMBean for [" + name + "].", th);
            return objectName2;
        } catch (RuntimeException e13) {
            runtimeException = e13;
            objectName2 = objectName;
            log.error("Could not add loggerMBean for [" + name + "].", runtimeException);
            return objectName2;
        }
    }
}