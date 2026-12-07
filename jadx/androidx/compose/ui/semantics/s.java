package androidx.compose.ui.semantics;

import androidx.collection.i3;
import androidx.collection.j3;
import androidx.collection.k3;
import androidx.collection.r2;
import androidx.collection.s2;
import androidx.compose.animation.y2;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.platform.q2;
import java.util.Iterator;
import java.util.Map;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: SemanticsConfiguration.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0010&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010(\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u001a\u0012\u0016\u0012\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00030\u0002B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\n\u001a\u00028\u0000\"\u0004\b\u0000\u0010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0086\u0002¢\u0006\u0004\b\n\u0010\u000bJ/\u0010\u000e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f¢\u0006\u0004\b\u000e\u0010\u000fJ3\u0010\u0010\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u000e\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\f¢\u0006\u0004\b\u0010\u0010\u000fJ(\u0010\u0012\u001a\u001a\u0012\u0016\u0012\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00030\u0011H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J,\u0010\u0016\u001a\u00020\u0015\"\u0004\b\u0000\u0010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0014\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J$\u0010\u0019\u001a\u00020\u0018\"\u0004\b\u0000\u0010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0086\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0018H\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u0000H\u0000¢\u0006\u0004\b!\u0010\u001fJ\r\u0010\"\u001a\u00020\u0000¢\u0006\u0004\b\"\u0010#J\u001a\u0010%\u001a\u00020\u00182\b\u0010$\u001a\u0004\u0018\u00010\u0005H\u0096\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b+\u0010,R,\u00102\u001a\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050-8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R*\u00105\u001a\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u00104R\"\u00108\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u00107R\"\u0010>\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010\u001c\"\u0004\b<\u0010=R\"\u0010A\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010:\u001a\u0004\b?\u0010\u001c\"\u0004\b@\u0010=R \u0010E\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0018\u00010B8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bC\u0010D¨\u0006F"}, d2 = {"Landroidx/compose/ui/semantics/s;", "Landroidx/compose/ui/semantics/k0;", "", "", "Landroidx/compose/ui/semantics/j0;", "", "<init>", "()V", "T", "key", "l", "(Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;", "Lkotlin/Function0;", "defaultValue", "n", "(Landroidx/compose/ui/semantics/j0;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "o", "", "iterator", "()Ljava/util/Iterator;", "value", "", "b", "(Landroidx/compose/ui/semantics/j0;Ljava/lang/Object;)V", "", "e", "(Landroidx/compose/ui/semantics/j0;)Z", "i", "()Z", "child", "w", "(Landroidx/compose/ui/semantics/s;)V", "peer", "c", "j", "()Landroidx/compose/ui/semantics/s;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Landroidx/collection/r2;", "a", "Landroidx/collection/r2;", "q", "()Landroidx/collection/r2;", "props", "", "Ljava/util/Map;", "mapWrapper", "Landroidx/collection/s2;", "Landroidx/collection/s2;", "_accessibilityExtraKeys", "d", "Z", "t", "z", "(Z)V", "isMergingSemanticsOfDescendants", "s", "x", "isClearingSemantics", "Landroidx/collection/j3;", "m", "()Landroidx/collection/j3;", "accessibilityExtraKeys", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nSemanticsConfiguration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsConfiguration.kt\nandroidx/compose/ui/semantics/SemanticsConfiguration\n+ 2 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,210:1\n320#2:211\n320#2:212\n320#2:213\n385#2:215\n357#2,4:216\n329#2,6:220\n339#2,3:227\n342#2,9:231\n361#2:240\n386#2:241\n357#2,4:242\n329#2,6:246\n339#2,3:253\n342#2,9:257\n361#2:266\n357#2,4:267\n329#2,6:271\n339#2,3:278\n342#2,9:282\n361#2:291\n357#2,4:292\n329#2,6:296\n339#2,3:303\n342#2,9:307\n361#2:316\n1#3:214\n1399#4:226\n1270#4:230\n1399#4:252\n1270#4:256\n1399#4:277\n1270#4:281\n1399#4:302\n1270#4:306\n*S KotlinDebug\n*F\n+ 1 SemanticsConfiguration.kt\nandroidx/compose/ui/semantics/SemanticsConfiguration\n*L\n48#1:211\n56#1:212\n62#1:213\n90#1:215\n90#1:216,4\n90#1:220,6\n90#1:227,3\n90#1:231,9\n90#1:240\n90#1:241\n112#1:242,4\n112#1:246,6\n112#1:253,3\n112#1:257,9\n112#1:266\n139#1:267,4\n139#1:271,6\n139#1:278,3\n139#1:282,9\n139#1:291\n196#1:292,4\n196#1:296,6\n196#1:303,3\n196#1:307,9\n196#1:316\n90#1:226\n90#1:230\n112#1:252\n112#1:256\n139#1:277\n139#1:281\n196#1:302\n196#1:306\n*E\n"})
public final class s implements k0, Iterable<Map.Entry<? extends j0<?>, ? extends Object>>, KMappedMarker {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f36044f = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final r2<j0<?>, Object> f36045a = i3.u();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private Map<j0<?>, ? extends Object> f36046b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private s2<j0<?>> f36047c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f36048d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f36049e;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.ui.semantics.k0
    public <T> void b(@qd.l j0<T> j0Var, T t10) {
        if ((t10 instanceof a) && this.f36045a.g(j0Var)) {
            Object objP = this.f36045a.p(j0Var);
            Intrinsics.n(objP, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
            a aVar = (a) objP;
            r2<j0<?>, Object> r2Var = this.f36045a;
            a aVar2 = (a) t10;
            String strB = aVar2.b();
            if (strB == null) {
                strB = aVar.b();
            }
            Function functionA = aVar2.a();
            if (functionA == null) {
                functionA = aVar.a();
            }
            r2Var.q0(j0Var, new a(strB, functionA));
        } else {
            this.f36045a.q0(j0Var, t10);
        }
        if (j0Var.a() != null) {
            if (this.f36047c == null) {
                this.f36047c = k3.b();
            }
            s2<j0<?>> s2Var = this.f36047c;
            if (s2Var != null) {
                s2Var.C(j0Var);
            }
        }
    }

    public final void c(@qd.l s sVar) {
        int i10;
        if (sVar.f36048d) {
            this.f36048d = true;
        }
        if (sVar.f36049e) {
            this.f36049e = true;
        }
        r2<j0<?>, Object> r2Var = sVar.f36045a;
        Object[] objArr = r2Var.f6001b;
        Object[] objArr2 = r2Var.f6002c;
        long[] jArr = r2Var.f6000a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i11 = 0;
        while (true) {
            long j10 = jArr[i11];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i12 = 8;
                int i13 = 8 - ((~(i11 - length)) >>> 31);
                int i14 = 0;
                while (i14 < i13) {
                    if ((255 & j10) < 128) {
                        int i15 = (i11 << 3) + i14;
                        Object obj = objArr[i15];
                        Object obj2 = objArr2[i15];
                        j0 j0Var = (j0) obj;
                        if (!this.f36045a.f(j0Var)) {
                            this.f36045a.q0(j0Var, obj2);
                        } else if (obj2 instanceof a) {
                            Object objP = this.f36045a.p(j0Var);
                            Intrinsics.n(objP, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
                            a aVar = (a) objP;
                            r2<j0<?>, Object> r2Var2 = this.f36045a;
                            String strB = aVar.b();
                            if (strB == null) {
                                strB = ((a) obj2).b();
                            }
                            i10 = i12;
                            String str = strB;
                            Function functionA = aVar.a();
                            if (functionA == null) {
                                functionA = ((a) obj2).a();
                            }
                            r2Var2.q0(j0Var, new a(str, functionA));
                        }
                        i10 = i12;
                    } else {
                        i10 = i12;
                    }
                    j10 >>= i10;
                    i14++;
                    i12 = i10;
                }
                if (i13 != i12) {
                    return;
                }
            }
            if (i11 == length) {
                return;
            } else {
                i11++;
            }
        }
    }

    public final <T> boolean e(@qd.l j0<T> j0Var) {
        return this.f36045a.g(j0Var);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return Intrinsics.g(this.f36045a, sVar.f36045a) && this.f36048d == sVar.f36048d && this.f36049e == sVar.f36049e;
    }

    public int hashCode() {
        return Boolean.hashCode(this.f36049e) + y2.a(this.f36048d, this.f36045a.hashCode() * 31, 31);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i() {
        r2<j0<?>, Object> r2Var = this.f36045a;
        Object[] objArr = r2Var.f6001b;
        Object[] objArr2 = r2Var.f6002c;
        long[] jArr = r2Var.f6000a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128) {
                            int i13 = (i10 << 3) + i12;
                            Object obj = objArr[i13];
                            Object obj2 = objArr2[i13];
                            if (((j0) obj).e()) {
                                return true;
                            }
                        }
                        j10 >>= 8;
                    }
                    if (i11 != 8) {
                        break;
                    }
                    if (i10 == length) {
                        break;
                    }
                    i10++;
                }
            }
        }
        return false;
    }

    @Override // java.lang.Iterable
    @qd.l
    public Iterator<Map.Entry<? extends j0<?>, ? extends Object>> iterator() {
        Map<j0<?>, ? extends Object> mapE = this.f36046b;
        if (mapE == null) {
            mapE = this.f36045a.e();
            this.f36046b = mapE;
        }
        return mapE.entrySet().iterator();
    }

    @qd.l
    public final s j() {
        s sVar = new s();
        sVar.f36048d = this.f36048d;
        sVar.f36049e = this.f36049e;
        sVar.f36045a.g0(this.f36045a);
        return sVar;
    }

    public final <T> T l(@qd.l j0<T> j0Var) {
        T t10 = (T) this.f36045a.p(j0Var);
        if (t10 != null) {
            return t10;
        }
        throw new IllegalStateException("Key not present: " + j0Var + " - consider getOrElse or getOrNull");
    }

    @qd.m
    public final j3<j0<?>> m() {
        return this.f36047c;
    }

    public final <T> T n(@qd.l j0<T> j0Var, @qd.l Function0<? extends T> function0) {
        T t10 = (T) this.f36045a.p(j0Var);
        return t10 == null ? function0.invoke() : t10;
    }

    @qd.m
    public final <T> T o(@qd.l j0<T> j0Var, @qd.l Function0<? extends T> function0) {
        T t10 = (T) this.f36045a.p(j0Var);
        return t10 == null ? function0.invoke() : t10;
    }

    @qd.l
    public final r2<j0<?>, Object> q() {
        return this.f36045a;
    }

    public final boolean s() {
        return this.f36049e;
    }

    public final boolean t() {
        return this.f36048d;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0079 A[PHI: r2
      0x0079: PHI (r2v6 java.lang.String) = (r2v5 java.lang.String), (r2v7 java.lang.String) binds: [B:13:0x0040, B:20:0x0077] A[DONT_GENERATE, DONT_INLINE]] */
    @qd.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        if (this.f36048d) {
            sb2.append("mergeDescendants=true");
            str = ", ";
        } else {
            str = "";
        }
        if (this.f36049e) {
            sb2.append(str);
            sb2.append("isClearingSemantics=true");
            str = ", ";
        }
        r2<j0<?>, Object> r2Var = this.f36045a;
        Object[] objArr = r2Var.f6001b;
        Object[] objArr2 = r2Var.f6002c;
        long[] jArr = r2Var.f6000a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128) {
                            int i13 = (i10 << 3) + i12;
                            Object obj = objArr[i13];
                            Object obj2 = objArr2[i13];
                            sb2.append(str);
                            sb2.append(((j0) obj).c());
                            sb2.append(" : ");
                            sb2.append(obj2);
                            str = ", ";
                        }
                        j10 >>= 8;
                    }
                    if (i11 != 8) {
                        break;
                    }
                    if (i10 == length) {
                        break;
                    }
                    i10++;
                }
            }
        }
        return q2.b(this, null) + "{ " + ((Object) sb2) + " }";
    }

    public final void w(@qd.l s sVar) {
        r2<j0<?>, Object> r2Var = sVar.f36045a;
        Object[] objArr = r2Var.f6001b;
        Object[] objArr2 = r2Var.f6002c;
        long[] jArr = r2Var.f6000a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        int i13 = (i10 << 3) + i12;
                        Object obj = objArr[i13];
                        Object obj2 = objArr2[i13];
                        j0 j0Var = (j0) obj;
                        Object objP = this.f36045a.p(j0Var);
                        Intrinsics.n(j0Var, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsPropertyKey<kotlin.Any?>");
                        Object objF = j0Var.f(objP, obj2);
                        if (objF != null) {
                            this.f36045a.q0(j0Var, objF);
                        }
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    public final void x(boolean z10) {
        this.f36049e = z10;
    }

    public final void z(boolean z10) {
        this.f36048d = z10;
    }
}