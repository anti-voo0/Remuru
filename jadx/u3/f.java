package u3;

import androidx.annotation.g0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;

/* JADX INFO: compiled from: SQLiteStatement.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010 \n\u0002\b\n\bf\u0018\u00002\u00060\u0001j\u0002`\u0002J!\u0010\b\u001a\u00020\u00072\b\b\u0001\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000b\u001a\u00020\u00072\b\b\u0001\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000e\u001a\u00020\u00072\b\b\u0001\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0011\u001a\u00020\u00072\b\b\u0001\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0013\u001a\u00020\u00072\b\b\u0001\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001a\u00020\u00072\b\b\u0001\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0019\u001a\u00020\u00072\b\b\u0001\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0018H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001b\u001a\u00020\u00072\b\b\u0001\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001d\u001a\u00020\u00052\b\b\u0001\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010\u001f\u001a\u00020\n2\b\b\u0001\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010!\u001a\u00020\r2\b\b\u0001\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b!\u0010\"J\u0019\u0010#\u001a\u00020\u00102\b\b\u0001\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b#\u0010$J\u0019\u0010%\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b%\u0010&J\u0019\u0010'\u001a\u00020\u00152\b\b\u0001\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b'\u0010(J\u0019\u0010)\u001a\u00020\u00182\b\b\u0001\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b)\u0010*J\u0019\u0010+\u001a\u00020\u00152\b\b\u0001\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b+\u0010(J\u000f\u0010,\u001a\u00020\u0003H&¢\u0006\u0004\b,\u0010-J\u0019\u0010.\u001a\u00020\u00182\b\b\u0001\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b.\u0010*J\u0015\u00100\u001a\b\u0012\u0004\u0012\u00020\u00180/H\u0016¢\u0006\u0004\b0\u00101J\u0019\u00102\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b2\u0010&J\u000f\u00103\u001a\u00020\u0015H&¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0007H&¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0007H&¢\u0006\u0004\b7\u00106J\u000f\u00108\u001a\u00020\u0007H&¢\u0006\u0004\b8\u00106ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u00069À\u0006\u0001"}, d2 = {"Lu3/f;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "", "index", "", "value", "", "J", "(I[B)V", "", "S", "(ID)V", "", "F3", "(IF)V", "", "G", "(IJ)V", "c3", "(II)V", "", "p4", "(IZ)V", "", "X2", "(ILjava/lang/String;)V", "M", "(I)V", "getBlob", "(I)[B", "getDouble", "(I)D", "getFloat", "(I)F", "getLong", "(I)J", "getInt", "(I)I", "getBoolean", "(I)Z", "r4", "(I)Ljava/lang/String;", "isNull", "getColumnCount", "()I", "getColumnName", "", "getColumnNames", "()Ljava/util/List;", "A2", "y2", "()Z", "reset", "()V", "j0", "close", "sqlite"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSQLiteStatement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SQLiteStatement.kt\nandroidx/sqlite/SQLiteStatement\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,233:1\n1#2:234\n*E\n"})
public interface f extends AutoCloseable {
    int A2(@g0(from = 0) int i10);

    default void F3(@g0(from = 1) int i10, float f10) {
        S(i10, f10);
    }

    void G(@g0(from = 1) int i10, long j10);

    void J(@g0(from = 1) int i10, @l byte[] bArr);

    void M(@g0(from = 1) int i10);

    void S(@g0(from = 1) int i10, double d10);

    void X2(@g0(from = 1) int i10, @l String str);

    default void c3(@g0(from = 1) int i10, int i11) {
        G(i10, i11);
    }

    @Override // java.lang.AutoCloseable
    void close();

    @l
    byte[] getBlob(@g0(from = 0) int i10);

    default boolean getBoolean(@g0(from = 0) int i10) {
        return getLong(i10) != 0;
    }

    int getColumnCount();

    @l
    String getColumnName(@g0(from = 0) int i10);

    @l
    default List<String> getColumnNames() {
        int columnCount = getColumnCount();
        ArrayList arrayList = new ArrayList(columnCount);
        for (int i10 = 0; i10 < columnCount; i10++) {
            arrayList.add(getColumnName(i10));
        }
        return arrayList;
    }

    double getDouble(@g0(from = 0) int i10);

    default float getFloat(@g0(from = 0) int i10) {
        return (float) getDouble(i10);
    }

    default int getInt(@g0(from = 0) int i10) {
        return (int) getLong(i10);
    }

    long getLong(@g0(from = 0) int i10);

    boolean isNull(@g0(from = 0) int i10);

    void j0();

    default void p4(@g0(from = 1) int i10, boolean z10) {
        G(i10, z10 ? 1L : 0L);
    }

    @l
    String r4(@g0(from = 0) int i10);

    void reset();

    boolean y2();
}