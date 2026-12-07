package androidx.compose.foundation.text;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: AutofillHighlight.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a'\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\"\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00000\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"&\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\r\u0010\t\u0012\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/graphics/x1;", "brush", "Landroidx/compose/ui/graphics/h2;", "color", "defaultColor", "f", "(Landroidx/compose/ui/graphics/x1;JJ)Landroidx/compose/ui/graphics/x1;", "Landroidx/compose/runtime/g6;", "a", "Landroidx/compose/runtime/g6;", "c", "()Landroidx/compose/runtime/g6;", "LocalAutofillHighlightBrush", "b", "d", "e", "()V", "LocalAutofillHighlightColor", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.g6<androidx.compose.ui.graphics.x1> f14745a = androidx.compose.runtime.y0.l(null, new l(), 1, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.g6<androidx.compose.ui.graphics.h2> f14746b = androidx.compose.runtime.y0.l(null, a.f14747a, 1, null);

    /* JADX INFO: compiled from: AutofillHighlight.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class a implements Function0<androidx.compose.ui.graphics.h2> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f14747a = new a();

        a() {
        }

        public final long d() {
            return androidx.compose.ui.graphics.j2.b(1308617531);
        }

        @Override // kotlin.jvm.functions.Function0
        public androidx.compose.ui.graphics.h2 invoke() {
            return androidx.compose.ui.graphics.h2.n(androidx.compose.ui.graphics.j2.b(1308617531));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.graphics.x1 b() {
        return new androidx.compose.ui.graphics.l5(androidx.compose.ui.graphics.j2.b(1308617531), null);
    }

    @qd.l
    public static final androidx.compose.runtime.g6<androidx.compose.ui.graphics.x1> c() {
        return f14745a;
    }

    @qd.l
    public static final androidx.compose.runtime.g6<androidx.compose.ui.graphics.h2> d() {
        return f14746b;
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Use LocalAutofillHighlightBrush instead. To provide a solid color, use SolidColor(yourColor).", replaceWith = @ReplaceWith(expression = "LocalAutofillHighlightBrush", imports = {"androidx.compose.foundation.text.LocalAutofillHighlightBrush"}))
    public static /* synthetic */ void e() {
    }

    @qd.l
    public static final androidx.compose.ui.graphics.x1 f(@qd.l androidx.compose.ui.graphics.x1 x1Var, long j10, long j11) {
        return !androidx.compose.ui.graphics.h2.y(j10, j11) ? new androidx.compose.ui.graphics.l5(j10, null) : x1Var;
    }
}