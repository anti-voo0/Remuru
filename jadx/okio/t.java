package okio;

import java.io.Closeable;
import java.io.IOException;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FileHandle.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0002:>B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0016\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u0018\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\u0018\u0010\rJ\r\u0010\u0019\u001a\u00020\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ-\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ%\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\u001f\u0010\u0011J\r\u0010 \u001a\u00020\u000f¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\"2\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b#\u0010$J\u0015\u0010%\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\"¢\u0006\u0004\b%\u0010&J\u001d\u0010(\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\"2\u0006\u0010'\u001a\u00020\u0007¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020*2\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020*¢\u0006\u0004\b-\u0010.J\u0015\u0010/\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020*¢\u0006\u0004\b/\u00100J\u001d\u00101\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020*2\u0006\u0010'\u001a\u00020\u0007¢\u0006\u0004\b1\u00102J\r\u00103\u001a\u00020\u000f¢\u0006\u0004\b3\u0010!J/\u00104\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\u0014H$¢\u0006\u0004\b4\u0010\u0017J/\u00105\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\u0014H$¢\u0006\u0004\b5\u0010\u001eJ\u000f\u00106\u001a\u00020\u000fH$¢\u0006\u0004\b6\u0010!J\u0017\u00107\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0007H$¢\u0006\u0004\b7\u0010\u001cJ\u000f\u00108\u001a\u00020\u0007H$¢\u0006\u0004\b8\u0010\u001aJ\u000f\u00109\u001a\u00020\u000fH$¢\u0006\u0004\b9\u0010!R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u0016\u0010?\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010;R\u0016\u0010B\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u001b\u0010I\u001a\u00060Cj\u0002`D8\u0006¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H¨\u0006J"}, d2 = {"Lokio/t;", "Ljava/io/Closeable;", "Lokio/Closeable;", "", "readWrite", "<init>", "(Z)V", "", "fileOffset", "Lokio/l;", "sink", "byteCount", "z", "(JLokio/l;J)J", "source", "", "R", "(JLokio/l;J)V", "", "array", "", "arrayOffset", "x", "(J[BII)I", "y", "size", "()J", "D", "(J)V", "Q", "(J[BII)V", "P", "flush", "()V", "Lokio/c1;", "L", "(J)Lokio/c1;", "k", "(Lokio/c1;)J", "position", "C", "(Lokio/c1;J)V", "Lokio/a1;", "H", "(J)Lokio/a1;", "f", "()Lokio/a1;", "i", "(Lokio/a1;)J", "A", "(Lokio/a1;J)V", "close", "r", "v", "p", "t", "u", "o", "a", "Z", "h", "()Z", "b", "closed", "c", "I", "openStreamCount", "Ljava/util/concurrent/locks/ReentrantLock;", "Lokio/Lock;", "d", "Ljava/util/concurrent/locks/ReentrantLock;", "g", "()Ljava/util/concurrent/locks/ReentrantLock;", "lock", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFileHandle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileHandle.kt\nokio/FileHandle\n+ 2 -JvmPlatform.kt\nokio/_JvmPlatformKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 RealBufferedSource.kt\nokio/RealBufferedSource\n+ 5 RealBufferedSink.kt\nokio/RealBufferedSink\n+ 6 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,444:1\n33#2:445\n33#2:447\n33#2:448\n33#2:449\n33#2:450\n33#2:451\n33#2:452\n33#2:453\n33#2:457\n33#2:459\n1#3:446\n62#4:454\n62#4:455\n62#4:456\n51#5:458\n86#6:460\n86#6:461\n*S KotlinDebug\n*F\n+ 1 FileHandle.kt\nokio/FileHandle\n*L\n69#1:445\n81#1:447\n92#1:448\n105#1:449\n119#1:450\n129#1:451\n139#1:452\n151#1:453\n221#1:457\n287#1:459\n169#1:454\n195#1:455\n202#1:456\n248#1:458\n345#1:460\n374#1:461\n*E\n"})
public abstract class t implements Closeable, AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f115931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f115932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f115933c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final ReentrantLock f115934d = new ReentrantLock();

    /* JADX INFO: compiled from: FileHandle.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\"\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001e\u001a\u0004\b\u0014\u0010\u001f\"\u0004\b \u0010!¨\u0006#"}, d2 = {"Lokio/t$a;", "Lokio/a1;", "Lokio/t;", "fileHandle", "", "position", "<init>", "(Lokio/t;J)V", "Lokio/l;", "source", "byteCount", "", "m3", "(Lokio/l;J)V", "flush", "()V", "Lokio/f1;", "I", "()Lokio/f1;", "close", "a", "Lokio/t;", "b", "()Lokio/t;", "J", "c", "()J", "e", "(J)V", "", "Z", "()Z", "d", "(Z)V", "closed", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nFileHandle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileHandle.kt\nokio/FileHandle$FileHandleSink\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 -JvmPlatform.kt\nokio/_JvmPlatformKt\n*L\n1#1,444:1\n1#2:445\n33#3:446\n*S KotlinDebug\n*F\n+ 1 FileHandle.kt\nokio/FileHandle$FileHandleSink\n*L\n410#1:446\n*E\n"})
    private static final class a implements a1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final t f115935a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f115936b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f115937c;

        public a(@qd.l t fileHandle, long j10) {
            Intrinsics.p(fileHandle, "fileHandle");
            this.f115935a = fileHandle;
            this.f115936b = j10;
        }

        @Override // okio.a1
        @qd.l
        public f1 I() {
            return f1.f115747f;
        }

        public final boolean a() {
            return this.f115937c;
        }

        @qd.l
        public final t b() {
            return this.f115935a;
        }

        public final long c() {
            return this.f115936b;
        }

        @Override // okio.a1, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f115937c) {
                return;
            }
            this.f115937c = true;
            ReentrantLock reentrantLockG = this.f115935a.g();
            reentrantLockG.lock();
            try {
                t tVar = this.f115935a;
                tVar.f115933c--;
                if (this.f115935a.f115933c == 0 && this.f115935a.f115932b) {
                    Unit unit = Unit.f107790a;
                    reentrantLockG.unlock();
                    this.f115935a.o();
                }
            } finally {
                reentrantLockG.unlock();
            }
        }

        public final void d(boolean z10) {
            this.f115937c = z10;
        }

        public final void e(long j10) {
            this.f115936b = j10;
        }

        @Override // okio.a1, java.io.Flushable
        public void flush() throws IOException {
            if (this.f115937c) {
                throw new IllegalStateException("closed");
            }
            this.f115935a.p();
        }

        @Override // okio.a1
        public void m3(@qd.l l source, long j10) throws IOException {
            Intrinsics.p(source, "source");
            if (this.f115937c) {
                throw new IllegalStateException("closed");
            }
            this.f115935a.R(this.f115936b, source, j10);
            this.f115936b += j10;
        }
    }

    /* JADX INFO: compiled from: FileHandle.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010!\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u001d\u001a\u0004\b\u0013\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lokio/t$b;", "Lokio/c1;", "Lokio/t;", "fileHandle", "", "position", "<init>", "(Lokio/t;J)V", "Lokio/l;", "sink", "byteCount", "D4", "(Lokio/l;J)J", "Lokio/f1;", "I", "()Lokio/f1;", "", "close", "()V", "a", "Lokio/t;", "b", "()Lokio/t;", "J", "c", "()J", "e", "(J)V", "", "Z", "()Z", "d", "(Z)V", "closed", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nFileHandle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileHandle.kt\nokio/FileHandle$FileHandleSource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 -JvmPlatform.kt\nokio/_JvmPlatformKt\n*L\n1#1,444:1\n1#2:445\n33#3:446\n*S KotlinDebug\n*F\n+ 1 FileHandle.kt\nokio/FileHandle$FileHandleSource\n*L\n436#1:446\n*E\n"})
    private static final class b implements c1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final t f115938a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f115939b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f115940c;

        public b(@qd.l t fileHandle, long j10) {
            Intrinsics.p(fileHandle, "fileHandle");
            this.f115938a = fileHandle;
            this.f115939b = j10;
        }

        @Override // okio.c1
        public long D4(@qd.l l sink, long j10) throws IOException {
            Intrinsics.p(sink, "sink");
            if (this.f115940c) {
                throw new IllegalStateException("closed");
            }
            long jZ = this.f115938a.z(this.f115939b, sink, j10);
            if (jZ != -1) {
                this.f115939b += jZ;
            }
            return jZ;
        }

        @Override // okio.c1
        @qd.l
        public f1 I() {
            return f1.f115747f;
        }

        public final boolean a() {
            return this.f115940c;
        }

        @qd.l
        public final t b() {
            return this.f115938a;
        }

        public final long c() {
            return this.f115939b;
        }

        @Override // okio.c1, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f115940c) {
                return;
            }
            this.f115940c = true;
            ReentrantLock reentrantLockG = this.f115938a.g();
            reentrantLockG.lock();
            try {
                t tVar = this.f115938a;
                tVar.f115933c--;
                if (this.f115938a.f115933c == 0 && this.f115938a.f115932b) {
                    Unit unit = Unit.f107790a;
                    reentrantLockG.unlock();
                    this.f115938a.o();
                }
            } finally {
                reentrantLockG.unlock();
            }
        }

        public final void d(boolean z10) {
            this.f115940c = z10;
        }

        public final void e(long j10) {
            this.f115939b = j10;
        }
    }

    public t(boolean z10) {
        this.f115931a = z10;
    }

    public static /* synthetic */ a1 K(t tVar, long j10, int i10, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sink");
        }
        if ((i10 & 1) != 0) {
            j10 = 0;
        }
        return tVar.H(j10);
    }

    public static /* synthetic */ c1 N(t tVar, long j10, int i10, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: source");
        }
        if ((i10 & 1) != 0) {
            j10 = 0;
        }
        return tVar.L(j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void R(long j10, l lVar, long j11) throws IOException {
        i.e(lVar.size(), 0L, j11);
        long j12 = j10 + j11;
        long j13 = j10;
        while (j13 < j12) {
            x0 x0Var = lVar.f115892a;
            Intrinsics.m(x0Var);
            int iMin = (int) Math.min(j12 - j13, x0Var.f115989c - x0Var.f115988b);
            v(j13, x0Var.f115987a, x0Var.f115988b, iMin);
            x0Var.f115988b += iMin;
            long j14 = iMin;
            j13 += j14;
            lVar.a0(lVar.size() - j14);
            if (x0Var.f115988b == x0Var.f115989c) {
                lVar.f115892a = x0Var.b();
                y0.d(x0Var);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long z(long j10, l lVar, long j11) throws IOException {
        if (j11 < 0) {
            throw new IllegalArgumentException(androidx.camera.camera2.internal.u.a("byteCount < 0: ", j11).toString());
        }
        long j12 = j11 + j10;
        long j13 = j10;
        while (true) {
            if (j13 >= j12) {
                break;
            }
            x0 x0VarG0 = lVar.g0(1);
            int iR = r(j13, x0VarG0.f115987a, x0VarG0.f115989c, (int) Math.min(j12 - j13, 8192 - r7));
            if (iR == -1) {
                if (x0VarG0.f115988b == x0VarG0.f115989c) {
                    lVar.f115892a = x0VarG0.b();
                    y0.d(x0VarG0);
                }
                if (j10 == j13) {
                    return -1L;
                }
            } else {
                x0VarG0.f115989c += iR;
                long j14 = iR;
                j13 += j14;
                lVar.a0(lVar.size() + j14);
            }
        }
        return j13 - j10;
    }

    public final void A(@qd.l a1 sink, long j10) throws IOException {
        Intrinsics.p(sink, "sink");
        if (!(sink instanceof v0)) {
            if (!(sink instanceof a) || ((a) sink).b() != this) {
                throw new IllegalArgumentException("sink was not created by this FileHandle");
            }
            a aVar = (a) sink;
            if (aVar.a()) {
                throw new IllegalStateException("closed");
            }
            aVar.e(j10);
            return;
        }
        v0 v0Var = (v0) sink;
        a1 a1Var = v0Var.f115973a;
        if (!(a1Var instanceof a) || ((a) a1Var).b() != this) {
            throw new IllegalArgumentException("sink was not created by this FileHandle");
        }
        a aVar2 = (a) a1Var;
        if (aVar2.a()) {
            throw new IllegalStateException("closed");
        }
        v0Var.L2();
        aVar2.e(j10);
    }

    public final void C(@qd.l c1 source, long j10) throws IOException {
        Intrinsics.p(source, "source");
        if (!(source instanceof w0)) {
            if (!(source instanceof b) || ((b) source).b() != this) {
                throw new IllegalArgumentException("source was not created by this FileHandle");
            }
            b bVar = (b) source;
            if (bVar.a()) {
                throw new IllegalStateException("closed");
            }
            bVar.e(j10);
            return;
        }
        w0 w0Var = (w0) source;
        c1 c1Var = w0Var.f115979a;
        if (!(c1Var instanceof b) || ((b) c1Var).b() != this) {
            throw new IllegalArgumentException("source was not created by this FileHandle");
        }
        b bVar2 = (b) c1Var;
        if (bVar2.a()) {
            throw new IllegalStateException("closed");
        }
        long size = w0Var.f115980b.size();
        long jC = j10 - (bVar2.c() - size);
        if (0 <= jC && jC < size) {
            w0Var.skip(jC);
        } else {
            w0Var.f115980b.c();
            bVar2.e(j10);
        }
    }

    public final void D(long j10) throws IOException {
        if (!this.f115931a) {
            throw new IllegalStateException("file handle is read-only");
        }
        ReentrantLock reentrantLock = this.f115934d;
        reentrantLock.lock();
        try {
            if (this.f115932b) {
                throw new IllegalStateException("closed");
            }
            Unit unit = Unit.f107790a;
            reentrantLock.unlock();
            t(j10);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @qd.l
    public final a1 H(long j10) throws IOException {
        if (!this.f115931a) {
            throw new IllegalStateException("file handle is read-only");
        }
        ReentrantLock reentrantLock = this.f115934d;
        reentrantLock.lock();
        try {
            if (this.f115932b) {
                throw new IllegalStateException("closed");
            }
            this.f115933c++;
            reentrantLock.unlock();
            return new a(this, j10);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @qd.l
    public final c1 L(long j10) throws IOException {
        ReentrantLock reentrantLock = this.f115934d;
        reentrantLock.lock();
        try {
            if (this.f115932b) {
                throw new IllegalStateException("closed");
            }
            this.f115933c++;
            reentrantLock.unlock();
            return new b(this, j10);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void P(long j10, @qd.l l source, long j11) throws IOException {
        Intrinsics.p(source, "source");
        if (!this.f115931a) {
            throw new IllegalStateException("file handle is read-only");
        }
        ReentrantLock reentrantLock = this.f115934d;
        reentrantLock.lock();
        try {
            if (this.f115932b) {
                throw new IllegalStateException("closed");
            }
            Unit unit = Unit.f107790a;
            reentrantLock.unlock();
            R(j10, source, j11);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void Q(long j10, @qd.l byte[] array, int i10, int i11) throws IOException {
        Intrinsics.p(array, "array");
        if (!this.f115931a) {
            throw new IllegalStateException("file handle is read-only");
        }
        ReentrantLock reentrantLock = this.f115934d;
        reentrantLock.lock();
        try {
            if (this.f115932b) {
                throw new IllegalStateException("closed");
            }
            Unit unit = Unit.f107790a;
            reentrantLock.unlock();
            v(j10, array, i10, i11);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        ReentrantLock reentrantLock = this.f115934d;
        reentrantLock.lock();
        try {
            if (this.f115932b) {
                return;
            }
            this.f115932b = true;
            if (this.f115933c != 0) {
                return;
            }
            Unit unit = Unit.f107790a;
            reentrantLock.unlock();
            o();
        } finally {
            reentrantLock.unlock();
        }
    }

    @qd.l
    public final a1 f() throws IOException {
        return H(size());
    }

    public final void flush() throws IOException {
        if (!this.f115931a) {
            throw new IllegalStateException("file handle is read-only");
        }
        ReentrantLock reentrantLock = this.f115934d;
        reentrantLock.lock();
        try {
            if (this.f115932b) {
                throw new IllegalStateException("closed");
            }
            Unit unit = Unit.f107790a;
            reentrantLock.unlock();
            p();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @qd.l
    public final ReentrantLock g() {
        return this.f115934d;
    }

    public final boolean h() {
        return this.f115931a;
    }

    public final long i(@qd.l a1 sink) throws IOException {
        long size;
        Intrinsics.p(sink, "sink");
        if (sink instanceof v0) {
            v0 v0Var = (v0) sink;
            size = v0Var.f115974b.size();
            sink = v0Var.f115973a;
        } else {
            size = 0;
        }
        if (!(sink instanceof a) || ((a) sink).b() != this) {
            throw new IllegalArgumentException("sink was not created by this FileHandle");
        }
        a aVar = (a) sink;
        if (aVar.a()) {
            throw new IllegalStateException("closed");
        }
        return aVar.c() + size;
    }

    public final long k(@qd.l c1 source) throws IOException {
        long size;
        Intrinsics.p(source, "source");
        if (source instanceof w0) {
            w0 w0Var = (w0) source;
            size = w0Var.f115980b.size();
            source = w0Var.f115979a;
        } else {
            size = 0;
        }
        if (!(source instanceof b) || ((b) source).b() != this) {
            throw new IllegalArgumentException("source was not created by this FileHandle");
        }
        b bVar = (b) source;
        if (bVar.a()) {
            throw new IllegalStateException("closed");
        }
        return bVar.c() - size;
    }

    protected abstract void o() throws IOException;

    protected abstract void p() throws IOException;

    protected abstract int r(long j10, @qd.l byte[] bArr, int i10, int i11) throws IOException;

    public final long size() throws IOException {
        ReentrantLock reentrantLock = this.f115934d;
        reentrantLock.lock();
        try {
            if (this.f115932b) {
                throw new IllegalStateException("closed");
            }
            Unit unit = Unit.f107790a;
            reentrantLock.unlock();
            return u();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    protected abstract void t(long j10) throws IOException;

    protected abstract long u() throws IOException;

    protected abstract void v(long j10, @qd.l byte[] bArr, int i10, int i11) throws IOException;

    public final int x(long j10, @qd.l byte[] array, int i10, int i11) throws IOException {
        Intrinsics.p(array, "array");
        ReentrantLock reentrantLock = this.f115934d;
        reentrantLock.lock();
        try {
            if (this.f115932b) {
                throw new IllegalStateException("closed");
            }
            Unit unit = Unit.f107790a;
            reentrantLock.unlock();
            return r(j10, array, i10, i11);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final long y(long j10, @qd.l l sink, long j11) throws IOException {
        Intrinsics.p(sink, "sink");
        ReentrantLock reentrantLock = this.f115934d;
        reentrantLock.lock();
        try {
            if (this.f115932b) {
                throw new IllegalStateException("closed");
            }
            Unit unit = Unit.f107790a;
            reentrantLock.unlock();
            return z(j10, sink, j11);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}