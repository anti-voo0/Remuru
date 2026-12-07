package v0;

import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import androidx.annotation.m1;
import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.j;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: TextActionModeCallback.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001c\b\u0001\u0018\u00002\u00020\u0001B}\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rJ/\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001a\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u001a\u0010\u0019J!\u0010\u001c\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0011\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b \u0010!J\u001f\u0010\"\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\"\u0010#R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010$\u001a\u0004\b%\u0010&R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R*\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010$\u001a\u0004\b,\u0010&\"\u0004\b-\u0010.R*\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010$\u001a\u0004\b0\u0010&\"\u0004\b1\u0010.R*\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010$\u001a\u0004\b2\u0010&\"\u0004\b3\u0010.R*\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010$\u001a\u0004\b4\u0010&\"\u0004\b5\u0010.R*\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010$\u001a\u0004\b/\u0010&\"\u0004\b6\u0010.¨\u00067"}, d2 = {"Lv0/d;", "", "Lkotlin/Function0;", "", "onActionModeDestroy", "Lo0/j;", "rect", "onCopyRequested", "onPasteRequested", "onCutRequested", "onSelectAllRequested", "onAutofillRequested", "<init>", "(Lkotlin/jvm/functions/Function0;Lo0/j;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Landroid/view/Menu;", "menu", "Lv0/b;", "item", "callback", "b", "(Landroid/view/Menu;Lv0/b;Lkotlin/jvm/functions/Function0;)V", "Landroid/view/ActionMode;", "mode", "", "k", "(Landroid/view/ActionMode;Landroid/view/Menu;)Z", "m", "Landroid/view/MenuItem;", "j", "(Landroid/view/ActionMode;Landroid/view/MenuItem;)Z", "l", "()V", "t", "(Landroid/view/Menu;)V", "a", "(Landroid/view/Menu;Lv0/b;)V", "Lkotlin/jvm/functions/Function0;", "c", "()Lkotlin/jvm/functions/Function0;", "Lo0/j;", "i", "()Lo0/j;", "s", "(Lo0/j;)V", "e", "o", "(Lkotlin/jvm/functions/Function0;)V", "d", "g", "q", "f", "p", "h", "r", "n", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nTextActionModeCallback.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextActionModeCallback.android.kt\nandroidx/compose/ui/platform/actionmodecallback/TextActionModeCallback\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,120:1\n1#2:121\n*E\n"})
public final class d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f119201h = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @m
    private final Function0<Unit> f119202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private j f119203b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @m
    private Function0<Unit> f119204c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @m
    private Function0<Unit> f119205d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @m
    private Function0<Unit> f119206e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @m
    private Function0<Unit> f119207f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @m
    private Function0<Unit> f119208g;

    public d() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    private final void b(Menu menu, b bVar, Function0<Unit> function0) {
        if (function0 != null && menu.findItem(bVar.c()) == null) {
            a(menu, bVar);
        } else {
            if (function0 != null || menu.findItem(bVar.c()) == null) {
                return;
            }
            menu.removeItem(bVar.c());
        }
    }

    public final void a(@l Menu menu, @l b bVar) {
        menu.add(0, bVar.c(), bVar.d(), bVar.e()).setShowAsAction(1);
    }

    @m
    public final Function0<Unit> c() {
        return this.f119202a;
    }

    @m
    public final Function0<Unit> d() {
        return this.f119208g;
    }

    @m
    public final Function0<Unit> e() {
        return this.f119204c;
    }

    @m
    public final Function0<Unit> f() {
        return this.f119206e;
    }

    @m
    public final Function0<Unit> g() {
        return this.f119205d;
    }

    @m
    public final Function0<Unit> h() {
        return this.f119207f;
    }

    @l
    public final j i() {
        return this.f119203b;
    }

    public final boolean j(@m ActionMode actionMode, @m MenuItem menuItem) {
        Intrinsics.m(menuItem);
        int itemId = menuItem.getItemId();
        if (itemId == b.Copy.c()) {
            Function0<Unit> function0 = this.f119204c;
            if (function0 != null) {
                function0.invoke();
            }
        } else if (itemId == b.Paste.c()) {
            Function0<Unit> function02 = this.f119205d;
            if (function02 != null) {
                function02.invoke();
            }
        } else if (itemId == b.Cut.c()) {
            Function0<Unit> function03 = this.f119206e;
            if (function03 != null) {
                function03.invoke();
            }
        } else if (itemId == b.SelectAll.c()) {
            Function0<Unit> function04 = this.f119207f;
            if (function04 != null) {
                function04.invoke();
            }
        } else {
            if (itemId != b.Autofill.c()) {
                return false;
            }
            Function0<Unit> function05 = this.f119208g;
            if (function05 != null) {
                function05.invoke();
            }
        }
        if (actionMode == null) {
            return true;
        }
        actionMode.finish();
        return true;
    }

    public final boolean k(@m ActionMode actionMode, @m Menu menu) {
        if (menu == null) {
            throw new IllegalArgumentException("onCreateActionMode requires a non-null menu");
        }
        if (actionMode == null) {
            throw new IllegalArgumentException("onCreateActionMode requires a non-null mode");
        }
        if (this.f119204c != null) {
            a(menu, b.Copy);
        }
        if (this.f119205d != null) {
            a(menu, b.Paste);
        }
        if (this.f119206e != null) {
            a(menu, b.Cut);
        }
        if (this.f119207f != null) {
            a(menu, b.SelectAll);
        }
        if (this.f119208g == null) {
            return true;
        }
        a(menu, b.Autofill);
        return true;
    }

    public final void l() {
        Function0<Unit> function0 = this.f119202a;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final boolean m(@m ActionMode actionMode, @m Menu menu) {
        if (actionMode == null || menu == null) {
            return false;
        }
        t(menu);
        return true;
    }

    public final void n(@m Function0<Unit> function0) {
        this.f119208g = function0;
    }

    public final void o(@m Function0<Unit> function0) {
        this.f119204c = function0;
    }

    public final void p(@m Function0<Unit> function0) {
        this.f119206e = function0;
    }

    public final void q(@m Function0<Unit> function0) {
        this.f119205d = function0;
    }

    public final void r(@m Function0<Unit> function0) {
        this.f119207f = function0;
    }

    public final void s(@l j jVar) {
        this.f119203b = jVar;
    }

    @m1
    public final void t(@l Menu menu) {
        b(menu, b.Copy, this.f119204c);
        b(menu, b.Paste, this.f119205d);
        b(menu, b.Cut, this.f119206e);
        b(menu, b.SelectAll, this.f119207f);
        b(menu, b.Autofill, this.f119208g);
    }

    public d(@m Function0<Unit> function0, @l j jVar, @m Function0<Unit> function02, @m Function0<Unit> function03, @m Function0<Unit> function04, @m Function0<Unit> function05, @m Function0<Unit> function06) {
        this.f119202a = function0;
        this.f119203b = jVar;
        this.f119204c = function02;
        this.f119205d = function03;
        this.f119206e = function04;
        this.f119207f = function05;
        this.f119208g = function06;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public d(Function0 function0, j jVar, Function0 function02, Function0 function03, Function0 function04, Function0 function05, Function0 function06, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        function0 = (i10 & 1) != 0 ? null : function0;
        if ((i10 & 2) != 0) {
            j.f114495e.getClass();
            jVar = j.a();
        }
        this(function0, jVar, (i10 & 4) != 0 ? null : function02, (i10 & 8) != 0 ? null : function03, (i10 & 16) != 0 ? null : function04, (i10 & 32) != 0 ? null : function05, (i10 & 64) != 0 ? null : function06);
    }
}