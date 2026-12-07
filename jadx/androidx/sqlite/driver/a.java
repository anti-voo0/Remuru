package androidx.sqlite.driver;

import android.database.sqlite.SQLiteDatabase;
import androidx.annotation.c1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: AndroidSQLiteConnection.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY_GROUP_PREFIX})
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Landroidx/sqlite/driver/a;", "Lu3/c;", "Landroid/database/sqlite/SQLiteDatabase;", "db", "<init>", "(Landroid/database/sqlite/SQLiteDatabase;)V", "", "h0", "()Z", "", "sql", "Lu3/f;", "F2", "(Ljava/lang/String;)Lu3/f;", "", "close", "()V", "a", "Landroid/database/sqlite/SQLiteDatabase;", "()Landroid/database/sqlite/SQLiteDatabase;", "sqlite-framework"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a implements u3.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final SQLiteDatabase f63242a;

    public a(@l SQLiteDatabase db2) {
        Intrinsics.p(db2, "db");
        this.f63242a = db2;
    }

    @Override // u3.c
    @l
    public u3.f F2(@l String sql) {
        Intrinsics.p(sql, "sql");
        if (this.f63242a.isOpen()) {
            return f.f63248d.a(new androidx.sqlite.db.framework.f(this.f63242a), sql);
        }
        u3.b.b(21, "connection is closed");
        throw null;
    }

    @l
    public final SQLiteDatabase a() {
        return this.f63242a;
    }

    @Override // u3.c, java.lang.AutoCloseable
    public void close() {
        this.f63242a.close();
    }

    @Override // u3.c
    public boolean h0() {
        return this.f63242a.inTransaction();
    }
}