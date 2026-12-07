package androidx.room.util;

import androidx.annotation.g0;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: StatementUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010 \n\u0002\b\u000f\n\u0002\u0010$\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\"\u0010\u0012\u001a\u00020\u00112\b\b\u0001\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0096\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\"\u0010\u0015\u001a\u00020\u00112\b\b\u0001\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0014H\u0096\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\"\u0010\u0018\u001a\u00020\u00112\b\b\u0001\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0017H\u0096\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\"\u0010\u001b\u001a\u00020\u00112\b\b\u0001\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u001aH\u0096\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\"\u0010\u001d\u001a\u00020\u00112\b\b\u0001\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000bH\u0096\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\"\u0010 \u001a\u00020\u00112\b\b\u0001\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u001fH\u0096\u0001¢\u0006\u0004\b \u0010!J\"\u0010\"\u001a\u00020\u00112\b\b\u0001\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0004H\u0096\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010$\u001a\u00020\u00112\b\b\u0001\u0010\u000e\u001a\u00020\u000bH\u0096\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010&\u001a\u00020\u000f2\b\b\u0001\u0010\u000e\u001a\u00020\u000bH\u0096\u0001¢\u0006\u0004\b&\u0010'J\u001a\u0010(\u001a\u00020\u00142\b\b\u0001\u0010\u000e\u001a\u00020\u000bH\u0096\u0001¢\u0006\u0004\b(\u0010)J\u001a\u0010*\u001a\u00020\u00172\b\b\u0001\u0010\u000e\u001a\u00020\u000bH\u0096\u0001¢\u0006\u0004\b*\u0010+J\u001a\u0010,\u001a\u00020\u001a2\b\b\u0001\u0010\u000e\u001a\u00020\u000bH\u0096\u0001¢\u0006\u0004\b,\u0010-J\u001a\u0010.\u001a\u00020\u000b2\b\b\u0001\u0010\u000e\u001a\u00020\u000bH\u0096\u0001¢\u0006\u0004\b.\u0010/J\u001a\u00100\u001a\u00020\u001f2\b\b\u0001\u0010\u000e\u001a\u00020\u000bH\u0096\u0001¢\u0006\u0004\b0\u00101J\u001a\u00102\u001a\u00020\u00042\b\b\u0001\u0010\u000e\u001a\u00020\u000bH\u0096\u0001¢\u0006\u0004\b2\u00103J\u001a\u00104\u001a\u00020\u001f2\b\b\u0001\u0010\u000e\u001a\u00020\u000bH\u0096\u0001¢\u0006\u0004\b4\u00101J\u0010\u00105\u001a\u00020\u000bH\u0096\u0001¢\u0006\u0004\b5\u00106J\u001a\u00107\u001a\u00020\u00042\b\b\u0001\u0010\u000e\u001a\u00020\u000bH\u0096\u0001¢\u0006\u0004\b7\u00103J\u0016\u00109\u001a\b\u0012\u0004\u0012\u00020\u000408H\u0096\u0001¢\u0006\u0004\b9\u0010:J\u001a\u0010;\u001a\u00020\u000b2\b\b\u0001\u0010\u000e\u001a\u00020\u000bH\u0096\u0001¢\u0006\u0004\b;\u0010/J\u0010\u0010<\u001a\u00020\u001fH\u0096\u0001¢\u0006\u0004\b<\u0010=J\u0010\u0010>\u001a\u00020\u0011H\u0096\u0001¢\u0006\u0004\b>\u0010?J\u0010\u0010@\u001a\u00020\u0011H\u0096\u0001¢\u0006\u0004\b@\u0010?J\u0010\u0010A\u001a\u00020\u0011H\u0096\u0001¢\u0006\u0004\bA\u0010?R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR \u0010K\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010J¨\u0006L"}, d2 = {"Landroidx/room/util/k;", "Lu3/f;", "delegate", "", "", "columnNames", "", "mapping", "<init>", "(Lu3/f;[Ljava/lang/String;[I)V", "name", "", "getColumnIndex", "(Ljava/lang/String;)I", "index", "", "value", "", "J", "(I[B)V", "", "S", "(ID)V", "", "F3", "(IF)V", "", "G", "(IJ)V", "c3", "(II)V", "", "p4", "(IZ)V", "X2", "(ILjava/lang/String;)V", "M", "(I)V", "getBlob", "(I)[B", "getDouble", "(I)D", "getFloat", "(I)F", "getLong", "(I)J", "getInt", "(I)I", "getBoolean", "(I)Z", "r4", "(I)Ljava/lang/String;", "isNull", "getColumnCount", "()I", "getColumnName", "", "getColumnNames", "()Ljava/util/List;", "A2", "y2", "()Z", "reset", "()V", "j0", "close", "a", "Lu3/f;", "b", "[Ljava/lang/String;", "c", "[I", "", "d", "Ljava/util/Map;", "columnNameToIndexMap", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStatementUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StatementUtil.kt\nandroidx/room/util/MappedColumnsSQLiteStatementWrapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,112:1\n1#2:113\n13537#3,3:114\n*S KotlinDebug\n*F\n+ 1 StatementUtil.kt\nandroidx/room/util/MappedColumnsSQLiteStatementWrapper\n*L\n99#1:114,3\n*E\n"})
public final class k implements u3.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final u3.f f62926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final String[] f62927b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final int[] f62928c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Map<String, Integer> f62929d;

    public k(@qd.l u3.f delegate, @qd.l String[] columnNames, @qd.l int[] mapping) {
        Intrinsics.p(delegate, "delegate");
        Intrinsics.p(columnNames, "columnNames");
        Intrinsics.p(mapping, "mapping");
        this.f62926a = delegate;
        this.f62927b = columnNames;
        this.f62928c = mapping;
        if (columnNames.length != mapping.length) {
            throw new IllegalArgumentException("Expected columnNames.size == mapping.size");
        }
        MapBuilder mapBuilder = new MapBuilder();
        int length = columnNames.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            mapBuilder.put(columnNames[i10], Integer.valueOf(this.f62928c[i11]));
            i10++;
            i11++;
        }
        int columnCount = this.f62926a.getColumnCount();
        for (int i12 = 0; i12 < columnCount; i12++) {
            if (!mapBuilder.containsKey(this.f62926a.getColumnName(i12))) {
                mapBuilder.put(this.f62926a.getColumnName(i12), Integer.valueOf(i12));
            }
        }
        this.f62929d = MapsKt.d(mapBuilder);
    }

    @Override // u3.f
    public int A2(@g0(from = 0) int i10) {
        return this.f62926a.A2(i10);
    }

    @Override // u3.f
    public void F3(@g0(from = 1) int i10, float f10) {
        this.f62926a.F3(i10, f10);
    }

    @Override // u3.f
    public void G(@g0(from = 1) int i10, long j10) {
        this.f62926a.G(i10, j10);
    }

    @Override // u3.f
    public void J(@g0(from = 1) int i10, @qd.l byte[] value) {
        Intrinsics.p(value, "value");
        this.f62926a.J(i10, value);
    }

    @Override // u3.f
    public void M(@g0(from = 1) int i10) {
        this.f62926a.M(i10);
    }

    @Override // u3.f
    public void S(@g0(from = 1) int i10, double d10) {
        this.f62926a.S(i10, d10);
    }

    @Override // u3.f
    public void X2(@g0(from = 1) int i10, @qd.l String value) {
        Intrinsics.p(value, "value");
        this.f62926a.X2(i10, value);
    }

    @Override // u3.f
    public void c3(@g0(from = 1) int i10, int i11) {
        this.f62926a.c3(i10, i11);
    }

    @Override // u3.f, java.lang.AutoCloseable
    public void close() {
        this.f62926a.close();
    }

    @Override // u3.f
    @qd.l
    public byte[] getBlob(@g0(from = 0) int i10) {
        return this.f62926a.getBlob(i10);
    }

    @Override // u3.f
    public boolean getBoolean(@g0(from = 0) int i10) {
        return this.f62926a.getBoolean(i10);
    }

    @Override // u3.f
    public int getColumnCount() {
        return this.f62926a.getColumnCount();
    }

    public final int getColumnIndex(@qd.l String name) {
        Intrinsics.p(name, "name");
        Integer num = this.f62929d.get(name);
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    @Override // u3.f
    @qd.l
    public String getColumnName(@g0(from = 0) int i10) {
        return this.f62926a.getColumnName(i10);
    }

    @Override // u3.f
    @qd.l
    public List<String> getColumnNames() {
        return this.f62926a.getColumnNames();
    }

    @Override // u3.f
    public double getDouble(@g0(from = 0) int i10) {
        return this.f62926a.getDouble(i10);
    }

    @Override // u3.f
    public float getFloat(@g0(from = 0) int i10) {
        return this.f62926a.getFloat(i10);
    }

    @Override // u3.f
    public int getInt(@g0(from = 0) int i10) {
        return this.f62926a.getInt(i10);
    }

    @Override // u3.f
    public long getLong(@g0(from = 0) int i10) {
        return this.f62926a.getLong(i10);
    }

    @Override // u3.f
    public boolean isNull(@g0(from = 0) int i10) {
        return this.f62926a.isNull(i10);
    }

    @Override // u3.f
    public void j0() {
        this.f62926a.j0();
    }

    @Override // u3.f
    public void p4(@g0(from = 1) int i10, boolean z10) {
        this.f62926a.p4(i10, z10);
    }

    @Override // u3.f
    @qd.l
    public String r4(@g0(from = 0) int i10) {
        return this.f62926a.r4(i10);
    }

    @Override // u3.f
    public void reset() {
        this.f62926a.reset();
    }

    @Override // u3.f
    public boolean y2() {
        return this.f62926a.y2();
    }
}