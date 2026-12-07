package org.apache.log4j.config;

import java.beans.IntrospectionException;
import java.beans.Introspector;
import java.beans.PropertyDescriptor;
import java.io.InterruptedIOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.apache.log4j.Priority;
import org.apache.log4j.helpers.LogLog;

/* JADX INFO: loaded from: classes7.dex */
public class PropertyGetter {
    protected static final Object[] NULL_ARG = new Object[0];
    protected Object obj;
    protected PropertyDescriptor[] props;

    public interface PropertyCallback {
        void foundProperty(Object obj, String str, String str2, Object obj2);
    }

    public PropertyGetter(Object obj) throws IntrospectionException {
        this.props = Introspector.getBeanInfo(obj.getClass()).getPropertyDescriptors();
        this.obj = obj;
    }

    public static void getProperties(Object obj, PropertyCallback propertyCallback, String str) {
        try {
            new PropertyGetter(obj).getProperties(propertyCallback, str);
        } catch (IntrospectionException e10) {
            LogLog.error("Failed to introspect object " + obj, e10);
        }
    }

    protected boolean isHandledType(Class cls) {
        return String.class.isAssignableFrom(cls) || Integer.TYPE.isAssignableFrom(cls) || Long.TYPE.isAssignableFrom(cls) || Boolean.TYPE.isAssignableFrom(cls) || Priority.class.isAssignableFrom(cls);
    }

    public void getProperties(PropertyCallback propertyCallback, String str) {
        int i10 = 0;
        while (true) {
            PropertyDescriptor[] propertyDescriptorArr = this.props;
            if (i10 >= propertyDescriptorArr.length) {
                return;
            }
            Method readMethod = propertyDescriptorArr[i10].getReadMethod();
            if (readMethod != null && isHandledType(readMethod.getReturnType())) {
                String name = this.props[i10].getName();
                try {
                    Object objInvoke = readMethod.invoke(this.obj, NULL_ARG);
                    if (objInvoke != null) {
                        propertyCallback.foundProperty(this.obj, str, name, objInvoke);
                    }
                } catch (IllegalAccessException unused) {
                    LogLog.warn("Failed to get value of property " + name);
                } catch (RuntimeException unused2) {
                    LogLog.warn("Failed to get value of property " + name);
                } catch (InvocationTargetException e10) {
                    if ((e10.getTargetException() instanceof InterruptedException) || (e10.getTargetException() instanceof InterruptedIOException)) {
                        Thread.currentThread().interrupt();
                    }
                    LogLog.warn("Failed to get value of property " + name);
                }
            }
            i10++;
        }
    }
}