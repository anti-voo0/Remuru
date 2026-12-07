package org.apache.log4j;

import android.support.v4.media.d;
import androidx.appcompat.view.g;
import androidx.camera.camera2.internal.q2;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.URL;
import java.net.URLConnection;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Map;
import java.util.Properties;
import java.util.StringTokenizer;
import java.util.Vector;
import org.apache.log4j.config.PropertySetter;
import org.apache.log4j.helpers.LogLog;
import org.apache.log4j.helpers.OptionConverter;
import org.apache.log4j.or.RendererMap;
import org.apache.log4j.spi.Configurator;
import org.apache.log4j.spi.ErrorHandler;
import org.apache.log4j.spi.Filter;
import org.apache.log4j.spi.LoggerFactory;
import org.apache.log4j.spi.LoggerRepository;
import org.apache.log4j.spi.OptionHandler;
import org.apache.log4j.spi.RendererSupport;
import org.apache.log4j.spi.ThrowableRenderer;
import org.apache.log4j.spi.ThrowableRendererSupport;

/* JADX INFO: loaded from: classes7.dex */
public class PropertyConfigurator implements Configurator {
    private LoggerRepository repository;
    public static final String LOGGER_FACTORY_KEY = "log4j.loggerFactory";
    private static final String RESET_KEY = "log4j.reset";
    private static final String THROWABLE_RENDERER_PREFIX = "log4j.throwableRenderer";
    static final String ROOT_LOGGER_PREFIX = "log4j.rootLogger";
    static final String CATEGORY_PREFIX = "log4j.category.";
    static final String LOGGER_PREFIX = "log4j.logger.";
    private static final String LOGGER_REF = "logger-ref";
    static final String FACTORY_PREFIX = "log4j.factory";
    static final String RENDERER_PREFIX = "log4j.renderer.";
    private static final String ROOT_REF = "root-ref";
    private static final String APPENDER_REF_TAG = "appender-ref";
    private static final String INTERNAL_ROOT_NAME = "root";
    static final String APPENDER_PREFIX = "log4j.appender.";
    static final String ADDITIVITY_PREFIX = "log4j.additivity.";
    static final String ROOT_CATEGORY_PREFIX = "log4j.rootCategory";
    static final String THRESHOLD_PREFIX = "log4j.threshold";
    protected Hashtable registry = new Hashtable(11);
    protected LoggerFactory loggerFactory = new DefaultCategoryFactory();

    public static void configure(String str) {
        new PropertyConfigurator().doConfigure(str, LogManager.getLoggerRepository());
    }

    public static void configureAndWatch(String str) {
        configureAndWatch(str, 60000L);
    }

    private void parseErrorHandler(ErrorHandler errorHandler, String str, Properties properties, LoggerRepository loggerRepository) {
        Appender appender;
        if (OptionConverter.toBoolean(OptionConverter.findAndSubst(String.valueOf(str).concat("root-ref"), properties), false)) {
            errorHandler.setLogger(loggerRepository.getRootLogger());
        }
        String strFindAndSubst = OptionConverter.findAndSubst(String.valueOf(str).concat("logger-ref"), properties);
        if (strFindAndSubst != null) {
            LoggerFactory loggerFactory = this.loggerFactory;
            errorHandler.setLogger(loggerFactory == null ? loggerRepository.getLogger(strFindAndSubst) : loggerRepository.getLogger(strFindAndSubst, loggerFactory));
        }
        String strFindAndSubst2 = OptionConverter.findAndSubst(String.valueOf(str).concat("appender-ref"), properties);
        if (strFindAndSubst2 == null || (appender = parseAppender(properties, strFindAndSubst2)) == null) {
            return;
        }
        errorHandler.setBackupAppender(appender);
    }

