package org.apache.log4j.jmx;

import android.support.v4.media.c;
import androidx.appcompat.view.g;
import com.codebutler.android_websockets.b;
import java.beans.IntrospectionException;
import java.beans.Introspector;
import java.beans.PropertyDescriptor;
import java.io.InterruptedIOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Hashtable;
import java.util.Vector;
import javax.management.Attribute;
import javax.management.AttributeNotFoundException;
import javax.management.InstanceAlreadyExistsException;
import javax.management.InvalidAttributeValueException;
import javax.management.JMException;
import javax.management.MBeanAttributeInfo;
import javax.management.MBeanConstructorInfo;
import javax.management.MBeanException;
import javax.management.MBeanInfo;
import javax.management.MBeanNotificationInfo;
import javax.management.MBeanOperationInfo;
import javax.management.MBeanParameterInfo;
import javax.management.MBeanRegistrationException;
import javax.management.MBeanServer;
import javax.management.MalformedObjectNameException;
import javax.management.NotCompliantMBeanException;
import javax.management.ObjectName;
import javax.management.ReflectionException;
import javax.management.RuntimeOperationsException;
import org.apache.log4j.Appender;
import org.apache.log4j.Layout;
import org.apache.log4j.Level;
import org.apache.log4j.Logger;
import org.apache.log4j.Priority;
import org.apache.log4j.helpers.OptionConverter;
import org.apache.log4j.spi.OptionHandler;

/* JADX INFO: loaded from: classes7.dex */
public class AppenderDynamicMBean extends AbstractDynamicMBean {
    private static Logger cat = Logger.getLogger(AppenderDynamicMBean.class);
    private Appender appender;
    private MBeanConstructorInfo[] dConstructors = new MBeanConstructorInfo[1];
    private Vector dAttributes = new Vector();
    private String dClassName = getClass().getName();
    private Hashtable dynamicProps = new Hashtable(5);
    private MBeanOperationInfo[] dOperations = new MBeanOperationInfo[2];
    private String dDescription = "This MBean acts as a management facade for log4j appenders.";

    /* JADX INFO: Thrown type has an unknown type hierarchy: java.beans.IntrospectionException */
    public AppenderDynamicMBean(Appender appender) throws IntrospectionException {
        this.appender = appender;
        buildDynamicMBeanInfo();
    }

