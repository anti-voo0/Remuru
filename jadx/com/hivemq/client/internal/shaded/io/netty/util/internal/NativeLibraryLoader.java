package com.hivemq.client.internal.shaded.io.netty.util.internal;

import android.support.v4.media.d;
import androidx.appcompat.view.g;
import androidx.camera.camera2.internal.q2;
import androidx.camera.core.k;
import com.hivemq.client.internal.shaded.io.netty.util.CharsetUtil;
import com.hivemq.client.internal.shaded.io.netty.util.internal.logging.InternalLogger;
import com.hivemq.client.internal.shaded.io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.attribute.PosixFilePermission;
import java.security.AccessController;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;
import org.apache.commons.io.j;

/* JADX INFO: loaded from: classes5.dex */
public final class NativeLibraryLoader {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final boolean DELETE_NATIVE_LIB_AFTER_LOADING;
    private static final boolean DETECT_NATIVE_LIBRARY_DUPLICATES;
    private static final String NATIVE_RESOURCE_HOME = "META-INF/native/";
    private static final boolean TRY_TO_PATCH_SHADED_ID;
    private static final byte[] UNIQUE_ID_BYTES;
    private static final File WORKDIR;
    private static final InternalLogger logger;

    private static final class NoexecVolumeDetector {
        private NoexecVolumeDetector() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        @SuppressJava6Requirement(reason = "Usage guarded by java version check")
        public static boolean canExecuteExecutable(File file) throws IOException {
            if (PlatformDependent.javaVersion() < 7 || file.canExecute()) {
                return true;
            }
            Set<PosixFilePermission> posixFilePermissions = Files.getPosixFilePermissions(file.toPath(), new LinkOption[0]);
            EnumSet enumSetOf = EnumSet.of(PosixFilePermission.OWNER_EXECUTE, PosixFilePermission.GROUP_EXECUTE, PosixFilePermission.OTHERS_EXECUTE);
            if (posixFilePermissions.containsAll(enumSetOf)) {
                return false;
            }
            EnumSet enumSetCopyOf = EnumSet.copyOf((Collection) posixFilePermissions);
            enumSetCopyOf.addAll(enumSetOf);
            Files.setPosixFilePermissions(file.toPath(), enumSetCopyOf);
            return file.canExecute();
        }
    }

    static {
        InternalLogger internalLoggerFactory = InternalLoggerFactory.getInstance((Class<?>) NativeLibraryLoader.class);
        logger = internalLoggerFactory;
        UNIQUE_ID_BYTES = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".getBytes(CharsetUtil.US_ASCII);
        String str = SystemPropertyUtil.get("com.hivemq.client.internal.shaded.io.netty.native.workdir");
        if (str != null) {
            File file = new File(str);
            file.mkdirs();
            try {
                file = file.getAbsoluteFile();
            } catch (Exception unused) {
            }
            WORKDIR = file;
            logger.debug("-Dio.netty.native.workdir: " + file);
        } else {
            File fileTmpdir = PlatformDependent.tmpdir();
            WORKDIR = fileTmpdir;
            internalLoggerFactory.debug("-Dio.netty.native.workdir: " + fileTmpdir + " (io.netty.tmpdir)");
        }
        boolean z10 = SystemPropertyUtil.getBoolean("com.hivemq.client.internal.shaded.io.netty.native.deleteLibAfterLoading", true);
        DELETE_NATIVE_LIB_AFTER_LOADING = z10;
        InternalLogger internalLogger = logger;
        internalLogger.debug("-Dio.netty.native.deleteLibAfterLoading: {}", Boolean.valueOf(z10));
        boolean z11 = SystemPropertyUtil.getBoolean("com.hivemq.client.internal.shaded.io.netty.native.tryPatchShadedId", true);
        TRY_TO_PATCH_SHADED_ID = z11;
        internalLogger.debug("-Dio.netty.native.tryPatchShadedId: {}", Boolean.valueOf(z11));
        boolean z12 = SystemPropertyUtil.getBoolean("com.hivemq.client.internal.shaded.io.netty.native.detectNativeLibraryDuplicates", true);
        DETECT_NATIVE_LIBRARY_DUPLICATES = z12;
        internalLogger.debug("-Dio.netty.native.detectNativeLibraryDuplicates: {}", Boolean.valueOf(z12));
    }

