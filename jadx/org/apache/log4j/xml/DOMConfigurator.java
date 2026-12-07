package org.apache.log4j.xml;

import android.support.v4.media.c;
import androidx.appcompat.view.g;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.Reader;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.net.URLConnection;
import java.util.Hashtable;
import java.util.Properties;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.FactoryConfigurationError;
import org.apache.log4j.Appender;
import org.apache.log4j.Layout;
import org.apache.log4j.Level;
import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;
import org.apache.log4j.config.PropertySetter;
import org.apache.log4j.helpers.Loader;
import org.apache.log4j.helpers.LogLog;
import org.apache.log4j.helpers.OptionConverter;
import org.apache.log4j.or.RendererMap;
import org.apache.log4j.spi.AppenderAttachable;
import org.apache.log4j.spi.Configurator;
import org.apache.log4j.spi.ErrorHandler;
import org.apache.log4j.spi.Filter;
import org.apache.log4j.spi.LoggerFactory;
import org.apache.log4j.spi.LoggerRepository;
import org.apache.log4j.spi.RendererSupport;
import org.apache.log4j.spi.ThrowableRenderer;
import org.apache.log4j.spi.ThrowableRendererSupport;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

/* JADX INFO: loaded from: classes7.dex */
public class DOMConfigurator implements Configurator {
    Properties props;
    LoggerRepository repository;
    static final String REF_ATTR = "ref";
    static final String ERROR_HANDLER_TAG = "errorHandler";
    static final String RENDERED_CLASS_ATTR = "renderedClass";
    static final String RENDERER_TAG = "renderer";
    static final String LOGGER_FACTORY_TAG = "loggerFactory";
    static final String PARAM_TAG = "param";
    static final String ROOT_REF = "root-ref";
    static final String ADDITIVITY_ATTR = "additivity";
    static final String APPENDER_REF_TAG = "appender-ref";
    static final String CATEGORY = "category";
    static final String THRESHOLD_ATTR = "threshold";
    static final String FILTER_TAG = "filter";
    static final String PRIORITY_TAG = "priority";
    static final String ROOT_TAG = "root";
    static final String CATEGORY_FACTORY_TAG = "categoryFactory";
    private static final String THROWABLE_RENDERER_TAG = "throwableRenderer";
    static final String APPENDER_TAG = "appender";
    static final String LEVEL_TAG = "level";
    static final String LOGGER_REF = "logger-ref";
    static final String CLASS_ATTR = "class";
    static final String CONFIGURATION_TAG = "log4j:configuration";
    static final String dbfKey = "javax.xml.parsers.DocumentBuilderFactory";
    static final String VALUE_ATTR = "value";
    static final String CONFIG_DEBUG_ATTR = "configDebug";
    static final String EMPTY_STR = "";
    static final String NAME_ATTR = "name";
    static final String INTERNAL_DEBUG_ATTR = "debug";
    static final String RENDERING_CLASS_ATTR = "renderingClass";
    private static final String RESET_ATTR = "reset";
    static final String LOGGER = "logger";
    static final String OLD_CONFIGURATION_TAG = "configuration";
    static final String LAYOUT_TAG = "layout";
    static final Class[] ONE_STRING_PARAM = {String.class};
    protected LoggerFactory catFactory = null;
    Hashtable appenderBag = new Hashtable();

    private interface ParseAction {
        Document parse(DocumentBuilder documentBuilder) throws SAXException, IOException;
    }

    public static void configure(Element element) {
        new DOMConfigurator().doConfigure(element, LogManager.getLoggerRepository());
    }

    public static void configureAndWatch(String str) {
        configureAndWatch(str, 60000L);
    }

    public static Object parseElement(Element element, Properties properties, Class cls) throws Exception {
        Object objInstantiateByClassName = OptionConverter.instantiateByClassName(subst(element.getAttribute("class"), properties), cls, null);
        if (objInstantiateByClassName == null) {
            return null;
        }
        PropertySetter propertySetter = new PropertySetter(objInstantiateByClassName);
        NodeList childNodes = element.getChildNodes();
        int length = childNodes.getLength();
        for (int i10 = 0; i10 < length; i10++) {
            Node nodeItem = childNodes.item(i10);
            if (nodeItem.getNodeType() == 1) {
                Element element2 = (Element) nodeItem;
                if (element2.getTagName().equals("param")) {
                    setParameter(element2, propertySetter, properties);
                } else {
                    parseUnrecognizedElement(objInstantiateByClassName, element2, properties);
                }
            }
        }
        return objInstantiateByClassName;
    }

