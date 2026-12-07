package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.p;
import androidx.compose.foundation.lazy.layout.w2;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.media3.exoplayer.i5;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyListItemProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0017¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u000eH\u0096\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b \u0010(R\u0014\u0010)\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001dR\u0014\u0010,\u001a\u00020*8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010+¨\u0006-"}, d2 = {"Landroidx/compose/foundation/lazy/b0;", "Landroidx/compose/foundation/lazy/y;", "Landroidx/compose/foundation/lazy/o1;", "state", "Landroidx/compose/foundation/lazy/w;", "intervalContent", "Landroidx/compose/foundation/lazy/j;", "itemScope", "Landroidx/compose/foundation/lazy/layout/w0;", "keyIndexMap", "<init>", "(Landroidx/compose/foundation/lazy/o1;Landroidx/compose/foundation/lazy/w;Landroidx/compose/foundation/lazy/j;Landroidx/compose/foundation/lazy/layout/w0;)V", "", "index", "", "key", "", "j0", "(ILjava/lang/Object;Landroidx/compose/runtime/h0;I)V", "g0", "(I)Ljava/lang/Object;", "i0", "h0", "(Ljava/lang/Object;)I", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "a", "Landroidx/compose/foundation/lazy/o1;", "b", "Landroidx/compose/foundation/lazy/w;", "c", "Landroidx/compose/foundation/lazy/j;", "e", "()Landroidx/compose/foundation/lazy/j;", "d", "Landroidx/compose/foundation/lazy/layout/w0;", "()Landroidx/compose/foundation/lazy/layout/w0;", "itemCount", "Landroidx/collection/m0;", "()Landroidx/collection/m0;", "headerIndexes", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyListItemProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListItemProvider.kt\nandroidx/compose/foundation/lazy/LazyListItemProviderImpl\n+ 2 LazyLayoutIntervalContent.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutIntervalContent\n*L\n1#1,108:1\n50#2,3:109\n*S KotlinDebug\n*F\n+ 1 LazyListItemProvider.kt\nandroidx/compose/foundation/lazy/LazyListItemProviderImpl\n*L\n79#1:109,3\n*E\n"})
final class b0 implements y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final o1 f10771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final w f10772b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final j f10773c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.lazy.layout.w0 f10774d;

    public b0(@qd.l o1 o1Var, @qd.l w wVar, @qd.l j jVar, @qd.l androidx.compose.foundation.lazy.layout.w0 w0Var) {
        this.f10771a = o1Var;
        this.f10772b = wVar;
        this.f10773c = jVar;
        this.f10774d = w0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 3110, key = -824725566, startOffset = 2960)
    @androidx.compose.runtime.q
    public static final Unit i(b0 b0Var, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        if (h0Var.r((i11 & 3) != 2, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-824725566, i11, -1, "androidx.compose.foundation.lazy.LazyListItemProviderImpl.Item.<anonymous> (LazyListItemProvider.kt:78)");
            }
            p.a aVar = ((w2) b0Var.f10772b.I()).get(i10);
            ((s) aVar.c()).a().H(b0Var.f10773c, Integer.valueOf(i10 - aVar.b()), h0Var, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(b0 b0Var, int i10, Object obj, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        b0Var.j0(i10, obj, h0Var, n6.a(i11 | 1));
        return Unit.f107790a;
    }

    @Override // androidx.compose.foundation.lazy.layout.t0
    public int a() {
        return this.f10772b.J();
    }

    @Override // androidx.compose.foundation.lazy.y
    @qd.l
    public androidx.compose.foundation.lazy.layout.w0 b() {
        return this.f10774d;
    }

    @Override // androidx.compose.foundation.lazy.y
    @qd.l
    public androidx.collection.m0 c() {
        return this.f10772b.Q();
    }

    @Override // androidx.compose.foundation.lazy.y
    @qd.l
    public j e() {
        return this.f10773c;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b0) {
            return Intrinsics.g(this.f10772b, ((b0) obj).f10772b);
        }
        return false;
    }

    @Override // androidx.compose.foundation.lazy.layout.t0
    @qd.l
    public Object g0(int i10) {
        Object objG0 = this.f10774d.g0(i10);
        return objG0 == null ? this.f10772b.K(i10) : objG0;
    }

    @Override // androidx.compose.foundation.lazy.layout.t0
    public int h0(@qd.l Object obj) {
        return this.f10774d.h0(obj);
    }

    public int hashCode() {
        return this.f10772b.hashCode();
    }

    @Override // androidx.compose.foundation.lazy.layout.t0
    @qd.m
    public Object i0(int i10) {
        return this.f10772b.H(i10);
    }

    @Override // androidx.compose.foundation.lazy.layout.t0
    @androidx.compose.runtime.internal.k0(endOffset = 3116, key = -462424778, startOffset = 2865)
    @androidx.compose.runtime.q
    public void j0(final int i10, @qd.l Object obj, @qd.m androidx.compose.runtime.h0 h0Var, final int i11) {
        int i12;
        final int i13;
        final Object obj2;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-462424778);
        if ((i11 & 6) == 0) {
            i12 = (h0VarA0.T(i10) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= h0VarA0.t0(obj) ? 32 : 16;
        }
        if ((i11 & i5.R0) == 0) {
            i12 |= h0VarA0.M(this) ? 256 : 128;
        }
        if (h0VarA0.r((i12 & org.objectweb.asm.w.H2) != 146, i12 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-462424778, i12, -1, "androidx.compose.foundation.lazy.LazyListItemProviderImpl.Item (LazyListItemProvider.kt:76)");
            }
            i13 = i10;
            obj2 = obj;
            androidx.compose.foundation.lazy.layout.r1.c(obj2, i13, this.f10771a.T(), androidx.compose.runtime.internal.a0.e(-824725566, true, new Function2() { // from class: androidx.compose.foundation.lazy.z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return b0.i(this.f12211a, i10, (androidx.compose.runtime.h0) obj3, ((Integer) obj4).intValue());
                }
            }, h0VarA0, 54), h0VarA0, ((i12 >> 3) & 14) | 3072 | ((i12 << 3) & org.objectweb.asm.w.Y1));
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            i13 = i10;
            obj2 = obj;
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.lazy.a0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return b0.j(this.f10754a, i13, obj2, i11, (androidx.compose.runtime.h0) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }
}