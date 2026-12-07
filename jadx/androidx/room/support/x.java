package androidx.room.support;

import android.content.Context;
import androidx.room.u1;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import v3.e;

/* JADX INFO: compiled from: PrePackagedCopyOpenHelper.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002BC\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001a\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001e\u0010\u0015J\u000f\u0010\u001f\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010#\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010%R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010&R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u001c\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010)R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010*R\u001a\u0010\u000e\u001a\u00020\u00018\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010+\u001a\u0004\b'\u0010,R\u0016\u0010\"\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00101\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00104\u001a\u0004\u0018\u00010\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u00103R\u0014\u00108\u001a\u0002058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b6\u00107R\u0014\u0010:\u001a\u0002058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b9\u00107¨\u0006;"}, d2 = {"Landroidx/room/support/x;", "Lv3/e;", "Landroidx/room/r;", "Landroid/content/Context;", "context", "", "copyFromAssetPath", "Ljava/io/File;", "copyFromFile", "Ljava/util/concurrent/Callable;", "Ljava/io/InputStream;", "copyFromInputStream", "", "databaseVersion", "delegate", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/io/File;Ljava/util/concurrent/Callable;ILv3/e;)V", "", "writable", "", "f", "(Z)V", "destinationFile", "a", "(Ljava/io/File;Z)V", "databaseFile", "d", "b", "(Ljava/io/File;)Lv3/e;", "enabled", "setWriteAheadLoggingEnabled", "close", "()V", "Landroidx/room/p;", "databaseConfiguration", "e", "(Landroidx/room/p;)V", "Landroid/content/Context;", "Ljava/lang/String;", "c", "Ljava/io/File;", "Ljava/util/concurrent/Callable;", "I", "Lv3/e;", "()Lv3/e;", "g", "Landroidx/room/p;", "h", "Z", "verified", "getDatabaseName", "()Ljava/lang/String;", "databaseName", "Lv3/d;", "getWritableDatabase", "()Lv3/d;", "writableDatabase", "getReadableDatabase", "readableDatabase", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class x implements v3.e, androidx.room.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Context f62716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final String f62717b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final File f62718c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private final Callable<InputStream> f62719d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f62720e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final v3.e f62721f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private androidx.room.p f62722g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f62723h;

    /* JADX INFO: compiled from: PrePackagedCopyOpenHelper.android.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\u0006¨\u0006\r"}, d2 = {"androidx/room/support/x$a", "Lv3/e$a;", "Lv3/d;", "db", "", "d", "(Lv3/d;)V", "", "oldVersion", "newVersion", "g", "(Lv3/d;II)V", "f", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends e.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f62724d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(int i10, int i11) {
            super(i11);
            this.f62724d = i10;
        }

        @Override // v3.e.a
        public void d(v3.d db2) {
            Intrinsics.p(db2, "db");
        }

        @Override // v3.e.a
        public void f(v3.d db2) {
            Intrinsics.p(db2, "db");
            int i10 = this.f62724d;
            if (i10 < 1) {
                db2.T3(i10);
            }
        }

        @Override // v3.e.a
        public void g(v3.d db2, int i10, int i11) {
            Intrinsics.p(db2, "db");
        }
    }

    public x(@qd.l Context context, @qd.m String str, @qd.m File file, @qd.m Callable<InputStream> callable, int i10, @qd.l v3.e delegate) {
        Intrinsics.p(context, "context");
        Intrinsics.p(delegate, "delegate");
        this.f62716a = context;
        this.f62717b = str;
        this.f62718c = file;
        this.f62719d = callable;
        this.f62720e = i10;
        this.f62721f = delegate;
    }

    private final void a(File file, boolean z10) throws IOException {
        ReadableByteChannel readableByteChannelNewChannel;
        if (this.f62717b != null) {
            readableByteChannelNewChannel = Channels.newChannel(this.f62716a.getAssets().open(this.f62717b));
            Intrinsics.o(readableByteChannelNewChannel, "newChannel(...)");
        } else if (this.f62718c != null) {
            readableByteChannelNewChannel = new FileInputStream(this.f62718c).getChannel();
            Intrinsics.o(readableByteChannelNewChannel, "getChannel(...)");
        } else {
            Callable<InputStream> callable = this.f62719d;
            if (callable == null) {
                throw new IllegalStateException("copyFromAssetPath, copyFromFile and copyFromInputStream are all null!");
            }
            try {
                readableByteChannelNewChannel = Channels.newChannel(callable.call());
                Intrinsics.o(readableByteChannelNewChannel, "newChannel(...)");
            } catch (Exception e10) {
                throw new IOException("inputStreamCallable exception on call", e10);
            }
        }
        File fileCreateTempFile = File.createTempFile("room-copy-helper", ".tmp", this.f62716a.getCacheDir());
        fileCreateTempFile.deleteOnExit();
        FileChannel channel = new FileOutputStream(fileCreateTempFile).getChannel();
        Intrinsics.m(channel);
        androidx.room.util.f.a(readableByteChannelNewChannel, channel);
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
            throw new IOException("Failed to create directories for " + file.getAbsolutePath());
        }
        d(fileCreateTempFile, z10);
        if (fileCreateTempFile.renameTo(file)) {
            return;
        }
        throw new IOException("Failed to move intermediate file (" + fileCreateTempFile.getAbsolutePath() + ") to destination (" + file.getAbsolutePath() + ").");
    }

    private final v3.e b(File file) {
        try {
            int iM = androidx.room.util.c.m(file);
            androidx.sqlite.db.framework.j jVar = new androidx.sqlite.db.framework.j();
            e.b.a aVarA = e.b.f119220f.a(this.f62716a);
            aVarA.d(file.getAbsolutePath());
            aVarA.c(new a(iM, iM >= 1 ? iM : 1));
            return jVar.a(aVarA.b());
        } catch (IOException e10) {
            throw new RuntimeException("Malformed database file, unable to read version.", e10);
        }
    }

    private final void d(File file, boolean z10) {
        androidx.room.p pVar = this.f62722g;
        if (pVar == null) {
            Intrinsics.S("databaseConfiguration");
            throw null;
        }
        if (pVar.f62493q == null) {
            return;
        }
        v3.e eVarB = b(file);
        try {
            v3.d writableDatabase = z10 ? ((androidx.sqlite.db.framework.h) eVarB).getWritableDatabase() : ((androidx.sqlite.db.framework.h) eVarB).getReadableDatabase();
            androidx.room.p pVar2 = this.f62722g;
            if (pVar2 == null) {
                Intrinsics.S("databaseConfiguration");
                throw null;
            }
            u1.f fVar = pVar2.f62493q;
            Intrinsics.m(fVar);
            fVar.a(writableDatabase);
            Unit unit = Unit.f107790a;
            ((androidx.sqlite.db.framework.h) eVarB).close();
        } finally {
        }
    }

    private final void f(boolean z10) {
        String databaseName = this.f62721f.getDatabaseName();
        if (databaseName == null) {
            throw new IllegalStateException("Required value was null.");
        }
        File databasePath = this.f62716a.getDatabasePath(databaseName);
        androidx.room.p pVar = this.f62722g;
        if (pVar == null) {
            Intrinsics.S("databaseConfiguration");
            throw null;
        }
        androidx.sqlite.util.a aVar = new androidx.sqlite.util.a(databaseName, this.f62716a.getFilesDir(), pVar.f62499w);
        try {
            androidx.sqlite.util.a.c(aVar, false, 1, null);
            if (!databasePath.exists()) {
                try {
                    a(databasePath, z10);
                    return;
                } catch (IOException e10) {
                    throw new RuntimeException("Unable to copy database file.", e10);
                }
            }
            try {
                int iM = androidx.room.util.c.m(databasePath);
                int i10 = this.f62720e;
                if (iM == i10) {
                    return;
                }
                androidx.room.p pVar2 = this.f62722g;
                if (pVar2 == null) {
                    Intrinsics.S("databaseConfiguration");
                    throw null;
                }
                if (pVar2.f62480d.e(iM, i10) != null) {
                    return;
                }
                androidx.room.p pVar3 = this.f62722g;
                if (pVar3 == null) {
                    Intrinsics.S("databaseConfiguration");
                    throw null;
                }
                if (pVar3.f(iM, this.f62720e)) {
                    return;
                }
                if (this.f62716a.deleteDatabase(databaseName)) {
                    try {
                        a(databasePath, z10);
                        Unit unit = Unit.f107790a;
                    } catch (IOException unused) {
                    }
                }
            } catch (IOException unused2) {
            }
        } finally {
            aVar.d();
        }
    }

    @Override // androidx.room.r
    @qd.l
    public v3.e c() {
        return this.f62721f;
    }

    @Override // v3.e, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.f62721f.close();
        this.f62723h = false;
    }

    public final void e(@qd.l androidx.room.p databaseConfiguration) {
        Intrinsics.p(databaseConfiguration, "databaseConfiguration");
        this.f62722g = databaseConfiguration;
    }

    @Override // v3.e
    @qd.m
    public String getDatabaseName() {
        return this.f62721f.getDatabaseName();
    }

    @Override // v3.e
    @qd.l
    public v3.d getReadableDatabase() {
        if (!this.f62723h) {
            f(false);
            this.f62723h = true;
        }
        return this.f62721f.getReadableDatabase();
    }

    @Override // v3.e
    @qd.l
    public v3.d getWritableDatabase() {
        if (!this.f62723h) {
            f(true);
            this.f62723h = true;
        }
        return this.f62721f.getWritableDatabase();
    }

    @Override // v3.e
    public void setWriteAheadLoggingEnabled(boolean z10) {
        this.f62721f.setWriteAheadLoggingEnabled(z10);
    }
}