    private static void parseUnrecognizedElement(Object obj, Element element, Properties properties) throws Exception {
        if (obj instanceof UnrecognizedElementHandler ? ((UnrecognizedElementHandler) obj).parseUnrecognizedElement(element, properties) : false) {
            return;
        }
        LogLog.warn("Unrecognized element " + element.getNodeName());
    }

    private static void quietParseUnrecognizedElement(Object obj, Element element, Properties properties) {
        try {
            parseUnrecognizedElement(obj, element, properties);
        } catch (Exception e10) {
            if ((e10 instanceof InterruptedException) || (e10 instanceof InterruptedIOException)) {
                Thread.currentThread().interrupt();
            }
            LogLog.error("Error in extension content: ", e10);
        }
    }

    public void doConfigure(final String str, LoggerRepository loggerRepository) {
        doConfigure(new ParseAction() { // from class: org.apache.log4j.xml.DOMConfigurator.1
            @Override // org.apache.log4j.xml.DOMConfigurator.ParseAction
            public Document parse(DocumentBuilder documentBuilder) throws SAXException, IOException {
                return documentBuilder.parse(new File(str));
            }

            public String toString() {
                return c.a(new StringBuilder("file ["), str, "]");
            }
        }, loggerRepository);
    }

    protected Appender findAppenderByName(Document document, String str) {
        Element element;
        Appender appender = (Appender) this.appenderBag.get(str);
        if (appender != null) {
            return appender;
        }
        NodeList elementsByTagName = document.getElementsByTagName("appender");
        int i10 = 0;
        while (true) {
            if (i10 >= elementsByTagName.getLength()) {
                element = null;
                break;
            }
            Node nodeItem = elementsByTagName.item(i10);
            if (str.equals(nodeItem.getAttributes().getNamedItem("name").getNodeValue())) {
                element = (Element) nodeItem;
                break;
            }
            i10++;
        }
        if (element != null) {
            Appender appender2 = parseAppender(element);
            if (appender2 != null) {
                this.appenderBag.put(str, appender2);
            }
            return appender2;
        }
        LogLog.error("No appender named [" + str + "] could be found.");
        return null;
    }

    protected Appender findAppenderByReference(Element element) {
        return findAppenderByName(element.getOwnerDocument(), subst(element.getAttribute("ref")));
    }

    protected void parse(Element element) {
        ThrowableRenderer throwableRenderer;
        String tagName = element.getTagName();
        if (!tagName.equals("log4j:configuration")) {
            if (!tagName.equals("configuration")) {
                LogLog.error("DOM element is - not a <log4j:configuration> element.");
                return;
            } else {
                LogLog.warn("The <configuration> element has been deprecated.");
                LogLog.warn("Use the <log4j:configuration> element instead.");
            }
        }
        String strSubst = subst(element.getAttribute("debug"));
        LogLog.debug("debug attribute= \"" + strSubst + "\".");
        if (strSubst.equals("") || strSubst.equals("null")) {
            LogLog.debug("Ignoring debug attribute.");
        } else {
            LogLog.setInternalDebugging(OptionConverter.toBoolean(strSubst, true));
        }
        String strSubst2 = subst(element.getAttribute("reset"));
        LogLog.debug("reset attribute= \"" + strSubst2 + "\".");
        if (!"".equals(strSubst2) && OptionConverter.toBoolean(strSubst2, false)) {
            this.repository.resetConfiguration();
        }
        String strSubst3 = subst(element.getAttribute("configDebug"));
        if (!strSubst3.equals("") && !strSubst3.equals("null")) {
            LogLog.warn("The \"configDebug\" attribute is deprecated.");
            LogLog.warn("Use the \"debug\" attribute instead.");
            LogLog.setInternalDebugging(OptionConverter.toBoolean(strSubst3, true));
        }
        String strSubst4 = subst(element.getAttribute("threshold"));
        LogLog.debug("Threshold =\"" + strSubst4 + "\".");
        if (!"".equals(strSubst4) && !"null".equals(strSubst4)) {
            this.repository.setThreshold(strSubst4);
        }
        NodeList childNodes = element.getChildNodes();
        int length = childNodes.getLength();
        for (int i10 = 0; i10 < length; i10++) {
            Node nodeItem = childNodes.item(i10);
            if (nodeItem.getNodeType() == 1) {
                Element element2 = (Element) nodeItem;
                String tagName2 = element2.getTagName();
                if (tagName2.equals("categoryFactory") || tagName2.equals("loggerFactory")) {
                    parseCategoryFactory(element2);
                }
            }
        }
        for (int i11 = 0; i11 < length; i11++) {
            Node nodeItem2 = childNodes.item(i11);
            if (nodeItem2.getNodeType() == 1) {
                Element element3 = (Element) nodeItem2;
                String tagName3 = element3.getTagName();
                if (tagName3.equals("category") || tagName3.equals("logger")) {
                    parseCategory(element3);
                } else if (tagName3.equals("root")) {
                    parseRoot(element3);
                } else if (tagName3.equals("renderer")) {
                    parseRenderer(element3);
                } else if (tagName3.equals("throwableRenderer")) {
                    if ((this.repository instanceof ThrowableRendererSupport) && (throwableRenderer = parseThrowableRenderer(element3)) != null) {
                        ((ThrowableRendererSupport) this.repository).setThrowableRenderer(throwableRenderer);
                    }
                } else if (!tagName3.equals("appender") && !tagName3.equals("categoryFactory") && !tagName3.equals("loggerFactory")) {
                    quietParseUnrecognizedElement(this.repository, element3, this.props);
                }
            }
        }
    }

