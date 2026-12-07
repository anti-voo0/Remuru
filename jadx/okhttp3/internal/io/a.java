package okhttp3.internal.io;

import androidx.core.content.h;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import okio.a1;
import okio.c1;
import okio.m0;
import okio.n0;
import qd.l;

/* JADX INFO: compiled from: FileSystem.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\bf\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0002H&¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0002H&¢\u0006\u0004\b\u0019\u0010\r¨\u0006\u001a"}, d2 = {"Lokhttp3/internal/io/a;", "", "Ljava/io/File;", "file", "Lokio/c1;", "g", "(Ljava/io/File;)Lokio/c1;", "Lokio/a1;", "h", "(Ljava/io/File;)Lokio/a1;", "e", "", "c", "(Ljava/io/File;)V", "", "d", "(Ljava/io/File;)Z", "", "f", "(Ljava/io/File;)J", "from", "to", "b", "(Ljava/io/File;Ljava/io/File;)V", "directory", "a", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    public static final C1265a f115369a = C1265a.f115371a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    @JvmField
    public static final a f115370b = new C1265a.C1266a();

    /* JADX INFO: renamed from: okhttp3.internal.io.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FileSystem.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0001¨\u0006\b"}, d2 = {"Lokhttp3/internal/io/a$a;", "", "<init>", "()V", "Lokhttp3/internal/io/a;", "SYSTEM", "Lokhttp3/internal/io/a;", "a", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class C1265a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ C1265a f115371a = new C1265a();

        /* JADX INFO: renamed from: okhttp3.internal.io.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FileSystem.kt */
        @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001b\u0010\u000fJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lokhttp3/internal/io/a$a$a;", "Lokhttp3/internal/io/a;", "<init>", "()V", "Ljava/io/File;", "file", "Lokio/c1;", "g", "(Ljava/io/File;)Lokio/c1;", "Lokio/a1;", "h", "(Ljava/io/File;)Lokio/a1;", "e", "", "c", "(Ljava/io/File;)V", "", "d", "(Ljava/io/File;)Z", "", "f", "(Ljava/io/File;)J", "from", "to", "b", "(Ljava/io/File;Ljava/io/File;)V", "directory", "a", "", "toString", "()Ljava/lang/String;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
        private static final class C1266a implements a {
            @Override // okhttp3.internal.io.a
            public void a(@l File directory) throws IOException {
                Intrinsics.p(directory, "directory");
                File[] fileArrListFiles = directory.listFiles();
                if (fileArrListFiles == null) {
                    throw new IOException(h.a("not a readable directory: ", directory));
                }
                for (File file : fileArrListFiles) {
                    if (file.isDirectory()) {
                        a(file);
                    }
                    if (!file.delete()) {
                        throw new IOException(h.a("failed to delete ", file));
                    }
                }
            }

            @Override // okhttp3.internal.io.a
            public void b(@l File from, @l File to) throws IOException {
                Intrinsics.p(from, "from");
                Intrinsics.p(to, "to");
                c(to);
                if (from.renameTo(to)) {
                    return;
                }
                throw new IOException("failed to rename " + from + " to " + to);
            }

            @Override // okhttp3.internal.io.a
            public void c(@l File file) throws IOException {
                Intrinsics.p(file, "file");
                if (!file.delete() && file.exists()) {
                    throw new IOException(h.a("failed to delete ", file));
                }
            }

            @Override // okhttp3.internal.io.a
            public boolean d(@l File file) {
                Intrinsics.p(file, "file");
                return file.exists();
            }

            @Override // okhttp3.internal.io.a
            @l
            public a1 e(@l File file) throws FileNotFoundException {
                Intrinsics.p(file, "file");
                try {
                    return m0.a(file);
                } catch (FileNotFoundException unused) {
                    file.getParentFile().mkdirs();
                    return m0.a(file);
                }
            }

            @Override // okhttp3.internal.io.a
            public long f(@l File file) {
                Intrinsics.p(file, "file");
                return file.length();
            }

            @Override // okhttp3.internal.io.a
            @l
            public c1 g(@l File file) throws FileNotFoundException {
                Intrinsics.p(file, "file");
                return m0.t(file);
            }

            @Override // okhttp3.internal.io.a
            @l
            public a1 h(@l File file) throws FileNotFoundException {
                Intrinsics.p(file, "file");
                try {
                    return n0.p(file, false, 1, null);
                } catch (FileNotFoundException unused) {
                    file.getParentFile().mkdirs();
                    return n0.p(file, false, 1, null);
                }
            }

            @l
            public String toString() {
                return "FileSystem.SYSTEM";
            }
        }

        private C1265a() {
        }
    }

    void a(@l File file) throws IOException;

    void b(@l File file, @l File file2) throws IOException;

    void c(@l File file) throws IOException;

    boolean d(@l File file);

    @l
    a1 e(@l File file) throws FileNotFoundException;

    long f(@l File file);

    @l
    c1 g(@l File file) throws FileNotFoundException;

    @l
    a1 h(@l File file) throws FileNotFoundException;
}