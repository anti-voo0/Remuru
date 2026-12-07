package androidx.compose.foundation.text;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: BasicSecureTextField.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u000f\u0010\u0004\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\u0004\u0010\u0005\"\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\b\" \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e\"4\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b\u0010\u0010\u000e\u0012\u0004\b\u0015\u0010\u0005\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0018²\u0006\u000e\u0010\u0017\u001a\u00020\u00008\n@\nX\u008a\u008e\u0002"}, d2 = {"", "g", "(Landroidx/compose/runtime/h0;I)Z", "", "k", "()V", "", "a", "Ljava/lang/String;", "TAG", "Lkotlin/Function1;", "Landroid/content/Context;", "Landroidx/compose/foundation/text/a3;", "b", "Lkotlin/jvm/functions/Function1;", "DefaultContentResolverForSecureTextField", "c", "e", "()Lkotlin/jvm/functions/Function1;", "l", "(Lkotlin/jvm/functions/Function1;)V", "f", "contentResolverForSecureTextField", "state", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBasicSecureTextField.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicSecureTextField.android.kt\nandroidx/compose/foundation/text/BasicSecureTextField_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,107:1\n75#2:108\n1047#3,6:109\n1047#3,6:115\n1047#3,6:121\n1047#3,6:127\n68#4,5:133\n85#5:138\n117#5,2:139\n*S KotlinDebug\n*F\n+ 1 BasicSecureTextField.android.kt\nandroidx/compose/foundation/text/BasicSecureTextField_androidKt\n*L\n40#1:108\n42#1:109,6\n45#1:115,6\n47#1:121,6\n54#1:127,6\n60#1:133,5\n45#1:138\n45#1:139,2\n*E\n"})
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final String f16011a = "BasicSecureTextField";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final Function1<Context, a3> f16012b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static Function1<? super Context, ? extends a3> f16013c;

    /* JADX INFO: compiled from: BasicSecureTextField.android.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"androidx/compose/foundation/text/y$a", "Landroidx/compose/foundation/text/a3;", "Landroid/net/Uri;", "uri", "", "notifyForDescendants", "Landroid/database/ContentObserver;", "observer", "", "b", "(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V", "unregisterContentObserver", "(Landroid/database/ContentObserver;)V", "a", "()Z", "showPassword", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements a3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ContentResolver f16014a;

        a(ContentResolver contentResolver) {
            this.f16014a = contentResolver;
        }

        @Override // androidx.compose.foundation.text.a3
        public boolean a() {
            try {
                return Settings.System.getInt(this.f16014a, "show_password") > 0;
            } catch (Exception unused) {
                return true;
            }
        }

        @Override // androidx.compose.foundation.text.a3
        public void b(Uri uri, boolean z10, ContentObserver contentObserver) {
            this.f16014a.registerContentObserver(uri, z10, contentObserver);
        }

        @Override // androidx.compose.foundation.text.a3
        public void unregisterContentObserver(ContentObserver contentObserver) {
            this.f16014a.unregisterContentObserver(contentObserver);
        }
    }

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"androidx/compose/runtime/s1$a", "Landroidx/compose/runtime/r1;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 BasicSecureTextField.android.kt\nandroidx/compose/foundation/text/BasicSecureTextField_androidKt\n*L\n1#1,629:1\n60#2:630\n*E\n"})
    public static final class b implements androidx.compose.runtime.r1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ a3 f16015a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c f16016b;

        public b(a3 a3Var, c cVar) {
            this.f16015a = a3Var;
            this.f16016b = cVar;
        }

        @Override // androidx.compose.runtime.r1
        public void dispose() {
            this.f16015a.unregisterContentObserver(this.f16016b);
        }
    }

    /* JADX INFO: compiled from: BasicSecureTextField.android.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"androidx/compose/foundation/text/y$c", "Landroid/database/ContentObserver;", "", "selfChange", "", "onChange", "(Z)V", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c extends ContentObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ a3 f16017a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.e5<Boolean> f16018b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(a3 a3Var, androidx.compose.runtime.e5<Boolean> e5Var, Handler handler) {
            super(handler);
            this.f16017a = a3Var;
            this.f16018b = e5Var;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z10) {
            y.i(this.f16018b, this.f16017a.a());
        }
    }

    static {
        x xVar = new x();
        f16012b = xVar;
        f16013c = xVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a c(Context context) {
        return new a(context.getContentResolver());
    }

    @qd.l
    public static final Function1<Context, a3> e() {
        return f16013c;
    }

    @androidx.annotation.m1
    public static /* synthetic */ void f() {
    }

    @androidx.compose.runtime.internal.k0(endOffset = 2285, key = -1015272320, startOffset = 1365)
    @androidx.compose.runtime.q
    public static final boolean g(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1015272320, i10, -1, "androidx.compose.foundation.text.platformAllowsRevealLastTyped (BasicSecureTextField.android.kt:38)");
        }
        Object obj = (Context) h0Var.f0(AndroidCompositionLocals_androidKt.c());
        Object obj2 = f16013c;
        boolean zM = h0Var.M(obj2) | h0Var.M(obj);
        Object objR0 = h0Var.r0();
        if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = (a3) f16013c.invoke(obj);
            h0Var.h0(objR0);
        }
        final a3 a3Var = (a3) objR0;
        boolean zM2 = h0Var.M(a3Var);
        Object objR02 = h0Var.r0();
        if (zM2 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
            objR02 = androidx.compose.runtime.y8.g(Boolean.valueOf(a3Var.a()), null, 2, null);
            h0Var.h0(objR02);
        }
        androidx.compose.runtime.e5 e5Var = (androidx.compose.runtime.e5) objR02;
        boolean zM3 = h0Var.M(a3Var);
        Object objR03 = h0Var.r0();
        if (zM3 || objR03 == androidx.compose.runtime.h0.f30440a.a()) {
            objR03 = new c(a3Var, e5Var, androidx.core.os.k.a(Looper.getMainLooper()));
            h0Var.h0(objR03);
        }
        final c cVar = (c) objR03;
        boolean zT0 = h0Var.t0(a3Var) | h0Var.t0(cVar);
        Object objR04 = h0Var.r0();
        if (zT0 || objR04 == androidx.compose.runtime.h0.f30440a.a()) {
            objR04 = new Function1() { // from class: androidx.compose.foundation.text.w
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    return y.j(a3Var, cVar, (androidx.compose.runtime.s1) obj3);
                }
            };
            h0Var.h0(objR04);
        }
        androidx.compose.runtime.y1.c(a3Var, cVar, (Function1) objR04, h0Var, 0);
        boolean zH = h(e5Var);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return zH;
    }

    private static final boolean h(androidx.compose.runtime.e5<Boolean> e5Var) {
        return e5Var.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(androidx.compose.runtime.e5<Boolean> e5Var, boolean z10) {
        e5Var.setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.runtime.r1 j(a3 a3Var, c cVar, androidx.compose.runtime.s1 s1Var) {
        a3Var.b(Settings.System.getUriFor("show_password"), false, cVar);
        return new b(a3Var, cVar);
    }

    @androidx.annotation.m1
    public static final void k() {
        f16013c = f16012b;
    }

    public static final void l(@qd.l Function1<? super Context, ? extends a3> function1) {
        f16013c = function1;
    }
}