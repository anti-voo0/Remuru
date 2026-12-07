package androidx.sqlite.db.framework;

import android.database.sqlite.SQLiteProgram;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FrameworkSQLiteProgram.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\b\b\u0010\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001a\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Landroidx/sqlite/db/framework/k;", "Lv3/f;", "Landroid/database/sqlite/SQLiteProgram;", "delegate", "<init>", "(Landroid/database/sqlite/SQLiteProgram;)V", "", "index", "", "M", "(I)V", "", "value", "G", "(IJ)V", "", "S", "(ID)V", "", "E1", "(ILjava/lang/String;)V", "", "J", "(I[B)V", "j0", "()V", "close", "a", "Landroid/database/sqlite/SQLiteProgram;", "sqlite-framework"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class k implements v3.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final SQLiteProgram f63240a;

    public k(@qd.l SQLiteProgram delegate) {
        Intrinsics.p(delegate, "delegate");
        this.f63240a = delegate;
    }

    @Override // v3.f
    public void E1(int i10, @qd.l String value) {
        Intrinsics.p(value, "value");
        this.f63240a.bindString(i10, value);
    }

    @Override // v3.f
    public void G(int i10, long j10) {
        this.f63240a.bindLong(i10, j10);
    }

    @Override // v3.f
    public void J(int i10, @qd.l byte[] value) {
        Intrinsics.p(value, "value");
        this.f63240a.bindBlob(i10, value);
    }

    @Override // v3.f
    public void M(int i10) {
        this.f63240a.bindNull(i10);
    }

    @Override // v3.f
    public void S(int i10, double d10) {
        this.f63240a.bindDouble(i10, d10);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f63240a.close();
    }

    @Override // v3.f
    public void j0() {
        this.f63240a.clearBindings();
    }
}