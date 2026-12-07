package androidx.compose.foundation.text.contextmenu.internal;

import android.app.RemoteAction;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.view.textclassifier.TextClassification;
import androidx.compose.foundation.layout.u9;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.ui.graphics.h2;
import androidx.compose.ui.graphics.z1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DefaultTextContextMenuDropdownProvider.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0003¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0012\u001a\u00020\u0006*\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Landroidx/compose/foundation/text/contextmenu/internal/k1;", "", "<init>", "()V", "Landroid/graphics/drawable/Icon;", "icon", "", "j", "(Landroid/graphics/drawable/Icon;Landroidx/compose/runtime/h0;I)V", "Landroid/graphics/drawable/Drawable;", "drawable", "i", "(Landroid/graphics/drawable/Drawable;Landroidx/compose/runtime/h0;I)V", "Landroidx/compose/foundation/contextmenu/s;", "Landroid/content/Context;", "context", "La0/i;", "component", "q", "(Landroidx/compose/foundation/contextmenu/s;Landroid/content/Context;La0/i;)V", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.annotation.x0(28)
@SourceDebugExtension({"SMAP\nDefaultTextContextMenuDropdownProvider.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultTextContextMenuDropdownProvider.android.kt\nandroidx/compose/foundation/text/contextmenu/internal/TextContextMenuHelperApi28\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 6 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 7 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 8 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,286:1\n1#2:287\n75#3:288\n1047#4,6:289\n1047#4,6:295\n233#5:301\n57#6:302\n61#6:305\n60#7:303\n70#7:306\n23#8:304\n*S KotlinDebug\n*F\n+ 1 DefaultTextContextMenuDropdownProvider.android.kt\nandroidx/compose/foundation/text/contextmenu/internal/TextContextMenuHelperApi28\n*L\n269#1:288\n270#1:289,6\n277#1:295,6\n278#1:301\n279#1:302\n279#1:305\n279#1:303\n279#1:306\n279#1:304\n*E\n"})
final class k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final k1 f13301a = new k1();

    /* JADX INFO: compiled from: DefaultTextContextMenuDropdownProvider.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class a implements Function3<h2, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Drawable f13302a;

        a(Drawable drawable) {
            this.f13302a = drawable;
        }

        @androidx.compose.runtime.internal.k0(endOffset = 9928, key = -1123224187, startOffset = 9902)
        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(long j10, androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 17) != 16, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1123224187, i10, -1, "androidx.compose.foundation.text.contextmenu.internal.TextContextMenuHelperApi28.textClassificationItem.<anonymous>.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:247)");
            }
            k1.f13301a.i(this.f13302a, h0Var, 48);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(h2 h2Var, androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h2Var.M(), h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: DefaultTextContextMenuDropdownProvider.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class b implements Function3<h2, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RemoteAction f13303a;

        b(RemoteAction remoteAction) {
            this.f13303a = remoteAction;
        }

        @androidx.compose.runtime.internal.k0(endOffset = 10351, key = -1261173016, startOffset = 10327)
        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(long j10, androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 17) != 16, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1261173016, i10, -1, "androidx.compose.foundation.text.contextmenu.internal.TextContextMenuHelperApi28.textClassificationItem.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:257)");
            }
            k1.f13301a.j(this.f13303a.getIcon(), h0Var, 48);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(h2 h2Var, androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h2Var.M(), h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    private k1() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 11123, key = 257732500, startOffset = 10780)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public final void i(final Drawable drawable, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(257732500);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.t0(drawable) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if (h0VarA0.r((i11 & 3) != 2, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(257732500, i11, -1, "androidx.compose.foundation.text.contextmenu.internal.TextContextMenuHelperApi28.IconBox (DefaultTextContextMenuDropdownProvider.android.kt:274)");
            }
            androidx.compose.ui.g0 g0VarW = u9.w(androidx.compose.ui.g0.O, androidx.compose.foundation.contextmenu.t.f7940a.i());
            boolean zT0 = h0VarA0.t0(drawable);
            Object objR0 = h0VarA0.r0();
            if (zT0 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function1() { // from class: androidx.compose.foundation.text.contextmenu.internal.i1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return k1.m(drawable, (androidx.compose.ui.graphics.drawscope.f) obj);
                    }
                };
                h0VarA0.h0(objR0);
            }
            androidx.compose.foundation.layout.c0.b(androidx.compose.ui.draw.q.b(g0VarW, (Function1) objR0), h0VarA0, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.text.contextmenu.internal.j1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return k1.n(this.f13276a, drawable, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 10750, key = 2116504409, startOffset = 10562)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public final void j(final Icon icon, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        o7 o7VarC0;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(2116504409);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.t0(icon) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.M(this) ? 32 : 16;
        }
        if (h0VarA0.r((i11 & 19) != 18, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(2116504409, i11, -1, "androidx.compose.foundation.text.contextmenu.internal.TextContextMenuHelperApi28.IconBox (DefaultTextContextMenuDropdownProvider.android.kt:267)");
            }
            Context context = (Context) h0VarA0.f0(AndroidCompositionLocals_androidKt.c());
            boolean zM = h0VarA0.M(icon) | h0VarA0.M(context);
            Object objR0 = h0VarA0.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = icon.loadDrawable(context);
                h0VarA0.h0(objR0);
            }
            Drawable drawable = (Drawable) objR0;
            if (drawable == null) {
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                    function2 = new Function2() { // from class: androidx.compose.foundation.text.contextmenu.internal.c1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return k1.k(this.f13239a, icon, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                        }
                    };
                    ((m6) o7VarC0).a(function2);
                }
                return;
            }
            i(drawable, h0VarA0, i11 & org.objectweb.asm.w.Y1);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            function2 = new Function2() { // from class: androidx.compose.foundation.text.contextmenu.internal.d1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return k1.l(this.f13247a, icon, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            };
            ((m6) o7VarC0).a(function2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(k1 k1Var, Icon icon, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        k1Var.j(icon, h0Var, n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(k1 k1Var, Icon icon, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        k1Var.j(icon, h0Var, n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(Drawable drawable, androidx.compose.ui.graphics.drawscope.f fVar) {
        z1 z1VarG = fVar.j5().g();
        drawable.setBounds(0, 0, (int) Float.intBitsToFloat((int) (fVar.e() >> 32)), (int) Float.intBitsToFloat((int) (fVar.e() & 4294967295L)));
        drawable.draw(androidx.compose.ui.graphics.h0.e(z1VarG));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(k1 k1Var, Drawable drawable, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        k1Var.i(drawable, h0Var, n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 9831, key = 950061013, startOffset = 9792)
    @androidx.compose.runtime.q
    public static final String r(TextClassification textClassification, androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(950061013);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(950061013, i10, -1, "androidx.compose.foundation.text.contextmenu.internal.TextContextMenuHelperApi28.textClassificationItem.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:246)");
        }
        String strValueOf = String.valueOf(textClassification.getLabel());
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return strValueOf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(Context context, TextClassification textClassification) {
        z0.f13361a.a(context, textClassification);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 10207, key = -1376593684, startOffset = 10180)
    @androidx.compose.runtime.q
    public static final String t(RemoteAction remoteAction, androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(-1376593684);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1376593684, i10, -1, "androidx.compose.foundation.text.contextmenu.internal.TextContextMenuHelperApi28.textClassificationItem.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:254)");
        }
        String string = remoteAction.getTitle().toString();
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(RemoteAction remoteAction) {
        z0.f13361a.b(remoteAction.getActionIntent());
        return Unit.f107790a;
    }

    public final void q(@qd.l androidx.compose.foundation.contextmenu.s sVar, @qd.m final Context context, @qd.l a0.i iVar) {
        if (context == null) {
            return;
        }
        int iB = iVar.b();
        final TextClassification textClassificationC = iVar.c();
        if (iB < 0) {
            Function2 function2 = new Function2() { // from class: androidx.compose.foundation.text.contextmenu.internal.e1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return k1.r(textClassificationC, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            };
            Drawable icon = textClassificationC.getIcon();
            androidx.compose.foundation.contextmenu.s.g(sVar, function2, null, false, icon != null ? new androidx.compose.runtime.internal.z(-1123224187, true, new a(icon)) : null, new Function0() { // from class: androidx.compose.foundation.text.contextmenu.internal.f1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return k1.s(context, textClassificationC);
                }
            }, 6, null);
        } else {
            final RemoteAction remoteAction = (RemoteAction) a1.a(textClassificationC).get(iB);
            androidx.compose.foundation.contextmenu.s.g(sVar, new Function2() { // from class: androidx.compose.foundation.text.contextmenu.internal.g1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return k1.t(remoteAction, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            }, null, false, ((iB == 0) || b1.a(remoteAction)) ? new androidx.compose.runtime.internal.z(-1261173016, true, new b(remoteAction)) : null, new Function0() { // from class: androidx.compose.foundation.text.contextmenu.internal.h1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return k1.u(remoteAction);
                }
            }, 6, null);
        }
    }
}