    private void buildDynamicMBeanInfo() throws IntrospectionException {
        this.dConstructors[0] = new MBeanConstructorInfo("AppenderDynamicMBean(): Constructs a AppenderDynamicMBean instance", getClass().getConstructors()[0]);
        PropertyDescriptor[] propertyDescriptors = Introspector.getBeanInfo(this.appender.getClass()).getPropertyDescriptors();
        int length = propertyDescriptors.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                this.dOperations[0] = new MBeanOperationInfo("activateOptions", "activateOptions(): add an appender", new MBeanParameterInfo[0], "void", 1);
                this.dOperations[1] = new MBeanOperationInfo("setLayout", "setLayout(): add a layout", new MBeanParameterInfo[]{new MBeanParameterInfo("layout class", "java.lang.String", "layout class")}, "void", 1);
                return;
            }
            String name = propertyDescriptors[i10].getName();
            Method readMethod = propertyDescriptors[i10].getReadMethod();
            Method writeMethod = propertyDescriptors[i10].getWriteMethod();
            if (readMethod != null) {
                Class<?> returnType = readMethod.getReturnType();
                if (isSupportedType(returnType)) {
                    this.dAttributes.add(new MBeanAttributeInfo(name, returnType.isAssignableFrom(Priority.class) ? "java.lang.String" : returnType.getName(), "Dynamic", true, writeMethod != null, false));
                    this.dynamicProps.put(name, new MethodUnion(readMethod, writeMethod));
                }
            }
            i10++;
        }
    }

    private boolean isSupportedType(Class cls) {
        return cls.isPrimitive() || cls == String.class || cls.isAssignableFrom(Priority.class);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.management.AttributeNotFoundException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.management.RuntimeOperationsException */
    public Object getAttribute(String str) throws MBeanException, AttributeNotFoundException, ReflectionException, RuntimeOperationsException {
        Method method;
        if (str == null) {
            throw new RuntimeOperationsException(new IllegalArgumentException("Attribute name cannot be null"), c.a(new StringBuilder("Cannot invoke a getter of "), this.dClassName, " with null attribute name"));
        }
        cat.debug("getAttribute called with [" + str + "].");
        if (str.startsWith("appender=" + this.appender.getName() + ",layout")) {
            try {
                return new ObjectName("log4j:".concat(str));
            } catch (RuntimeException e10) {
                cat.error("attributeName", e10);
            } catch (MalformedObjectNameException e11) {
                cat.error("attributeName", e11);
            }
        }
        MethodUnion methodUnion = (MethodUnion) this.dynamicProps.get(str);
        if (methodUnion == null || (method = methodUnion.readMethod) == null) {
            StringBuilder sbA = g.a("Cannot find ", str, " attribute in ");
            sbA.append(this.dClassName);
            throw new AttributeNotFoundException(sbA.toString());
        }
        try {
            return method.invoke(this.appender, null);
        } catch (IllegalAccessException unused) {
            return null;
        } catch (RuntimeException unused2) {
            return null;
        } catch (InvocationTargetException e12) {
            if ((e12.getTargetException() instanceof InterruptedException) || (e12.getTargetException() instanceof InterruptedIOException)) {
                Thread.currentThread().interrupt();
            }
            return null;
        }
    }

    @Override // org.apache.log4j.jmx.AbstractDynamicMBean
    protected Logger getLogger() {
        return cat;
    }

    public MBeanInfo getMBeanInfo() {
        cat.debug("getMBeanInfo called.");
        MBeanAttributeInfo[] mBeanAttributeInfoArr = new MBeanAttributeInfo[this.dAttributes.size()];
        this.dAttributes.toArray(mBeanAttributeInfoArr);
        return new MBeanInfo(this.dClassName, this.dDescription, mBeanAttributeInfoArr, this.dConstructors, this.dOperations, new MBeanNotificationInfo[0]);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.management.InstanceAlreadyExistsException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.management.MBeanRegistrationException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.management.NotCompliantMBeanException */
    public Object invoke(String str, Object[] objArr, String[] strArr) throws MBeanException, InstanceAlreadyExistsException, NotCompliantMBeanException, MBeanRegistrationException, ReflectionException {
        if (str.equals("activateOptions")) {
            Appender appender = this.appender;
            if (appender instanceof OptionHandler) {
                ((OptionHandler) appender).activateOptions();
                return "Options activated.";
            }
        }
        if (str.equals("setLayout")) {
            Layout layout = (Layout) OptionConverter.instantiateByClassName((String) objArr[0], Layout.class, null);
            this.appender.setLayout(layout);
            registerLayoutMBean(layout);
        }
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.management.InstanceAlreadyExistsException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.management.MBeanRegistrationException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.management.NotCompliantMBeanException */
    @Override // org.apache.log4j.jmx.AbstractDynamicMBean
    public ObjectName preRegister(MBeanServer mBeanServer, ObjectName objectName) throws InstanceAlreadyExistsException, NotCompliantMBeanException, MBeanRegistrationException {
        cat.debug("preRegister called. Server=" + mBeanServer + ", name=" + objectName);
        this.server = mBeanServer;
        registerLayoutMBean(this.appender.getLayout());
        return objectName;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.management.InstanceAlreadyExistsException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.management.MBeanRegistrationException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.management.NotCompliantMBeanException */
    void registerLayoutMBean(Layout layout) throws InstanceAlreadyExistsException, NotCompliantMBeanException, MBeanRegistrationException {
        if (layout == null) {
            return;
        }
        String str = String.valueOf(AbstractDynamicMBean.getAppenderName(this.appender)) + ",layout=" + layout.getClass().getName();
        b.a("Adding LayoutMBean:", str, cat);
        try {
            LayoutDynamicMBean layoutDynamicMBean = new LayoutDynamicMBean(layout);
            ObjectName objectName = new ObjectName("log4j:appender=" + str);
            if (this.server.isRegistered(objectName)) {
                return;
            }
            registerMBean(layoutDynamicMBean, objectName);
            this.dAttributes.add(new MBeanAttributeInfo("appender=" + str, "javax.management.ObjectName", "The " + str + " layout.", true, true, false));
        } catch (IntrospectionException e10) {
            cat.error("Could not add DynamicLayoutMBean for [" + str + "].", e10);
        } catch (RuntimeException e11) {
            cat.error("Could not add DynamicLayoutMBean for [" + str + "].", e11);
        } catch (JMException e12) {
            cat.error("Could not add DynamicLayoutMBean for [" + str + "].", e12);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.management.AttributeNotFoundException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.management.RuntimeOperationsException */
    public void setAttribute(Attribute attribute) throws InvalidAttributeValueException, MBeanException, AttributeNotFoundException, ReflectionException, RuntimeOperationsException {
        Method method;
        if (attribute == null) {
            throw new RuntimeOperationsException(new IllegalArgumentException("Attribute cannot be null"), c.a(new StringBuilder("Cannot invoke a setter of "), this.dClassName, " with null attribute"));
        }
        String name = attribute.getName();
        Object value = attribute.getValue();
        if (name == null) {
            throw new RuntimeOperationsException(new IllegalArgumentException("Attribute name cannot be null"), c.a(new StringBuilder("Cannot invoke the setter of "), this.dClassName, " with null attribute name"));
        }
        MethodUnion methodUnion = (MethodUnion) this.dynamicProps.get(name);
        if (methodUnion == null || (method = methodUnion.writeMethod) == null) {
            if (name.endsWith(".layout")) {
                return;
            }
            StringBuilder sbA = g.a("Attribute ", name, " not found in ");
            sbA.append(getClass().getName());
            throw new AttributeNotFoundException(sbA.toString());
        }
        if (method.getParameterTypes()[0] == Priority.class) {
            value = OptionConverter.toLevel((String) value, (Level) getAttribute(name));
        }
        try {
            methodUnion.writeMethod.invoke(this.appender, value);
        } catch (IllegalAccessException e10) {
            cat.error("FIXME", e10);
        } catch (RuntimeException e11) {
            cat.error("FIXME", e11);
        } catch (InvocationTargetException e12) {
            if ((e12.getTargetException() instanceof InterruptedException) || (e12.getTargetException() instanceof InterruptedIOException)) {
                Thread.currentThread().interrupt();
            }
            cat.error("FIXME", e12);
        }
    }
}