    protected Appender parseAppender(Element element) {
        String strSubst = subst(element.getAttribute("class"));
        LogLog.debug("Class name: [" + strSubst + ']');
        try {
            Object objNewInstance = Loader.loadClass(strSubst).newInstance();
            Appender appender = (Appender) objNewInstance;
            PropertySetter propertySetter = new PropertySetter(appender);
            appender.setName(subst(element.getAttribute("name")));
            NodeList childNodes = element.getChildNodes();
            int length = childNodes.getLength();
            for (int i10 = 0; i10 < length; i10++) {
                Node nodeItem = childNodes.item(i10);
                if (nodeItem.getNodeType() == 1) {
                    Element element2 = (Element) nodeItem;
                    if (element2.getTagName().equals("param")) {
                        setParameter(element2, propertySetter);
                    } else if (element2.getTagName().equals("layout")) {
                        appender.setLayout(parseLayout(element2));
                    } else if (element2.getTagName().equals("filter")) {
                        parseFilters(element2, appender);
                    } else if (element2.getTagName().equals("errorHandler")) {
                        parseErrorHandler(element2, appender);
                    } else if (element2.getTagName().equals("appender-ref")) {
                        String strSubst2 = subst(element2.getAttribute("ref"));
                        if (appender instanceof AppenderAttachable) {
                            LogLog.debug("Attaching appender named [" + strSubst2 + "] to appender named [" + appender.getName() + "].");
                            ((AppenderAttachable) appender).addAppender(findAppenderByReference(element2));
                        } else {
                            LogLog.error("Requesting attachment of appender named [" + strSubst2 + "] to appender named [" + appender.getName() + "] which does not implement org.apache.log4j.spi.AppenderAttachable.");
                        }
                    } else {
                        parseUnrecognizedElement(objNewInstance, element2, this.props);
                    }
                }
            }
            propertySetter.activate();
            return appender;
        } catch (Exception e10) {
            if ((e10 instanceof InterruptedException) || (e10 instanceof InterruptedIOException)) {
                Thread.currentThread().interrupt();
            }
            LogLog.error("Could not create an Appender. Reported error follows.", e10);
            return null;
        }
    }

