package org.apache.log4j.helpers;

import androidx.camera.camera2.internal.compat.f0;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.util.Properties;
import org.apache.log4j.Level;
import org.apache.log4j.PropertyConfigurator;
import org.apache.log4j.spi.Configurator;
import org.apache.log4j.spi.LoggerRepository;

/* JADX INFO: loaded from: classes7.dex */
public class OptionConverter {
    static String DELIM_START = "${";
    static int DELIM_START_LEN = 2;
    static char DELIM_STOP = '}';
    static int DELIM_STOP_LEN = 1;

    private OptionConverter() {
    }

    public static String[] concatanateArrays(String[] strArr, String[] strArr2) {
        String[] strArr3 = new String[strArr.length + strArr2.length];
        System.arraycopy(strArr, 0, strArr3, 0, strArr.length);
        System.arraycopy(strArr2, 0, strArr3, strArr.length, strArr2.length);
        return strArr3;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0041 A[PHI: r3
      0x0041: PHI (r3v8 char) = (r3v5 char), (r3v6 char), (r3v7 char) binds: [B:21:0x003f, B:24:0x0045, B:27:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String convertSpecialChars(String str) {
        int length = str.length();
        StringBuffer stringBuffer = new StringBuffer(length);
        int i10 = 0;
        while (i10 < length) {
            int i11 = i10 + 1;
            char cCharAt = str.charAt(i10);
            if (cCharAt == '\\') {
                i10 += 2;
                cCharAt = str.charAt(i11);
                if (cCharAt == 'n') {
                    cCharAt = '\n';
                } else if (cCharAt == 'r') {
                    cCharAt = '\r';
                } else if (cCharAt == 't') {
                    cCharAt = '\t';
                } else if (cCharAt == 'f') {
                    cCharAt = '\f';
                } else {
                    char c10 = '\b';
                    if (cCharAt == '\b') {
                        cCharAt = c10;
                    } else {
                        c10 = '\"';
                        if (cCharAt != '\"') {
                            c10 = '\'';
                            if (cCharAt != '\'') {
                                if (cCharAt == '\\') {
                                    cCharAt = '\\';
                                }
                            }
                        }
                    }
                }
            } else {
                i10 = i11;
            }
            stringBuffer.append(cCharAt);
        }
        return stringBuffer.toString();
    }

    public static String findAndSubst(String str, Properties properties) {
        String property = properties.getProperty(str);
        if (property == null) {
            return null;
        }
        try {
            return substVars(property, properties);
        } catch (IllegalArgumentException e10) {
            LogLog.error("Bad option value [" + property + "].", e10);
            return property;
        }
    }

    public static String getSystemProperty(String str, String str2) {
        try {
            return System.getProperty(str, str2);
        } catch (Throwable unused) {
            LogLog.debug("Was not allowed to read system property \"" + str + "\".");
            return str2;
        }
    }

    public static Object instantiateByClassName(String str, Class cls, Object obj) {
        if (str != null) {
            try {
                Class<?> clsLoadClass = Loader.loadClass(str);
                if (cls.isAssignableFrom(clsLoadClass)) {
                    return clsLoadClass.newInstance();
                }
                LogLog.error("A \"" + str + "\" object is not assignable to a \"" + cls.getName() + "\" variable.");
                StringBuilder sb2 = new StringBuilder("The class \"");
                sb2.append(cls.getName());
                sb2.append("\" was loaded by ");
                LogLog.error(sb2.toString());
                LogLog.error("[" + cls.getClassLoader() + "] whereas object of type ");
                LogLog.error("\"" + clsLoadClass.getName() + "\" was loaded by [" + clsLoadClass.getClassLoader() + "].");
                return obj;
            } catch (ClassNotFoundException e10) {
                LogLog.error("Could not instantiate class [" + str + "].", e10);
            } catch (IllegalAccessException e11) {
                LogLog.error("Could not instantiate class [" + str + "].", e11);
            } catch (InstantiationException e12) {
                LogLog.error("Could not instantiate class [" + str + "].", e12);
            } catch (RuntimeException e13) {
                LogLog.error("Could not instantiate class [" + str + "].", e13);
            }
        }
        return obj;
    }

    public static Object instantiateByKey(Properties properties, String str, Class cls, Object obj) {
        String strFindAndSubst = findAndSubst(str, properties);
        if (strFindAndSubst != null) {
            return instantiateByClassName(strFindAndSubst.trim(), cls, obj);
        }
        LogLog.error("Could not find value for key " + str);
        return obj;
    }

    public static void selectAndConfigure(InputStream inputStream, String str, LoggerRepository loggerRepository) {
        Configurator propertyConfigurator;
        if (str != null) {
            LogLog.debug("Preferred configurator class: ".concat(str));
            propertyConfigurator = (Configurator) instantiateByClassName(str, Configurator.class, null);
            if (propertyConfigurator == null) {
                LogLog.error("Could not instantiate configurator [" + str + "].");
                return;
            }
        } else {
            propertyConfigurator = new PropertyConfigurator();
        }
        propertyConfigurator.doConfigure(inputStream, loggerRepository);
    }

    public static String substVars(String str, Properties properties) throws IllegalArgumentException {
        StringBuffer stringBuffer = new StringBuffer();
        int i10 = 0;
        while (true) {
            int iIndexOf = str.indexOf(DELIM_START, i10);
            if (iIndexOf == -1) {
                if (i10 == 0) {
                    return str;
                }
                stringBuffer.append(str.substring(i10, str.length()));
                return stringBuffer.toString();
            }
            stringBuffer.append(str.substring(i10, iIndexOf));
            int iIndexOf2 = str.indexOf(DELIM_STOP, iIndexOf);
            if (iIndexOf2 == -1) {
                throw new IllegalArgumentException(String.valueOf('\"') + str + "\" has no closing brace. Opening brace at position " + iIndexOf + '.');
            }
            String strSubstring = str.substring(iIndexOf + DELIM_START_LEN, iIndexOf2);
            String systemProperty = getSystemProperty(strSubstring, null);
            if (systemProperty == null && properties != null) {
                systemProperty = properties.getProperty(strSubstring);
            }
            if (systemProperty != null) {
                stringBuffer.append(substVars(systemProperty, properties));
            }
            i10 = iIndexOf2 + DELIM_STOP_LEN;
        }
    }

    public static boolean toBoolean(String str, boolean z10) {
        if (str != null) {
            String strTrim = str.trim();
            if ("true".equalsIgnoreCase(strTrim)) {
                return true;
            }
            if ("false".equalsIgnoreCase(strTrim)) {
                return false;
            }
        }
        return z10;
    }

    public static long toFileSize(String str, long j10) {
        long j11;
        if (str != null) {
            String upperCase = str.trim().toUpperCase();
            int iIndexOf = upperCase.indexOf("KB");
            if (iIndexOf != -1) {
                upperCase = upperCase.substring(0, iIndexOf);
                j11 = 1024;
            } else {
                int iIndexOf2 = upperCase.indexOf("MB");
                if (iIndexOf2 != -1) {
                    upperCase = upperCase.substring(0, iIndexOf2);
                    j11 = 1048576;
                } else {
                    int iIndexOf3 = upperCase.indexOf("GB");
                    if (iIndexOf3 != -1) {
                        upperCase = upperCase.substring(0, iIndexOf3);
                        j11 = 1073741824;
                    } else {
                        j11 = 1;
                    }
                }
            }
            if (upperCase != null) {
                try {
                    return Long.valueOf(upperCase).longValue() * j11;
                } catch (NumberFormatException e10) {
                    LogLog.error("[" + upperCase + "] is not in proper int form.");
                    LogLog.error("[" + str + "] not in expected format.", e10);
                }
            }
        }
        return j10;
    }

    public static int toInt(String str, int i10) {
        if (str != null) {
            String strTrim = str.trim();
            try {
                return Integer.valueOf(strTrim).intValue();
            } catch (NumberFormatException e10) {
                LogLog.error("[" + strTrim + "] is not in proper int form.");
                e10.printStackTrace();
            }
        }
        return i10;
    }

    public static Level toLevel(String str, Level level) {
        if (str != null) {
            String strTrim = str.trim();
            int iIndexOf = strTrim.indexOf(35);
            if (iIndexOf == -1) {
                if ("NULL".equalsIgnoreCase(strTrim)) {
                    return null;
                }
                return Level.toLevel(strTrim, level);
            }
            String strSubstring = strTrim.substring(iIndexOf + 1);
            String strSubstring2 = strTrim.substring(0, iIndexOf);
            if ("NULL".equalsIgnoreCase(strSubstring2)) {
                return null;
            }
            LogLog.debug("toLevel:class=[" + strSubstring + "]:pri=[" + strSubstring2 + "]");
            try {
                return (Level) Loader.loadClass(strSubstring).getMethod("toLevel", String.class, Level.class).invoke(null, strSubstring2, level);
            } catch (ClassCastException e10) {
                LogLog.warn("class [" + strSubstring + "] is not a subclass of org.apache.log4j.Level", e10);
            } catch (ClassNotFoundException unused) {
                LogLog.warn("custom level class [" + strSubstring + "] not found.");
            } catch (IllegalAccessException e11) {
                LogLog.warn("class [" + strSubstring + "] cannot be instantiated due to access restrictions", e11);
            } catch (NoSuchMethodException e12) {
                LogLog.warn("custom level class [" + strSubstring + "] does not have a class function toLevel(String, Level)", e12);
            } catch (RuntimeException e13) {
                LogLog.warn(f0.a("class [", strSubstring, "], level [", strSubstring2, "] conversion failed."), e13);
            } catch (InvocationTargetException e14) {
                if ((e14.getTargetException() instanceof InterruptedException) || (e14.getTargetException() instanceof InterruptedIOException)) {
                    Thread.currentThread().interrupt();
                }
                LogLog.warn("custom level class [" + strSubstring + "] could not be instantiated", e14);
            }
        }
        return level;
    }

    public static void selectAndConfigure(URL url, String str, LoggerRepository loggerRepository) {
        Configurator propertyConfigurator;
        String file = url.getFile();
        if (str == null && file != null && file.endsWith(".xml")) {
            str = "org.apache.log4j.xml.DOMConfigurator";
        }
        if (str != null) {
            LogLog.debug("Preferred configurator class: ".concat(str));
            propertyConfigurator = (Configurator) instantiateByClassName(str, Configurator.class, null);
            if (propertyConfigurator == null) {
                LogLog.error("Could not instantiate configurator [" + str + "].");
                return;
            }
        } else {
            propertyConfigurator = new PropertyConfigurator();
        }
        propertyConfigurator.doConfigure(url, loggerRepository);
    }
}