package androidx.room.support;

import androidx.room.u1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.r0;

/* JADX INFO: compiled from: QueryInterceptorOpenHelper.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0096\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\fH\u0096\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00018\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001aR\u0016\u0010!\u001a\u0004\u0018\u00010\u001e8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Landroidx/room/support/a0;", "Lv3/e;", "Landroidx/room/r;", "delegate", "Lkotlinx/coroutines/r0;", "queryCallbackScope", "Landroidx/room/u1$g;", "queryCallback", "<init>", "(Lv3/e;Lkotlinx/coroutines/r0;Landroidx/room/u1$g;)V", "", "enabled", "", "setWriteAheadLoggingEnabled", "(Z)V", "close", "()V", "a", "Lv3/e;", "c", "()Lv3/e;", "b", "Lkotlinx/coroutines/r0;", "Landroidx/room/u1$g;", "Lv3/d;", "getWritableDatabase", "()Lv3/d;", "writableDatabase", "getReadableDatabase", "readableDatabase", "", "getDatabaseName", "()Ljava/lang/String;", "databaseName", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a0 implements v3.e, androidx.room.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final v3.e f62618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final r0 f62619b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final u1.g f62620c;

    public a0(@qd.l v3.e delegate, @qd.l r0 queryCallbackScope, @qd.l u1.g queryCallback) {
        Intrinsics.p(delegate, "delegate");
        Intrinsics.p(queryCallbackScope, "queryCallbackScope");
        Intrinsics.p(queryCallback, "queryCallback");
        this.f62618a = delegate;
        this.f62619b = queryCallbackScope;
        this.f62620c = queryCallback;
    }

    @Override // androidx.room.r
    @qd.l
    public v3.e c() {
        return this.f62618a;
    }

    @Override // v3.e, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f62618a.close();
    }

    @Override // v3.e
    @qd.m
    public String getDatabaseName() {
        return this.f62618a.getDatabaseName();
    }

    @Override // v3.e
    @qd.l
    public v3.d getReadableDatabase() {
        return new z(this.f62618a.getReadableDatabase(), this.f62619b, this.f62620c);
    }

    @Override // v3.e
    @qd.l
    public v3.d getWritableDatabase() {
        return new z(this.f62618a.getWritableDatabase(), this.f62619b, this.f62620c);
    }

    @Override // v3.e
    public void setWriteAheadLoggingEnabled(boolean z10) {
        this.f62618a.setWriteAheadLoggingEnabled(z10);
    }
}