    protected void parseCategory(Element element) {
        Logger logger;
        String strSubst = subst(element.getAttribute("name"));
        String strSubst2 = subst(element.getAttribute("class"));
        if ("".equals(strSubst2)) {
            LogLog.debug("Retreiving an instance of org.apache.log4j.Logger.");
            LoggerFactory loggerFactory = this.catFactory;
            logger = loggerFactory == null ? this.repository.getLogger(strSubst) : this.repository.getLogger(strSubst, loggerFactory);
        } else {
            LogLog.debug("Desired logger sub-class: [" + strSubst2 + ']');
            try {
                logger = (Logger) Loader.loadClass(strSubst2).getMethod("getLogger", ONE_STRING_PARAM).invoke(null, strSubst);
            } catch (InvocationTargetException e10) {
                if ((e10.getTargetException() instanceof InterruptedException) || (e10.getTargetException() instanceof InterruptedIOException)) {
                    Thread.currentThread().interrupt();
                }
                LogLog.error("Could not retrieve category [" + strSubst + "]. Reported error follows.", e10);
                return;
            } catch (Exception e11) {
                LogLog.error("Could not retrieve category [" + strSubst + "]. Reported error follows.", e11);
                return;
            }
        }
        synchronized (logger) {
            boolean z10 = OptionConverter.toBoolean(subst(element.getAttribute("additivity")), true);
            LogLog.debug("Setting [" + logger.getName() + "] additivity to [" + z10 + "].");
            logger.setAdditivity(z10);
            parseChildrenOfLoggerElement(element, logger, false);
        }
    }

    protected void parseCategoryFactory(Element element) {
        String strSubst = subst(element.getAttribute("class"));
        if ("".equals(strSubst)) {
            LogLog.error("Category Factory tag class attribute not found.");
            LogLog.debug("No Category Factory configured.");
            return;
        }
        LogLog.debug("Desired category factory: [" + strSubst + ']');
        Object objInstantiateByClassName = OptionConverter.instantiateByClassName(strSubst, LoggerFactory.class, null);
        if (objInstantiateByClassName instanceof LoggerFactory) {
            this.catFactory = (LoggerFactory) objInstantiateByClassName;
        } else {
            LogLog.error("Category Factory class " + strSubst + " does not implement org.apache.log4j.LoggerFactory");
        }
        PropertySetter propertySetter = new PropertySetter(objInstantiateByClassName);
        NodeList childNodes = element.getChildNodes();
        int length = childNodes.getLength();
        for (int i10 = 0; i10 < length; i10++) {
            Node nodeItem = childNodes.item(i10);
            if (nodeItem.getNodeType() == 1) {
                Element element2 = (Element) nodeItem;
                if (element2.getTagName().equals("param")) {
                    setParameter(element2, propertySetter);
                } else {
                    quietParseUnrecognizedElement(objInstantiateByClassName, element2, this.props);
                }
            }
        }
    }

    protected void parseChildrenOfLoggerElement(Element element, Logger logger, boolean z10) {
        PropertySetter propertySetter = new PropertySetter(logger);
        logger.removeAllAppenders();
        NodeList childNodes = element.getChildNodes();
        int length = childNodes.getLength();
        for (int i10 = 0; i10 < length; i10++) {
            Node nodeItem = childNodes.item(i10);
            if (nodeItem.getNodeType() == 1) {
                Element element2 = (Element) nodeItem;
                String tagName = element2.getTagName();
                if (tagName.equals("appender-ref")) {
                    Appender appenderFindAppenderByReference = findAppenderByReference(element2);
                    String strSubst = subst(element2.getAttribute("ref"));
                    if (appenderFindAppenderByReference != null) {
                        StringBuilder sbA = g.a("Adding appender named [", strSubst, "] to category [");
                        sbA.append(logger.getName());
                        sbA.append("].");
                        LogLog.debug(sbA.toString());
                    } else {
                        LogLog.debug("Appender named [" + strSubst + "] not found.");
                    }
                    logger.addAppender(appenderFindAppenderByReference);
                } else if (tagName.equals("level")) {
                    parseLevel(element2, logger, z10);
                } else if (tagName.equals("priority")) {
                    parseLevel(element2, logger, z10);
                } else if (tagName.equals("param")) {
                    setParameter(element2, propertySetter);
                } else {
                    quietParseUnrecognizedElement(logger, element2, this.props);
                }
            }
        }
        propertySetter.activate();
    }

