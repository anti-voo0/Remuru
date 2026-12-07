package androidx.room.paging;

import android.database.Cursor;
import androidx.annotation.c1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: CursorSQLiteStatement.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY_GROUP})
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0001\n\u0002\b\u000e\b\u0007\u0018\u0000 &2\u00020\u0001:\u0001$B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u0013J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u001eH\u0016¢\u0006\u0004\b!\u0010 J\u001f\u0010$\u001a\u00020#2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\bH\u0016¢\u0006\u0004\b$\u0010%J\u001f\u0010&\u001a\u00020#2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u000bH\u0016¢\u0006\u0004\b&\u0010'J\u001f\u0010(\u001a\u00020#2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u000eH\u0016¢\u0006\u0004\b(\u0010)J\u001f\u0010*\u001a\u00020#2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u0011H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020#2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020#H\u0016¢\u0006\u0004\b.\u0010/R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u00100¨\u00061"}, d2 = {"Landroidx/room/paging/c;", "Lu3/f;", "Landroid/database/Cursor;", "cursor", "<init>", "(Landroid/database/Cursor;)V", "", "index", "", "getBlob", "(I)[B", "", "getDouble", "(I)D", "", "getLong", "(I)J", "", "r4", "(I)Ljava/lang/String;", "", "isNull", "(I)Z", "getColumnCount", "()I", "getColumnName", "A2", "(I)I", "y2", "()Z", "", "reset", "()V", "close", "value", "", "a", "(I[B)Ljava/lang/Void;", "b", "(ID)Ljava/lang/Void;", "c", "(IJ)Ljava/lang/Void;", "e", "(ILjava/lang/String;)Ljava/lang/Void;", "d", "(I)Ljava/lang/Void;", "f", "()Ljava/lang/Void;", "Landroid/database/Cursor;", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class c implements u3.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    public static final a f62545b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final Cursor f62546a;

    /* JADX INFO: compiled from: CursorSQLiteStatement.android.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/room/paging/c$a;", "", "<init>", "()V", "Landroid/database/Cursor;", "", "index", "b", "(Landroid/database/Cursor;I)I", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int b(Cursor cursor, int i10) {
            int type = cursor.getType(i10);
            int type2 = cursor.getType(i10);
            if (type2 == 0) {
                return 5;
            }
            int i11 = 1;
            if (type2 != 1) {
                i11 = 2;
                if (type2 != 2) {
                    i11 = 3;
                    if (type2 != 3) {
                        if (type2 == 4) {
                            return 4;
                        }
                        throw new IllegalStateException(("Unknown field type: " + type).toString());
                    }
                }
            }
            return i11;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public c(@l Cursor cursor) {
        Intrinsics.p(cursor, "cursor");
        this.f62546a = cursor;
    }

    @Override // u3.f
    public int A2(int i10) {
        return f62545b.b(this.f62546a, i10);
    }

    @Override // u3.f
    public /* bridge */ /* synthetic */ void G(int i10, long j10) {
        c(i10, j10);
        throw null;
    }

    @Override // u3.f
    public /* bridge */ /* synthetic */ void J(int i10, byte[] bArr) {
        a(i10, bArr);
        throw null;
    }

    @Override // u3.f
    public /* bridge */ /* synthetic */ void M(int i10) {
        d(i10);
        throw null;
    }

    @Override // u3.f
    public /* bridge */ /* synthetic */ void S(int i10, double d10) {
        b(i10, d10);
        throw null;
    }

    @Override // u3.f
    public /* bridge */ /* synthetic */ void X2(int i10, String str) {
        e(i10, str);
        throw null;
    }

    @l
    public Void a(int i10, @l byte[] value) {
        Intrinsics.p(value, "value");
        throw new IllegalStateException("Only get*() calls are allowed on a Cursor backed SQLiteStatement");
    }

    @l
    public Void b(int i10, double d10) {
        throw new IllegalStateException("Only get*() calls are allowed on a Cursor backed SQLiteStatement");
    }

    @l
    public Void c(int i10, long j10) {
        throw new IllegalStateException("Only get*() calls are allowed on a Cursor backed SQLiteStatement");
    }

    @Override // u3.f, java.lang.AutoCloseable
    public void close() {
        this.f62546a.close();
    }

    @l
    public Void d(int i10) {
        throw new IllegalStateException("Only get*() calls are allowed on a Cursor backed SQLiteStatement");
    }

    @l
    public Void e(int i10, @l String value) {
        Intrinsics.p(value, "value");
        throw new IllegalStateException("Only get*() calls are allowed on a Cursor backed SQLiteStatement");
    }

    @l
    public Void f() {
        throw new IllegalStateException("Only get*() calls are allowed on a Cursor backed SQLiteStatement");
    }

    @Override // u3.f
    @l
    public byte[] getBlob(int i10) {
        byte[] blob = this.f62546a.getBlob(i10);
        Intrinsics.o(blob, "getBlob(...)");
        return blob;
    }

    @Override // u3.f
    public int getColumnCount() {
        return this.f62546a.getColumnCount();
    }

    @Override // u3.f
    @l
    public String getColumnName(int i10) {
        String columnName = this.f62546a.getColumnName(i10);
        Intrinsics.o(columnName, "getColumnName(...)");
        return columnName;
    }

    @Override // u3.f
    public double getDouble(int i10) {
        return this.f62546a.getDouble(i10);
    }

    @Override // u3.f
    public long getLong(int i10) {
        return this.f62546a.getLong(i10);
    }

    @Override // u3.f
    public boolean isNull(int i10) {
        return this.f62546a.isNull(i10);
    }

    @Override // u3.f
    public /* bridge */ /* synthetic */ void j0() {
        f();
        throw null;
    }

    @Override // u3.f
    @l
    public String r4(int i10) {
        String string = this.f62546a.getString(i10);
        Intrinsics.o(string, "getString(...)");
        return string;
    }

    @Override // u3.f
    public void reset() {
        this.f62546a.moveToPosition(-1);
    }

    @Override // u3.f
    public boolean y2() {
        return this.f62546a.moveToNext();
    }
}