    protected void configureLoggerFactory(Properties properties) {
        String strFindAndSubst = OptionConverter.findAndSubst("log4j.loggerFactory", properties);
        if (strFindAndSubst != null) {
            LogLog.debug("Setting category factory to [" + strFindAndSubst + "].");
            LoggerFactory loggerFactory = (LoggerFactory) OptionConverter.instantiateByClassName(strFindAndSubst, LoggerFactory.class, this.loggerFactory);
            this.loggerFactory = loggerFactory;
            PropertySetter.setProperties(loggerFactory, properties, "log4j.factory.");
        }
    }

    void configureRootCategory(Properties properties, LoggerRepository loggerRepository) {
        String str = "log4j.rootLogger";
        String strFindAndSubst = OptionConverter.findAndSubst("log4j.rootLogger", properties);
        if (strFindAndSubst == null) {
            strFindAndSubst = OptionConverter.findAndSubst("log4j.rootCategory", properties);
            str = "log4j.rootCategory";
        }
        String str2 = str;
        String str3 = strFindAndSubst;
        if (str3 == null) {
            LogLog.debug("Could not find root logger information. Is this OK?");
            return;
        }
        Logger rootLogger = loggerRepository.getRootLogger();
        synchronized (rootLogger) {
            parseCategory(properties, rootLogger, str2, "root", str3);
        }
    }

