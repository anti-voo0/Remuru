package com.google.common.io;

import com.google.common.base.v0;
import com.google.common.collect.k6;
import com.google.common.io.j0;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.attribute.AclEntry;
import java.nio.file.attribute.AclEntryFlag;
import java.nio.file.attribute.AclEntryPermission;
import java.nio.file.attribute.AclEntryType;
import java.nio.file.attribute.FileAttribute;
import java.util.EnumSet;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: TempFileCreator.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@com.google.common.annotations.d
@r
abstract class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final j0 f84240a = c();

    /* JADX INFO: compiled from: TempFileCreator.java */
    private static final class b extends j0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final int f84241b = 10000;

        private b() {
        }

        @Override // com.google.common.io.j0
        File a() {
            File file = new File(com.google.common.base.p0.JAVA_IO_TMPDIR.c());
            String str = System.currentTimeMillis() + "-";
            for (int i10 = 0; i10 < 10000; i10++) {
                File file2 = new File(file, str + i10);
                if (file2.mkdir()) {
                    return file2;
                }
            }
            throw new IllegalStateException(androidx.camera.camera2.internal.compat.f0.a("Failed to create directory within 10000 attempts (tried ", str, "0 to ", str, "9999)"));
        }

        @Override // com.google.common.io.j0
        File b(String prefix) throws IOException {
            return File.createTempFile(prefix, null, null);
        }

        b(a aVar) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: TempFileCreator.java */
    @w
    static final class c extends j0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final b f84242b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final b f84243c;

        /* JADX INFO: compiled from: TempFileCreator.java */
        class a implements FileAttribute<k6<AclEntry>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ k6 f84244a;

            a(final k6 val$acl) {
                this.f84244a = val$acl;
            }

            @Override // java.nio.file.attribute.FileAttribute
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public k6<AclEntry> value() {
                return this.f84244a;
            }

            @Override // java.nio.file.attribute.FileAttribute
            public String name() {
                return "acl:acl";
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: compiled from: TempFileCreator.java */
        @w
        interface b {
            FileAttribute<?> get() throws IOException;
        }

        static {
            Set<String> setSupportedFileAttributeViews = FileSystems.getDefault().supportedFileAttributeViews();
            if (setSupportedFileAttributeViews.contains("posix")) {
                f84242b = new k0();
                f84243c = new l0();
            } else if (setSupportedFileAttributeViews.contains("acl")) {
                b bVarL = l();
                f84243c = bVarL;
                f84242b = bVarL;
            } else {
                m0 m0Var = new m0();
                f84243c = m0Var;
                f84242b = m0Var;
            }
        }

        private c() {
        }

        public static /* synthetic */ FileAttribute g(FileAttribute fileAttribute) {
            return fileAttribute;
        }

        public static /* synthetic */ FileAttribute h() throws IOException {
            throw new IOException("unrecognized FileSystem type " + FileSystems.getDefault());
        }

        public static /* synthetic */ FileAttribute i(IOException iOException) throws IOException {
            throw new IOException("Could not find user", iOException);
        }

        private static String k() {
            String strC = com.google.common.base.p0.USER_NAME.c();
            Objects.requireNonNull(strC);
            try {
                Class<?> cls = Class.forName("java.lang.ProcessHandle");
                Class<?> cls2 = Class.forName("java.lang.ProcessHandle$Info");
                Class<?> cls3 = Class.forName("java.util.Optional");
                Method method = cls.getMethod("current", null);
                Method method2 = cls.getMethod("info", null);
                Object objInvoke = cls3.getMethod("orElse", Object.class).invoke(cls2.getMethod("user", null).invoke(method2.invoke(method.invoke(null, null), null), null), strC);
                Objects.requireNonNull(objInvoke);
                return (String) objInvoke;
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException unused) {
                return strC;
            } catch (InvocationTargetException e10) {
                v0.w(e10.getCause());
                return strC;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b l() {
            try {
                final a aVar = new a(k6.J(AclEntry.newBuilder().setType(AclEntryType.ALLOW).setPrincipal(FileSystems.getDefault().getUserPrincipalLookupService().lookupPrincipalByName(k())).setPermissions(EnumSet.allOf(AclEntryPermission.class)).setFlags(AclEntryFlag.DIRECTORY_INHERIT, AclEntryFlag.FILE_INHERIT).build()));
                return new b() { // from class: com.google.common.io.n0
                    @Override // com.google.common.io.j0.c.b
                    public final FileAttribute get() {
                        FileAttribute fileAttribute = aVar;
                        j0.c.g(fileAttribute);
                        return fileAttribute;
                    }
                };
            } catch (IOException e10) {
                return new b() { // from class: com.google.common.io.o0
                    @Override // com.google.common.io.j0.c.b
                    public final FileAttribute get() throws IOException {
                        j0.c.i(e10);
                        throw null;
                    }
                };
            }
        }

        @Override // com.google.common.io.j0
        File a() {
            try {
                return Files.createTempDirectory(Paths.get(com.google.common.base.p0.JAVA_IO_TMPDIR.c(), new String[0]), null, f84243c.get()).toFile();
            } catch (IOException e10) {
                throw new IllegalStateException("Failed to create directory", e10);
            }
        }

        @Override // com.google.common.io.j0
        File b(String prefix) throws IOException {
            return Files.createTempFile(Paths.get(com.google.common.base.p0.JAVA_IO_TMPDIR.c(), new String[0]), prefix, null, f84242b.get()).toFile();
        }

        c(a aVar) {
        }
    }

    /* JADX INFO: compiled from: TempFileCreator.java */
    private static final class d extends j0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final String f84245b = "Guava cannot securely create temporary files or directories under SDK versions before Jelly Bean. You can create one yourself, either in the insecure default directory or in a more secure directory, such as context.getCacheDir(). For more information, see the Javadoc for Files.createTempDir().";

        private d() {
        }

        @Override // com.google.common.io.j0
        File a() {
            throw new IllegalStateException("Guava cannot securely create temporary files or directories under SDK versions before Jelly Bean. You can create one yourself, either in the insecure default directory or in a more secure directory, such as context.getCacheDir(). For more information, see the Javadoc for Files.createTempDir().");
        }

        @Override // com.google.common.io.j0
        File b(String prefix) throws IOException {
            throw new IOException("Guava cannot securely create temporary files or directories under SDK versions before Jelly Bean. You can create one yourself, either in the insecure default directory or in a more secure directory, such as context.getCacheDir(). For more information, see the Javadoc for Files.createTempDir().");
        }

        d(a aVar) {
        }
    }

    private j0() {
    }

    private static j0 c() {
        try {
            try {
                return new c();
            } catch (ClassNotFoundException unused) {
                return ((Integer) Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null)).intValue() < ((Integer) Class.forName("android.os.Build$VERSION_CODES").getField("JELLY_BEAN").get(null)).intValue() ? new d() : new b();
            }
        } catch (ClassNotFoundException unused2) {
            return new d();
        } catch (IllegalAccessException unused3) {
            return new d();
        } catch (NoSuchFieldException unused4) {
            return new d();
        }
    }

    @w
    @com.google.common.annotations.e
    static void d() throws IOException {
        c.l().get();
    }

    abstract File a();

    abstract File b(String prefix) throws IOException;

    j0(a aVar) {
    }
}