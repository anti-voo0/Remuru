package androidx.compose.ui.text.font;

import android.content.Context;
import android.graphics.Typeface;
import androidx.core.content.res.i;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AndroidFontLoader.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001c\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0082@¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/ui/text/font/m1;", "Landroid/content/Context;", "context", "Landroid/graphics/Typeface;", "c", "(Landroidx/compose/ui/text/font/m1;Landroid/content/Context;)Landroid/graphics/Typeface;", "d", "(Landroidx/compose/ui/text/font/m1;Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ui-text"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidFontLoader.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidFontLoader.android.kt\nandroidx/compose/ui/text/font/AndroidFontLoader_androidKt\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,91:1\n351#2,11:92\n*S KotlinDebug\n*F\n+ 1 AndroidFontLoader.android.kt\nandroidx/compose/ui/text/font/AndroidFontLoader_androidKt\n*L\n70#1:92,11\n*E\n"})
public final class g {

    /* JADX INFO: compiled from: AndroidFontLoader.android.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"androidx/compose/ui/text/font/g$a", "Landroidx/core/content/res/i$f;", "Landroid/graphics/Typeface;", "typeface", "", "g", "(Landroid/graphics/Typeface;)V", "", "reason", "f", "(I)V", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends i.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.n<Typeface> f36409a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m1 f36410b;

        /* JADX WARN: Multi-variable type inference failed */
        a(kotlinx.coroutines.n<? super Typeface> nVar, m1 m1Var) {
            this.f36409a = nVar;
            this.f36410b = m1Var;
        }

        @Override // androidx.core.content.res.i.f
        public void f(int i10) {
            this.f36409a.i(new IllegalStateException("Unable to load font " + this.f36410b + " (reason=" + i10 + ')'));
        }

        @Override // androidx.core.content.res.i.f
        public void g(Typeface typeface) {
            kotlinx.coroutines.n<Typeface> nVar = this.f36409a;
            Result.Companion companion = Result.f107742b;
            nVar.resumeWith(typeface);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Typeface c(m1 m1Var, Context context) {
        Typeface typefaceJ = androidx.core.content.res.i.j(context, m1Var.i());
        Intrinsics.m(typefaceJ);
        return typefaceJ;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object d(m1 m1Var, Context context, Continuation<? super Typeface> continuation) {
        kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.e(continuation), 1);
        pVar.j0();
        androidx.core.content.res.i.l(context, m1Var.i(), new a(pVar, m1Var), null);
        Object objX = pVar.x();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objX;
    }
}