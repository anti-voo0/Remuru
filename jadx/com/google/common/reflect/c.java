package com.google.common.reflect;

import com.google.common.base.j0;
import com.google.common.base.o0;
import com.google.common.base.p0;
import com.google.common.collect.k6;
import com.google.common.collect.m6;
import com.google.common.collect.mb;
import com.google.common.collect.r4;
import com.google.common.collect.y6;
import com.google.common.io.i0;
import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.charset.Charset;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.jar.Attributes;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.jar.Manifest;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: ClassPath.java */
/* JADX INFO: loaded from: classes4.dex */
@d
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y6<C0898c> f84681a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f84680d = ".class";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Logger f84678b = Logger.getLogger(c.class.getName());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final o0 f84679c = o0.j(" ").g();

    /* JADX INFO: compiled from: ClassPath.java */
    public static final class a extends C0898c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f84682d;

        a(File file, String resourceName, ClassLoader loader) {
            super(file, resourceName, loader);
            this.f84682d = c.e(resourceName);
        }

        public String g() {
            return this.f84682d;
        }

        public String h() {
            return l.b(this.f84682d);
        }

        public String i() {
            int iLastIndexOf = this.f84682d.lastIndexOf(36);
            if (iLastIndexOf != -1) {
                return com.google.common.base.e.m('0', '9').V(this.f84682d.substring(iLastIndexOf + 1));
            }
            String strB = l.b(this.f84682d);
            return strB.isEmpty() ? this.f84682d : this.f84682d.substring(strB.length() + 1);
        }

        public boolean j() {
            return this.f84682d.indexOf(36) == -1;
        }

        public Class<?> k() {
            try {
                return this.f84687c.loadClass(this.f84682d);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException(e10);
            }
        }

        @Override // com.google.common.reflect.c.C0898c
        public String toString() {
            return this.f84682d;
        }
    }

    /* JADX INFO: compiled from: ClassPath.java */
    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final File f84683a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ClassLoader f84684b;

        b(File home, ClassLoader classloader) {
            home.getClass();
            this.f84683a = home;
            classloader.getClass();
            this.f84684b = classloader;
        }

        private void b(File file, Set<File> scannedUris, y6.a<C0898c> builder) throws IOException {
            try {
                if (file.exists()) {
                    if (file.isDirectory()) {
                        c(file, builder);
                    } else {
                        e(file, scannedUris, builder);
                    }
                }
            } catch (SecurityException e10) {
                c.f84678b.warning("Cannot access " + file + ": " + e10);
            }
        }

        private void c(File directory, y6.a<C0898c> builder) throws IOException {
            HashSet hashSet = new HashSet();
            hashSet.add(directory.getCanonicalFile());
            d(directory, "", hashSet, builder);
        }

        private void d(File directory, String packagePrefix, Set<File> currentPath, y6.a<C0898c> builder) throws IOException {
            File[] fileArrListFiles = directory.listFiles();
            if (fileArrListFiles == null) {
                c.f84678b.warning("Cannot read directory " + directory);
                return;
            }
            for (File file : fileArrListFiles) {
                String name = file.getName();
                if (file.isDirectory()) {
                    File canonicalFile = file.getCanonicalFile();
                    if (currentPath.add(canonicalFile)) {
                        d(canonicalFile, androidx.camera.core.impl.utils.i.a(packagePrefix, name, "/"), currentPath, builder);
                        currentPath.remove(canonicalFile);
                    }
                } else {
                    String strA = androidx.camera.core.k.a(packagePrefix, name);
                    if (!strA.equals("META-INF/MANIFEST.MF")) {
                        builder.a(C0898c.e(file, strA, this.f84684b));
                    }
                }
            }
        }

        private void e(File file, Set<File> scannedUris, y6.a<C0898c> builder) throws IOException {
            try {
                JarFile jarFile = new JarFile(file);
                try {
                    mb it = c.h(file, jarFile.getManifest()).iterator();
                    while (it.hasNext()) {
                        File file2 = (File) it.next();
                        if (scannedUris.add(file2.getCanonicalFile())) {
                            b(file2, scannedUris, builder);
                        }
                    }
                    f(jarFile, builder);
                    jarFile.close();
                } catch (Throwable th) {
                    try {
                        jarFile.close();
                    } catch (IOException unused) {
                    }
                    throw th;
                }
            } catch (IOException unused2) {
            }
        }

        private void f(JarFile file, y6.a<C0898c> builder) {
            Enumeration<JarEntry> enumerationEntries = file.entries();
            while (enumerationEntries.hasMoreElements()) {
                JarEntry jarEntryNextElement = enumerationEntries.nextElement();
                if (!jarEntryNextElement.isDirectory() && !jarEntryNextElement.getName().equals("META-INF/MANIFEST.MF")) {
                    builder.a(C0898c.e(new File(file.getName()), jarEntryNextElement.getName(), this.f84684b));
                }
            }
        }

        public final File a() {
            return this.f84683a;
        }

        public boolean equals(@tb.a Object obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (this.f84683a.equals(bVar.f84683a) && this.f84684b.equals(bVar.f84684b)) {
                    return true;
                }
            }
            return false;
        }

        public y6<C0898c> g() throws IOException {
            return h(new HashSet());
        }

        public y6<C0898c> h(Set<File> scannedFiles) throws IOException {
            y6.a<C0898c> aVarS = y6.s();
            scannedFiles.add(this.f84683a);
            b(this.f84683a, scannedFiles, aVarS);
            return aVarS.l();
        }

        public int hashCode() {
            return this.f84683a.hashCode();
        }

        public String toString() {
            return this.f84683a.toString();
        }
    }

    /* JADX INFO: renamed from: com.google.common.reflect.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ClassPath.java */
    public static class C0898c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final File f84685a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f84686b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final ClassLoader f84687c;

        C0898c(File file, String resourceName, ClassLoader loader) {
            file.getClass();
            this.f84685a = file;
            resourceName.getClass();
            this.f84686b = resourceName;
            loader.getClass();
            this.f84687c = loader;
        }

        static C0898c e(File file, String resourceName, ClassLoader loader) {
            return resourceName.endsWith(".class") ? new a(file, resourceName, loader) : new C0898c(file, resourceName, loader);
        }

        public final com.google.common.io.f a() {
            return i0.a(f());
        }

        public final com.google.common.io.k b(Charset charset) {
            return i0.b(f(), charset);
        }

        final File c() {
            return this.f84685a;
        }

        public final String d() {
            return this.f84686b;
        }

        public boolean equals(@tb.a Object obj) {
            if (obj instanceof C0898c) {
                C0898c c0898c = (C0898c) obj;
                if (this.f84686b.equals(c0898c.f84686b) && this.f84687c == c0898c.f84687c) {
                    return true;
                }
            }
            return false;
        }

        public final URL f() {
            URL resource = this.f84687c.getResource(this.f84686b);
            if (resource != null) {
                return resource;
            }
            throw new NoSuchElementException(this.f84686b);
        }

        public int hashCode() {
            return this.f84686b.hashCode();
        }

        public String toString() {
            return this.f84686b;
        }
    }

    private c(y6<C0898c> resources) {
        this.f84681a = resources;
    }

    public static c b(ClassLoader classloader) throws IOException {
        y6<b> y6VarM = m(classloader);
        HashSet hashSet = new HashSet();
        mb it = y6VarM.iterator();
        while (it.hasNext()) {
            hashSet.add(((b) it.next()).f84683a);
        }
        y6.a aVar = new y6.a();
        mb it2 = y6VarM.iterator();
        while (it2.hasNext()) {
            aVar.i(((b) it2.next()).h(hashSet));
        }
        return new c(aVar.l());
    }

    private static k6<URL> d(ClassLoader classloader) {
        return classloader instanceof URLClassLoader ? k6.E(((URLClassLoader) classloader).getURLs()) : classloader.equals(ClassLoader.getSystemClassLoader()) ? n() : k6.I();
    }

    @com.google.common.annotations.e
    static String e(String filename) {
        return filename.substring(0, filename.length() - 6).replace('/', org.apache.commons.io.j.f116242a);
    }

    @com.google.common.annotations.e
    static m6<File, ClassLoader> f(ClassLoader classloader) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ClassLoader parent = classloader.getParent();
        if (parent != null) {
            linkedHashMap.putAll(f(parent));
        }
        mb it = d(classloader).iterator();
        while (it.hasNext()) {
            URL url = (URL) it.next();
            if (url.getProtocol().equals("file")) {
                File fileO = o(url);
                if (!linkedHashMap.containsKey(fileO)) {
                    linkedHashMap.put(fileO, classloader);
                }
            }
        }
        return m6.h(linkedHashMap);
    }

    @com.google.common.annotations.e
    static URL g(File jarFile, String path) throws MalformedURLException {
        return new URL(jarFile.toURI().toURL(), path);
    }

    @com.google.common.annotations.e
    static y6<File> h(File jarFile, @tb.a Manifest manifest) {
        if (manifest == null) {
            return y6.J();
        }
        y6.a aVarS = y6.s();
        String value = manifest.getMainAttributes().getValue(Attributes.Name.CLASS_PATH.toString());
        if (value != null) {
            for (String str : f84679c.n(value)) {
                try {
                    URL urlG = g(jarFile, str);
                    if (urlG.getProtocol().equals("file")) {
                        aVarS.a(o(urlG));
                    }
                } catch (MalformedURLException unused) {
                    f84678b.warning("Invalid Class-Path entry: " + str);
                }
            }
        }
        return aVarS.l();
    }

    static y6<b> m(ClassLoader classloader) {
        y6.a aVarS = y6.s();
        mb it = f(classloader).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            aVarS.a(new b((File) entry.getKey(), (ClassLoader) entry.getValue()));
        }
        return aVarS.l();
    }

    @com.google.common.annotations.e
    static k6<URL> n() {
        k6.a aVarS = k6.s();
        for (String str : o0.j(p0.PATH_SEPARATOR.c()).n(p0.JAVA_CLASS_PATH.c())) {
            try {
                try {
                    aVarS.j(new File(str).toURI().toURL());
                } catch (SecurityException unused) {
                    aVarS.j(new URL("file", (String) null, new File(str).getAbsolutePath()));
                }
            } catch (MalformedURLException e10) {
                f84678b.log(Level.WARNING, "malformed classpath entry: " + str, (Throwable) e10);
            }
        }
        return aVarS.l();
    }

    @com.google.common.annotations.e
    static File o(URL url) {
        j0.d(url.getProtocol().equals("file"));
        try {
            return new File(url.toURI());
        } catch (URISyntaxException unused) {
            return new File(url.getPath());
        }
    }

    public y6<a> c() {
        return r4.E(this.f84681a).w(a.class).c0();
    }

    public y6<C0898c> i() {
        return this.f84681a;
    }

    public y6<a> j() {
        return r4.E(this.f84681a).w(a.class).t(new com.google.common.reflect.b()).c0();
    }

    public y6<a> k(String packageName) {
        packageName.getClass();
        y6.a aVarS = y6.s();
        mb it = j().iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (aVar.h().equals(packageName)) {
                aVarS.a(aVar);
            }
        }
        return aVarS.l();
    }

    public y6<a> l(String packageName) {
        packageName.getClass();
        String strConcat = packageName.concat(".");
        y6.a aVarS = y6.s();
        mb it = j().iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (aVar.g().startsWith(strConcat)) {
                aVarS.a(aVar);
            }
        }
        return aVarS.l();
    }
}