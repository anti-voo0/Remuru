package androidx.compose.foundation;

import android.content.Context;
import android.widget.EdgeEffect;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AndroidOverscroll.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0019\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ$\u0010\u0010\u001a\u00020\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e0\rH\u0086\b¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0014¢\u0006\u0004\b\u0018\u0010\u0016J\r\u0010\u0019\u001a\u00020\u0014¢\u0006\u0004\b\u0019\u0010\u0016J\r\u0010\u001a\u001a\u00020\u0014¢\u0006\u0004\b\u001a\u0010\u0016J\r\u0010\u001b\u001a\u00020\u0014¢\u0006\u0004\b\u001b\u0010\u0016J\r\u0010\u001c\u001a\u00020\u0014¢\u0006\u0004\b\u001c\u0010\u0016J\r\u0010\u001d\u001a\u00020\u0014¢\u0006\u0004\b\u001d\u0010\u0016J\r\u0010\u001e\u001a\u00020\u0014¢\u0006\u0004\b\u001e\u0010\u0016J\r\u0010\u001f\u001a\u00020\u0014¢\u0006\u0004\b\u001f\u0010\u0016J\r\u0010 \u001a\u00020\u0014¢\u0006\u0004\b \u0010\u0016J\r\u0010!\u001a\u00020\u0014¢\u0006\u0004\b!\u0010\u0016J\r\u0010\"\u001a\u00020\n¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\n¢\u0006\u0004\b$\u0010#J\r\u0010%\u001a\u00020\n¢\u0006\u0004\b%\u0010#J\r\u0010&\u001a\u00020\n¢\u0006\u0004\b&\u0010#J\r\u0010'\u001a\u00020\n¢\u0006\u0004\b'\u0010#J\r\u0010(\u001a\u00020\n¢\u0006\u0004\b(\u0010#J\r\u0010)\u001a\u00020\n¢\u0006\u0004\b)\u0010#J\r\u0010*\u001a\u00020\n¢\u0006\u0004\b*\u0010#J\u0015\u0010-\u001a\u00020\u000e2\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u0010,\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00107\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u00108\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u00106R\u0018\u00109\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u00106R\u0018\u0010:\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u00106R\u0018\u0010;\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u00106R\u0018\u0010<\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u00106R\u0018\u0010=\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u00106R\u0018\u0010>\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u00106R\u001a\u0010A\u001a\u00020\u0014*\u0004\u0018\u00010\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b?\u0010@R\u001a\u0010C\u001a\u00020\u0014*\u0004\u0018\u00010\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bB\u0010@¨\u0006D"}, d2 = {"Landroidx/compose/foundation/q2;", "", "Landroid/content/Context;", "context", "", "glowColor", "<init>", "(Landroid/content/Context;I)V", "Landroidx/compose/foundation/gestures/u3;", "orientation", "Landroid/widget/EdgeEffect;", "e", "(Landroidx/compose/foundation/gestures/u3;)Landroid/widget/EdgeEffect;", "Lkotlin/Function1;", "", "action", "g", "(Lkotlin/jvm/functions/Function1;)V", "f", "()V", "", "C", "()Z", "s", "v", "y", "B", "r", "u", "x", "A", "q", "t", "w", "n", "()Landroid/widget/EdgeEffect;", "h", "j", "l", "o", "i", "k", "m", "Landroidx/compose/ui/unit/v;", "size", "D", "(J)V", "a", "Landroid/content/Context;", "b", "I", "c", "J", "d", "Landroid/widget/EdgeEffect;", "topEffect", "bottomEffect", "leftEffect", "rightEffect", "topEffectNegation", "bottomEffectNegation", "leftEffectNegation", "rightEffectNegation", "z", "(Landroid/widget/EdgeEffect;)Z", "isStretched", "p", "isAnimating", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidOverscroll.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidOverscroll.android.kt\nandroidx/compose/foundation/EdgeEffectWrapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,1078:1\n1#2:1079\n54#3:1080\n59#3:1082\n59#3:1084\n54#3:1086\n54#3:1088\n59#3:1090\n54#3:1092\n59#3:1094\n59#3:1096\n54#3:1098\n59#3:1100\n54#3:1102\n54#3:1104\n59#3:1106\n54#3:1108\n59#3:1110\n59#3:1112\n54#3:1114\n59#3:1116\n54#3:1118\n85#4:1081\n90#4:1083\n90#4:1085\n85#4:1087\n85#4:1089\n90#4:1091\n85#4:1093\n90#4:1095\n90#4:1097\n85#4:1099\n90#4:1101\n85#4:1103\n85#4:1105\n90#4:1107\n85#4:1109\n90#4:1111\n90#4:1113\n85#4:1115\n90#4:1117\n85#4:1119\n*S KotlinDebug\n*F\n+ 1 AndroidOverscroll.android.kt\nandroidx/compose/foundation/EdgeEffectWrapper\n*L\n1039#1:1080\n1039#1:1082\n1041#1:1084\n1041#1:1086\n1048#1:1088\n1048#1:1090\n1049#1:1092\n1049#1:1094\n1050#1:1096\n1050#1:1098\n1051#1:1100\n1051#1:1102\n1053#1:1104\n1053#1:1106\n1054#1:1108\n1054#1:1110\n1055#1:1112\n1055#1:1114\n1056#1:1116\n1056#1:1118\n1039#1:1081\n1039#1:1083\n1041#1:1085\n1041#1:1087\n1048#1:1089\n1048#1:1091\n1049#1:1093\n1049#1:1095\n1050#1:1097\n1050#1:1099\n1051#1:1101\n1051#1:1103\n1053#1:1105\n1053#1:1107\n1054#1:1109\n1054#1:1111\n1055#1:1113\n1055#1:1115\n1056#1:1117\n1056#1:1119\n*E\n"})
final class q2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Context f12686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f12687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f12688c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private EdgeEffect f12689d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private EdgeEffect f12690e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private EdgeEffect f12691f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private EdgeEffect f12692g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private EdgeEffect f12693h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.m
    private EdgeEffect f12694i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.m
    private EdgeEffect f12695j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.m
    private EdgeEffect f12696k;

    public q2(@qd.l Context context, @androidx.annotation.l int i10) {
        this.f12686a = context;
        this.f12687b = i10;
        androidx.compose.ui.unit.v.f37266b.getClass();
        this.f12688c = androidx.compose.ui.unit.v.f37267c;
    }

    private final EdgeEffect e(androidx.compose.foundation.gestures.u3 u3Var) {
        EdgeEffect edgeEffectB = o2.f12287a.b(this.f12686a);
        edgeEffectB.setColor(this.f12687b);
        if (!h.a(androidx.compose.ui.unit.v.f37266b, this.f12688c)) {
            if (u3Var == androidx.compose.foundation.gestures.u3.Vertical) {
                long j10 = this.f12688c;
                edgeEffectB.setSize((int) (j10 >> 32), (int) (j10 & 4294967295L));
                return edgeEffectB;
            }
            long j11 = this.f12688c;
            edgeEffectB.setSize((int) (j11 & 4294967295L), (int) (j11 >> 32));
        }
        return edgeEffectB;
    }

    private final boolean p(EdgeEffect edgeEffect) {
        if (edgeEffect == null) {
            return false;
        }
        return !edgeEffect.isFinished();
    }

    private final boolean z(EdgeEffect edgeEffect) {
        if (edgeEffect == null) {
            return false;
        }
        return !(o2.f12287a.c(edgeEffect) == 0.0f);
    }

    public final boolean A() {
        return p(this.f12689d);
    }

    public final boolean B() {
        return z(this.f12693h);
    }

    public final boolean C() {
        return z(this.f12689d);
    }

    public final void D(long j10) {
        this.f12688c = j10;
        EdgeEffect edgeEffect = this.f12689d;
        if (edgeEffect != null) {
            edgeEffect.setSize((int) (j10 >> 32), (int) (j10 & 4294967295L));
        }
        EdgeEffect edgeEffect2 = this.f12690e;
        if (edgeEffect2 != null) {
            edgeEffect2.setSize((int) (j10 >> 32), (int) (j10 & 4294967295L));
        }
        EdgeEffect edgeEffect3 = this.f12691f;
        if (edgeEffect3 != null) {
            edgeEffect3.setSize((int) (j10 & 4294967295L), (int) (j10 >> 32));
        }
        EdgeEffect edgeEffect4 = this.f12692g;
        if (edgeEffect4 != null) {
            edgeEffect4.setSize((int) (j10 & 4294967295L), (int) (j10 >> 32));
        }
        EdgeEffect edgeEffect5 = this.f12693h;
        if (edgeEffect5 != null) {
            edgeEffect5.setSize((int) (j10 >> 32), (int) (j10 & 4294967295L));
        }
        EdgeEffect edgeEffect6 = this.f12694i;
        if (edgeEffect6 != null) {
            edgeEffect6.setSize((int) (j10 >> 32), (int) (j10 & 4294967295L));
        }
        EdgeEffect edgeEffect7 = this.f12695j;
        if (edgeEffect7 != null) {
            edgeEffect7.setSize((int) (j10 & 4294967295L), (int) (j10 >> 32));
        }
        EdgeEffect edgeEffect8 = this.f12696k;
        if (edgeEffect8 != null) {
            edgeEffect8.setSize((int) (4294967295L & j10), (int) (j10 >> 32));
        }
    }

    public final void f() {
        EdgeEffect edgeEffect = this.f12689d;
        if (edgeEffect != null) {
            edgeEffect.finish();
        }
        EdgeEffect edgeEffect2 = this.f12690e;
        if (edgeEffect2 != null) {
            edgeEffect2.finish();
        }
        EdgeEffect edgeEffect3 = this.f12691f;
        if (edgeEffect3 != null) {
            edgeEffect3.finish();
        }
        EdgeEffect edgeEffect4 = this.f12692g;
        if (edgeEffect4 != null) {
            edgeEffect4.finish();
        }
        EdgeEffect edgeEffect5 = this.f12693h;
        if (edgeEffect5 != null) {
            edgeEffect5.finish();
        }
        EdgeEffect edgeEffect6 = this.f12694i;
        if (edgeEffect6 != null) {
            edgeEffect6.finish();
        }
        EdgeEffect edgeEffect7 = this.f12695j;
        if (edgeEffect7 != null) {
            edgeEffect7.finish();
        }
        EdgeEffect edgeEffect8 = this.f12696k;
        if (edgeEffect8 != null) {
            edgeEffect8.finish();
        }
    }

    public final void g(@qd.l Function1<? super EdgeEffect, Unit> function1) {
        EdgeEffect edgeEffect = this.f12689d;
        if (edgeEffect != null) {
            function1.invoke(edgeEffect);
        }
        EdgeEffect edgeEffect2 = this.f12690e;
        if (edgeEffect2 != null) {
            function1.invoke(edgeEffect2);
        }
        EdgeEffect edgeEffect3 = this.f12691f;
        if (edgeEffect3 != null) {
            function1.invoke(edgeEffect3);
        }
        EdgeEffect edgeEffect4 = this.f12692g;
        if (edgeEffect4 != null) {
            function1.invoke(edgeEffect4);
        }
    }

    @qd.l
    public final EdgeEffect h() {
        EdgeEffect edgeEffect = this.f12690e;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectE = e(androidx.compose.foundation.gestures.u3.Vertical);
        this.f12690e = edgeEffectE;
        return edgeEffectE;
    }

    @qd.l
    public final EdgeEffect i() {
        EdgeEffect edgeEffect = this.f12694i;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectE = e(androidx.compose.foundation.gestures.u3.Vertical);
        this.f12694i = edgeEffectE;
        return edgeEffectE;
    }

    @qd.l
    public final EdgeEffect j() {
        EdgeEffect edgeEffect = this.f12691f;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectE = e(androidx.compose.foundation.gestures.u3.Horizontal);
        this.f12691f = edgeEffectE;
        return edgeEffectE;
    }

    @qd.l
    public final EdgeEffect k() {
        EdgeEffect edgeEffect = this.f12695j;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectE = e(androidx.compose.foundation.gestures.u3.Horizontal);
        this.f12695j = edgeEffectE;
        return edgeEffectE;
    }

    @qd.l
    public final EdgeEffect l() {
        EdgeEffect edgeEffect = this.f12692g;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectE = e(androidx.compose.foundation.gestures.u3.Horizontal);
        this.f12692g = edgeEffectE;
        return edgeEffectE;
    }

    @qd.l
    public final EdgeEffect m() {
        EdgeEffect edgeEffect = this.f12696k;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectE = e(androidx.compose.foundation.gestures.u3.Horizontal);
        this.f12696k = edgeEffectE;
        return edgeEffectE;
    }

    @qd.l
    public final EdgeEffect n() {
        EdgeEffect edgeEffect = this.f12689d;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectE = e(androidx.compose.foundation.gestures.u3.Vertical);
        this.f12689d = edgeEffectE;
        return edgeEffectE;
    }

    @qd.l
    public final EdgeEffect o() {
        EdgeEffect edgeEffect = this.f12693h;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectE = e(androidx.compose.foundation.gestures.u3.Vertical);
        this.f12693h = edgeEffectE;
        return edgeEffectE;
    }

    public final boolean q() {
        return p(this.f12690e);
    }

    public final boolean r() {
        return z(this.f12694i);
    }

    public final boolean s() {
        return z(this.f12690e);
    }

    public final boolean t() {
        return p(this.f12691f);
    }

    public final boolean u() {
        return z(this.f12695j);
    }

    public final boolean v() {
        return z(this.f12691f);
    }

    public final boolean w() {
        return p(this.f12692g);
    }

    public final boolean x() {
        return z(this.f12696k);
    }

    public final boolean y() {
        return z(this.f12692g);
    }
}