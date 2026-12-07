package androidx.compose.foundation.text.input.internal;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ImeEditCommand.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ(\u0010\u0013\u001a\u00020\u00102\u0017\u0010\u0012\u001a\u0013\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0002\b\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001d\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u001cR+\u0010!\u001a\u0019\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0002\b\u00110\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010$\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Landroidx/compose/foundation/text/input/internal/e1;", "Landroidx/compose/foundation/text/input/internal/i3;", "Landroidx/compose/foundation/text/input/internal/n7;", "transformedTextFieldState", "<init>", "(Landroidx/compose/foundation/text/input/internal/n7;)V", "Landroidx/compose/ui/text/t4;", "range", "i", "(J)J", "h", "", "beginBatchEdit", "()Z", "Lkotlin/Function1;", "Landroidx/compose/foundation/text/input/k;", "", "Lkotlin/ExtensionFunctionType;", "block", "c", "(Lkotlin/jvm/functions/Function1;)V", "endBatchEdit", "a", "Landroidx/compose/foundation/text/input/internal/n7;", "b", "Landroidx/compose/foundation/text/input/k;", "batchEditTextFieldBuffer", "", "I", "batchDepth", "Landroidx/compose/runtime/collection/d;", "d", "Landroidx/compose/runtime/collection/d;", "editCommands", "e", "()I", "transformedLength", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nImeEditCommand.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImeEditCommand.android.kt\nandroidx/compose/foundation/text/input/internal/DefaultImeEditCommandScope\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 4 TransformedTextFieldState.kt\nandroidx/compose/foundation/text/input/internal/TransformedTextFieldState\n+ 5 TextFieldState.kt\nandroidx/compose/foundation/text/input/TextFieldState\n*L\n1#1,515:1\n1107#2:516\n1085#2,2:517\n519#3:519\n424#3,8:532\n337#4,3:520\n341#4:531\n342#4,2:540\n344#4:549\n280#5,8:523\n289#5,7:542\n*S KotlinDebug\n*F\n+ 1 ImeEditCommand.android.kt\nandroidx/compose/foundation/text/input/internal/DefaultImeEditCommandScope\n*L\n132#1:516\n132#1:517,2\n147#1:519\n155#1:532,8\n149#1:520,3\n149#1:531\n149#1:540,2\n149#1:549\n149#1:523,8\n149#1:542,7\n*E\n"})
public final class e1 implements i3 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f13902e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final n7 f13903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private androidx.compose.foundation.text.input.k f13904b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f13905c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.collection.d<Function1<androidx.compose.foundation.text.input.k, Unit>> f13906d = new androidx.compose.runtime.collection.d<>(new Function1[16], 0);

    public e1(@qd.l n7 n7Var) {
        this.f13903a = n7Var;
    }

    @Override // androidx.compose.foundation.text.input.internal.i3
    public boolean beginBatchEdit() {
        this.f13905c++;
        return true;
    }

    @Override // androidx.compose.foundation.text.input.internal.i3
    public void c(@qd.l Function1<? super androidx.compose.foundation.text.input.k, Unit> function1) {
        beginBatchEdit();
        this.f13906d.add(function1);
        endBatchEdit();
    }

    @Override // androidx.compose.foundation.text.input.internal.i3
    public int e() {
        androidx.compose.foundation.text.input.k kVar = this.f13904b;
        return kVar != null ? kVar.r() : this.f13903a.w().length();
    }

    @Override // androidx.compose.foundation.text.input.internal.i3
    public boolean endBatchEdit() {
        int i10 = this.f13905c - 1;
        this.f13905c = i10;
        if (i10 == 0 && this.f13906d.J() != 0) {
            n7 n7Var = this.f13903a;
            androidx.compose.foundation.text.input.q qVar = n7Var.f14117a;
            androidx.compose.foundation.text.input.c cVar = n7Var.f14118b;
            androidx.compose.foundation.text.input.internal.undo.c cVar2 = androidx.compose.foundation.text.input.internal.undo.c.MergeIfPossible;
            qVar.n().l().e();
            androidx.compose.foundation.text.input.k kVarN = qVar.n();
            if (!this.f13903a.y()) {
                this.f13904b = kVarN;
            }
            androidx.compose.runtime.collection.d<Function1<androidx.compose.foundation.text.input.k, Unit>> dVar = this.f13906d;
            Function1<androidx.compose.foundation.text.input.k, Unit>[] function1Arr = dVar.f29587a;
            int iJ = dVar.J();
            for (int i11 = 0; i11 < iJ; i11++) {
                function1Arr[i11].invoke(kVarN);
            }
            n7Var.T(kVarN);
            qVar.f(cVar, false, cVar2);
            qVar.B(true);
            this.f13906d.clear();
        }
        return this.f13905c > 0;
    }

    @Override // androidx.compose.foundation.text.input.internal.i3
    public long h(long j10) {
        return this.f13903a.y() ? this.f13903a.D(j10) : j10;
    }

    @Override // androidx.compose.foundation.text.input.internal.i3
    public long i(long j10) {
        return this.f13903a.y() ? this.f13903a.A(j10) : j10;
    }
}