    private NativeLibraryLoader() {
    }

    private static String calculateMangledPackagePrefix() {
        String name = NativeLibraryLoader.class.getName();
        String strReplace = "io!netty!util!internal!NativeLibraryLoader".replace('!', j.f116242a);
        if (name.endsWith(strReplace)) {
            return name.substring(0, name.length() - strReplace.length()).replace("_", "_1").replace(j.f116242a, '_');
        }
        throw new UnsatisfiedLinkError(String.format("Could not find prefix added to %s to get %s. When shading, only adding a package prefix is supported", strReplace, name));
    }

    private static byte[] classToByteArray(Class<?> cls) throws ClassNotFoundException {
        String name = cls.getName();
        int iLastIndexOf = name.lastIndexOf(46);
        if (iLastIndexOf > 0) {
            name = name.substring(iLastIndexOf + 1);
        }
        URL resource = cls.getResource(name + ".class");
        if (resource == null) {
            throw new ClassNotFoundException(cls.getName());
        }
        byte[] bArr = new byte[1024];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(4096);
        InputStream inputStreamOpenStream = null;
        try {
            try {
                inputStreamOpenStream = resource.openStream();
            } catch (IOException e10) {
                throw new ClassNotFoundException(cls.getName(), e10);
            }
        } catch (Throwable th) {
            closeQuietly(inputStreamOpenStream);
            closeQuietly(byteArrayOutputStream);
            throw th;
        }
        while (true) {
            int i10 = inputStreamOpenStream.read(bArr);
            if (i10 == -1) {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                closeQuietly(inputStreamOpenStream);
                closeQuietly(byteArrayOutputStream);
                return byteArray;
            }
            byteArrayOutputStream.write(bArr, 0, i10);
            closeQuietly(inputStreamOpenStream);
            closeQuietly(byteArrayOutputStream);
            throw th;
        }
    }