    protected void parseErrorHandler(Element element, Appender appender) {
        ErrorHandler errorHandler = (ErrorHandler) OptionConverter.instantiateByClassName(subst(element.getAttribute("class")), ErrorHandler.class, null);
        if (errorHandler != null) {
            errorHandler.setAppender(appender);
            PropertySetter propertySetter = new PropertySetter(errorHandler);
            NodeList childNodes = element.getChildNodes();
            int length = childNodes.getLength();
            for (int i10 = 0; i10 < length; i10++) {
                Node nodeItem = childNodes.item(i10);
                if (nodeItem.getNodeType() == 1) {
                    Element element2 = (Element) nodeItem;
                    String tagName = element2.getTagName();
                    if (tagName.equals("param")) {
                        setParameter(element2, propertySetter);
                    } else if (tagName.equals("appender-ref")) {
                        errorHandler.setBackupAppender(findAppenderByReference(element2));
                    } else if (tagName.equals("logger-ref")) {
                        String attribute = element2.getAttribute("ref");
                        LoggerFactory loggerFactory = this.catFactory;
                        errorHandler.setLogger(loggerFactory == null ? this.repository.getLogger(attribute) : this.repository.getLogger(attribute, loggerFactory));
                    } else if (tagName.equals("root-ref")) {
                        errorHandler.setLogger(this.repository.getRootLogger());
                    } else {
                        quietParseUnrecognizedElement(errorHandler, element2, this.props);
                    }
                }
            }
            propertySetter.activate();
            appender.setErrorHandler(errorHandler);
        }
    }

    protected void parseFilters(Element element, Appender appender) {
        Filter filter = (Filter) OptionConverter.instantiateByClassName(subst(element.getAttribute("class")), Filter.class, null);
        if (filter != null) {
            PropertySetter propertySetter = new PropertySetter(filter);
            NodeList childNodes = element.getChildNodes();
            int length = childNodes.getLength();
            for (int i10 = 0; i10 < length; i10++) {
                Node nodeItem = childNodes.item(i10);
                if (nodeItem.getNodeType() == 1) {
                    Element element2 = (Element) nodeItem;
                    if (element2.getTagName().equals("param")) {
                        setParameter(element2, propertySetter);
                    } else {
                        quietParseUnrecognizedElement(filter, element2, this.props);
                    }
                }
            }
            propertySetter.activate();
            LogLog.debug("Adding filter of type [" + filter.getClass() + "] to appender named [" + appender.getName() + "].");
            appender.addFilter(filter);
        }
    }

    protected Layout parseLayout(Element element) {
        String strSubst = subst(element.getAttribute("class"));
        LogLog.debug("Parsing layout of class: \"" + strSubst + "\"");
        try {
            Object objNewInstance = Loader.loadClass(strSubst).newInstance();
            Layout layout = (Layout) objNewInstance;
            PropertySetter propertySetter = new PropertySetter(layout);
            NodeList childNodes = element.getChildNodes();
            int length = childNodes.getLength();
            for (int i10 = 0; i10 < length; i10++) {
                Node nodeItem = childNodes.item(i10);
                if (nodeItem.getNodeType() == 1) {
                    Element element2 = (Element) nodeItem;
                    if (element2.getTagName().equals("param")) {
                        setParameter(element2, propertySetter);
                    } else {
                        parseUnrecognizedElement(objNewInstance, element2, this.props);
                    }
                }
            }
            propertySetter.activate();
            return layout;
        } catch (Exception e10) {
            if ((e10 instanceof InterruptedException) || (e10 instanceof InterruptedIOException)) {
                Thread.currentThread().interrupt();
            }
            LogLog.error("Could not create the Layout. Reported error follows.", e10);
            return null;
        }
    }

    protected void parseLevel(Element element, Logger logger, boolean z10) {
        String name = logger.getName();
        if (z10) {
            name = "root";
        }
        String strSubst = subst(element.getAttribute("value"));
        LogLog.debug("Level value for " + name + " is  [" + strSubst + "].");
        if (!"inherited".equalsIgnoreCase(strSubst) && !"null".equalsIgnoreCase(strSubst)) {
            String strSubst2 = subst(element.getAttribute("class"));
            if ("".equals(strSubst2)) {
                logger.setLevel(OptionConverter.toLevel(strSubst, Level.DEBUG));
            } else {
                LogLog.debug("Desired Level sub-class: [" + strSubst2 + ']');
                try {
                    logger.setLevel((Level) Loader.loadClass(strSubst2).getMethod("toLevel", ONE_STRING_PARAM).invoke(null, strSubst));
                } catch (Exception e10) {
                    if ((e10 instanceof InterruptedException) || (e10 instanceof InterruptedIOException)) {
                        Thread.currentThread().interrupt();
                    }
                    LogLog.error("Could not create level [" + strSubst + "]. Reported error follows.", e10);
                    return;
                }
            }
        } else if (z10) {
            LogLog.error("Root level cannot be inherited. Ignoring directive.");
        } else {
            logger.setLevel(null);
        }
        LogLog.debug(String.valueOf(name) + " level set to " + logger.getLevel());
    }

