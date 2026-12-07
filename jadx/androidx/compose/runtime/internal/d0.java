package androidx.compose.runtime.internal;

import androidx.compose.runtime.a9;
import androidx.compose.runtime.k6;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.FunctionN;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.SpreadBuilder;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ComposableLambdaN.jvmAndAndroid.kt */
/* JADX INFO: loaded from: classes2.dex */
@a9
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J*\u0010\u0019\u001a\u0004\u0018\u00010\u00132\u0016\u0010\u0018\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00130\u0017\"\u0004\u0018\u00010\u0013H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001a\u0010\u0006\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\u001c\u001a\u0004\b\"\u0010\u001eR\u0018\u0010%\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010(\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010'R\u001e\u0010,\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006-"}, d2 = {"Landroidx/compose/runtime/internal/d0;", "Landroidx/compose/runtime/internal/b0;", "", "key", "", "tracked", "arity", "<init>", "(IZI)V", "", "l", "()V", "Landroidx/compose/runtime/h0;", "composer", "j", "(Landroidx/compose/runtime/h0;)V", "params", "i", "(I)I", "", "block", "n", "(Ljava/lang/Object;)V", "", "args", "T", "([Ljava/lang/Object;)Ljava/lang/Object;", "a", "I", "e", "()I", "b", "Z", "c", "getArity", "d", "Ljava/lang/Object;", "_block", "Landroidx/compose/runtime/k6;", "Landroidx/compose/runtime/k6;", "scope", "", "f", "Ljava/util/List;", "scopes", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nComposableLambdaN.jvmAndAndroid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposableLambdaN.jvmAndAndroid.kt\nandroidx/compose/runtime/internal/ComposableLambdaNImpl\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,182:1\n37#2:183\n36#2,3:184\n37#2:187\n36#2,3:188\n*S KotlinDebug\n*F\n+ 1 ComposableLambdaN.jvmAndAndroid.kt\nandroidx/compose/runtime/internal/ComposableLambdaNImpl\n*L\n115#1:183\n115#1:184,3\n123#1:187\n123#1:188,3\n*E\n"})
public final class d0 implements b0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f30510g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f30511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f30512b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f30513c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private Object f30514d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private k6 f30515e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private List<k6> f30516f;

    public d0(int i10, boolean z10, int i11) {
        this.f30511a = i10;
        this.f30512b = z10;
        this.f30513c = i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(Object[] objArr, int i10, d0 d0Var, androidx.compose.runtime.h0 h0Var, int i11) {
        Object[] array = ArraysKt.ku(objArr, RangesKt.W1(0, i10)).toArray(new Object[0]);
        Object obj = objArr[i10 + 1];
        Intrinsics.n(obj, "null cannot be cast to non-null type kotlin.Int");
        int iA = n6.a(((Integer) obj).intValue());
        int length = (objArr.length - i10) - 2;
        Object[] objArr2 = new Object[length];
        for (int i12 = 0; i12 < length; i12++) {
            Object obj2 = objArr[i10 + 2 + i12];
            Intrinsics.n(obj2, "null cannot be cast to non-null type kotlin.Int");
            objArr2[i12] = Integer.valueOf(n6.a(((Integer) obj2).intValue()));
        }
        SpreadBuilder spreadBuilder = new SpreadBuilder(4);
        spreadBuilder.b(array);
        spreadBuilder.a(h0Var);
        spreadBuilder.a(Integer.valueOf(iA | 1));
        spreadBuilder.b(objArr2);
        d0Var.T(spreadBuilder.d(new Object[spreadBuilder.c()]));
        return Unit.f107790a;
    }

    private final int i(int i10) {
        int i11 = i10 - 2;
        for (int i12 = 1; i12 * 10 < i11; i12++) {
            i11--;
        }
        return i11;
    }

    private final void j(androidx.compose.runtime.h0 h0Var) {
        k6 k6VarO0;
        if (!this.f30512b || (k6VarO0 = h0Var.o0()) == null) {
            return;
        }
        h0Var.I(k6VarO0);
        if (a0.f(this.f30515e, k6VarO0)) {
            this.f30515e = k6VarO0;
            return;
        }
        List<k6> list = this.f30516f;
        if (list == null) {
            ArrayList arrayList = new ArrayList();
            this.f30516f = arrayList;
            arrayList.add(k6VarO0);
            return;
        }
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (a0.f(list.get(i10), k6VarO0)) {
                list.set(i10, k6VarO0);
                return;
            }
        }
        list.add(k6VarO0);
    }

    private final void l() {
        if (this.f30512b) {
            k6 k6Var = this.f30515e;
            if (k6Var != null) {
                k6Var.invalidate();
                this.f30515e = null;
            }
            List<k6> list = this.f30516f;
            if (list != null) {
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    list.get(i10).invalidate();
                }
                list.clear();
            }
        }
    }

    @Override // kotlin.jvm.functions.FunctionN
    @qd.m
    public Object T(@qd.l final Object... objArr) {
        final int i10 = i(objArr.length);
        Object obj = objArr[i10];
        Intrinsics.n(obj, "null cannot be cast to non-null type androidx.compose.runtime.Composer");
        Object[] array = ArraysKt.ku(objArr, RangesKt.W1(0, objArr.length - 1)).toArray(new Object[0]);
        Object obj2 = objArr[objArr.length - 1];
        Intrinsics.n(obj2, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) obj2).intValue();
        androidx.compose.runtime.h0 h0VarA0 = ((androidx.compose.runtime.h0) obj).a0(this.f30511a);
        j(h0VarA0);
        int iA = (h0VarA0.M(this) ? a0.a(2, i10) : a0.a(1, i10)) | iIntValue;
        Object obj3 = this.f30514d;
        Intrinsics.n(obj3, "null cannot be cast to non-null type kotlin.jvm.functions.FunctionN<*>");
        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
        spreadBuilder.b(array);
        spreadBuilder.a(Integer.valueOf(iA));
        Object objT = ((FunctionN) obj3).T(spreadBuilder.d(new Object[spreadBuilder.c()]));
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.runtime.internal.c0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj4, Object obj5) {
                    return d0.h(objArr, i10, this, (androidx.compose.runtime.h0) obj4, ((Integer) obj5).intValue());
                }
            });
        }
        return objT;
    }

    public final int e() {
        return this.f30511a;
    }

    @Override // kotlin.jvm.functions.FunctionN, kotlin.jvm.internal.FunctionBase
    public int getArity() {
        return this.f30513c;
    }

    public final void n(@qd.l Object obj) {
        if (Intrinsics.g(obj, this.f30514d)) {
            return;
        }
        boolean z10 = this.f30514d == null;
        Intrinsics.n(obj, "null cannot be cast to non-null type kotlin.jvm.functions.FunctionN<*>");
        this.f30514d = (FunctionN) obj;
        if (z10) {
            return;
        }
        l();
    }
}