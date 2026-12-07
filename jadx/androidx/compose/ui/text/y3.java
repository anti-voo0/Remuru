package androidx.compose.ui.text;

import androidx.compose.ui.text.style.g;
import androidx.compose.ui.text.style.y;
import androidx.compose.ui.text.w;
import androidx.compose.ui.text.y0;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Savers.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\" \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004\"&\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\t\" \u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0004\" \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0004\" \u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0004\"$\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000*\u00020\u00148@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016\"$\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00020\u0000*\u00020\u00188@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a\"$\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00020\u0000*\u00020\u001b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d\"$\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00020\u0000*\u00020\u001e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 \"$\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00020\u0000*\u00020!8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/ui/text/y0;", "", "a", "Landroidx/compose/runtime/saveable/d0;", "PlatformParagraphStyleSaver", "Landroidx/compose/ui/text/w;", "b", "u", "()Landroidx/compose/runtime/saveable/d0;", "emojiSupportMatchSaver", "Landroidx/compose/ui/text/style/g;", "c", "LineBreakSaver", "Landroidx/compose/ui/text/style/y;", "d", "TextMotionSaver", "Landroidx/compose/ui/text/style/y$b;", "e", "TextMotionLinearitySaver", "Landroidx/compose/ui/text/y0$a;", "w", "(Landroidx/compose/ui/text/y0$a;)Landroidx/compose/runtime/saveable/d0;", "Saver", "Landroidx/compose/ui/text/w$a;", "v", "(Landroidx/compose/ui/text/w$a;)Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/ui/text/style/g$a;", "x", "(Landroidx/compose/ui/text/style/g$a;)Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/ui/text/style/y$a;", "y", "(Landroidx/compose/ui/text/style/y$a;)Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/ui/text/style/y$b$a;", "z", "(Landroidx/compose/ui/text/style/y$b$a;)Landroidx/compose/runtime/saveable/d0;", "ui-text"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSavers.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Savers.android.kt\nandroidx/compose/ui/text/Savers_androidKt\n+ 2 Savers.kt\nandroidx/compose/ui/text/SaversKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,83:1\n101#2:84\n73#2,2:86\n73#2,2:89\n101#2:92\n1#3:85\n1#3:88\n1#3:91\n1#3:93\n*S KotlinDebug\n*F\n+ 1 Savers.android.kt\nandroidx/compose/ui/text/Savers_androidKt\n*L\n37#1:84\n38#1:86,2\n69#1:89,2\n70#1:92\n37#1:85\n38#1:88\n69#1:91\n70#1:93\n*E\n"})
public final class y3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.saveable.d0<y0, Object> f37164a = androidx.compose.runtime.saveable.g0.e(new o3(), new p3());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.saveable.d0<w, Object> f37165b = androidx.compose.runtime.saveable.g0.e(new q3(), new r3());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.saveable.d0<androidx.compose.ui.text.style.g, Object> f37166c = androidx.compose.runtime.saveable.g0.e(new s3(), new t3());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.saveable.d0<androidx.compose.ui.text.style.y, Object> f37167d = androidx.compose.runtime.saveable.g0.e(new u3(), new v3());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.saveable.d0<y.b, Object> f37168e = androidx.compose.runtime.saveable.g0.e(new w3(), new x3());

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object k(androidx.compose.runtime.saveable.h0 h0Var, androidx.compose.ui.text.style.g gVar) {
        return Integer.valueOf(gVar.q());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.text.style.g l(Object obj) {
        Intrinsics.n(obj, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) obj).intValue();
        androidx.compose.ui.text.style.g.f(iIntValue);
        return androidx.compose.ui.text.style.g.e(iIntValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object m(androidx.compose.runtime.saveable.h0 h0Var, y0 y0Var) {
        Boolean boolValueOf = Boolean.valueOf(y0Var.c());
        n3.c2(boolValueOf);
        return CollectionsKt.t(boolValueOf, n3.d2(w.d(y0Var.b()), f37165b, h0Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y0 n(Object obj) {
        Intrinsics.n(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        DefaultConstructorMarker defaultConstructorMarker = null;
        Boolean bool = obj2 != null ? (Boolean) obj2 : null;
        Intrinsics.m(bool);
        boolean zBooleanValue = bool.booleanValue();
        Object obj3 = list.get(1);
        androidx.compose.runtime.saveable.d0<w, Object> d0Var = f37165b;
        w wVar = ((!Intrinsics.g(obj3, Boolean.FALSE) || (d0Var instanceof n0)) && obj3 != null) ? (w) d0Var.b(obj3) : null;
        Intrinsics.m(wVar);
        return new y0(wVar.j(), zBooleanValue, defaultConstructorMarker);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object o(androidx.compose.runtime.saveable.h0 h0Var, y.b bVar) {
        return Integer.valueOf(bVar.j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y.b p(Object obj) {
        Intrinsics.n(obj, "null cannot be cast to non-null type kotlin.Int");
        return y.b.d(((Integer) obj).intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object q(androidx.compose.runtime.saveable.h0 h0Var, androidx.compose.ui.text.style.y yVar) {
        return CollectionsKt.t(n3.d2(y.b.d(yVar.e()), f37168e, h0Var), Boolean.valueOf(yVar.f()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.text.style.y r(Object obj) {
        Intrinsics.n(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        androidx.compose.runtime.saveable.d0<y.b, Object> d0Var = f37168e;
        DefaultConstructorMarker defaultConstructorMarker = null;
        y.b bVar = ((!Intrinsics.g(obj2, Boolean.FALSE) || (d0Var instanceof n0)) && obj2 != null) ? (y.b) d0Var.b(obj2) : null;
        Intrinsics.m(bVar);
        int iJ = bVar.j();
        Object obj3 = list.get(1);
        Boolean bool = obj3 != null ? (Boolean) obj3 : null;
        Intrinsics.m(bool);
        return new androidx.compose.ui.text.style.y(iJ, bool.booleanValue(), defaultConstructorMarker);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object s(androidx.compose.runtime.saveable.h0 h0Var, w wVar) {
        return Integer.valueOf(wVar.j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final w t(Object obj) {
        Intrinsics.n(obj, "null cannot be cast to non-null type kotlin.Int");
        return w.d(((Integer) obj).intValue());
    }

    @qd.l
    public static final androidx.compose.runtime.saveable.d0<w, Object> u() {
        return f37165b;
    }

    @qd.l
    public static final androidx.compose.runtime.saveable.d0<w, Object> v(@qd.l w.a aVar) {
        return f37165b;
    }

    @qd.l
    public static final androidx.compose.runtime.saveable.d0<y0, Object> w(@qd.l y0.a aVar) {
        return f37164a;
    }

    @qd.l
    public static final androidx.compose.runtime.saveable.d0<androidx.compose.ui.text.style.g, Object> x(@qd.l g.a aVar) {
        return f37166c;
    }

    @qd.l
    public static final androidx.compose.runtime.saveable.d0<androidx.compose.ui.text.style.y, Object> y(@qd.l y.a aVar) {
        return f37167d;
    }

    private static final androidx.compose.runtime.saveable.d0<y.b, Object> z(y.b.a aVar) {
        return f37168e;
    }
}