    public void doConfigure(String str, LoggerRepository loggerRepository) {
        FileInputStream fileInputStream;
        Properties properties = new Properties();
        FileInputStream fileInputStream2 = null;
        try {
            try {
                fileInputStream = new FileInputStream(str);
            } catch (Exception e10) {
                e = e10;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            properties.load(fileInputStream);
            fileInputStream.close();
            try {
                fileInputStream.close();
            } catch (InterruptedIOException unused) {
                Thread.currentThread().interrupt();
            } catch (Throwable unused2) {
            }
            doConfigure(properties, loggerRepository);
        } catch (Exception e11) {
            e = e11;
            fileInputStream2 = fileInputStream;
            if ((e instanceof InterruptedIOException) || (e instanceof InterruptedException)) {
                Thread.currentThread().interrupt();
            }
            LogLog.error("Could not read configuration file [" + str + "].", e);
            LogLog.error("Ignoring configuration file [" + str + "].");
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                } catch (InterruptedIOException unused3) {
                    Thread.currentThread().interrupt();
                } catch (Throwable unused4) {
                }
            }
        } catch (Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                } catch (InterruptedIOException unused5) {
                    Thread.currentThread().interrupt();
                } catch (Throwable unused6) {
                }
            }
            throw th;
        }
    }

    void parseAdditivityForLogger(Properties properties, Logger logger, String str) {
        String strFindAndSubst = OptionConverter.findAndSubst("log4j.additivity." + str, properties);
        LogLog.debug("Handling log4j.additivity." + str + "=[" + strFindAndSubst + "]");
        if (strFindAndSubst == null || strFindAndSubst.equals("")) {
            return;
        }
        boolean z10 = OptionConverter.toBoolean(strFindAndSubst, true);
        LogLog.debug("Setting additivity for \"" + str + "\" to " + z10);
        logger.setAdditivity(z10);
    }

    Appender parseAppender(Properties properties, String str) {
        ErrorHandler errorHandler;
        int i10;
        Layout layout;
        Appender appenderRegistryGet = registryGet(str);
        if (appenderRegistryGet != null) {
            LogLog.debug("Appender \"" + str + "\" was already parsed.");
            return appenderRegistryGet;
        }
        String strA = q2.a("log4j.appender.", str);
        String strConcat = String.valueOf(strA).concat(".layout");
        Appender appender = (Appender) OptionConverter.instantiateByKey(properties, strA, Appender.class, null);
        if (appender == null) {
            LogLog.error("Could not instantiate appender named \"" + str + "\".");
            return null;
        }
        appender.setName(str);
        if (appender instanceof OptionHandler) {
            if (appender.requiresLayout() && (layout = (Layout) OptionConverter.instantiateByKey(properties, strConcat, Layout.class, null)) != null) {
                appender.setLayout(layout);
                LogLog.debug("Parsing layout options for \"" + str + "\".");
                PropertySetter.setProperties(layout, properties, String.valueOf(strConcat).concat("."));
                LogLog.debug("End of parsing for \"" + str + "\".");
            }
            String strConcat2 = String.valueOf(strA).concat(".errorhandler");
            if (OptionConverter.findAndSubst(strConcat2, properties) != null && (errorHandler = (ErrorHandler) OptionConverter.instantiateByKey(properties, strConcat2, ErrorHandler.class, null)) != null) {
                appender.setErrorHandler(errorHandler);
                LogLog.debug("Parsing errorhandler options for \"" + str + "\".");
                parseErrorHandler(errorHandler, strConcat2, properties, this.repository);
                Properties properties2 = new Properties();
                String[] strArr = {String.valueOf(strConcat2).concat(".root-ref"), String.valueOf(strConcat2).concat(".logger-ref"), String.valueOf(strConcat2).concat(".appender-ref")};
                for (Map.Entry entry : properties.entrySet()) {
                    int i11 = 0;
                    while (true) {
                        i10 = 3;
                        if (i11 >= 3) {
                            break;
                        }
                        if (strArr[i11].equals(entry.getKey())) {
                            i10 = 3;
                            break;
                        }
                        i11++;
                    }
                    if (i11 == i10) {
                        properties2.put(entry.getKey(), entry.getValue());
                    }
                }
                PropertySetter.setProperties(errorHandler, properties2, String.valueOf(strConcat2).concat("."));
                LogLog.debug("End of errorhandler parsing for \"" + str + "\".");
            }
            PropertySetter.setProperties(appender, properties, String.valueOf(strA).concat("."));
            LogLog.debug("Parsed \"" + str + "\" options.");
        }
        parseAppenderFilters(properties, str, appender);
        registryPut(appender);
        return appender;
    }

    void parseAppenderFilters(Properties properties, String str, Appender appender) {
        String strSubstring;
        String strSubstring2;
        String strA = d.a("log4j.appender.", str, ".filter.");
        int length = strA.length();
        Hashtable hashtable = new Hashtable();
        Enumeration enumerationKeys = properties.keys();
        String str2 = "";
        while (enumerationKeys.hasMoreElements()) {
            String str3 = (String) enumerationKeys.nextElement();
            if (str3.startsWith(strA)) {
                int iIndexOf = str3.indexOf(46, length);
                if (iIndexOf != -1) {
                    strSubstring2 = str3.substring(0, iIndexOf);
                    strSubstring = str3.substring(iIndexOf + 1);
                } else {
                    strSubstring = str2;
                    strSubstring2 = str3;
                }
                Vector vector = (Vector) hashtable.get(strSubstring2);
                if (vector == null) {
                    vector = new Vector();
                    hashtable.put(strSubstring2, vector);
                }
                if (iIndexOf != -1) {
                    vector.add(new NameValue(strSubstring, OptionConverter.findAndSubst(str3, properties)));
                }
                str2 = strSubstring;
            }
        }
        SortedKeyEnumeration sortedKeyEnumeration = new SortedKeyEnumeration(hashtable);
        while (sortedKeyEnumeration.hasMoreElements()) {
            String str4 = (String) sortedKeyEnumeration.nextElement();
            String property = properties.getProperty(str4);
            if (property != null) {
                StringBuilder sbA = g.a("Filter key: [", str4, "] class: [");
                sbA.append(properties.getProperty(str4));
                sbA.append("] props: ");
                sbA.append(hashtable.get(str4));
                LogLog.debug(sbA.toString());
                Filter filter = (Filter) OptionConverter.instantiateByClassName(property, Filter.class, null);
                if (filter != null) {
                    PropertySetter propertySetter = new PropertySetter(filter);
                    Enumeration enumerationElements = ((Vector) hashtable.get(str4)).elements();
                    while (enumerationElements.hasMoreElements()) {
                        NameValue nameValue = (NameValue) enumerationElements.nextElement();
                        propertySetter.setProperty(nameValue.key, nameValue.value);
                    }
                    propertySetter.activate();
                    LogLog.debug("Adding filter of type [" + filter.getClass() + "] to appender named [" + appender.getName() + "].");
                    appender.addFilter(filter);
                }
            } else {
                LogLog.warn("Missing class definition for filter: [" + str4 + "]");
            }
        }
    }

    void parseCategory(Properties properties, Logger logger, String str, String str2, String str3) {
        LogLog.debug("Parsing for [" + str2 + "] with value=[" + str3 + "].");
        StringTokenizer stringTokenizer = new StringTokenizer(str3, ",");
        if (!str3.startsWith(",") && !str3.equals("")) {
            if (!stringTokenizer.hasMoreTokens()) {
                return;
            }
            String strNextToken = stringTokenizer.nextToken();
            LogLog.debug("Level token is [" + strNextToken + "].");
            if (!"inherited".equalsIgnoreCase(strNextToken) && !"null".equalsIgnoreCase(strNextToken)) {
                logger.setLevel(OptionConverter.toLevel(strNextToken, Level.DEBUG));
            } else if (str2.equals("root")) {
                LogLog.warn("The root logger cannot be set to null.");
            } else {
                logger.setLevel(null);
            }
            StringBuilder sbA = g.a("Category ", str2, " set to ");
            sbA.append(logger.getLevel());
            LogLog.debug(sbA.toString());
        }
        logger.removeAllAppenders();
        while (stringTokenizer.hasMoreTokens()) {
            String strTrim = stringTokenizer.nextToken().trim();
            if (strTrim != null && !strTrim.equals(",")) {
                LogLog.debug("Parsing appender named \"" + strTrim + "\".");
                Appender appender = parseAppender(properties, strTrim);
                if (appender != null) {
                    logger.addAppender(appender);
                }
            }
        }
    }

    protected void parseCatsAndRenderers(Properties properties, LoggerRepository loggerRepository) {
        Properties properties2;
        Enumeration<?> enumerationPropertyNames = properties.propertyNames();
        while (enumerationPropertyNames.hasMoreElements()) {
            String str = (String) enumerationPropertyNames.nextElement();
            String strSubstring = null;
            if (str.startsWith("log4j.category.") || str.startsWith("log4j.logger.")) {
                if (str.startsWith("log4j.category.")) {
                    strSubstring = str.substring(15);
                } else if (str.startsWith("log4j.logger.")) {
                    strSubstring = str.substring(13);
                }
                String str2 = strSubstring;
                String strFindAndSubst = OptionConverter.findAndSubst(str, properties);
                Logger logger = loggerRepository.getLogger(str2, this.loggerFactory);
                synchronized (logger) {
                    properties2 = properties;
                    parseCategory(properties2, logger, str, str2, strFindAndSubst);
                    parseAdditivityForLogger(properties2, logger, str2);
                }
                properties = properties2;
            } else if (str.startsWith("log4j.renderer.")) {
                String strSubstring2 = str.substring(15);
                String strFindAndSubst2 = OptionConverter.findAndSubst(str, properties);
                if (loggerRepository instanceof RendererSupport) {
                    RendererMap.addRenderer((RendererSupport) loggerRepository, strSubstring2, strFindAndSubst2);
                }
            } else if (str.equals("log4j.throwableRenderer") && (loggerRepository instanceof ThrowableRendererSupport)) {
                ThrowableRenderer throwableRenderer = (ThrowableRenderer) OptionConverter.instantiateByKey(properties, "log4j.throwableRenderer", ThrowableRenderer.class, null);
                if (throwableRenderer == null) {
                    LogLog.error("Could not instantiate throwableRenderer.");
                } else {
                    new PropertySetter(throwableRenderer).setProperties(properties, "log4j.throwableRenderer.");
                    ((ThrowableRendererSupport) loggerRepository).setThrowableRenderer(throwableRenderer);
                }
            }
        }
    }

    Appender registryGet(String str) {
        return (Appender) this.registry.get(str);
    }

    void registryPut(Appender appender) {
        this.registry.put(appender.getName(), appender);
    }

    public static void configureAndWatch(String str, long j10) {
        PropertyWatchdog propertyWatchdog = new PropertyWatchdog(str);
        propertyWatchdog.setDelay(j10);
        propertyWatchdog.start();
    }

    public static void configure(URL url) {
        new PropertyConfigurator().doConfigure(url, LogManager.getLoggerRepository());
    }

    public static void configure(InputStream inputStream) {
        new PropertyConfigurator().doConfigure(inputStream, LogManager.getLoggerRepository());
    }

    public static void configure(Properties properties) {
        new PropertyConfigurator().doConfigure(properties, LogManager.getLoggerRepository());
    }

    public void doConfigure(Properties properties, LoggerRepository loggerRepository) {
        this.repository = loggerRepository;
        String property = properties.getProperty("log4j.debug");
        if (property == null && (property = properties.getProperty("log4j.configDebug")) != null) {
            LogLog.warn("[log4j.configDebug] is deprecated. Use [log4j.debug] instead.");
        }
        if (property != null) {
            LogLog.setInternalDebugging(OptionConverter.toBoolean(property, true));
        }
        String property2 = properties.getProperty("log4j.reset");
        if (property2 != null && OptionConverter.toBoolean(property2, false)) {
            loggerRepository.resetConfiguration();
        }
        String strFindAndSubst = OptionConverter.findAndSubst("log4j.threshold", properties);
        if (strFindAndSubst != null) {
            loggerRepository.setThreshold(OptionConverter.toLevel(strFindAndSubst, Level.ALL));
            LogLog.debug("Hierarchy threshold set to [" + loggerRepository.getThreshold() + "].");
        }
        configureRootCategory(properties, loggerRepository);
        configureLoggerFactory(properties);
        parseCatsAndRenderers(properties, loggerRepository);
        LogLog.debug("Finished configuring.");
        this.registry.clear();
    }

    @Override // org.apache.log4j.spi.Configurator
    public void doConfigure(InputStream inputStream, LoggerRepository loggerRepository) {
        Properties properties = new Properties();
        try {
            properties.load(inputStream);
            doConfigure(properties, loggerRepository);
        } catch (IOException e10) {
            if (e10 instanceof InterruptedIOException) {
                Thread.currentThread().interrupt();
            }
            LogLog.error("Could not read configuration file from InputStream [" + inputStream + "].", e10);
            LogLog.error("Ignoring configuration InputStream [" + inputStream + "].");
        }
    }

    @Override // org.apache.log4j.spi.Configurator
    public void doConfigure(URL url, LoggerRepository loggerRepository) {
        Properties properties = new Properties();
        LogLog.debug("Reading configuration from URL " + url);
        InputStream inputStream = null;
        try {
            try {
                URLConnection uRLConnectionOpenConnection = url.openConnection();
                uRLConnectionOpenConnection.setUseCaches(false);
                inputStream = uRLConnectionOpenConnection.getInputStream();
                properties.load(inputStream);
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (InterruptedIOException unused) {
                        Thread.currentThread().interrupt();
                    } catch (IOException | RuntimeException unused2) {
                    }
                }
                doConfigure(properties, loggerRepository);
            } catch (Exception e10) {
                if ((e10 instanceof InterruptedIOException) || (e10 instanceof InterruptedException)) {
                    Thread.currentThread().interrupt();
                }
                LogLog.error("Could not read configuration file from URL [" + url + "].", e10);
                LogLog.error("Ignoring configuration file [" + url + "].");
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (InterruptedIOException unused3) {
                        Thread.currentThread().interrupt();
                    } catch (IOException | RuntimeException unused4) {
                    }
                }
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (InterruptedIOException unused5) {
                    Thread.currentThread().interrupt();
                } catch (IOException | RuntimeException unused6) {
                }
            }
            throw th;
        }
    }
}