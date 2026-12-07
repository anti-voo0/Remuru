package androidx.compose.foundation.text.contextmenu.internal;

import android.R;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.compose.foundation.a5;
import androidx.compose.foundation.text.contextmenu.internal.k;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AndroidTextContextMenuToolbarProvider.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001:\u0002!'B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0017JM\u0010\u001f\u001a\u00028\u0000\"\b\b\u0000\u0010\u0019*\u00020\u0018\"\b\b\u0001\u0010\u001a*\u00020\u00182\u0006\u0010\u001b\u001a\u00028\u00012\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u001c0\u00042\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0018\u0010!\u001a\u00020\u001c2\u0006\u0010\u000f\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u001c¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u001c¢\u0006\u0004\b%\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010&R\"\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00102\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R \u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u001c0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010(R \u00106\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u001c0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010(R\u0018\u0010:\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010>\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010@\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010=¨\u0006A"}, d2 = {"Landroidx/compose/foundation/text/contextmenu/internal/k;", "Landroidx/compose/foundation/text/contextmenu/provider/l;", "Landroid/view/View;", "view", "Lkotlin/Function1;", "Landroidx/compose/foundation/text/contextmenu/internal/v0;", "callbackInjector", "Lkotlin/Function0;", "Landroidx/compose/ui/layout/j0;", "coordinatesProvider", "<init>", "(Landroid/view/View;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/foundation/text/contextmenu/internal/k$b;", "session", "Landroidx/compose/foundation/text/contextmenu/provider/k;", "dataProvider", "t", "(Landroidx/compose/foundation/text/contextmenu/internal/k$b;Landroidx/compose/foundation/text/contextmenu/provider/k;)Landroidx/compose/foundation/text/contextmenu/internal/v0;", "La0/d;", "z", "(Landroidx/compose/foundation/text/contextmenu/provider/k;)La0/d;", "Lo0/j;", "x", "(Landroidx/compose/foundation/text/contextmenu/provider/k;)Lo0/j;", "", "T", "S", "scope", "", "onValueChanged", "block", "B", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "a", "(Landroidx/compose/foundation/text/contextmenu/provider/k;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "H", "()V", "w", "Landroid/view/View;", "b", "Lkotlin/jvm/functions/Function1;", "c", "Lkotlin/jvm/functions/Function0;", "Landroidx/compose/foundation/a5;", "d", "Landroidx/compose/foundation/a5;", "mutatorMutex", "Landroidx/compose/runtime/snapshots/q0;", "e", "Landroidx/compose/runtime/snapshots/q0;", "snapshotStateObserver", "f", "onDataChange", "g", "onPositionChange", "Landroid/view/ActionMode;", "h", "Landroid/view/ActionMode;", "actionMode", "Ljava/lang/Runnable;", "i", "Ljava/lang/Runnable;", "startActionModeRunnable", "j", "finishActionModeRunnable", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.annotation.m1
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nAndroidTextContextMenuToolbarProvider.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidTextContextMenuToolbarProvider.android.kt\nandroidx/compose/foundation/text/contextmenu/internal/AndroidTextContextMenuToolbarProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,514:1\n1#2:515\n*E\n"})
public final class k implements androidx.compose.foundation.text.contextmenu.provider.l {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f13279k = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final View f13280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final Function1<v0, v0> f13281b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Function0<androidx.compose.ui.layout.j0> f13282c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final a5 f13283d = new a5();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.snapshots.q0 f13284e = new androidx.compose.runtime.snapshots.q0(new Function1() { // from class: androidx.compose.foundation.text.contextmenu.internal.e
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return k.F(this.f13250a, (Function0) obj);
        }
    });

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final Function1<Object, Unit> f13285f = new Function1() { // from class: androidx.compose.foundation.text.contextmenu.internal.f
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return k.D(this.f13253a, obj);
        }
    };

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final Function1<Object, Unit> f13286g = new Function1() { // from class: androidx.compose.foundation.text.contextmenu.internal.g
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return k.E(this.f13258a, obj);
        }
    };

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private ActionMode f13287h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.m
    private Runnable f13288i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.m
    private Runnable f13289j;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: AndroidTextContextMenuToolbarProvider.android.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u001f\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010 R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\"R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010'\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006("}, d2 = {"Landroidx/compose/foundation/text/contextmenu/internal/k$a;", "Landroidx/compose/foundation/text/contextmenu/internal/v0;", "La0/h;", "session", "Lkotlin/Function0;", "La0/d;", "dataBuilder", "Lo0/j;", "positioner", "Landroid/view/View;", "view", "<init>", "(La0/h;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroid/view/View;)V", "Landroid/view/Menu;", "menu", "", "c", "(Landroid/view/Menu;)Z", "Landroid/view/ActionMode;", "mode", "a", "(Landroid/view/ActionMode;Landroid/view/View;)Lo0/j;", "onCreateActionMode", "(Landroid/view/ActionMode;Landroid/view/Menu;)Z", "onPrepareActionMode", "Landroid/view/MenuItem;", "item", "onActionItemClicked", "(Landroid/view/ActionMode;Landroid/view/MenuItem;)Z", "", "onDestroyActionMode", "(Landroid/view/ActionMode;)V", "La0/h;", "b", "Lkotlin/jvm/functions/Function0;", "d", "Landroid/view/View;", "e", "La0/d;", "previousData", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAndroidTextContextMenuToolbarProvider.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidTextContextMenuToolbarProvider.android.kt\nandroidx/compose/foundation/text/contextmenu/internal/AndroidTextContextMenuToolbarProvider$TextActionModeCallbackImpl\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,514:1\n35#2,5:515\n1#3:520\n*S KotlinDebug\n*F\n+ 1 AndroidTextContextMenuToolbarProvider.android.kt\nandroidx/compose/foundation/text/contextmenu/internal/AndroidTextContextMenuToolbarProvider$TextActionModeCallbackImpl\n*L\n284#1:515,5\n*E\n"})
    static final class a implements v0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final a0.h f13290a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final Function0<a0.d> f13291b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private Function0<o0.j> f13292c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        private final View f13293d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.m
        private a0.d f13294e;

        public a(@qd.l a0.h hVar, @qd.l Function0<a0.d> function0, @qd.l Function0<o0.j> function02, @qd.l View view) {
            this.f13290a = hVar;
            this.f13291b = function0;
            this.f13292c = function02;
            this.f13293d = view;
        }

        public static /* synthetic */ boolean b(a0.b bVar, a aVar, MenuItem menuItem) {
            d(bVar, aVar, menuItem);
            return true;
        }

        private final boolean c(Menu menu) {
            a0.d dVarInvoke = this.f13291b.invoke();
            if (Intrinsics.g(dVarInvoke, this.f13294e)) {
                return false;
            }
            menu.clear();
            List listB = dVarInvoke.b();
            int size = listB.size();
            int i10 = 1;
            int i11 = 1;
            for (int i12 = 0; i12 < size; i12++) {
                final a0.b bVar = (a0.b) listB.get(i12);
                if (bVar instanceof a0.e) {
                    int i13 = i10 + 1;
                    Object objA = bVar.a();
                    a0.f fVar = a0.f.f19a;
                    MenuItem menuItemAdd = menu.add(i11, Intrinsics.g(objA, fVar.c()) ? R.id.cut : Intrinsics.g(objA, fVar.b()) ? R.id.copy : Intrinsics.g(objA, fVar.d()) ? R.id.paste : Intrinsics.g(objA, fVar.e()) ? R.id.selectAll : Intrinsics.g(objA, fVar.a()) ? R.id.autofill : i10, i10, ((a0.e) bVar).b());
                    menuItemAdd.setShowAsAction(2);
                    menuItemAdd.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: androidx.compose.foundation.text.contextmenu.internal.j
                        @Override // android.view.MenuItem.OnMenuItemClickListener
                        public final boolean onMenuItemClick(MenuItem menuItem) {
                            k.a.b(bVar, this, menuItem);
                            return true;
                        }
                    });
                    i10 = i13;
                } else if (bVar instanceof a0.i) {
                    if (Build.VERSION.SDK_INT >= 28) {
                        a0.i iVar = (a0.i) bVar;
                        q1.f13340a.e(menu, i10, this.f13293d.getContext(), iVar.c(), iVar.b());
                        i10++;
                    }
                } else if (bVar instanceof a0.g) {
                    i11++;
                }
            }
            return true;
        }

        private static final boolean d(a0.b bVar, a aVar, MenuItem menuItem) {
            ((a0.e) bVar).d().invoke(aVar.f13290a);
            return true;
        }

        @Override // androidx.compose.foundation.text.contextmenu.internal.v0
        @qd.l
        public o0.j a(@qd.l ActionMode actionMode, @qd.m View view) {
            return this.f13292c.invoke();
        }

        @Override // androidx.compose.foundation.text.contextmenu.internal.v0
        public boolean onActionItemClicked(@qd.l ActionMode actionMode, @qd.l MenuItem menuItem) {
            return false;
        }

        @Override // androidx.compose.foundation.text.contextmenu.internal.v0
        public boolean onCreateActionMode(@qd.l ActionMode actionMode, @qd.l Menu menu) {
            c(menu);
            return menu.size() > 0;
        }

        @Override // androidx.compose.foundation.text.contextmenu.internal.v0
        public void onDestroyActionMode(@qd.l ActionMode actionMode) {
            this.f13290a.close();
        }

        @Override // androidx.compose.foundation.text.contextmenu.internal.v0
        public boolean onPrepareActionMode(@qd.l ActionMode actionMode, @qd.l Menu menu) {
            return c(menu);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: AndroidTextContextMenuToolbarProvider.android.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\t¨\u0006\u000b"}, d2 = {"Landroidx/compose/foundation/text/contextmenu/internal/k$b;", "La0/h;", "<init>", "()V", "", "close", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/channels/p;", "Lkotlinx/coroutines/channels/p;", "channel", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final class b implements a0.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final kotlinx.coroutines.channels.p<Unit> f13295a = kotlinx.coroutines.channels.s.d(0, null, null, 7, null);

        @qd.m
        public final Object a(@qd.l Continuation<? super Unit> continuation) {
            Object objX = this.f13295a.X(continuation);
            return objX == CoroutineSingletons.COROUTINE_SUSPENDED ? objX : Unit.f107790a;
        }

        @Override // a0.h
        public void close() {
            this.f13295a.n(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: AndroidTextContextMenuToolbarProvider.android.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.contextmenu.internal.AndroidTextContextMenuToolbarProvider$showTextContextMenu$2", f = "AndroidTextContextMenuToolbarProvider.android.kt", i = {}, l = {org.objectweb.asm.w.f117721q3}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nAndroidTextContextMenuToolbarProvider.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidTextContextMenuToolbarProvider.android.kt\nandroidx/compose/foundation/text/contextmenu/internal/AndroidTextContextMenuToolbarProvider$showTextContextMenu$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,514:1\n1#2:515\n*E\n"})
    static final class c extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f13296a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.contextmenu.provider.k f13298c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(androidx.compose.foundation.text.contextmenu.provider.k kVar, Continuation<? super c> continuation) {
            super(1, continuation);
            this.f13298c = kVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void q(k kVar, v0 v0Var, b bVar) {
            ActionMode actionModeB = m1.f13315a.b(kVar.f13280a, v0Var);
            Intrinsics.g(kVar.f13287h, actionModeB);
            if (actionModeB == null) {
                bVar.close();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void z(k kVar) {
            ActionMode actionMode = kVar.f13287h;
            if (actionMode != null) {
                actionMode.finish();
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return k.this.new c(this.f13298c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Handler handler;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f13296a;
            try {
                if (i10 == 0) {
                    ResultKt.n(obj);
                    final b bVar = new b();
                    final v0 v0VarT = k.this.t(bVar, this.f13298c);
                    Looper looperMyLooper = Looper.myLooper();
                    Handler handler2 = k.this.f13280a.getHandler();
                    if (looperMyLooper != (handler2 != null ? handler2.getLooper() : null)) {
                        Runnable runnable = k.this.f13288i;
                        if (runnable == null) {
                            final k kVar = k.this;
                            Runnable runnable2 = new Runnable() { // from class: androidx.compose.foundation.text.contextmenu.internal.l
                                @Override // java.lang.Runnable
                                public final void run() {
                                    k.c.q(kVar, v0VarT, bVar);
                                }
                            };
                            kVar.f13288i = runnable2;
                            runnable = runnable2;
                        }
                        k.this.f13280a.post(runnable);
                    } else {
                        k kVar2 = k.this;
                        ActionMode actionModeB = m1.f13315a.b(kVar2.f13280a, v0VarT);
                        if (actionModeB == null) {
                            return Unit.f107790a;
                        }
                        kVar2.f13287h = actionModeB;
                    }
                    this.f13296a = 1;
                    if (bVar.a(this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                }
                if (Looper.myLooper() != (handler != null ? handler.getLooper() : null)) {
                    Runnable runnable3 = k.this.f13289j;
                    if (runnable3 == null) {
                        final k kVar3 = k.this;
                        Runnable runnable4 = new Runnable() { // from class: androidx.compose.foundation.text.contextmenu.internal.m
                            @Override // java.lang.Runnable
                            public final void run() {
                                k.c.z(kVar3);
                            }
                        };
                        kVar3.f13289j = runnable4;
                        runnable3 = runnable4;
                    }
                    k.this.f13280a.post(runnable3);
                } else {
                    ActionMode actionMode = k.this.f13287h;
                    if (actionMode != null) {
                        actionMode.finish();
                    }
                }
                Runnable runnable5 = k.this.f13288i;
                if (runnable5 != null) {
                    k.this.f13280a.removeCallbacks(runnable5);
                }
                k.this.f13287h = null;
                return Unit.f107790a;
            } finally {
                k.this.f13284e.f();
                Looper looperMyLooper2 = Looper.myLooper();
                handler = k.this.f13280a.getHandler();
                if (looperMyLooper2 != (handler != null ? handler.getLooper() : null)) {
                    Runnable runnable6 = k.this.f13289j;
                    if (runnable6 == null) {
                        final k kVar4 = k.this;
                        Runnable runnable7 = new Runnable() { // from class: androidx.compose.foundation.text.contextmenu.internal.m
                            @Override // java.lang.Runnable
                            public final void run() {
                                k.c.z(kVar4);
                            }
                        };
                        kVar4.f13289j = runnable7;
                        runnable6 = runnable7;
                    }
                    k.this.f13280a.post(runnable6);
                } else {
                    ActionMode actionMode2 = k.this.f13287h;
                    if (actionMode2 != null) {
                        actionMode2.finish();
                    }
                }
                Runnable runnable8 = k.this.f13288i;
                if (runnable8 != null) {
                    k.this.f13280a.removeCallbacks(runnable8);
                }
                k.this.f13287h = null;
            }
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((c) create(continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public k(@qd.l View view, @qd.m Function1<? super v0, ? extends v0> function1, @qd.l Function0<? extends androidx.compose.ui.layout.j0> function0) {
        this.f13280a = view;
        this.f13281b = function1;
        this.f13282c = function0;
    }

    private static final a0.d A(androidx.compose.foundation.text.contextmenu.provider.k kVar) {
        return kVar.o();
    }

    private final <T, S> T B(S s10, Function1<? super S, Unit> function1, final Function0<? extends T> function0) throws Throwable {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        this.f13284e.m(s10, function1, new Function0() { // from class: androidx.compose.foundation.text.contextmenu.internal.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return k.C(objectRef, function0);
            }
        });
        T t10 = objectRef.f108336a;
        if (t10 != null) {
            return t10;
        }
        Intrinsics.S("result");
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.Object] */
    public static final Unit C(Ref.ObjectRef objectRef, Function0 function0) {
        objectRef.f108336a = function0.invoke();
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D(k kVar, Object obj) {
        ActionMode actionMode = kVar.f13287h;
        if (actionMode != null) {
            actionMode.invalidate();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E(k kVar, Object obj) {
        ActionMode actionMode = kVar.f13287h;
        if (actionMode != null) {
            m1.f13315a.a(actionMode);
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F(k kVar, final Function0 function0) {
        Handler handler = kVar.f13280a.getHandler();
        if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
            function0.invoke();
        } else {
            Handler handler2 = kVar.f13280a.getHandler();
            if (handler2 != null) {
                handler2.post(new Runnable() { // from class: androidx.compose.foundation.text.contextmenu.internal.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        function0.invoke();
                    }
                });
            }
        }
        return Unit.f107790a;
    }

    private static final void G(Function0 function0) {
        function0.invoke();
    }

    public static o0.j e(k kVar, androidx.compose.foundation.text.contextmenu.provider.k kVar2) {
        return kVar.x(kVar2);
    }

    public static a0.d f(k kVar, androidx.compose.foundation.text.contextmenu.provider.k kVar2) {
        return kVar.z(kVar2);
    }

    public static a0.d h(androidx.compose.foundation.text.contextmenu.provider.k kVar) {
        return kVar.o();
    }

    public static void j(Function0 function0) {
        function0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final v0 t(b bVar, final androidx.compose.foundation.text.contextmenu.provider.k kVar) {
        v0 v0VarInvoke;
        a aVar = new a(bVar, new Function0() { // from class: androidx.compose.foundation.text.contextmenu.internal.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return k.f(this.f13229a, kVar);
            }
        }, new Function0() { // from class: androidx.compose.foundation.text.contextmenu.internal.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return k.e(this.f13234a, kVar);
            }
        }, this.f13280a);
        Function1<v0, v0> function1 = this.f13281b;
        return (function1 == null || (v0VarInvoke = function1.invoke(aVar)) == null) ? aVar : v0VarInvoke;
    }

    private static final a0.d u(k kVar, androidx.compose.foundation.text.contextmenu.provider.k kVar2) {
        return kVar.z(kVar2);
    }

    private static final o0.j v(k kVar, androidx.compose.foundation.text.contextmenu.provider.k kVar2) {
        return kVar.x(kVar2);
    }

    private final o0.j x(final androidx.compose.foundation.text.contextmenu.provider.k kVar) {
        return (o0.j) B("positioner", this.f13286g, new Function0() { // from class: androidx.compose.foundation.text.contextmenu.internal.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return k.y(this.f13263a, kVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o0.j y(k kVar, androidx.compose.foundation.text.contextmenu.provider.k kVar2) {
        androidx.compose.ui.layout.j0 j0VarInvoke = kVar.f13282c.invoke();
        if (!j0VarInvoke.z()) {
            j0VarInvoke = null;
        }
        androidx.compose.ui.layout.j0 j0Var = j0VarInvoke;
        if (j0Var != null) {
            return kVar2.Oa(j0Var).T(androidx.compose.ui.layout.k0.h(j0Var));
        }
        o0.j.f114495e.getClass();
        return o0.j.f114497g;
    }

    private final a0.d z(final androidx.compose.foundation.text.contextmenu.provider.k kVar) {
        return (a0.d) B("dataBuilder", this.f13285f, new Function0() { // from class: androidx.compose.foundation.text.contextmenu.internal.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return kVar.o();
            }
        });
    }

    public final void H() {
        this.f13284e.t();
    }

    @Override // androidx.compose.foundation.text.contextmenu.provider.l
    @qd.m
    public Object a(@qd.l androidx.compose.foundation.text.contextmenu.provider.k kVar, @qd.l Continuation<? super Unit> continuation) {
        Object objE = a5.e(this.f13283d, null, new c(kVar, null), continuation, 1, null);
        return objE == CoroutineSingletons.COROUTINE_SUSPENDED ? objE : Unit.f107790a;
    }

    public final void w() {
        this.f13284e.u();
        this.f13284e.f();
        ActionMode actionMode = this.f13287h;
        if (actionMode != null) {
            actionMode.finish();
        }
        this.f13287h = null;
    }
}