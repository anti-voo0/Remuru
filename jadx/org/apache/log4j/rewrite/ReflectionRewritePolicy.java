package org.apache.log4j.rewrite;

import java.beans.Introspector;
import java.beans.PropertyDescriptor;
import java.util.HashMap;
import org.apache.log4j.Logger;
import org.apache.log4j.helpers.LogLog;
import org.apache.log4j.spi.LoggingEvent;

/* JADX INFO: loaded from: classes7.dex */
public class ReflectionRewritePolicy implements RewritePolicy {
    @Override // org.apache.log4j.rewrite.RewritePolicy
    public LoggingEvent rewrite(LoggingEvent loggingEvent) {
        Object message = loggingEvent.getMessage();
        if (!(message instanceof String)) {
            HashMap map = new HashMap(loggingEvent.getProperties());
            try {
                PropertyDescriptor[] propertyDescriptors = Introspector.getBeanInfo(message.getClass(), Object.class).getPropertyDescriptors();
                if (propertyDescriptors.length > 0) {
                    Object obj = message;
                    for (int i10 = 0; i10 < propertyDescriptors.length; i10++) {
                        try {
                            Object objInvoke = propertyDescriptors[i10].getReadMethod().invoke(message, null);
                            if ("message".equalsIgnoreCase(propertyDescriptors[i10].getName())) {
                                obj = objInvoke;
                            } else {
                                map.put(propertyDescriptors[i10].getName(), objInvoke);
                            }
                        } catch (Exception e10) {
                            LogLog.warn("Unable to evaluate property " + propertyDescriptors[i10].getName(), e10);
                        }
                    }
                    return new LoggingEvent(loggingEvent.getFQNOfLoggerClass(), loggingEvent.getLogger() != null ? loggingEvent.getLogger() : Logger.getLogger(loggingEvent.getLoggerName()), loggingEvent.getTimeStamp(), loggingEvent.getLevel(), obj, loggingEvent.getThreadName(), loggingEvent.getThrowableInformation(), loggingEvent.getNDC(), loggingEvent.getLocationInformation(), map);
                }
            } catch (Exception e11) {
                LogLog.warn("Unable to get property descriptors", e11);
            }
        }
        return loggingEvent;
    }
}