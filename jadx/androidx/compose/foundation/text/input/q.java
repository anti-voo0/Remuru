package androidx.compose.foundation.text.input;

import androidx.annotation.m1;
import androidx.compose.foundation.text.input.internal.n4;
import androidx.compose.foundation.text.input.k;
import androidx.compose.foundation.text.input.w;
import androidx.compose.foundation.w2;
import androidx.compose.runtime.a9;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.internal.y0;
import androidx.compose.runtime.saveable.d0;
import androidx.compose.runtime.saveable.h0;
import androidx.compose.runtime.snapshots.m;
import androidx.compose.runtime.y8;
import androidx.compose.ui.text.t4;
import androidx.compose.ui.text.u4;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TextFieldState.kt */
/* JADX INFO: loaded from: classes.dex */
@a9
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001:\u0002:?B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB\u001d\b\u0017\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\nJ-\u0010\u0012\u001a\u00020\u00112\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J/\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ)\u0010#\u001a\u00020\u00112\u0017\u0010\"\u001a\u0013\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00110\u001f¢\u0006\u0002\b!H\u0086\b¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0002H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020 H\u0001¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020 H\u0001¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0011H\u0001¢\u0006\u0004\b+\u0010,JG\u0010-\u001a\u00020\u00112\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\u0017\u0010\"\u001a\u0013\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00110\u001f¢\u0006\u0002\b!H\u0080\b¢\u0006\u0004\b-\u0010.J)\u0010/\u001a\u00020\u00112\u0017\u0010\"\u001a\u0013\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00110\u001f¢\u0006\u0002\b!H\u0080\b¢\u0006\u0004\b/\u0010$J\u0017\u00102\u001a\u00020\u00112\u0006\u00101\u001a\u000200H\u0000¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u00020\u00112\u0006\u00101\u001a\u000200H\u0000¢\u0006\u0004\b4\u00103J'\u00108\u001a\u00020\u00112\u0006\u00105\u001a\u00020 2\u0006\u00106\u001a\u00020\r2\u0006\u00107\u001a\u00020\rH\u0001¢\u0006\u0004\b8\u00109R\u001a\u0010>\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R(\u0010D\u001a\u00020 8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b?\u0010@\u0012\u0004\bC\u0010,\u001a\u0004\bA\u0010(\"\u0004\bB\u0010*R+\u0010L\u001a\u00020\r2\u0006\u0010E\u001a\u00020\r8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR+\u0010Q\u001a\u00020\u00142\u0006\u0010E\u001a\u00020\u00148@@BX\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b2\u0010G\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR+\u0010T\u001a\u00020\r2\u0006\u0010E\u001a\u00020\r8@@BX\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b)\u0010G\u001a\u0004\bR\u0010I\"\u0004\bS\u0010KR \u0010Z\u001a\u00020U8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010V\u0012\u0004\bY\u0010,\u001a\u0004\bW\u0010XR\u001a\u0010^\u001a\b\u0012\u0004\u0012\u0002000[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R\u0011\u0010b\u001a\u00020_8F¢\u0006\u0006\u001a\u0004\b`\u0010aR\u0011\u0010e\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\bc\u0010dR\u0013\u0010h\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\bf\u0010g¨\u0006i"}, d2 = {"Landroidx/compose/foundation/text/input/q;", "", "", "initialText", "Landroidx/compose/ui/text/t4;", "initialSelection", "Landroidx/compose/foundation/text/input/w;", "initialTextUndoManager", "<init>", "(Ljava/lang/String;JLandroidx/compose/foundation/text/input/w;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "(Ljava/lang/String;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/foundation/text/input/c;", "inputTransformation", "", "restartImeIfContentChanges", "Landroidx/compose/foundation/text/input/internal/undo/c;", "undoBehavior", "", "f", "(Landroidx/compose/foundation/text/input/c;ZLandroidx/compose/foundation/text/input/internal/undo/c;)V", "Landroidx/compose/foundation/text/input/m;", "oldValue", "newValue", "F", "(Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/m;Z)V", "previousValue", "postValue", "Landroidx/compose/foundation/text/input/k$a;", "changes", "x", "(Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/k$a;Landroidx/compose/foundation/text/input/internal/undo/c;)V", "Lkotlin/Function1;", "Landroidx/compose/foundation/text/input/k;", "Lkotlin/ExtensionFunctionType;", "block", "h", "(Lkotlin/jvm/functions/Function1;)V", "toString", "()Ljava/lang/String;", "D", "()Landroidx/compose/foundation/text/input/k;", "e", "(Landroidx/compose/foundation/text/input/k;)V", "l", "()V", "i", "(Landroidx/compose/foundation/text/input/c;ZLandroidx/compose/foundation/text/input/internal/undo/c;Lkotlin/jvm/functions/Function1;)V", "k", "Landroidx/compose/foundation/text/input/q$a;", "notifyImeListener", "d", "(Landroidx/compose/foundation/text/input/q$a;)V", "y", "temporaryBuffer", "textChanged", "selectionChanged", "E", "(Landroidx/compose/foundation/text/input/k;ZZ)V", "a", "Landroidx/compose/foundation/text/input/w;", "r", "()Landroidx/compose/foundation/text/input/w;", "textUndoManager", "b", "Landroidx/compose/foundation/text/input/k;", "n", "A", "o", "mainBuffer", "<set-?>", "c", "Landroidx/compose/runtime/e5;", "w", "()Z", "z", "(Z)V", "isEditing", "v", "()Landroidx/compose/foundation/text/input/m;", "C", "(Landroidx/compose/foundation/text/input/m;)V", "value", "u", "B", "userCommit", "Landroidx/compose/foundation/text/input/y;", "Landroidx/compose/foundation/text/input/y;", "s", "()Landroidx/compose/foundation/text/input/y;", "t", "undoState", "Landroidx/compose/runtime/collection/d;", "g", "Landroidx/compose/runtime/collection/d;", "notifyImeListeners", "", "q", "()Ljava/lang/CharSequence;", "text", "p", "()J", "selection", "m", "()Landroidx/compose/ui/text/t4;", "composition", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextFieldState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldState.kt\nandroidx/compose/foundation/text/input/TextFieldState\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 5 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,794:1\n1107#2:795\n1085#2,2:796\n85#3:798\n117#3,2:799\n85#3:801\n117#3,2:802\n85#3:804\n117#3,2:805\n614#4,7:807\n614#4,7:814\n51#5,4:821\n1#6:825\n424#7,8:826\n*S KotlinDebug\n*F\n+ 1 TextFieldState.kt\nandroidx/compose/foundation/text/input/TextFieldState\n*L\n622#1:795\n622#1:796,2\n98#1:798\n98#1:799,2\n112#1:801\n112#1:802,2\n121#1:804\n121#1:805,2\n190#1:807,7\n204#1:814,7\n205#1:821,4\n473#1:826,8\n*E\n"})
public final class q {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f14632h = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final w f14633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private k f14634b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final e5 f14635c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final e5 f14636d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final e5 f14637e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final y f14638f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.collection.d<a> f14639g;