    protected void parseRenderer(Element element) {
        String strSubst = subst(element.getAttribute("renderingClass"));
        String strSubst2 = subst(element.getAttribute("renderedClass"));
        LoggerRepository loggerRepository = this.repository;
        if (loggerRepository instanceof RendererSupport) {
            RendererMap.addRenderer((RendererSupport) loggerRepository, strSubst2, strSubst);
        }
    }

    protected void parseRoot(Element element) {
        Logger rootLogger = this.repository.getRootLogger();
        synchronized (rootLogger) {
            parseChildrenOfLoggerElement(element, rootLogger, true);
        }
    }

    protected ThrowableRenderer parseThrowableRenderer(Element element) {
        String strSubst = subst(element.getAttribute("class"));
        LogLog.debug("Parsing throwableRenderer of class: \"" + strSubst + "\"");
        try {
            Object objNewInstance = Loader.loadClass(strSubst).newInstance();
            ThrowableRenderer throwableRenderer = (ThrowableRenderer) objNewInstance;
            PropertySetter propertySetter = new PropertySetter(throwableRenderer);
            NodeList childNodes = element.getChildNodes();
            int length = childNodes.getLength();
            for (int i10 = 0; i10 < length; i10++) {
                Node nodeItem = childNodes.item(i10);
                if (nodeItem.getNodeType() == 1) {
                    Element element2 = (Element) nodeItem;
                    if (element2.getTagName().equals("param")) {
                        setParameter(element2, propertySetter);
                    } else {
                        parseUnrecognizedElement(objNewInstance, element2, this.props);
                    }
                }
            }
            propertySetter.activate();
            return throwableRenderer;
        } catch (Exception e10) {
            if ((e10 instanceof InterruptedException) || (e10 instanceof InterruptedIOException)) {
                Thread.currentThread().interrupt();
            }
            LogLog.error("Could not create the ThrowableRenderer. Reported error follows.", e10);
            return null;
        }
    }

    protected void setParameter(Element element, PropertySetter propertySetter) {
        propertySetter.setProperty(subst(element.getAttribute("name")), subst(OptionConverter.convertSpecialChars(element.getAttribute("value"))));
    }

    protected String subst(String str) {
        return subst(str, this.props);
    }

    public static void configureAndWatch(String str, long j10) {
        XMLWatchdog xMLWatchdog = new XMLWatchdog(str);
        xMLWatchdog.setDelay(j10);
        xMLWatchdog.start();
    }

    public static String subst(String str, Properties properties) {
        try {
            return OptionConverter.substVars(str, properties);
        } catch (IllegalArgumentException e10) {
            LogLog.warn("Could not perform variable substitution.", e10);
            return str;
        }
    }

    public static void configure(String str) throws FactoryConfigurationError {
        new DOMConfigurator().doConfigure(str, LogManager.getLoggerRepository());
    }

    @Override // org.apache.log4j.spi.Configurator
    public void doConfigure(final URL url, LoggerRepository loggerRepository) {
        doConfigure(new ParseAction() { // from class: org.apache.log4j.xml.DOMConfigurator.2
            @Override // org.apache.log4j.xml.DOMConfigurator.ParseAction
            public Document parse(DocumentBuilder documentBuilder) throws SAXException, IOException {
                URLConnection uRLConnectionOpenConnection = url.openConnection();
                uRLConnectionOpenConnection.setUseCaches(false);
                InputStream inputStream = uRLConnectionOpenConnection.getInputStream();
                try {
                    InputSource inputSource = new InputSource(inputStream);
                    inputSource.setSystemId(url.toString());
                    return documentBuilder.parse(inputSource);
                } finally {
                    inputStream.close();
                }
            }

            public String toString() {
                return "url [" + url.toString() + "]";
            }
        }, loggerRepository);
    }

