package androidx.compose.ui.platform;

import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AndroidPlatformTextInputSession.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0005¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0014R\"\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0011\u0010 \u001a\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001f¨\u0006!"}, d2 = {"Landroidx/compose/ui/platform/i2;", "", "Landroidx/compose/ui/platform/e3;", "request", "Lkotlin/Function0;", "", "onAllConnectionsClosed", "<init>", "(Landroidx/compose/ui/platform/e3;Lkotlin/jvm/functions/Function0;)V", "Landroid/view/inputmethod/EditorInfo;", "outAttrs", "Landroid/view/inputmethod/InputConnection;", "c", "(Landroid/view/inputmethod/EditorInfo;)Landroid/view/inputmethod/InputConnection;", "d", "()V", "a", "Landroidx/compose/ui/platform/e3;", "b", "Lkotlin/jvm/functions/Function0;", "Ljava/lang/Object;", "lock", "Landroidx/compose/runtime/collection/d;", "Landroidx/compose/ui/node/x2;", "Landroidx/compose/ui/text/input/e0;", "Landroidx/compose/runtime/collection/d;", "connections", "", "e", "Z", "disposed", "()Z", "isActive", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidPlatformTextInputSession.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidPlatformTextInputSession.android.kt\nandroidx/compose/ui/platform/InputMethodSession\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 Synchronization.android.kt\nandroidx/compose/ui/platform/Synchronization_androidKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,183:1\n1107#2:184\n1085#2,2:185\n32#3:187\n32#3:189\n1#4:188\n424#5,8:190\n*S KotlinDebug\n*F\n+ 1 AndroidPlatformTextInputSession.android.kt\nandroidx/compose/ui/platform/InputMethodSession\n*L\n122#1:184\n122#1:185,2\n136#1:187\n175#1:189\n178#1:190,8\n*E\n"})
final class i2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final e3 f35362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Function0<Unit> f35363b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Object f35364c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private androidx.compose.runtime.collection.d<androidx.compose.ui.node.x2<androidx.compose.ui.text.input.e0>> f35365d = new androidx.compose.runtime.collection.d<>(new androidx.compose.ui.node.x2[16], 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f35366e;

    /* JADX INFO: compiled from: AndroidPlatformTextInputSession.android.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/text/input/e0;", "closedConnection", "", "d", "(Landroidx/compose/ui/text/input/e0;)V"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nAndroidPlatformTextInputSession.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidPlatformTextInputSession.android.kt\nandroidx/compose/ui/platform/InputMethodSession$createInputConnection$1$1\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,183:1\n490#2,6:184\n516#2:190\n*S KotlinDebug\n*F\n+ 1 AndroidPlatformTextInputSession.android.kt\nandroidx/compose/ui/platform/InputMethodSession$createInputConnection$1$1\n*L\n156#1:184,6\n158#1:190\n*E\n"})
    static final class a extends Lambda implements Function1<androidx.compose.ui.text.input.e0, Unit> {
        a() {
            super(1);
        }

        public final void d(androidx.compose.ui.text.input.e0 e0Var) {
            e0Var.a();
            androidx.compose.runtime.collection.d dVar = i2.this.f35365d;
            Object[] objArr = dVar.f29587a;
            int iJ = dVar.J();
            int i10 = 0;
            while (true) {
                if (i10 >= iJ) {
                    i10 = -1;
                    break;
                } else if (Intrinsics.g((androidx.compose.ui.node.x2) objArr[i10], e0Var)) {
                    break;
                } else {
                    i10++;
                }
            }
            if (i10 >= 0) {
                i2.this.f35365d.g0(i10);
            }
            if (i2.this.f35365d.J() == 0) {
                i2.this.f35363b.invoke();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.text.input.e0 e0Var) {
            d(e0Var);
            return Unit.f107790a;
        }
    }

    public i2(@qd.l e3 e3Var, @qd.l Function0<Unit> function0) {
        this.f35362a = e3Var;
        this.f35363b = function0;
    }

    @qd.m
    public final InputConnection c(@qd.l EditorInfo editorInfo) {
        synchronized (this.f35364c) {
            if (this.f35366e) {
                return null;
            }
            androidx.compose.ui.text.input.e0 e0VarA = androidx.compose.ui.text.input.l0.a(this.f35362a.a(editorInfo), new a());
            this.f35365d.add(new androidx.compose.ui.node.x2(e0VarA));
            return e0VarA;
        }
    }

    public final void d() {
        synchronized (this.f35364c) {
            try {
                this.f35366e = true;
                androidx.compose.runtime.collection.d<androidx.compose.ui.node.x2<androidx.compose.ui.text.input.e0>> dVar = this.f35365d;
                Object[] objArr = dVar.f29587a;
                int iJ = dVar.J();
                for (int i10 = 0; i10 < iJ; i10++) {
                    androidx.compose.ui.text.input.e0 e0Var = (androidx.compose.ui.text.input.e0) ((androidx.compose.ui.node.x2) objArr[i10]).get();
                    if (e0Var != null) {
                        e0Var.a();
                    }
                }
                this.f35365d.clear();
                Unit unit = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean e() {
        return !this.f35366e;
    }
}