    /* JADX INFO: compiled from: TextFieldState.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bà\u0080\u0001\u0018\u00002\u00020\u0001J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/text/input/q$a;", "", "Landroidx/compose/foundation/text/input/m;", "oldValue", "newValue", "", "restartIme", "", "a", "(Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/m;Z)V", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface a {
        void a(@qd.l m mVar, @qd.l m mVar2, boolean z10);
    }

    /* JADX INFO: compiled from: TextFieldState.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\b\u001a\u0004\u0018\u00010\u0003*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/compose/foundation/text/input/q$b;", "Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/foundation/text/input/q;", "", "<init>", "()V", "Landroidx/compose/runtime/saveable/h0;", "value", "d", "(Landroidx/compose/runtime/saveable/h0;Landroidx/compose/foundation/text/input/q;)Ljava/lang/Object;", "c", "(Ljava/lang/Object;)Landroidx/compose/foundation/text/input/q;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nTextFieldState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldState.kt\nandroidx/compose/foundation/text/input/TextFieldState$Saver\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,794:1\n1#2:795\n*E\n"})
    public static final class b implements d0<q, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        public static final b f14640a = new b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f14641b = 0;

        private b() {
        }

        @Override // androidx.compose.runtime.saveable.d0
        @qd.m
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public q b(@qd.l Object obj) {
            Intrinsics.n(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            Object obj3 = list.get(1);
            Object obj4 = list.get(2);
            Object obj5 = list.get(3);
            Intrinsics.n(obj2, "null cannot be cast to non-null type kotlin.String");
            String str = (String) obj2;
            Intrinsics.n(obj3, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) obj3).intValue();
            Intrinsics.n(obj4, "null cannot be cast to non-null type kotlin.Int");
            long jB = u4.b(iIntValue, ((Integer) obj4).intValue());
            w.a.C0125a c0125a = w.a.C0125a.f14658a;
            Intrinsics.m(obj5);
            return new q(str, jB, c0125a.b(obj5), (DefaultConstructorMarker) null);
        }

        @Override // androidx.compose.runtime.saveable.d0
        @qd.m
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Object a(@qd.l h0 h0Var, @qd.l q qVar) {
            return CollectionsKt.Q(qVar.q().toString(), Integer.valueOf(t4.n(qVar.p())), Integer.valueOf((int) (qVar.p() & 4294967295L)), w.a.C0125a.f14658a.a(h0Var, qVar.r()));
        }
    }

    /* JADX INFO: compiled from: TextFieldState.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f14642a;

        static {
            int[] iArr = new int[androidx.compose.foundation.text.input.internal.undo.c.values().length];
            try {
                iArr[androidx.compose.foundation.text.input.internal.undo.c.ClearHistory.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[androidx.compose.foundation.text.input.internal.undo.c.MergeIfPossible.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[androidx.compose.foundation.text.input.internal.undo.c.NeverMerge.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f14642a = iArr;
        }
    }

    public /* synthetic */ q(String str, long j10, w wVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j10, wVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B(boolean z10) {
        this.f14637e.setValue(Boolean.valueOf(z10));
    }

    private final void C(m mVar) {
        this.f14636d.setValue(mVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void F(m mVar, m mVar2, boolean z10) {
        C(mVar2);
        androidx.compose.runtime.collection.d<a> dVar = this.f14639g;
        a[] aVarArr = dVar.f29587a;
        int iJ = dVar.J();
        for (int i10 = 0; i10 < iJ; i10++) {
            aVarArr[i10].a(mVar, mVar2, (!z10 || mVar.a(mVar2) || mVar.d() == null) ? false : true);
        }
        B(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f(androidx.compose.foundation.text.input.c cVar, boolean z10, androidx.compose.foundation.text.input.internal.undo.c cVar2) {
        m mVarV = v();
        if (this.f14634b.l().a() == 0 && t4.g(mVarV.h(), this.f14634b.w())) {
            if (Intrinsics.g(mVarV.d(), this.f14634b.p()) && Intrinsics.g(mVarV.e(), this.f14634b.q()) && Intrinsics.g(mVarV.c(), this.f14634b.o())) {
                return;
            }
            F(v(), new m(this.f14634b.toString(), this.f14634b.w(), this.f14634b.p(), this.f14634b.q(), s.d(this.f14634b.p(), this.f14634b.o()), null, 32, null), z10);
            return;
        }
        boolean z11 = false;
        boolean z12 = this.f14634b.l().a() != 0;
        m mVar = new m(this.f14634b.toString(), this.f14634b.w(), this.f14634b.p(), this.f14634b.q(), s.d(this.f14634b.p(), this.f14634b.o()), null, 32, null);
        if (cVar == null) {
            if (z12 && z10) {
                z11 = true;
            }
            F(mVarV, mVar, z11);
            x(mVarV, mVar, this.f14634b.l(), cVar2);
            return;
        }
        k kVar = new k(mVar, this.f14634b.l(), mVarV, null, 8, null);
        cVar.x0(kVar);
        boolean zO1 = StringsKt.O1(kVar.e(), mVar);
        boolean z13 = !zO1;
        boolean zG = t4.g(kVar.w(), mVar.h());
        boolean z14 = !zG;
        if (zO1 && zG) {
            F(mVarV, k.R(kVar, 0L, mVar.d(), null, null, 13, null), z10);
        } else {
            E(kVar, z13, z14);
        }
        x(mVarV, v(), kVar.l(), cVar2);
    }

    static /* synthetic */ void g(q qVar, androidx.compose.foundation.text.input.c cVar, boolean z10, androidx.compose.foundation.text.input.internal.undo.c cVar2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        if ((i10 & 4) != 0) {
            cVar2 = androidx.compose.foundation.text.input.internal.undo.c.MergeIfPossible;
        }
        qVar.f(cVar, z10, cVar2);
    }

    public static void j(q qVar, androidx.compose.foundation.text.input.c cVar, boolean z10, androidx.compose.foundation.text.input.internal.undo.c cVar2, Function1 function1, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        if ((i10 & 4) != 0) {
            cVar2 = androidx.compose.foundation.text.input.internal.undo.c.MergeIfPossible;
        }
        qVar.f14634b.l().e();
        function1.invoke(qVar.f14634b);
        qVar.f(cVar, z10, cVar2);
        qVar.B(true);
    }

    @m1
    public static /* synthetic */ void o() {
    }

    @w2
    public static /* synthetic */ void t() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean w() {
        return ((Boolean) this.f14635c.getValue()).booleanValue();
    }

    private final void x(m mVar, m mVar2, k.a aVar, androidx.compose.foundation.text.input.internal.undo.c cVar) {
        int i10 = c.f14642a[cVar.ordinal()];
        if (i10 == 1) {
            this.f14633a.c();
        } else if (i10 == 2) {
            x.c(this.f14633a, mVar, mVar2, aVar, true);
        } else {
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            x.c(this.f14633a, mVar, mVar2, aVar, false);
        }
    }

    private final void z(boolean z10) {
        this.f14635c.setValue(Boolean.valueOf(z10));
    }

    public final void A(@qd.l k kVar) {
        this.f14634b = kVar;
    }

    @qd.l
    @PublishedApi
    public final k D() {
        m.a aVar = androidx.compose.runtime.snapshots.m.f31262e;
        androidx.compose.runtime.snapshots.m mVarG = aVar.g();
        Function1<Object, Unit> function1L = mVarG != null ? mVarG.l() : null;
        androidx.compose.runtime.snapshots.m mVarM = aVar.m(mVarG);
        try {
            if (w()) {
                androidx.compose.foundation.internal.g.i("TextFieldState does not support concurrent or nested editing.");
            }
            z(true);
            return new k(v(), null, null, null, 14, null);
        } finally {
            aVar.z(mVarG, mVarM, function1L);
        }
    }

    @m1
    public final void E(@qd.l k kVar, boolean z10, boolean z11) {
        m mVarR = k.R(this.f14634b, 0L, null, null, null, 15, null);
        if (z10) {
            androidx.compose.foundation.text.input.internal.p pVar = null;
            m mVar = null;
            n4 n4Var = null;
            this.f14634b = new k(new m(kVar.toString(), kVar.w(), null, null, null, null, 60, null), pVar, mVar, n4Var, 14, null);
        } else if (z11) {
            this.f14634b.O(u4.b((int) (kVar.w() >> 32), (int) (kVar.w() & 4294967295L)));
        }
        if (z10 || z11 || !Intrinsics.g(mVarR.d(), kVar.p())) {
            this.f14634b.i();
        }
        F(mVarR, k.R(this.f14634b, 0L, null, null, null, 15, null), true);
    }

    public final void d(@qd.l a aVar) {
        this.f14639g.add(aVar);
    }

    @PublishedApi
    public final void e(@qd.l k kVar) {
        k kVar2;
        boolean z10 = kVar.l().a() > 0;
        boolean zG = t4.g(kVar.w(), this.f14634b.w());
        boolean z11 = !zG;
        if (!z10 && zG) {
            kVar.I(true);
        }
        if (z10) {
            kVar2 = kVar;
            x(v(), k.R(kVar2, 0L, null, null, null, 15, null), kVar2.l(), androidx.compose.foundation.text.input.internal.undo.c.NeverMerge);
        } else {
            kVar2 = kVar;
        }
        E(kVar2, z10, z11);
    }

    public final void h(@qd.l Function1<? super k, Unit> function1) {
        k kVarD = D();
        try {
            function1.invoke(kVarD);
            e(kVarD);
        } finally {
            l();
        }
    }

    public final void i(@qd.m androidx.compose.foundation.text.input.c cVar, boolean z10, @qd.l androidx.compose.foundation.text.input.internal.undo.c cVar2, @qd.l Function1<? super k, Unit> function1) {
        this.f14634b.l().e();
        function1.invoke(this.f14634b);
        f(cVar, z10, cVar2);
        B(true);
    }

    public final void k(@qd.l Function1<? super k, Unit> function1) {
        this.f14634b.l().e();
        function1.invoke(this.f14634b);
        F(v(), k.R(this.f14634b, 0L, null, null, null, 15, null), true);
    }

    @PublishedApi
    public final void l() {
        z(false);
        B(false);
    }

    @qd.m
    public final t4 m() {
        return v().d();
    }

    @qd.l
    public final k n() {
        return this.f14634b;
    }

    public final long p() {
        return v().h();
    }

    @qd.l
    public final CharSequence q() {
        return v().i();
    }

    @qd.l
    public final w r() {
        return this.f14633a;
    }

    @qd.l
    public final y s() {
        return this.f14638f;
    }

    @qd.l
    public String toString() {
        m.a aVar = androidx.compose.runtime.snapshots.m.f31262e;
        androidx.compose.runtime.snapshots.m mVarG = aVar.g();
        Function1<Object, Unit> function1L = mVarG != null ? mVarG.l() : null;
        androidx.compose.runtime.snapshots.m mVarM = aVar.m(mVarG);
        try {
            return "TextFieldState(selection=" + ((Object) t4.q(p())) + ", text=\"" + ((Object) q()) + "\")";
        } finally {
            aVar.z(mVarG, mVarM, function1L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean u() {
        return ((Boolean) this.f14637e.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.l
    public final m v() {
        return (m) this.f14636d.getValue();
    }

    public final void y(@qd.l a aVar) {
        this.f14639g.remove(aVar);
    }

    @d0.d
    public /* synthetic */ q(String str, long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j10);
    }

    private q(String str, long j10, w wVar) {
        this.f14633a = wVar;
        androidx.compose.foundation.text.input.internal.p pVar = null;
        m mVar = null;
        n4 n4Var = null;
        this.f14634b = new k(new m(str, u4.c(j10, 0, str.length()), null, null, null, null, 60, null), pVar, mVar, n4Var, 14, null);
        Boolean bool = Boolean.FALSE;
        this.f14635c = y8.g(bool, null, 2, null);
        this.f14636d = y8.g(new m(str, j10, null, null, null, null, 60, null), null, 2, null);
        this.f14637e = y8.g(bool, null, 2, null);
        this.f14638f = new y(this);
        this.f14639g = new androidx.compose.runtime.collection.d<>(new a[16], 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public q(String str, long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        str = (i10 & 1) != 0 ? "" : str;
        if ((i10 & 2) != 0) {
            int length = str.length();
            j10 = u4.b(length, length);
        }
        this(str, j10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private q(String str, long j10) {
        this(str, j10, new w(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0));
    }
}