    public static void setParameter(Element element, PropertySetter propertySetter, Properties properties) {
        propertySetter.setProperty(subst(element.getAttribute("name"), properties), subst(OptionConverter.convertSpecialChars(element.getAttribute("value")), properties));
    }

    @Override // org.apache.log4j.spi.Configurator
    public void doConfigure(final InputStream inputStream, LoggerRepository loggerRepository) throws FactoryConfigurationError {
        doConfigure(new ParseAction() { // from class: org.apache.log4j.xml.DOMConfigurator.3
            @Override // org.apache.log4j.xml.DOMConfigurator.ParseAction
            public Document parse(DocumentBuilder documentBuilder) throws SAXException, IOException {
                InputSource inputSource = new InputSource(inputStream);
                inputSource.setSystemId("dummy://log4j.dtd");
                return documentBuilder.parse(inputSource);
            }

            public String toString() {
                return "input stream [" + inputStream.toString() + "]";
            }
        }, loggerRepository);
    }

    public static void configure(URL url) throws FactoryConfigurationError {
        new DOMConfigurator().doConfigure(url, LogManager.getLoggerRepository());
    }

    public void doConfigure(final Reader reader, LoggerRepository loggerRepository) throws FactoryConfigurationError {
        doConfigure(new ParseAction() { // from class: org.apache.log4j.xml.DOMConfigurator.4
            @Override // org.apache.log4j.xml.DOMConfigurator.ParseAction
            public Document parse(DocumentBuilder documentBuilder) throws SAXException, IOException {
                InputSource inputSource = new InputSource(reader);
                inputSource.setSystemId("dummy://log4j.dtd");
                return documentBuilder.parse(inputSource);
            }

            public String toString() {
                return "reader [" + reader.toString() + "]";
            }
        }, loggerRepository);
    }

    protected void doConfigure(final InputSource inputSource, LoggerRepository loggerRepository) throws FactoryConfigurationError {
        if (inputSource.getSystemId() == null) {
            inputSource.setSystemId("dummy://log4j.dtd");
        }
        doConfigure(new ParseAction() { // from class: org.apache.log4j.xml.DOMConfigurator.5
            @Override // org.apache.log4j.xml.DOMConfigurator.ParseAction
            public Document parse(DocumentBuilder documentBuilder) throws SAXException, IOException {
                return documentBuilder.parse(inputSource);
            }

            public String toString() {
                return "input source [" + inputSource.toString() + "]";
            }
        }, loggerRepository);
    }

    private final void doConfigure(ParseAction parseAction, LoggerRepository loggerRepository) throws FactoryConfigurationError {
        this.repository = loggerRepository;
        try {
            LogLog.debug("System property is :" + OptionConverter.getSystemProperty("javax.xml.parsers.DocumentBuilderFactory", null));
            DocumentBuilderFactory documentBuilderFactoryNewInstance = DocumentBuilderFactory.newInstance();
            LogLog.debug("Standard DocumentBuilderFactory search succeded.");
            LogLog.debug("DocumentBuilderFactory is: ".concat(documentBuilderFactoryNewInstance.getClass().getName()));
            try {
                documentBuilderFactoryNewInstance.setValidating(true);
                DocumentBuilder documentBuilderNewDocumentBuilder = documentBuilderFactoryNewInstance.newDocumentBuilder();
                documentBuilderNewDocumentBuilder.setErrorHandler(new SAXErrorHandler());
                documentBuilderNewDocumentBuilder.setEntityResolver(new Log4jEntityResolver());
                parse(parseAction.parse(documentBuilderNewDocumentBuilder).getDocumentElement());
            } catch (Exception e10) {
                if ((e10 instanceof InterruptedException) || (e10 instanceof InterruptedIOException)) {
                    Thread.currentThread().interrupt();
                }
                LogLog.error("Could not parse " + parseAction.toString() + ".", e10);
            }
        } catch (FactoryConfigurationError e11) {
            LogLog.debug("Could not instantiate a DocumentBuilderFactory.", e11.getException());
            throw e11;
        }
    }

    public void doConfigure(Element element, LoggerRepository loggerRepository) {
        this.repository = loggerRepository;
        parse(element);
    }
}