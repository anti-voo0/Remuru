package androidx.compose.ui.node;

import java.util.Comparator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: OnPositionedDispatcher.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\b\u0001\u0018\u0000 \n2\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\bJ\u0015\u0010\u000e\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\bJ\u0015\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\bJ\r\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0003R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013R \u0010\u0017\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016¨\u0006\u0018"}, d2 = {"Landroidx/compose/ui/node/v1;", "", "<init>", "()V", "Landroidx/compose/ui/node/l0;", "layoutNode", "", "b", "(Landroidx/compose/ui/node/l0;)V", "", "c", "()Z", "node", "d", "f", "rootNode", "e", "a", "Landroidx/compose/runtime/collection/d;", "Landroidx/compose/runtime/collection/d;", "layoutNodes", "", "[Landroidx/compose/ui/node/l0;", "cachedNodes", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nOnPositionedDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnPositionedDispatcher.kt\nandroidx/compose/ui/node/OnPositionedDispatcher\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 4 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNode\n*L\n1#1,103:1\n1107#2:104\n1085#2,2:105\n519#3:107\n643#3,2:108\n643#3,2:110\n472#3:112\n424#3,8:114\n213#4:113\n*S KotlinDebug\n*F\n+ 1 OnPositionedDispatcher.kt\nandroidx/compose/ui/node/OnPositionedDispatcher\n*L\n26#1:104\n26#1:105,2\n29#1:107\n33#1:108,2\n45#1:110,2\n65#1:112\n85#1:114,8\n85#1:113\n*E\n"})
public final class v1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    public static final a f34840c = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f34841d = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f34842e = 16;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.collection.d<l0> f34843a = new androidx.compose.runtime.collection.d<>(new l0[16], 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private l0[] f34844b;

    /* JADX INFO: compiled from: OnPositionedDispatcher.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0080\u0003\u0018\u00002\u00020\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Landroidx/compose/ui/node/v1$a;", "", "<init>", "()V", "", "MinArraySize", "I", "a", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: androidx.compose.ui.node.v1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: OnPositionedDispatcher.kt */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u0006\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/ui/node/v1$a$a;", "Ljava/util/Comparator;", "Landroidx/compose/ui/node/l0;", "Lkotlin/Comparator;", "<init>", "()V", "a", "b", "", "(Landroidx/compose/ui/node/l0;Landroidx/compose/ui/node/l0;)I", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
        private static final class C0259a implements Comparator<l0> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @qd.l
            public static final C0259a f34845a = new C0259a();

            private C0259a() {
            }

            @Override // java.util.Comparator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(@qd.l l0 l0Var, @qd.l l0 l0Var2) {
                int iT = Intrinsics.t(l0Var2.d0(), l0Var.d0());
                return iT != 0 ? iT : Intrinsics.t(l0Var.hashCode(), l0Var2.hashCode());
            }
        }

        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    private final void b(l0 l0Var) {
        if (l0Var.f0() > 0) {
            l0Var.I();
            l0Var.n2(false);
            androidx.compose.runtime.collection.d dVarT0 = l0Var.T0();
            Object[] objArr = dVarT0.f29587a;
            int iJ = dVarT0.J();
            for (int i10 = 0; i10 < iJ; i10++) {
                b((l0) objArr[i10]);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        l0[] l0VarArr;
        this.f34843a.m0(a.C0259a.f34845a);
        int iJ = this.f34843a.J();
        l0[] l0VarArr2 = this.f34844b;
        if (l0VarArr2 != null) {
            int length = l0VarArr2.length;
            l0VarArr = l0VarArr2;
            if (length < iJ) {
                l0VarArr = new l0[Math.max(16, this.f34843a.J())];
            }
        }
        this.f34844b = null;
        for (int i10 = 0; i10 < iJ; i10++) {
            l0VarArr[i10] = this.f34843a.f29587a[i10];
        }
        this.f34843a.clear();
        while (true) {
            iJ--;
            if (-1 >= iJ) {
                this.f34844b = l0VarArr;
                return;
            }
            l0 l0Var = l0VarArr[iJ];
            Intrinsics.m(l0Var);
            if (l0Var.C0()) {
                b(l0Var);
            }
            l0VarArr[iJ] = 0;
        }
    }

    public final boolean c() {
        return this.f34843a.J() != 0;
    }

    public final void d(@qd.l l0 l0Var) {
        if (l0Var.f0() > 0) {
            this.f34843a.add(l0Var);
            l0Var.n2(true);
        }
    }

    public final void e(@qd.l l0 l0Var) {
        if (l0Var.f0() > 0) {
            this.f34843a.clear();
            this.f34843a.add(l0Var);
            l0Var.n2(true);
        }
    }

    public final void f(@qd.l l0 l0Var) {
        this.f34843a.remove(l0Var);
    }
}