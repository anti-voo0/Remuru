package androidx.room;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RoomRawQuery.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0010 \n\u0002\b\u0006\b\u0002\u0018\u0000 ;2\u00020\u0001:\u0001<B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0018\u0010\u0012J\u0017\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u001dH\u0016¢\u0006\u0004\b \u0010\u001fJ\"\u0010\"\u001a\u00020\u001d2\b\b\u0001\u0010\u0006\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b\"\u0010#J\"\u0010$\u001a\u00020\u001d2\b\b\u0001\u0010\u0006\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\nH\u0096\u0001¢\u0006\u0004\b$\u0010%J\"\u0010'\u001a\u00020\u001d2\b\b\u0001\u0010\u0006\u001a\u00020\u00052\u0006\u0010!\u001a\u00020&H\u0096\u0001¢\u0006\u0004\b'\u0010(J\"\u0010)\u001a\u00020\u001d2\b\b\u0001\u0010\u0006\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b)\u0010*J\"\u0010+\u001a\u00020\u001d2\b\b\u0001\u0010\u0006\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u0005H\u0096\u0001¢\u0006\u0004\b+\u0010,J\"\u0010-\u001a\u00020\u001d2\b\b\u0001\u0010\u0006\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u0013H\u0096\u0001¢\u0006\u0004\b-\u0010.J\"\u0010/\u001a\u00020\u001d2\b\b\u0001\u0010\u0006\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u0010H\u0096\u0001¢\u0006\u0004\b/\u00100J\u001a\u00101\u001a\u00020\u001d2\b\b\u0001\u0010\u0006\u001a\u00020\u0005H\u0096\u0001¢\u0006\u0004\b1\u00102J\u001a\u00103\u001a\u00020&2\b\b\u0001\u0010\u0006\u001a\u00020\u0005H\u0096\u0001¢\u0006\u0004\b3\u00104J\u001a\u00105\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0005H\u0096\u0001¢\u0006\u0004\b5\u0010\u001aJ\u001a\u00106\u001a\u00020\u00132\b\b\u0001\u0010\u0006\u001a\u00020\u0005H\u0096\u0001¢\u0006\u0004\b6\u0010\u0015J\u0016\u00108\u001a\b\u0012\u0004\u0012\u00020\u001007H\u0096\u0001¢\u0006\u0004\b8\u00109J\u0010\u0010:\u001a\u00020\u001dH\u0096\u0001¢\u0006\u0004\b:\u0010\u001f¨\u0006="}, d2 = {"Landroidx/room/h;", "Lu3/f;", "delegate", "<init>", "(Lu3/f;)V", "", "index", "", "getBlob", "(I)[B", "", "getDouble", "(I)D", "", "getLong", "(I)J", "", "r4", "(I)Ljava/lang/String;", "", "isNull", "(I)Z", "getColumnCount", "()I", "getColumnName", "A2", "(I)I", "y2", "()Z", "", "reset", "()V", "close", "value", "J", "(I[B)V", "S", "(ID)V", "", "F3", "(IF)V", "G", "(IJ)V", "c3", "(II)V", "p4", "(IZ)V", "X2", "(ILjava/lang/String;)V", "M", "(I)V", "getFloat", "(I)F", "getInt", "getBoolean", "", "getColumnNames", "()Ljava/util/List;", "j0", "b", "a", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class h implements u3.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ u3.f f62337a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final String f62336c = "Only bind*() calls are allowed on the RoomRawQuery received statement.";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f62335b = new a();

    /* JADX INFO: compiled from: RoomRawQuery.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/room/h$a;", "", "<init>", "()V", "", "ONLY_BIND_CALLS_ALLOWED_ERROR", "Ljava/lang/String;", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public h(@qd.l u3.f delegate) {
        Intrinsics.p(delegate, "delegate");
        this.f62337a = delegate;
    }

    @Override // u3.f
    public int A2(int i10) {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override // u3.f
    public void F3(@androidx.annotation.g0(from = 1) int i10, float f10) {
        this.f62337a.F3(i10, f10);
    }

    @Override // u3.f
    public void G(@androidx.annotation.g0(from = 1) int i10, long j10) {
        this.f62337a.G(i10, j10);
    }

    @Override // u3.f
    public void J(@androidx.annotation.g0(from = 1) int i10, @qd.l byte[] value) {
        Intrinsics.p(value, "value");
        this.f62337a.J(i10, value);
    }

    @Override // u3.f
    public void M(@androidx.annotation.g0(from = 1) int i10) {
        this.f62337a.M(i10);
    }

    @Override // u3.f
    public void S(@androidx.annotation.g0(from = 1) int i10, double d10) {
        this.f62337a.S(i10, d10);
    }

    @Override // u3.f
    public void X2(@androidx.annotation.g0(from = 1) int i10, @qd.l String value) {
        Intrinsics.p(value, "value");
        this.f62337a.X2(i10, value);
    }

    @Override // u3.f
    public void c3(@androidx.annotation.g0(from = 1) int i10, int i11) {
        this.f62337a.c3(i10, i11);
    }

    @Override // u3.f, java.lang.AutoCloseable
    public void close() {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override // u3.f
    @qd.l
    public byte[] getBlob(int i10) {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override // u3.f
    public boolean getBoolean(@androidx.annotation.g0(from = 0) int i10) {
        return this.f62337a.getBoolean(i10);
    }

    @Override // u3.f
    public int getColumnCount() {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override // u3.f
    @qd.l
    public String getColumnName(int i10) {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override // u3.f
    @qd.l
    public List<String> getColumnNames() {
        return this.f62337a.getColumnNames();
    }

    @Override // u3.f
    public double getDouble(int i10) {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override // u3.f
    public float getFloat(@androidx.annotation.g0(from = 0) int i10) {
        return this.f62337a.getFloat(i10);
    }

    @Override // u3.f
    public int getInt(@androidx.annotation.g0(from = 0) int i10) {
        return this.f62337a.getInt(i10);
    }

    @Override // u3.f
    public long getLong(int i10) {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override // u3.f
    public boolean isNull(int i10) {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override // u3.f
    public void j0() {
        this.f62337a.j0();
    }

    @Override // u3.f
    public void p4(@androidx.annotation.g0(from = 1) int i10, boolean z10) {
        this.f62337a.p4(i10, z10);
    }

    @Override // u3.f
    @qd.l
    public String r4(int i10) {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override // u3.f
    public void reset() {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override // u3.f
    public boolean y2() {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }
}