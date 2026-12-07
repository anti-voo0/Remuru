package androidx.compose.runtime.tooling;

import androidx.compose.runtime.c6;
import androidx.compose.runtime.internal.y0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ComposeStackTraceBuilder.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0003\b!\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0010\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0014\u001a\u00020\u0013*\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\r0\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ3\u0010\u001f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u001d\u001a\u0004\u0018\u00010\u00012\b\u0010\u0016\u001a\u0004\u0018\u00010\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010#\u001a\u0004\u0018\u00010\u00062\u0006\u0010\"\u001a\u00020!H&¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!H&¢\u0006\u0004\b%\u0010&R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\r0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010(¨\u0006*"}, d2 = {"Landroidx/compose/runtime/tooling/b;", "", "<init>", "()V", "", "groupKey", "Le0/d;", "groupSourceInformation", "child", "", "b", "(ILe0/d;Ljava/lang/Object;)V", "targetChild", "Landroidx/compose/runtime/tooling/d;", "c", "(ILe0/d;Ljava/lang/Object;)Landroidx/compose/runtime/tooling/d;", "group", "h", "(Ljava/lang/Object;)Le0/d;", "", "e", "(Le0/d;)Z", "sourceInformation", "target", "a", "(ILe0/d;Ljava/lang/Object;)Z", "", "i", "()Ljava/util/List;", "objectKey", "childData", "f", "(ILjava/lang/Object;Le0/d;Ljava/lang/Object;)V", "Landroidx/compose/runtime/g;", "anchor", "g", "(Landroidx/compose/runtime/g;)Le0/d;", "d", "(Landroidx/compose/runtime/g;)I", "", "Ljava/util/List;", "_trace", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nComposeStackTraceBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposeStackTraceBuilder.kt\nandroidx/compose/runtime/tooling/ComposeStackTraceBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n*L\n1#1,376:1\n1#2:377\n35#3,5:378\n35#3,5:383\n*S KotlinDebug\n*F\n+ 1 ComposeStackTraceBuilder.kt\nandroidx/compose/runtime/tooling/ComposeStackTraceBuilder\n*L\n100#1:378,5\n180#1:383,5\n*E\n"})
public abstract class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f31375b = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final List<d> f31376a = new ArrayList();

    private final boolean a(int i10, e0.d dVar, Object obj) {
        ArrayList<Object> arrayListA = dVar.a();
        boolean z10 = false;
        if (arrayListA != null) {
            int size = arrayListA.size();
            for (int i11 = 0; i11 < size; i11++) {
                Object obj2 = arrayListA.get(i11);
                if (obj2 instanceof androidx.compose.runtime.g) {
                    if (Intrinsics.g(obj2, obj)) {
                        b(dVar.getKey(), dVar, obj2);
                        return true;
                    }
                } else {
                    if (!(obj2 instanceof e0.d)) {
                        throw new IllegalStateException(c6.a("Unexpected child source info ", obj2));
                    }
                    if (a(i10, (e0.d) obj2, obj)) {
                        b(dVar.getKey(), dVar, obj2);
                        return true;
                    }
                }
            }
        } else {
            if (!dVar.c()) {
                b(i10, dVar, null);
                return true;
            }
            int iD = dVar.d();
            int iB = dVar.b();
            if (obj instanceof Integer) {
                Number number = (Number) obj;
                int iIntValue = number.intValue();
                if ((iD <= iIntValue && iIntValue < iB) || (iD == iB && obj != null && iD == number.intValue())) {
                    z10 = true;
                }
                if (z10) {
                    b(dVar.getKey(), dVar, null);
                }
                return z10;
            }
        }
        return false;
    }

    private final void b(int i10, e0.d dVar, Object obj) {
        this.f31376a.add(c(i10, dVar, obj));
    }

    private final d c(int i10, e0.d dVar, Object obj) {
        String strE;
        h0 h0VarE = (dVar == null || (strE = dVar.e()) == null) ? null : i0.e(strE);
        if (h0VarE == null) {
            return new d(i10, null, null);
        }
        if (obj == null) {
            return new d(i10, h0VarE, null);
        }
        ArrayList<Object> arrayListA = dVar.a();
        int i11 = 0;
        if (arrayListA != null) {
            int size = arrayListA.size();
            int i12 = 0;
            for (int i13 = 0; i13 < size; i13++) {
                Object obj2 = arrayListA.get(i13);
                if (Intrinsics.g(obj2, obj)) {
                    break;
                }
                e0.d dVarH = h(obj2);
                if (dVarH != null && ((dVarH.getKey() == -127 || (dVarH.getKey() == 0 && (obj2 instanceof androidx.compose.runtime.g) && d((androidx.compose.runtime.g) obj2) == -127)) && dVarH.e() == null)) {
                    ArrayList<Object> arrayListA2 = dVarH.a();
                    if (arrayListA2 != null) {
                        int size2 = arrayListA2.size();
                        for (int i14 = 0; i14 < size2; i14++) {
                            e0.d dVarH2 = h(arrayListA2.get(i14));
                            if (dVarH2 != null && e(dVarH2)) {
                                i12++;
                            }
                        }
                    }
                } else if (dVarH != null && e(dVarH)) {
                    i12++;
                }
            }
            i11 = i12;
        }
        return new d(i10, h0VarE, Integer.valueOf(i11));
    }

    private final boolean e(e0.d dVar) {
        String strE = dVar.e();
        return strE != null && StringsKt.J2(strE, "C", false, 2, null);
    }

    private final e0.d h(Object obj) {
        if (obj instanceof androidx.compose.runtime.g) {
            return g((androidx.compose.runtime.g) obj);
        }
        if (obj instanceof e0.d) {
            return (e0.d) obj;
        }
        throw new IllegalStateException(c6.a("Unexpected child source info ", obj));
    }

    public abstract int d(@qd.l androidx.compose.runtime.g gVar);

    public final void f(int i10, @qd.m Object obj, @qd.m e0.d dVar, @qd.m Object obj2) {
        if (dVar != null || Intrinsics.g(obj, androidx.compose.runtime.h0.f30440a.a())) {
            if (obj2 == null || dVar == null) {
                b(i10, dVar, null);
            } else {
                if (a(i10, dVar, obj2) || dVar.c()) {
                    return;
                }
                b(i10, dVar, obj2);
            }
        }
    }

    @qd.m
    public abstract e0.d g(@qd.l androidx.compose.runtime.g gVar);

    @qd.l
    public final List<d> i() {
        return this.f31376a;
    }
}