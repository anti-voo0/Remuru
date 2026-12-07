package androidx.compose.runtime.retain;

import androidx.collection.n2;
import androidx.collection.r2;
import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ManagedRetainedValuesStore.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0003J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0003J\r\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u0003J#\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0011\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0015\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0014R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0014R\"\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0019R\u0011\u0010\u001d\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Landroidx/compose/runtime/retain/f;", "Landroidx/compose/runtime/retain/z;", "<init>", "()V", "", "i", "g", "e", "f", "a", "b", "", "key", "defaultValue", "c", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "value", "d", "(Ljava/lang/Object;Ljava/lang/Object;)V", "", "Z", "isEnabled", "isDisposed", "isContentComposed", "Ll0/b;", "Landroidx/collection/r2;", "keptExitedValues", "h", "()Z", "isRetainingExitedValues", "runtime-retain"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nManagedRetainedValuesStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ManagedRetainedValuesStore.kt\nandroidx/compose/runtime/retain/ManagedRetainedValuesStore\n+ 2 Preconditions.kt\nandroidx/compose/runtime/retain/impl/PreconditionsKt\n+ 3 SafeMultiValueMap.kt\nandroidx/compose/runtime/retain/impl/SafeMultiValueMap\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 5 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 6 ObjectList.kt\nandroidx/collection/ObjectList\n*L\n1#1,194:1\n49#2,4:195\n49#2,4:199\n49#2,4:203\n49#2,4:207\n139#3:211\n140#3,3:228\n144#3,3:237\n147#3:247\n372#4,3:212\n329#4,6:215\n339#4,3:222\n342#4,2:226\n345#4,6:240\n375#4:246\n1399#5:221\n1270#5:225\n287#6,6:231\n*S KotlinDebug\n*F\n+ 1 ManagedRetainedValuesStore.kt\nandroidx/compose/runtime/retain/ManagedRetainedValuesStore\n*L\n68#1:195,4\n116#1:199,4\n121#1:203,4\n131#1:207,4\n141#1:211\n141#1:228,3\n141#1:237,3\n141#1:247\n141#1:212,3\n141#1:215,6\n141#1:222,3\n141#1:226,2\n141#1:240,6\n141#1:246\n141#1:221\n141#1:225\n141#1:231,6\n*E\n"})
public final class f implements z {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f31060e = 8;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f31062b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f31063c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f31061a = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final r2<Object, Object> f31064d = l0.b.e(null, 1, null);

    /* JADX WARN: Removed duplicated region for block: B:24:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void i() {
        r2<Object, Object> r2Var = this.f31064d;
        Object[] objArr = r2Var.f6002c;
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
                            Object obj = objArr[(i10 << 3) + i12];
                            if (obj instanceof n2) {
                                Intrinsics.n(obj, "null cannot be cast to non-null type androidx.collection.MutableObjectList<V of androidx.compose.runtime.retain.impl.SafeMultiValueMap>");
                                n2 n2Var = (n2) obj;
                                Object[] objArr2 = n2Var.f6297a;
                                int i13 = n2Var.f6298b;
                                for (int i14 = 0; i14 < i13; i14++) {
                                    Object obj2 = objArr2[i14];
                                    if (obj2 instanceof p) {
                                        ((p) obj2).b();
                                    }
                                }
                            } else if (obj instanceof p) {
                                ((p) obj).b();
                            }
                        }
                        j10 >>= 8;
                    }
                    if (i11 != 8) {
                        break;
                    } else if (i10 == length) {
                        break;
                    } else {
                        i10++;
                    }
                }
            }
        }
        this.f31064d.K();
    }

    @Override // androidx.compose.runtime.retain.z
    public void a() {
        if (this.f31062b) {
            return;
        }
        if (!this.f31063c) {
            l0.a.e("ManagedValuesStore tried to leave composition twice. Is the store installed in multiple places?");
        }
        if (!this.f31064d.x()) {
            l0.a.e("Attempted to start retaining exited values with pending exited values");
        }
        this.f31063c = false;
    }

    @Override // androidx.compose.runtime.retain.z
    public void b() {
        if (this.f31062b) {
            return;
        }
        if (this.f31063c) {
            l0.a.e("ManagedValuesStore tried to enter composition twice. Did you attempt to install the same store multiple times or into two compositions?");
        }
        i();
        this.f31063c = true;
    }

    @Override // androidx.compose.runtime.retain.z
    @qd.m
    public Object c(@qd.l Object obj, @qd.m Object obj2) {
        return l0.b.p(this.f31064d, obj, obj2);
    }

    @Override // androidx.compose.runtime.retain.z
    public void d(@qd.l Object obj, @qd.m Object obj2) {
        if (h()) {
            l0.b.a(this.f31064d, obj, obj2);
        } else if (obj2 instanceof p) {
            ((p) obj2).b();
        }
    }

    public final void e() {
        this.f31061a = false;
        i();
    }

    public final void f() {
        this.f31062b = true;
        e();
    }

    public final void g() {
        if (this.f31062b) {
            l0.a.e("Cannot call enableRetainingExitedValues on a disposed store");
        }
        this.f31061a = true;
    }

    public final boolean h() {
        return this.f31061a && !this.f31063c;
    }
}