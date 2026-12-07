package org.apache.log4j.config;

import android.support.v4.media.d;
import androidx.appcompat.view.g;
import androidx.camera.camera2.internal.compat.f0;
import androidx.camera.camera2.internal.q2;
import java.beans.IntrospectionException;
import java.beans.Introspector;
import java.beans.PropertyDescriptor;
import java.io.InterruptedIOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Enumeration;
import java.util.Properties;
import org.apache.log4j.Appender;
import org.apache.log4j.Level;
import org.apache.log4j.Priority;
import org.apache.log4j.helpers.LogLog;
import org.apache.log4j.helpers.OptionConverter;
import org.apache.log4j.spi.ErrorHandler;
import org.apache.log4j.spi.OptionHandler;

/* JADX INFO: loaded from: classes7.dex */
public class PropertySetter {
    protected Object obj;
    protected PropertyDescriptor[] props;

    public PropertySetter(Object obj) {
        this.obj = obj;
    }

    public static void setProperties(Object obj, Properties properties, String str) {
        new PropertySetter(obj).setProperties(properties, str);
    }

    public void activate() {
        Object obj = this.obj;
        if (obj instanceof OptionHandler) {
            ((OptionHandler) obj).activateOptions();
        }
    }

    protected Object convertArg(String str, Class cls) {
        if (str == null) {
            return null;
        }
        String strTrim = str.trim();
        if (String.class.isAssignableFrom(cls)) {
            return str;
        }
        if (Integer.TYPE.isAssignableFrom(cls)) {
            return new Integer(strTrim);
        }
        if (Long.TYPE.isAssignableFrom(cls)) {
            return new Long(strTrim);
        }
        if (Boolean.TYPE.isAssignableFrom(cls)) {
            if ("true".equalsIgnoreCase(strTrim)) {
                return Boolean.TRUE;
            }
            if ("false".equalsIgnoreCase(strTrim)) {
                return Boolean.FALSE;
            }
        } else {
            if (Priority.class.isAssignableFrom(cls)) {
                return OptionConverter.toLevel(strTrim, Level.DEBUG);
            }
            if (ErrorHandler.class.isAssignableFrom(cls)) {
                return OptionConverter.instantiateByClassName(strTrim, ErrorHandler.class, null);
            }
        }
        return null;
    }

    protected PropertyDescriptor getPropertyDescriptor(String str) {
        if (this.props == null) {
            introspect();
        }
        int i10 = 0;
        while (true) {
            PropertyDescriptor[] propertyDescriptorArr = this.props;
            if (i10 >= propertyDescriptorArr.length) {
                return null;
            }
            if (str.equals(propertyDescriptorArr[i10].getName())) {
                return this.props[i10];
            }
            i10++;
        }
    }

    protected void introspect() {
        try {
            this.props = Introspector.getBeanInfo(this.obj.getClass()).getPropertyDescriptors();
        } catch (IntrospectionException e10) {
            LogLog.error("Failed to introspect " + this.obj + ": " + e10.getMessage());
            this.props = new PropertyDescriptor[0];
        }
    }

    public void setProperty(String str, String str2) {
        if (str2 == null) {
            return;
        }
        String strDecapitalize = Introspector.decapitalize(str);
        PropertyDescriptor propertyDescriptor = getPropertyDescriptor(strDecapitalize);
        if (propertyDescriptor == null) {
            StringBuilder sbA = g.a("No such property [", strDecapitalize, "] in ");
            sbA.append(this.obj.getClass().getName());
            sbA.append(".");
            LogLog.warn(sbA.toString());
            return;
        }
        try {
            setProperty(propertyDescriptor, strDecapitalize, str2);
        } catch (PropertySetterException e10) {
            LogLog.warn(f0.a("Failed to set property [", strDecapitalize, "] to value \"", str2, "\". "), e10.rootCause);
        }
    }

    public void setProperties(Properties properties, String str) {
        int length = str.length();
        Enumeration<?> enumerationPropertyNames = properties.propertyNames();
        while (enumerationPropertyNames.hasMoreElements()) {
            String str2 = (String) enumerationPropertyNames.nextElement();
            if (str2.startsWith(str) && str2.indexOf(46, length + 1) <= 0) {
                String strFindAndSubst = OptionConverter.findAndSubst(str2, properties);
                String strSubstring = str2.substring(length);
                if ((!"layout".equals(strSubstring) && !"errorhandler".equals(strSubstring)) || !(this.obj instanceof Appender)) {
                    PropertyDescriptor propertyDescriptor = getPropertyDescriptor(Introspector.decapitalize(strSubstring));
                    if (propertyDescriptor == null || !OptionHandler.class.isAssignableFrom(propertyDescriptor.getPropertyType()) || propertyDescriptor.getWriteMethod() == null) {
                        setProperty(strSubstring, strFindAndSubst);
                    } else {
                        OptionHandler optionHandler = (OptionHandler) OptionConverter.instantiateByKey(properties, q2.a(str, strSubstring), propertyDescriptor.getPropertyType(), null);
                        new PropertySetter(optionHandler).setProperties(properties, str + strSubstring + ".");
                        try {
                            propertyDescriptor.getWriteMethod().invoke(this.obj, optionHandler);
                        } catch (IllegalAccessException e10) {
                            LogLog.warn(f0.a("Failed to set property [", strSubstring, "] to value \"", strFindAndSubst, "\". "), e10);
                        } catch (RuntimeException e11) {
                            LogLog.warn(f0.a("Failed to set property [", strSubstring, "] to value \"", strFindAndSubst, "\". "), e11);
                        } catch (InvocationTargetException e12) {
                            if ((e12.getTargetException() instanceof InterruptedException) || (e12.getTargetException() instanceof InterruptedIOException)) {
                                Thread.currentThread().interrupt();
                            }
                            LogLog.warn(f0.a("Failed to set property [", strSubstring, "] to value \"", strFindAndSubst, "\". "), e12);
                        }
                    }
                }
            }
        }
        activate();
    }

    public void setProperty(PropertyDescriptor propertyDescriptor, String str, String str2) throws PropertySetterException {
        Method writeMethod = propertyDescriptor.getWriteMethod();
        if (writeMethod != null) {
            Class<?>[] parameterTypes = writeMethod.getParameterTypes();
            if (parameterTypes.length == 1) {
                try {
                    Object objConvertArg = convertArg(str2, parameterTypes[0]);
                    if (objConvertArg != null) {
                        LogLog.debug("Setting property [" + str + "] to [" + objConvertArg + "].");
                        try {
                            writeMethod.invoke(this.obj, objConvertArg);
                            return;
                        } catch (IllegalAccessException e10) {
                            throw new PropertySetterException(e10);
                        } catch (RuntimeException e11) {
                            throw new PropertySetterException(e11);
                        } catch (InvocationTargetException e12) {
                            if ((e12.getTargetException() instanceof InterruptedException) || (e12.getTargetException() instanceof InterruptedIOException)) {
                                Thread.currentThread().interrupt();
                            }
                            throw new PropertySetterException(e12);
                        }
                    }
                    throw new PropertySetterException("Conversion to type [" + parameterTypes[0] + "] failed.");
                } catch (Throwable th) {
                    throw new PropertySetterException("Conversion to type [" + parameterTypes[0] + "] failed. Reason: " + th);
                }
            }
            throw new PropertySetterException("#params for setter != 1");
        }
        throw new PropertySetterException(d.a("No setter for property [", str, "]."));
    }
}