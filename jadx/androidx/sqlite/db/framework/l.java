package androidx.sqlite.db.framework;

import android.database.sqlite.SQLiteStatement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FrameworkSQLiteStatement.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Landroidx/sqlite/db/framework/l;", "Landroidx/sqlite/db/framework/k;", "Lv3/i;", "Landroid/database/sqlite/SQLiteStatement;", "delegate", "<init>", "(Landroid/database/sqlite/SQLiteStatement;)V", "", "F", "()V", "", "D0", "()I", "", "O3", "()J", "z1", "", "j3", "()Ljava/lang/String;", "b", "Landroid/database/sqlite/SQLiteStatement;", "sqlite-framework"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class l extends k implements v3.i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final SQLiteStatement f63241b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(@qd.l SQLiteStatement delegate) {
        super(delegate);
        Intrinsics.p(delegate, "delegate");
        this.f63241b = delegate;
    }

    @Override // v3.i
    public int D0() {
        return this.f63241b.executeUpdateDelete();
    }

    @Override // v3.i
    public void F() {
        this.f63241b.execute();
    }

    @Override // v3.i
    public long O3() {
        return this.f63241b.executeInsert();
    }

    @Override // v3.i
    @qd.m
    public String j3() {
        return this.f63241b.simpleQueryForString();
    }

    @Override // v3.i
    public long z1() {
        return this.f63241b.simpleQueryForLong();
    }
}