    private static void closeQuietly(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    private static byte[] digest(MessageDigest messageDigest, URL url) throws Throwable {
        InputStream inputStreamOpenStream;
        byte[] bArr;
        InputStream inputStream = null;
        try {
            inputStreamOpenStream = url.openStream();
            try {
                try {
                    bArr = new byte[8192];
                } catch (IOException e10) {
                    e = e10;
                    logger.debug("Can't read resource.", (Throwable) e);
                    closeQuietly(inputStreamOpenStream);
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                inputStream = inputStreamOpenStream;
            }
        } catch (IOException e11) {
            e = e11;
            inputStreamOpenStream = null;
        } catch (Throwable th2) {
            th = th2;
        }
        while (true) {
            int i10 = inputStreamOpenStream.read(bArr);
            if (i10 == -1) {
                byte[] bArrDigest = messageDigest.digest();
                closeQuietly(inputStreamOpenStream);
                return bArrDigest;
            }
            messageDigest.update(bArr, 0, i10);
            th = th;
            inputStream = inputStreamOpenStream;
            closeQuietly(inputStream);
            throw th;
        }
    }

    private static byte[] generateUniqueId(int i10) {
        byte[] bArr = new byte[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            byte[] bArr2 = UNIQUE_ID_BYTES;
            bArr[i11] = bArr2[PlatformDependent.threadLocalRandom().nextInt(bArr2.length)];
        }
        return bArr;
    }

    private static URL getResource(String str, ClassLoader classLoader) throws Throwable {
        try {
            ArrayList list = Collections.list(classLoader == null ? ClassLoader.getSystemResources(str) : classLoader.getResources(str));
            int size = list.size();
            if (size == 0) {
                return null;
            }
            if (size == 1) {
                return (URL) list.get(0);
            }
            if (!DETECT_NATIVE_LIBRARY_DUPLICATES) {
                logger.warn("Multiple resources found for '" + str + "' with different content: " + list + ". Please fix your dependency graph.");
                return (URL) list.get(0);
            }
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                URL url = (URL) list.get(0);
                byte[] bArrDigest = digest(messageDigest, url);
                if (bArrDigest != null) {
                    for (int i10 = 1; i10 < size; i10++) {
                        byte[] bArrDigest2 = digest(messageDigest, (URL) list.get(i10));
                        if (bArrDigest2 != null && Arrays.equals(bArrDigest, bArrDigest2)) {
                        }
                    }
                    return url;
                }
            } catch (NoSuchAlgorithmException e10) {
                logger.debug("Don't support SHA-256, can't check if resources have same content.", (Throwable) e10);
            }
            throw new IllegalStateException("Multiple resources found for '" + str + "' with different content: " + list);
        } catch (IOException e11) {
            throw new RuntimeException(q2.a("An error occurred while getting the resources for ", str), e11);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x00b5 A[EDGE_INSN: B:107:0x00b5->B:42:0x00b5 BREAK  A[LOOP:0: B:33:0x00a1->B:35:0x00a7], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a7 A[Catch: all -> 0x00ab, Exception -> 0x00af, UnsatisfiedLinkError -> 0x00b2, LOOP:0: B:33:0x00a1->B:35:0x00a7, LOOP_END, TryCatch #10 {Exception -> 0x00af, UnsatisfiedLinkError -> 0x00b2, all -> 0x00ab, blocks: (B:32:0x009f, B:33:0x00a1, B:35:0x00a7, B:42:0x00b5, B:44:0x00be, B:45:0x00c1), top: B:103:0x009f }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00be A[Catch: all -> 0x00ab, Exception -> 0x00af, UnsatisfiedLinkError -> 0x00b2, TryCatch #10 {Exception -> 0x00af, UnsatisfiedLinkError -> 0x00b2, all -> 0x00ab, blocks: (B:32:0x009f, B:33:0x00a1, B:35:0x00a7, B:42:0x00b5, B:44:0x00be, B:45:0x00c1), top: B:103:0x009f }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0114 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void load(String str, ClassLoader classLoader) {
        File fileCreateTempFile;
        FileOutputStream fileOutputStream;
        InputStream inputStreamOpenStream;
        String str2;
        byte[] bArr;
        int i10;
        String strCalculateMangledPackagePrefix = calculateMangledPackagePrefix();
        String strA = k.a(strCalculateMangledPackagePrefix, str);
        ArrayList arrayList = new ArrayList();
        try {
            loadLibrary(classLoader, strA, false);
        } catch (Throwable th) {
            arrayList.add(th);
            String strMapLibraryName = System.mapLibraryName(strA);
            String strA2 = q2.a("META-INF/native/", strMapLibraryName);
            URL resource = getResource(strA2, classLoader);
            InputStream inputStream = null;
            inputStream = null;
            inputStream = null;
            inputStream = null;
            File file = null;
            if (resource != null) {
                int iLastIndexOf = strMapLibraryName.lastIndexOf(46);
                fileCreateTempFile = PlatformDependent.createTempFile(strMapLibraryName.substring(0, iLastIndexOf), strMapLibraryName.substring(iLastIndexOf), WORKDIR);
                inputStreamOpenStream = resource.openStream();
                fileOutputStream = new FileOutputStream(fileCreateTempFile);
                bArr = new byte[8192];
                while (true) {
                    i10 = inputStreamOpenStream.read(bArr);
                    if (i10 > 0) {
                    }
                }
                fileOutputStream.flush();
                if (shouldShadedLibraryIdBePatched(strCalculateMangledPackagePrefix)) {
                }
                closeQuietly(fileOutputStream);
                loadLibrary(classLoader, fileCreateTempFile.getPath(), true);
                closeQuietly(inputStreamOpenStream);
                closeQuietly(null);
                if (DELETE_NATIVE_LIB_AFTER_LOADING) {
                }
                fileCreateTempFile.deleteOnExit();
                return;
            }
            try {
                if (!PlatformDependent.isOsx()) {
                    FileNotFoundException fileNotFoundException = new FileNotFoundException(strA2);
                    ThrowableUtil.addSuppressedAndClear(fileNotFoundException, arrayList);
                    throw fileNotFoundException;
                }
                if (strA2.endsWith(".jnilib")) {
                    str2 = "META-INF/native/lib" + strA + ".dynlib";
                } else {
                    str2 = "META-INF/native/lib" + strA + ".jnilib";
                }
                resource = getResource(str2, classLoader);
                if (resource == null) {
                    FileNotFoundException fileNotFoundException2 = new FileNotFoundException(str2);
                    ThrowableUtil.addSuppressedAndClear(fileNotFoundException2, arrayList);
                    throw fileNotFoundException2;
                }
                int iLastIndexOf2 = strMapLibraryName.lastIndexOf(46);
                fileCreateTempFile = PlatformDependent.createTempFile(strMapLibraryName.substring(0, iLastIndexOf2), strMapLibraryName.substring(iLastIndexOf2), WORKDIR);
                try {
                    inputStreamOpenStream = resource.openStream();
                    try {
                        fileOutputStream = new FileOutputStream(fileCreateTempFile);
                        try {
                            bArr = new byte[8192];
                            while (true) {
                                i10 = inputStreamOpenStream.read(bArr);
                                if (i10 > 0) {
                                    break;
                                } else {
                                    fileOutputStream.write(bArr, 0, i10);
                                }
                            }
                            fileOutputStream.flush();
                            if (shouldShadedLibraryIdBePatched(strCalculateMangledPackagePrefix)) {
                                tryPatchShadedLibraryIdAndSign(fileCreateTempFile, str);
                            }
                            closeQuietly(fileOutputStream);
                            loadLibrary(classLoader, fileCreateTempFile.getPath(), true);
                            closeQuietly(inputStreamOpenStream);
                            closeQuietly(null);
                            if (DELETE_NATIVE_LIB_AFTER_LOADING || !fileCreateTempFile.delete()) {
                                fileCreateTempFile.deleteOnExit();
                                return;
                            }
                            return;
                        } catch (Exception e10) {
                            e = e10;
                            inputStream = inputStreamOpenStream;
                            try {
                                UnsatisfiedLinkError unsatisfiedLinkError = new UnsatisfiedLinkError("could not load a native library: " + strA);
                                unsatisfiedLinkError.initCause(e);
                                ThrowableUtil.addSuppressedAndClear(unsatisfiedLinkError, arrayList);
                                throw unsatisfiedLinkError;
                            } catch (Throwable th2) {
                                th = th2;
                                closeQuietly(inputStream);
                                closeQuietly(fileOutputStream);
                                if (fileCreateTempFile != null) {
                                    fileCreateTempFile.deleteOnExit();
                                }
                                throw th;
                            }
                        } catch (UnsatisfiedLinkError e11) {
                            e = e11;
                            file = fileCreateTempFile;
                            try {
                                if (file != null) {
                                }
                                ThrowableUtil.addSuppressedAndClear(e, arrayList);
                                throw e;
                            } catch (Throwable th3) {
                                th = th3;
                                fileCreateTempFile = file;
                                inputStream = inputStreamOpenStream;
                                closeQuietly(inputStream);
                                closeQuietly(fileOutputStream);
                                if (fileCreateTempFile != null && (!DELETE_NATIVE_LIB_AFTER_LOADING || !fileCreateTempFile.delete())) {
                                    fileCreateTempFile.deleteOnExit();
                                }
                                throw th;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            inputStream = inputStreamOpenStream;
                            closeQuietly(inputStream);
                            closeQuietly(fileOutputStream);
                            if (fileCreateTempFile != null) {
                            }
                            throw th;
                        }
                    } catch (Exception e12) {
                        e = e12;
                        fileOutputStream = null;
                    } catch (UnsatisfiedLinkError e13) {
                        e = e13;
                        fileOutputStream = null;
                    } catch (Throwable th5) {
                        th = th5;
                        fileOutputStream = null;
                    }
                } catch (Exception e14) {
                    e = e14;
                    fileOutputStream = null;
                } catch (UnsatisfiedLinkError e15) {
                    e = e15;
                    inputStreamOpenStream = null;
                    fileOutputStream = null;
                } catch (Throwable th6) {
                    th = th6;
                    fileOutputStream = null;
                    closeQuietly(inputStream);
                    closeQuietly(fileOutputStream);
                    if (fileCreateTempFile != null) {
                    }
                    throw th;
                }
            } catch (Exception e16) {
                e = e16;
                fileCreateTempFile = null;
                fileOutputStream = null;
                UnsatisfiedLinkError unsatisfiedLinkError2 = new UnsatisfiedLinkError("could not load a native library: " + strA);
                unsatisfiedLinkError2.initCause(e);
                ThrowableUtil.addSuppressedAndClear(unsatisfiedLinkError2, arrayList);
                throw unsatisfiedLinkError2;
            } catch (UnsatisfiedLinkError e17) {
                e = e17;
                inputStreamOpenStream = null;
                fileOutputStream = null;
                if (file != null) {
                    try {
                        if (file.isFile() && file.canRead() && !NoexecVolumeDetector.canExecuteExecutable(file)) {
                            logger.info("{} exists but cannot be executed even when execute permissions set; check volume for \"noexec\" flag; use -D{}=[path] to set native working directory separately.", file.getPath(), "com.hivemq.client.internal.shaded.io.netty.native.workdir");
                        }
                    } catch (Throwable th7) {
                        arrayList.add(th7);
                        logger.debug("Error checking if {} is on a file store mounted with noexec", file, th7);
                    }
                }
                ThrowableUtil.addSuppressedAndClear(e, arrayList);
                throw e;
            } catch (Throwable th8) {
                th = th8;
                fileCreateTempFile = null;
                fileOutputStream = null;
                closeQuietly(inputStream);
                closeQuietly(fileOutputStream);
                if (fileCreateTempFile != null) {
                }
                throw th;
            }
            closeQuietly(inputStream);
            closeQuietly(fileOutputStream);
            if (fileCreateTempFile != null) {
            }
            throw th;
        }
    }

    public static void loadFirstAvailable(ClassLoader classLoader, String... strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            try {
                load(str, classLoader);
                logger.debug("Loaded library with name '{}'", str);
                return;
            } catch (Throwable th) {
                arrayList.add(th);
            }
        }
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Failed to load any of the given libraries: " + Arrays.toString(strArr));
        ThrowableUtil.addSuppressedAndClear(illegalArgumentException, arrayList);
        throw illegalArgumentException;
    }

    private static void loadLibrary(ClassLoader classLoader, String str, boolean z10) {
        try {
            try {
                loadLibraryByHelper(tryToLoadClass(classLoader, NativeLibraryUtil.class), str, z10);
                logger.debug("Successfully loaded the library {}", str);
            } catch (NoSuchMethodError e10) {
                if (0 != 0) {
                    ThrowableUtil.addSuppressed(e10, (Throwable) null);
                }
                rethrowWithMoreDetailsIfPossible(str, e10);
            }
        } catch (Exception | UnsatisfiedLinkError e11) {
            try {
                NativeLibraryUtil.loadLibrary(str, z10);
                logger.debug("Successfully loaded the library {}", str);
            } catch (UnsatisfiedLinkError e12) {
                ThrowableUtil.addSuppressed(e12, e11);
                throw e12;
            }
        }
    }

    private static void loadLibraryByHelper(final Class<?> cls, final String str, final boolean z10) throws UnsatisfiedLinkError {
        Object objDoPrivileged = AccessController.doPrivileged(new PrivilegedAction<Object>() { // from class: com.hivemq.client.internal.shaded.io.netty.util.internal.NativeLibraryLoader.1
            @Override // java.security.PrivilegedAction
            public Object run() {
                try {
                    Method method = cls.getMethod("loadLibrary", String.class, Boolean.TYPE);
                    method.setAccessible(true);
                    return method.invoke(null, str, Boolean.valueOf(z10));
                } catch (Exception e10) {
                    return e10;
                }
            }
        });
        if (objDoPrivileged instanceof Throwable) {
            Throwable th = (Throwable) objDoPrivileged;
            Throwable cause = th.getCause();
            if (cause instanceof UnsatisfiedLinkError) {
                throw ((UnsatisfiedLinkError) cause);
            }
            UnsatisfiedLinkError unsatisfiedLinkError = new UnsatisfiedLinkError(th.getMessage());
            unsatisfiedLinkError.initCause(th);
            throw unsatisfiedLinkError;
        }
    }

    @SuppressJava6Requirement(reason = "Guarded by version check")
    private static void rethrowWithMoreDetailsIfPossible(String str, NoSuchMethodError noSuchMethodError) {
        if (PlatformDependent.javaVersion() < 7) {
            throw noSuchMethodError;
        }
        throw new LinkageError(d.a("Possible multiple incompatible native libraries on the classpath for '", str, "'?"), noSuchMethodError);
    }

    private static boolean shouldShadedLibraryIdBePatched(String str) {
        return TRY_TO_PATCH_SHADED_ID && PlatformDependent.isOsx() && !str.isEmpty();
    }

    private static boolean tryExec(String str) {
        try {
            int iWaitFor = Runtime.getRuntime().exec(str).waitFor();
            if (iWaitFor != 0) {
                logger.debug("Execution of '{}' failed: {}", str, Integer.valueOf(iWaitFor));
                return false;
            }
            logger.debug("Execution of '{}' succeed: {}", str, Integer.valueOf(iWaitFor));
            return true;
        } catch (IOException e10) {
            logger.info("Execution of '{}' failed.", str, e10);
            return false;
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            return false;
        } catch (SecurityException e11) {
            logger.error("Execution of '{}' failed.", str, e11);
            return false;
        }
    }

    static void tryPatchShadedLibraryIdAndSign(File file, String str) {
        if (!com.google.firebase.crashlytics.internal.common.j.a("/Library/Developer/CommandLineTools")) {
            logger.debug("Can't patch shaded library id as CommandLineTools are not installed. Consider installing CommandLineTools with 'xcode-select --install'");
            return;
        }
        StringBuilder sbA = g.a("install_name_tool -id ", new String(generateUniqueId(str.length()), CharsetUtil.UTF_8), " ");
        sbA.append(file.getAbsolutePath());
        if (tryExec(sbA.toString())) {
            tryExec("codesign -s - " + file.getAbsolutePath());
        }
    }

    private static Class<?> tryToLoadClass(final ClassLoader classLoader, final Class<?> cls) throws ClassNotFoundException {
        try {
            return Class.forName(cls.getName(), false, classLoader);
        } catch (ClassNotFoundException e10) {
            if (classLoader == null) {
                throw e10;
            }
            try {
                final byte[] bArrClassToByteArray = classToByteArray(cls);
                return (Class) AccessController.doPrivileged(new PrivilegedAction<Class<?>>() { // from class: com.hivemq.client.internal.shaded.io.netty.util.internal.NativeLibraryLoader.2
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // java.security.PrivilegedAction
                    public Class<?> run() {
                        try {
                            Class cls2 = Integer.TYPE;
                            Method declaredMethod = ClassLoader.class.getDeclaredMethod("defineClass", String.class, byte[].class, cls2, cls2);
                            declaredMethod.setAccessible(true);
                            return (Class) declaredMethod.invoke(classLoader, cls.getName(), bArrClassToByteArray, 0, Integer.valueOf(bArrClassToByteArray.length));
                        } catch (Exception e11) {
                            throw new IllegalStateException("Define class failed!", e11);
                        }
                    }
                });
            } catch (ClassNotFoundException e11) {
                ThrowableUtil.addSuppressed(e11, e10);
                throw e11;
            } catch (Error e12) {
                ThrowableUtil.addSuppressed(e12, e10);
                throw e12;
            } catch (RuntimeException e13) {
                ThrowableUtil.addSuppressed(e13, e10);
                throw e13;
            }
        }
    }
}