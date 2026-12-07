package u3;

import android.database.SQLException;
import androidx.activity.c1;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: SQLite.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\f\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\n\u0010\u000b\"\u0014\u0010\r\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0004\u0010\f\"\u0014\u0010\u000e\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\f\"\u0014\u0010\u0010\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\f\"\u0014\u0010\u0012\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\f\"\u0014\u0010\u0014\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\f¨\u0006\u0015"}, d2 = {"Lu3/c;", "", "sql", "", "a", "(Lu3/c;Ljava/lang/String;)V", "", "errorCode", "errorMsg", "", "b", "(ILjava/lang/String;)Ljava/lang/Void;", "I", "SQLITE_DATA_INTEGER", "SQLITE_DATA_FLOAT", "c", "SQLITE_DATA_TEXT", "d", "SQLITE_DATA_BLOB", "e", "SQLITE_DATA_NULL", "sqlite"}, k = 2, mv = {2, 1, 0}, xi = 48)
@JvmName(name = "SQLite")
@SourceDebugExtension({"SMAP\nSQLite.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SQLite.kt\nandroidx/sqlite/SQLite\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,69:1\n1#2:70\n*E\n"})
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f118879a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f118880b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f118881c = 3;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f118882d = 4;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f118883e = 5;

    public static final void a(@l c cVar, @l String sql) throws Exception {
        Intrinsics.p(cVar, "<this>");
        Intrinsics.p(sql, "sql");
        f fVarF2 = cVar.F2(sql);
        try {
            fVarF2.y2();
            c1.a(fVarF2);
        } finally {
        }
    }

    @l
    public static final Void b(int i10, @m String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Error code: " + i10);
        if (str != null) {
            sb2.append(", message: ".concat(str));
        }
        throw new SQLException(sb2.toString());
    }
}