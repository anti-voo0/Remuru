package okio;

import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.reflect.KClasses;

/* JADX INFO: compiled from: FileMetadata.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0014\u0018\u00002\u00020\u0001Bq\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\u0018\b\u0002\u0010\u000e\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r\u0012\u0004\u0012\u00020\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0013\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0011*\u00020\u00012\u000e\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\r¢\u0006\u0004\b\u0013\u0010\u0014Jw\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\u0018\b\u0002\u0010\u000e\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r\u0012\u0004\u0012\u00020\u00010\f¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001e\u0010\u001cR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b&\u0010#\u001a\u0004\b\"\u0010%R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b'\u0010#\u001a\u0004\b(\u0010%R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b(\u0010#\u001a\u0004\b'\u0010%R'\u0010\u000e\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r\u0012\u0004\u0012\u00020\u00010\f8\u0006¢\u0006\f\n\u0004\b$\u0010)\u001a\u0004\b&\u0010*¨\u0006+"}, d2 = {"Lokio/u;", "", "", "isRegularFile", "isDirectory", "Lokio/s0;", "symlinkTarget", "", "size", "createdAtMillis", "lastModifiedAtMillis", "lastAccessedAtMillis", "", "Lkotlin/reflect/KClass;", "extras", "<init>", "(ZZLokio/s0;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/util/Map;)V", "T", "type", "c", "(Lkotlin/reflect/KClass;)Ljava/lang/Object;", "a", "(ZZLokio/s0;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/util/Map;)Lokio/u;", "", "toString", "()Ljava/lang/String;", "Z", "k", "()Z", "b", "j", "Lokio/s0;", "i", "()Lokio/s0;", "d", "Ljava/lang/Long;", "h", "()Ljava/lang/Long;", "e", "f", "g", "Ljava/util/Map;", "()Ljava/util/Map;", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f115947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f115948b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final s0 f115949c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private final Long f115950d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private final Long f115951e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private final Long f115952f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private final Long f115953g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final Map<KClass<?>, Object> f115954h;

    public u() {
        this(false, false, null, null, null, null, null, null, 255, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ u b(u uVar, boolean z10, boolean z11, s0 s0Var, Long l10, Long l11, Long l12, Long l13, Map map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = uVar.f115947a;
        }
        if ((i10 & 2) != 0) {
            z11 = uVar.f115948b;
        }
        if ((i10 & 4) != 0) {
            s0Var = uVar.f115949c;
        }
        if ((i10 & 8) != 0) {
            l10 = uVar.f115950d;
        }
        if ((i10 & 16) != 0) {
            l11 = uVar.f115951e;
        }
        if ((i10 & 32) != 0) {
            l12 = uVar.f115952f;
        }
        if ((i10 & 64) != 0) {
            l13 = uVar.f115953g;
        }
        if ((i10 & 128) != 0) {
            map = uVar.f115954h;
        }
        Long l14 = l13;
        Map map2 = map;
        Long l15 = l11;
        Long l16 = l12;
        return uVar.a(z10, z11, s0Var, l10, l15, l16, l14, map2);
    }

    @qd.l
    public final u a(boolean z10, boolean z11, @qd.m s0 s0Var, @qd.m Long l10, @qd.m Long l11, @qd.m Long l12, @qd.m Long l13, @qd.l Map<KClass<?>, ? extends Object> extras) {
        Intrinsics.p(extras, "extras");
        return new u(z10, z11, s0Var, l10, l11, l12, l13, extras);
    }

    @qd.m
    public final <T> T c(@qd.l KClass<? extends T> type) {
        Intrinsics.p(type, "type");
        T t10 = (T) this.f115954h.get(type);
        if (t10 == null) {
            return null;
        }
        KClasses.a(type, t10);
        return t10;
    }

    @qd.m
    public final Long d() {
        return this.f115951e;
    }

    @qd.l
    public final Map<KClass<?>, Object> e() {
        return this.f115954h;
    }

    @qd.m
    public final Long f() {
        return this.f115953g;
    }

    @qd.m
    public final Long g() {
        return this.f115952f;
    }

    @qd.m
    public final Long h() {
        return this.f115950d;
    }

    @qd.m
    public final s0 i() {
        return this.f115949c;
    }

    public final boolean j() {
        return this.f115948b;
    }

    public final boolean k() {
        return this.f115947a;
    }

    @qd.l
    public String toString() {
        ArrayList arrayList = new ArrayList();
        if (this.f115947a) {
            arrayList.add("isRegularFile");
        }
        if (this.f115948b) {
            arrayList.add("isDirectory");
        }
        if (this.f115950d != null) {
            arrayList.add("byteCount=" + this.f115950d);
        }
        if (this.f115951e != null) {
            arrayList.add("createdAt=" + this.f115951e);
        }
        if (this.f115952f != null) {
            arrayList.add("lastModifiedAt=" + this.f115952f);
        }
        if (this.f115953g != null) {
            arrayList.add("lastAccessedAt=" + this.f115953g);
        }
        if (!this.f115954h.isEmpty()) {
            arrayList.add("extras=" + this.f115954h);
        }
        return CollectionsKt.r3(arrayList, ", ", "FileMetadata(", ")", 0, null, null, 56, null);
    }

    public u(boolean z10, boolean z11, @qd.m s0 s0Var, @qd.m Long l10, @qd.m Long l11, @qd.m Long l12, @qd.m Long l13, @qd.l Map<KClass<?>, ? extends Object> extras) {
        Intrinsics.p(extras, "extras");
        this.f115947a = z10;
        this.f115948b = z11;
        this.f115949c = s0Var;
        this.f115950d = l10;
        this.f115951e = l11;
        this.f115952f = l12;
        this.f115953g = l13;
        this.f115954h = MapsKt.D0(extras);
    }

    public /* synthetic */ u(boolean z10, boolean z11, s0 s0Var, Long l10, Long l11, Long l12, Long l13, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11, (i10 & 4) != 0 ? null : s0Var, (i10 & 8) != 0 ? null : l10, (i10 & 16) != 0 ? null : l11, (i10 & 32) != 0 ? null : l12, (i10 & 64) != 0 ? null : l13, (i10 & 128) != 0 ? MapsKt.z() : map);
    }
}