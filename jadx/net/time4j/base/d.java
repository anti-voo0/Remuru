package net.time4j.base;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLConnection;
import java.security.CodeSource;
import java.security.ProtectionDomain;
import java.util.ServiceLoader;

/* JADX INFO: compiled from: ResourceLoader.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f112622a = "net.time4j.base.ResourceLoader";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f112623b = "net.time4j.base.useClassloaderOnly";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f112624c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final d f112625d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final boolean f112626e;

    /* JADX INFO: compiled from: ResourceLoader.java */
    private static class a extends d {
        a() {
            if (d.f112624c) {
                throw new IllegalStateException("The module time4j-android is not active. Check your configuration.");
            }
        }

        @Override // net.time4j.base.d
        public InputStream e(URI uri, boolean z10) {
            if (uri != null && !d.f112626e) {
                try {
                    URL url = uri.toURL();
                    if (!z10) {
                        return url.openStream();
                    }
                    URLConnection uRLConnectionOpenConnection = url.openConnection();
                    uRLConnectionOpenConnection.setUseCaches(false);
                    uRLConnectionOpenConnection.connect();
                    return uRLConnectionOpenConnection.getInputStream();
                } catch (IOException e10) {
                    if (uri.toString().contains(".repository")) {
                        System.err.println("Warning: Loading of resource " + uri + " failed (" + e10.getMessage() + "). Consider setting the system property \"net.time4j.base.useClassloaderOnly\" for reducing overhead.");
                        e10.printStackTrace(System.err);
                    }
                }
            }
            return null;
        }

        @Override // net.time4j.base.d
        public URI f(String str, Class<?> cls, String str2) {
            String externalForm;
            try {
                try {
                    ProtectionDomain protectionDomain = cls.getProtectionDomain();
                    CodeSource codeSource = protectionDomain == null ? null : protectionDomain.getCodeSource();
                    if (codeSource != null) {
                        externalForm = codeSource.getLocation().toExternalForm();
                        try {
                            if (externalForm.endsWith(".jar")) {
                                externalForm = "jar:" + externalForm + "!/";
                            }
                            externalForm = externalForm + str2;
                            return new URI(externalForm);
                        } catch (URISyntaxException unused) {
                            System.err.println("Warning: malformed resource path = " + externalForm);
                            return null;
                        }
                    }
                } catch (URISyntaxException unused2) {
                    externalForm = null;
                }
            } catch (SecurityException unused3) {
            }
            return null;
        }

        @Override // net.time4j.base.d
        public <S> Iterable<S> g(Class<S> cls) {
            return ServiceLoader.load(cls, cls.getClassLoader());
        }
    }

    static {
        boolean zEqualsIgnoreCase = "Dalvik".equalsIgnoreCase(System.getProperty("java.vm.name"));
        f112624c = zEqualsIgnoreCase;
        f112626e = !zEqualsIgnoreCase && Boolean.getBoolean("net.time4j.base.useClassloaderOnly");
        String property = System.getProperty("net.time4j.base.ResourceLoader");
        if (property == null) {
            f112625d = new a();
            return;
        }
        try {
            f112625d = (d) Class.forName(property).newInstance();
        } catch (Exception e10) {
            throw new AssertionError("Wrong configuration of external resource loader: " + e10.getMessage());
        }
    }

    protected d() {
    }

    public static d c() {
        return f112625d;
    }

    public final InputStream d(Class<?> cls, String str, boolean z10) throws IOException {
        if (f112624c) {
            throw new FileNotFoundException(str);
        }
        URL resource = cls.getClassLoader().getResource(str);
        if (resource == null) {
            throw new FileNotFoundException(str);
        }
        if (!z10) {
            return resource.openStream();
        }
        URLConnection uRLConnectionOpenConnection = resource.openConnection();
        uRLConnectionOpenConnection.setUseCaches(false);
        uRLConnectionOpenConnection.connect();
        return uRLConnectionOpenConnection.getInputStream();
    }

    public abstract InputStream e(URI uri, boolean z10);

    public abstract URI f(String str, Class<?> cls, String str2);

    public abstract <S> Iterable<S> g(Class<S> cls);
}