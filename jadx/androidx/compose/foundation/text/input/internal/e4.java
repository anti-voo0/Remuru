package androidx.compose.foundation.text.input.internal;

import android.view.View;
import android.view.inputmethod.EditorInfo;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: LegacyPlatformTextInputServiceAdapter.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0003H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\"\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\t\"4\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b\u0001\u0010\u000e\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Landroidx/compose/foundation/text/input/internal/d4;", "b", "()Landroidx/compose/foundation/text/input/internal/d4;", "Landroid/view/inputmethod/EditorInfo;", "", "f", "(Landroid/view/inputmethod/EditorInfo;)V", "", "a", "Ljava/lang/String;", "DEBUG_CLASS", "Lkotlin/Function1;", "Landroid/view/View;", "Landroidx/compose/foundation/text/input/internal/t3;", "Lkotlin/jvm/functions/Function1;", "c", "()Lkotlin/jvm/functions/Function1;", "e", "(Lkotlin/jvm/functions/Function1;)V", "d", "()V", "inputMethodManagerFactory", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class e4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final String f13909a = "AndroidLegacyPlatformTextInputServiceAdapter";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static Function1<? super View, ? extends t3> f13910b = a.f13911a;

    /* JADX INFO: compiled from: LegacyPlatformTextInputServiceAdapter.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final /* synthetic */ class a extends FunctionReferenceImpl implements Function1<View, v3> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f13911a = new a();

        a() {
            super(1, v3.class, "<init>", "<init>(Landroid/view/View;)V", 0);
        }

        public final v3 i(View view) {
            return new v3(view);
        }

        @Override // kotlin.jvm.functions.Function1
        public v3 invoke(View view) {
            return new v3(view);
        }
    }

    @qd.l
    public static final d4 b() {
        return new c();
    }

    @qd.l
    public static final Function1<View, t3> c() {
        return f13910b;
    }

    @androidx.annotation.m1
    public static /* synthetic */ void d() {
    }

    public static final void e(@qd.l Function1<? super View, ? extends t3> function1) {
        f13910b = function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(EditorInfo editorInfo) {
        if (androidx.emoji2.text.g.q()) {
            androidx.emoji2.text.g.c().G(editorInfo);
        }
    }
}