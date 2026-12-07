package androidx.sqlite.driver;

import android.database.sqlite.SQLiteDatabase;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: AndroidSQLiteDriver.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\r\u001a\u00020\t8WX\u0096\u0004¢\u0006\f\u0012\u0004\b\f\u0010\u0003\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Landroidx/sqlite/driver/b;", "Lu3/d;", "<init>", "()V", "", "fileName", "Lu3/c;", "a", "(Ljava/lang/String;)Lu3/c;", "", "b", "()Z", "c", "hasConnectionPool", "sqlite-framework"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b implements u3.d {
    public static /* synthetic */ void c() {
    }

    @Override // u3.d
    @l
    public u3.c a(@l String fileName) {
        Intrinsics.p(fileName, "fileName");
        SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase = SQLiteDatabase.openOrCreateDatabase(fileName, (SQLiteDatabase.CursorFactory) null);
        Intrinsics.m(sQLiteDatabaseOpenOrCreateDatabase);
        return new d(new androidx.sqlite.db.framework.f(sQLiteDatabaseOpenOrCreateDatabase));
    }

    @Override // u3.d
    @JvmName(name = "hasConnectionPool")
    public boolean b() {
        return true;
    }
}