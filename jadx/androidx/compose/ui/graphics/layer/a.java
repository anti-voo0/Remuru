package androidx.compose.ui.graphics.layer;

import androidx.collection.k3;
import androidx.collection.s2;
import androidx.compose.ui.graphics.o3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ChildLayerDependenciesTracker.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\n\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\bH\u0086\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ$\u0010\u0010\u001a\u00020\u00062\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0086\b¢\u0006\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u001e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u0016\u0010\u001f\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Landroidx/compose/ui/graphics/layer/a;", "", "<init>", "()V", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/layer/c;", "", "onDependencyRemoved", "Lkotlin/Function0;", "block", "k", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "graphicsLayer", "", "i", "(Landroidx/compose/ui/graphics/layer/c;)Z", "j", "(Lkotlin/jvm/functions/Function1;)V", "a", "Landroidx/compose/ui/graphics/layer/c;", "dependency", "b", "oldDependency", "Landroidx/collection/s2;", "c", "Landroidx/collection/s2;", "dependenciesSet", "d", "oldDependenciesSet", "e", "Z", "trackingInProgress", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nChildLayerDependenciesTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChildLayerDependenciesTracker.kt\nandroidx/compose/ui/graphics/layer/ChildLayerDependenciesTracker\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/graphics/InlineClassHelperKt\n*L\n1#1,114:1\n1#2:115\n267#3,4:116\n237#3,7:120\n248#3,3:128\n251#3,2:132\n272#3,2:134\n254#3,6:136\n274#3:142\n267#3,4:147\n237#3,7:151\n248#3,3:159\n251#3,2:163\n272#3,2:165\n254#3,6:167\n274#3:173\n1826#4:127\n1688#4:131\n1826#4:158\n1688#4:162\n34#5,4:143\n*S KotlinDebug\n*F\n+ 1 ChildLayerDependenciesTracker.kt\nandroidx/compose/ui/graphics/layer/ChildLayerDependenciesTracker\n*L\n63#1:116,4\n63#1:120,7\n63#1:128,3\n63#1:132,2\n63#1:134,2\n63#1:136,6\n63#1:142\n109#1:147,4\n109#1:151,7\n109#1:159,3\n109#1:163,2\n109#1:165,2\n109#1:167,6\n109#1:173\n63#1:127\n63#1:131\n109#1:158\n109#1:162\n71#1:143,4\n*E\n"})
public final class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f32587f = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private c f32588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private c f32589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private s2<c> f32590c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private s2<c> f32591d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f32592e;

    public final boolean i(@qd.l c cVar) {
        if (!this.f32592e) {
            o3.b("Only add dependencies during a tracking");
        }
        s2<c> s2Var = this.f32590c;
        if (s2Var != null) {
            Intrinsics.m(s2Var);
            s2Var.C(cVar);
        } else if (this.f32588a != null) {
            s2<c> s2VarB = k3.b();
            c cVar2 = this.f32588a;
            Intrinsics.m(cVar2);
            s2VarB.C(cVar2);
            s2VarB.C(cVar);
            this.f32590c = s2VarB;
            this.f32588a = null;
        } else {
            this.f32588a = cVar;
        }
        s2<c> s2Var2 = this.f32591d;
        if (s2Var2 != null) {
            Intrinsics.m(s2Var2);
            return !s2Var2.g0(cVar);
        }
        if (this.f32589b != cVar) {
            return true;
        }
        this.f32589b = null;
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(@qd.l Function1<? super c, Unit> function1) {
        c cVar = this.f32588a;
        if (cVar != null) {
            function1.invoke(cVar);
            this.f32588a = null;
        }
        s2<c> s2Var = this.f32590c;
        if (s2Var != null) {
            Object[] objArr = s2Var.f6033b;
            long[] jArr = s2Var.f6032a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i10 = 0;
                while (true) {
                    long j10 = jArr[i10];
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i11 = 8 - ((~(i10 - length)) >>> 31);
                        for (int i12 = 0; i12 < i11; i12++) {
                            if ((255 & j10) < 128) {
                                function1.invoke(objArr[(i10 << 3) + i12]);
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
            s2Var.L();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(@qd.l Function1<? super c, Unit> function1, @qd.l Function0<Unit> function0) {
        this.f32589b = this.f32588a;
        s2<c> s2Var = this.f32590c;
        if (s2Var != null && s2Var.s()) {
            s2<c> s2VarB = this.f32591d;
            if (s2VarB == null) {
                s2VarB = k3.b();
                this.f32591d = s2VarB;
            }
            s2VarB.F(s2Var);
            s2Var.L();
        }
        this.f32592e = true;
        function0.invoke();
        this.f32592e = false;
        c cVar = this.f32589b;
        if (cVar != null) {
            function1.invoke(cVar);
        }
        s2<c> s2Var2 = this.f32591d;
        if (s2Var2 == null || !s2Var2.s()) {
            return;
        }
        Object[] objArr = s2Var2.f6033b;
        long[] jArr = s2Var2.f6032a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128) {
                            function1.invoke(objArr[(i10 << 3) + i12]);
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
        s2Var2.L();
    }
}