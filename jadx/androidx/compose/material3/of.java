package androidx.compose.material3;

import androidx.compose.material3.internal.p2;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ExposedDropdownMenu.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0095\u0003\u00105\u001a\u0002042\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u000b2\b\b\u0002\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010\u0012\u001a\u00020\u000b2\b\b\u0002\u0010\u0013\u001a\u00020\u000b2\b\b\u0002\u0010\u0014\u001a\u00020\u000b2\b\b\u0002\u0010\u0015\u001a\u00020\u000b2\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u000b2\b\b\u0002\u0010\u0019\u001a\u00020\u000b2\b\b\u0002\u0010\u001a\u001a\u00020\u000b2\b\b\u0002\u0010\u001b\u001a\u00020\u000b2\b\b\u0002\u0010\u001c\u001a\u00020\u000b2\b\b\u0002\u0010\u001d\u001a\u00020\u000b2\b\b\u0002\u0010\u001e\u001a\u00020\u000b2\b\b\u0002\u0010\u001f\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\u000b2\b\b\u0002\u0010!\u001a\u00020\u000b2\b\b\u0002\u0010\"\u001a\u00020\u000b2\b\b\u0002\u0010#\u001a\u00020\u000b2\b\b\u0002\u0010$\u001a\u00020\u000b2\b\b\u0002\u0010%\u001a\u00020\u000b2\b\b\u0002\u0010&\u001a\u00020\u000b2\b\b\u0002\u0010'\u001a\u00020\u000b2\b\b\u0002\u0010(\u001a\u00020\u000b2\b\b\u0002\u0010)\u001a\u00020\u000b2\b\b\u0002\u0010*\u001a\u00020\u000b2\b\b\u0002\u0010+\u001a\u00020\u000b2\b\b\u0002\u0010,\u001a\u00020\u000b2\b\b\u0002\u0010-\u001a\u00020\u000b2\b\b\u0002\u0010.\u001a\u00020\u000b2\b\b\u0002\u0010/\u001a\u00020\u000b2\b\b\u0002\u00100\u001a\u00020\u000b2\b\b\u0002\u00101\u001a\u00020\u000b2\b\b\u0002\u00102\u001a\u00020\u000b2\b\b\u0002\u00103\u001a\u00020\u000bH\u0007¢\u0006\u0004\b5\u00106J\u0095\u0003\u0010;\u001a\u0002042\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u000b2\b\b\u0002\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010\u0012\u001a\u00020\u000b2\b\b\u0002\u0010\u0013\u001a\u00020\u000b2\b\b\u0002\u0010\u0014\u001a\u00020\u000b2\b\b\u0002\u0010\u0015\u001a\u00020\u000b2\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u00107\u001a\u00020\u000b2\b\b\u0002\u00108\u001a\u00020\u000b2\b\b\u0002\u00109\u001a\u00020\u000b2\b\b\u0002\u0010:\u001a\u00020\u000b2\b\b\u0002\u0010\u001c\u001a\u00020\u000b2\b\b\u0002\u0010\u001d\u001a\u00020\u000b2\b\b\u0002\u0010\u001e\u001a\u00020\u000b2\b\b\u0002\u0010\u001f\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\u000b2\b\b\u0002\u0010!\u001a\u00020\u000b2\b\b\u0002\u0010\"\u001a\u00020\u000b2\b\b\u0002\u0010#\u001a\u00020\u000b2\b\b\u0002\u0010$\u001a\u00020\u000b2\b\b\u0002\u0010%\u001a\u00020\u000b2\b\b\u0002\u0010&\u001a\u00020\u000b2\b\b\u0002\u0010'\u001a\u00020\u000b2\b\b\u0002\u0010(\u001a\u00020\u000b2\b\b\u0002\u0010)\u001a\u00020\u000b2\b\b\u0002\u0010*\u001a\u00020\u000b2\b\b\u0002\u0010+\u001a\u00020\u000b2\b\b\u0002\u0010,\u001a\u00020\u000b2\b\b\u0002\u0010-\u001a\u00020\u000b2\b\b\u0002\u0010.\u001a\u00020\u000b2\b\b\u0002\u0010/\u001a\u00020\u000b2\b\b\u0002\u00100\u001a\u00020\u000b2\b\b\u0002\u00101\u001a\u00020\u000b2\b\b\u0002\u00102\u001a\u00020\u000b2\b\b\u0002\u00103\u001a\u00020\u000bH\u0007¢\u0006\u0004\b;\u00106J\u0017\u0010<\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b<\u0010=J\u0081\u0003\u0010?\u001a\u0002042\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\b\b\u0002\u0010>\u001a\u00020\u000b2\b\b\u0002\u0010\u0013\u001a\u00020\u000b2\b\b\u0002\u0010\u0014\u001a\u00020\u000b2\b\b\u0002\u0010\u0015\u001a\u00020\u000b2\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u000b2\b\b\u0002\u0010\u0019\u001a\u00020\u000b2\b\b\u0002\u0010\u001a\u001a\u00020\u000b2\b\b\u0002\u0010\u001b\u001a\u00020\u000b2\b\b\u0002\u0010\u001c\u001a\u00020\u000b2\b\b\u0002\u0010\u001d\u001a\u00020\u000b2\b\b\u0002\u0010\u001e\u001a\u00020\u000b2\b\b\u0002\u0010\u001f\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\u000b2\b\b\u0002\u0010!\u001a\u00020\u000b2\b\b\u0002\u0010\"\u001a\u00020\u000b2\b\b\u0002\u0010#\u001a\u00020\u000b2\b\b\u0002\u0010$\u001a\u00020\u000b2\b\b\u0002\u0010%\u001a\u00020\u000b2\b\b\u0002\u0010&\u001a\u00020\u000b2\b\b\u0002\u0010'\u001a\u00020\u000b2\b\b\u0002\u0010(\u001a\u00020\u000b2\b\b\u0002\u0010)\u001a\u00020\u000b2\b\b\u0002\u0010*\u001a\u00020\u000b2\b\b\u0002\u0010+\u001a\u00020\u000b2\b\b\u0002\u0010,\u001a\u00020\u000b2\b\b\u0002\u0010-\u001a\u00020\u000b2\b\b\u0002\u0010.\u001a\u00020\u000b2\b\b\u0002\u0010/\u001a\u00020\u000b2\b\b\u0002\u00100\u001a\u00020\u000b2\b\b\u0002\u00101\u001a\u00020\u000b2\b\b\u0002\u00102\u001a\u00020\u000b2\b\b\u0002\u00103\u001a\u00020\u000bH\u0007¢\u0006\u0004\b?\u0010@J\u0081\u0003\u0010A\u001a\u0002042\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\b\b\u0002\u0010>\u001a\u00020\u000b2\b\b\u0002\u0010\u0013\u001a\u00020\u000b2\b\b\u0002\u0010\u0014\u001a\u00020\u000b2\b\b\u0002\u0010\u0015\u001a\u00020\u000b2\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u00107\u001a\u00020\u000b2\b\b\u0002\u00108\u001a\u00020\u000b2\b\b\u0002\u00109\u001a\u00020\u000b2\b\b\u0002\u0010:\u001a\u00020\u000b2\b\b\u0002\u0010\u001c\u001a\u00020\u000b2\b\b\u0002\u0010\u001d\u001a\u00020\u000b2\b\b\u0002\u0010\u001e\u001a\u00020\u000b2\b\b\u0002\u0010\u001f\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\u000b2\b\b\u0002\u0010!\u001a\u00020\u000b2\b\b\u0002\u0010\"\u001a\u00020\u000b2\b\b\u0002\u0010#\u001a\u00020\u000b2\b\b\u0002\u0010$\u001a\u00020\u000b2\b\b\u0002\u0010%\u001a\u00020\u000b2\b\b\u0002\u0010&\u001a\u00020\u000b2\b\b\u0002\u0010'\u001a\u00020\u000b2\b\b\u0002\u0010(\u001a\u00020\u000b2\b\b\u0002\u0010)\u001a\u00020\u000b2\b\b\u0002\u0010*\u001a\u00020\u000b2\b\b\u0002\u0010+\u001a\u00020\u000b2\b\b\u0002\u0010,\u001a\u00020\u000b2\b\b\u0002\u0010-\u001a\u00020\u000b2\b\b\u0002\u0010.\u001a\u00020\u000b2\b\b\u0002\u0010/\u001a\u00020\u000b2\b\b\u0002\u00100\u001a\u00020\u000b2\b\b\u0002\u00101\u001a\u00020\u000b2\b\b\u0002\u00102\u001a\u00020\u000b2\b\b\u0002\u00103\u001a\u00020\u000bH\u0007¢\u0006\u0004\bA\u0010@Jÿ\u0001\u0010D\u001a\u0002042\b\b\u0002\u0010B\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010>\u001a\u00020\u000b2\b\b\u0002\u0010\u0014\u001a\u00020\u000b2\b\b\u0002\u0010\u0015\u001a\u00020\u000b2\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u000b2\b\b\u0002\u0010\u0019\u001a\u00020\u000b2\b\b\u0002\u0010\u001a\u001a\u00020\u000b2\b\b\u0002\u0010\u001b\u001a\u00020\u000b2\b\b\u0002\u0010\u001c\u001a\u00020\u000b2\b\b\u0002\u0010\u001d\u001a\u00020\u000b2\b\b\u0002\u0010\u001e\u001a\u00020\u000b2\b\b\u0002\u0010\u001f\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\u000b2\b\b\u0002\u0010!\u001a\u00020\u000b2\b\b\u0002\u0010\"\u001a\u00020\u000b2\b\b\u0002\u0010#\u001a\u00020\u000b2\b\b\u0002\u0010$\u001a\u00020\u000b2\b\b\u0002\u0010%\u001a\u00020\u000b2\b\b\u0002\u0010&\u001a\u00020\u000b2\b\b\u0002\u0010'\u001a\u00020\u000b2\b\b\u0002\u0010C\u001a\u00020\u000b2\b\b\u0002\u0010*\u001a\u00020\u000bH\u0007¢\u0006\u0004\bD\u0010EJÿ\u0001\u0010F\u001a\u0002042\b\b\u0002\u0010B\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010>\u001a\u00020\u000b2\b\b\u0002\u0010\u0014\u001a\u00020\u000b2\b\b\u0002\u0010\u0015\u001a\u00020\u000b2\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u00107\u001a\u00020\u000b2\b\b\u0002\u00108\u001a\u00020\u000b2\b\b\u0002\u00109\u001a\u00020\u000b2\b\b\u0002\u0010:\u001a\u00020\u000b2\b\b\u0002\u0010\u001c\u001a\u00020\u000b2\b\b\u0002\u0010\u001d\u001a\u00020\u000b2\b\b\u0002\u0010\u001e\u001a\u00020\u000b2\b\b\u0002\u0010\u001f\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\u000b2\b\b\u0002\u0010!\u001a\u00020\u000b2\b\b\u0002\u0010\"\u001a\u00020\u000b2\b\b\u0002\u0010#\u001a\u00020\u000b2\b\b\u0002\u0010$\u001a\u00020\u000b2\b\b\u0002\u0010%\u001a\u00020\u000b2\b\b\u0002\u0010&\u001a\u00020\u000b2\b\b\u0002\u0010'\u001a\u00020\u000b2\b\b\u0002\u0010C\u001a\u00020\u000b2\b\b\u0002\u0010*\u001a\u00020\u000bH\u0007¢\u0006\u0004\bF\u0010ER\u0017\u0010L\u001a\u00020G8\u0006¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K¨\u0006M"}, d2 = {"Landroidx/compose/material3/of;", "", "<init>", "()V", "", "expanded", "Landroidx/compose/ui/g0;", "modifier", "", "d", "(ZLandroidx/compose/ui/g0;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/ui/graphics/h2;", "focusedTextColor", "unfocusedTextColor", "disabledTextColor", "errorTextColor", "focusedContainerColor", "unfocusedContainerColor", "disabledContainerColor", "errorContainerColor", "cursorColor", "errorCursorColor", "Landroidx/compose/foundation/text/selection/v5;", "selectionColors", "focusedIndicatorColor", "unfocusedIndicatorColor", "disabledIndicatorColor", "errorIndicatorColor", "focusedLeadingIconColor", "unfocusedLeadingIconColor", "disabledLeadingIconColor", "errorLeadingIconColor", "focusedTrailingIconColor", "unfocusedTrailingIconColor", "disabledTrailingIconColor", "errorTrailingIconColor", "focusedLabelColor", "unfocusedLabelColor", "disabledLabelColor", "errorLabelColor", "focusedPlaceholderColor", "unfocusedPlaceholderColor", "disabledPlaceholderColor", "errorPlaceholderColor", "focusedPrefixColor", "unfocusedPrefixColor", "disabledPrefixColor", "errorPrefixColor", "focusedSuffixColor", "unfocusedSuffixColor", "disabledSuffixColor", "errorSuffixColor", "Landroidx/compose/material3/j40;", "k", "(JJJJJJJJJJLandroidx/compose/foundation/text/selection/v5;JJJJJJJJJJJJJJJJJJJJJJJJJJJJLandroidx/compose/runtime/h0;IIIIII)Landroidx/compose/material3/j40;", "focusedBorderColor", "unfocusedBorderColor", "disabledBorderColor", "errorBorderColor", "h", "c", "(ZLandroidx/compose/runtime/h0;I)V", "containerColor", "m", "(JJJJJJJJLandroidx/compose/foundation/text/selection/v5;JJJJJJJJJJJJJJJJJJJJJJJJJJJJLandroidx/compose/runtime/h0;IIIIII)Landroidx/compose/material3/j40;", "j", "textColor", "placeholderColor", "l", "(JJJJJLandroidx/compose/foundation/text/selection/v5;JJJJJJJJJJJJJJJJJJLandroidx/compose/runtime/h0;IIII)Landroidx/compose/material3/j40;", "i", "Landroidx/compose/foundation/layout/g8;", "b", "Landroidx/compose/foundation/layout/g8;", "g", "()Landroidx/compose/foundation/layout/g8;", "ItemContentPadding", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@af
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nExposedDropdownMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExposedDropdownMenu.kt\nandroidx/compose/material3/ExposedDropdownMenuDefaults\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,1537:1\n75#2:1538\n75#2:1539\n75#2:1540\n75#2:1541\n75#2:1542\n75#2:1543\n113#3:1544\n*S KotlinDebug\n*F\n+ 1 ExposedDropdownMenu.kt\nandroidx/compose/material3/ExposedDropdownMenuDefaults\n*L\n579#1:1538\n740#1:1539\n866#1:1540\n978#1:1541\n1089#1:1542\n1188#1:1543\n845#1:1544\n*E\n"})
public final class of {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final of f25624a = new of();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.foundation.layout.g8 f25625b = androidx.compose.foundation.layout.d8.g(ag.x(), 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f25626c = 0;

    private of() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(of ofVar, boolean z10, androidx.compose.ui.g0 g0Var, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        ofVar.d(z10, g0Var, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(of ofVar, boolean z10, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        ofVar.c(z10, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    @af
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public final /* synthetic */ void c(boolean z10, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        final boolean z11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1803742020);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.P(z10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.M(this) ? 32 : 16;
        }
        if (h0VarA0.r((i11 & 19) != 18, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1803742020, i11, -1, "androidx.compose.material3.ExposedDropdownMenuDefaults.TrailingIcon (ExposedDropdownMenu.kt:849)");
            }
            z11 = z10;
            d(z11, androidx.compose.ui.g0.O, h0VarA0, (i11 & 14) | 48 | ((i11 << 3) & 896), 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            z11 = z10;
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.nf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return of.f(this.f25166a, z11, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    @af
    public final void d(final boolean z10, @qd.m androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1732824199);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.P(z10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i13 = i11 & 2;
        if (i13 != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= h0VarA0.M(g0Var) ? 32 : 16;
        }
        if (h0VarA0.r((i12 & 19) != 18, i12 & 1)) {
            if (i13 != 0) {
                g0Var = androidx.compose.ui.g0.O;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1732824199, i12, -1, "androidx.compose.material3.ExposedDropdownMenuDefaults.TrailingIcon (ExposedDropdownMenu.kt:511)");
            }
            ni.p(p2.b.f23388a.a(), null, androidx.compose.ui.draw.b0.a(g0Var, z10 ? 180.0f : 0.0f), 0L, h0VarA0, 48, 8);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        final androidx.compose.ui.g0 g0Var2 = g0Var;
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.mf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return of.e(this.f24932a, z10, g0Var2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @qd.l
    public final androidx.compose.foundation.layout.g8 g() {
        return f25625b;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final j40 h(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, @qd.m androidx.compose.foundation.text.selection.v5 v5Var, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, long j44, long j45, long j46, long j47, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11, int i12, int i13, int i14, int i15) {
        long jW;
        long j48;
        long j49;
        long j50;
        long j51;
        androidx.compose.foundation.text.selection.v5 v5Var2;
        int i16;
        long jR;
        long jW2;
        int i17;
        long jR2;
        long jW3;
        long j52;
        int i18;
        long jR3;
        long jW4;
        long j53;
        int i19;
        long jR4;
        long jW5;
        int i20;
        long jR5;
        long jW6;
        int i21;
        long jR6;
        long jW7;
        int i22;
        long jR7;
        long jW8;
        long jR8 = (i14 & 1) != 0 ? r6.r(c0.t1.f67936a.p(), h0Var, 6) : j10;
        long jR9 = (i14 & 2) != 0 ? r6.r(c0.t1.f67936a.v(), h0Var, 6) : j11;
        if ((i14 & 4) != 0) {
            c0.t1 t1Var = c0.t1.f67936a;
            jW = androidx.compose.ui.graphics.h2.w(r6.r(t1Var.a(), h0Var, 6), t1Var.b(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jW = j12;
        }
        long jR10 = (i14 & 8) != 0 ? r6.r(c0.t1.f67936a.m(), h0Var, 6) : j13;
        if ((i14 & 16) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j48 = androidx.compose.ui.graphics.h2.f32506n;
        } else {
            j48 = j14;
        }
        if ((i14 & 32) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j49 = androidx.compose.ui.graphics.h2.f32506n;
        } else {
            j49 = j15;
        }
        if ((i14 & 64) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j50 = androidx.compose.ui.graphics.h2.f32506n;
        } else {
            j50 = j16;
        }
        if ((i14 & 128) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j51 = androidx.compose.ui.graphics.h2.f32506n;
        } else {
            j51 = j17;
        }
        long jR11 = (i14 & 256) != 0 ? r6.r(c0.t1.f67936a.E(), h0Var, 6) : j18;
        long jR12 = (i14 & 512) != 0 ? r6.r(c0.t1.f67936a.O(), h0Var, 6) : j19;
        androidx.compose.foundation.text.selection.v5 v5Var3 = (i14 & 1024) != 0 ? (androidx.compose.foundation.text.selection.v5) h0Var.f0(androidx.compose.foundation.text.selection.x5.c()) : v5Var;
        if ((i14 & 2048) != 0) {
            v5Var2 = v5Var3;
            i16 = 6;
            jR = r6.r(c0.t1.f67936a.Z(), h0Var, 6);
        } else {
            v5Var2 = v5Var3;
            i16 = 6;
            jR = j20;
        }
        long jR13 = (i14 & 4096) != 0 ? r6.r(c0.t1.f67936a.i0(), h0Var, i16) : j21;
        if ((i14 & 8192) != 0) {
            c0.t1 t1Var2 = c0.t1.f67936a;
            jW2 = androidx.compose.ui.graphics.h2.w(r6.r(t1Var2.J(), h0Var, i16), t1Var2.K(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jW2 = j22;
        }
        long j54 = jW2;
        if ((i14 & 16384) != 0) {
            i17 = 6;
            jR2 = r6.r(c0.t1.f67936a.W(), h0Var, 6);
        } else {
            i17 = 6;
            jR2 = j23;
        }
        long jR14 = (32768 & i14) != 0 ? r6.r(c0.t1.f67936a.Y(), h0Var, i17) : j24;
        long jR15 = (65536 & i14) != 0 ? r6.r(c0.t1.f67936a.g0(), h0Var, i17) : j25;
        if ((131072 & i14) != 0) {
            c0.t1 t1Var3 = c0.t1.f67936a;
            jW3 = androidx.compose.ui.graphics.h2.w(r6.r(t1Var3.H(), h0Var, i17), t1Var3.I(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jW3 = j26;
        }
        if ((i14 & 262144) != 0) {
            j52 = jW3;
            i18 = 6;
            jR3 = r6.r(c0.t1.f67936a.V(), h0Var, 6);
        } else {
            j52 = jW3;
            i18 = 6;
            jR3 = j27;
        }
        long jR16 = (i14 & 524288) != 0 ? r6.r(c0.t1.f67936a.b0(), h0Var, i18) : j28;
        long jR17 = (i14 & 1048576) != 0 ? r6.r(c0.t1.f67936a.k0(), h0Var, i18) : j29;
        if ((i14 & 2097152) != 0) {
            c0.t1 t1Var4 = c0.t1.f67936a;
            jW4 = androidx.compose.ui.graphics.h2.w(r6.r(t1Var4.M(), h0Var, i18), t1Var4.N(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jW4 = j30;
        }
        if ((i14 & 4194304) != 0) {
            j53 = jW4;
            i19 = 6;
            jR4 = r6.r(c0.t1.f67936a.X(), h0Var, 6);
        } else {
            j53 = jW4;
            i19 = 6;
            jR4 = j31;
        }
        long jR18 = (i14 & 8388608) != 0 ? r6.r(c0.t1.f67936a.q(), h0Var, i19) : j32;
        long jR19 = (i14 & 16777216) != 0 ? r6.r(c0.t1.f67936a.x(), h0Var, i19) : j33;
        if ((i14 & androidx.compose.runtime.composer.linkbuffer.f.f30044c) != 0) {
            c0.t1 t1Var5 = c0.t1.f67936a;
            jW5 = androidx.compose.ui.graphics.h2.w(r6.r(t1Var5.c(), h0Var, i19), t1Var5.d(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jW5 = j34;
        }
        if ((i14 & 67108864) != 0) {
            i20 = 6;
            jR5 = r6.r(c0.t1.f67936a.n(), h0Var, 6);
        } else {
            i20 = 6;
            jR5 = j35;
        }
        long jR20 = (i14 & 134217728) != 0 ? r6.r(c0.t1.f67936a.z(), h0Var, i20) : j36;
        long jR21 = (i14 & 268435456) != 0 ? r6.r(c0.t1.f67936a.z(), h0Var, i20) : j37;
        if ((i14 & 536870912) != 0) {
            c0.t1 t1Var6 = c0.t1.f67936a;
            jW6 = androidx.compose.ui.graphics.h2.w(r6.r(t1Var6.e(), h0Var, i20), t1Var6.f(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jW6 = j38;
        }
        if ((i14 & 1073741824) != 0) {
            i21 = 6;
            jR6 = r6.r(c0.t1.f67936a.z(), h0Var, 6);
        } else {
            i21 = 6;
            jR6 = j39;
        }
        long jR22 = (i15 & 1) != 0 ? r6.r(c0.t1.f67936a.z(), h0Var, i21) : j40;
        long jR23 = (i15 & 2) != 0 ? r6.r(c0.t1.f67936a.z(), h0Var, i21) : j41;
        if ((i15 & 4) != 0) {
            c0.t1 t1Var7 = c0.t1.f67936a;
            jW7 = androidx.compose.ui.graphics.h2.w(r6.r(t1Var7.e(), h0Var, i21), t1Var7.f(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jW7 = j42;
        }
        if ((i15 & 8) != 0) {
            i22 = 6;
            jR7 = r6.r(c0.t1.f67936a.z(), h0Var, 6);
        } else {
            i22 = 6;
            jR7 = j43;
        }
        long jR24 = (i15 & 16) != 0 ? r6.r(c0.t1.f67936a.z(), h0Var, i22) : j44;
        long jR25 = (i15 & 32) != 0 ? r6.r(c0.t1.f67936a.z(), h0Var, i22) : j45;
        if ((i15 & 64) != 0) {
            c0.t1 t1Var8 = c0.t1.f67936a;
            jW8 = androidx.compose.ui.graphics.h2.w(r6.r(t1Var8.e(), h0Var, i22), t1Var8.f(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jW8 = j46;
        }
        long jR26 = (i15 & 128) != 0 ? r6.r(c0.t1.f67936a.z(), h0Var, 6) : j47;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-325161132, i10, i11, "androidx.compose.material3.ExposedDropdownMenuDefaults.outlinedTextFieldColors (ExposedDropdownMenu.kt:797)");
        }
        int i23 = i13 << 12;
        int i24 = i13 >> 18;
        androidx.compose.foundation.text.selection.v5 v5Var4 = v5Var2;
        long j55 = j52;
        j40 j40VarK = nq.f25238a.k(jR8, jR9, jW, jR10, j48, j49, j50, j51, jR11, jR12, v5Var4, jR, jR13, j54, jR2, jR14, jR15, j55, jR3, jR16, jR17, j53, jR4, jR18, jR19, jW5, jR5, jR20, jR21, jW6, jR6, 0L, 0L, 0L, 0L, jR22, jR23, jW7, jR7, jR24, jR25, jW8, jR26, h0Var, i10 & 2147483646, i11 & 2147483646, i12 & 2147483646, (i13 & 14) | (458752 & i23) | (3670016 & i23) | (29360128 & i23) | (234881024 & i23) | (i23 & androidx.media3.common.z.J), (i24 & 14) | 3072 | (i24 & org.objectweb.asm.w.Y1) | (i24 & 896), 0, 15);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return j40VarK;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    @androidx.compose.runtime.q
    public final j40 i(long j10, long j11, long j12, long j13, long j14, androidx.compose.foundation.text.selection.v5 v5Var, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, androidx.compose.runtime.h0 h0Var, int i10, int i11, int i12, int i13) {
        long jW;
        long j33;
        long jW2;
        long jW3;
        long jW4;
        long jW5;
        long jW6;
        long jR = (i13 & 1) != 0 ? r6.r(c0.t1.f67936a.v(), h0Var, 6) : j10;
        if ((i13 & 2) != 0) {
            c0.t1 t1Var = c0.t1.f67936a;
            jW = androidx.compose.ui.graphics.h2.w(r6.r(t1Var.a(), h0Var, 6), t1Var.b(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jW = j11;
        }
        if ((i13 & 4) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j33 = androidx.compose.ui.graphics.h2.f32506n;
        } else {
            j33 = j12;
        }
        long jR2 = (i13 & 8) != 0 ? r6.r(c0.t1.f67936a.E(), h0Var, 6) : j13;
        long jR3 = (i13 & 16) != 0 ? r6.r(c0.t1.f67936a.O(), h0Var, 6) : j14;
        androidx.compose.foundation.text.selection.v5 v5Var2 = (i13 & 32) != 0 ? (androidx.compose.foundation.text.selection.v5) h0Var.f0(androidx.compose.foundation.text.selection.x5.c()) : v5Var;
        long jR4 = (i13 & 64) != 0 ? r6.r(c0.t1.f67936a.Z(), h0Var, 6) : j15;
        long jR5 = (i13 & 128) != 0 ? r6.r(c0.t1.f67936a.i0(), h0Var, 6) : j16;
        if ((i13 & 256) != 0) {
            c0.t1 t1Var2 = c0.t1.f67936a;
            jW2 = androidx.compose.ui.graphics.h2.w(r6.r(t1Var2.J(), h0Var, 6), t1Var2.K(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jW2 = j17;
        }
        long jR6 = (i13 & 512) != 0 ? r6.r(c0.t1.f67936a.W(), h0Var, 6) : j18;
        long jR7 = (i13 & 1024) != 0 ? r6.r(c0.t1.f67936a.Y(), h0Var, 6) : j19;
        long jR8 = (i13 & 2048) != 0 ? r6.r(c0.t1.f67936a.g0(), h0Var, 6) : j20;
        if ((i13 & 4096) != 0) {
            c0.t1 t1Var3 = c0.t1.f67936a;
            jW3 = androidx.compose.ui.graphics.h2.w(r6.r(t1Var3.H(), h0Var, 6), t1Var3.I(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jW3 = j21;
        }
        long jR9 = (i13 & 8192) != 0 ? r6.r(c0.t1.f67936a.V(), h0Var, 6) : j22;
        long jR10 = (i13 & 16384) != 0 ? r6.r(c0.t1.f67936a.b0(), h0Var, 6) : j23;
        long jR11 = (32768 & i13) != 0 ? r6.r(c0.t1.f67936a.k0(), h0Var, 6) : j24;
        if ((65536 & i13) != 0) {
            c0.t1 t1Var4 = c0.t1.f67936a;
            jW4 = androidx.compose.ui.graphics.h2.w(r6.r(t1Var4.M(), h0Var, 6), t1Var4.N(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jW4 = j25;
        }
        long jR12 = (131072 & i13) != 0 ? r6.r(c0.t1.f67936a.X(), h0Var, 6) : j26;
        long jR13 = (262144 & i13) != 0 ? r6.r(c0.t1.f67936a.q(), h0Var, 6) : j27;
        long jR14 = (524288 & i13) != 0 ? r6.r(c0.t1.f67936a.x(), h0Var, 6) : j28;
        if ((1048576 & i13) != 0) {
            c0.t1 t1Var5 = c0.t1.f67936a;
            jW5 = androidx.compose.ui.graphics.h2.w(r6.r(t1Var5.c(), h0Var, 6), t1Var5.d(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jW5 = j29;
        }
        long jR15 = (2097152 & i13) != 0 ? r6.r(c0.t1.f67936a.n(), h0Var, 6) : j30;
        long jR16 = (4194304 & i13) != 0 ? r6.r(c0.t1.f67936a.z(), h0Var, 6) : j31;
        if ((i13 & 8388608) != 0) {
            c0.t1 t1Var6 = c0.t1.f67936a;
            jW6 = androidx.compose.ui.graphics.h2.w(r6.r(t1Var6.a(), h0Var, 6), t1Var6.b(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jW6 = j32;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-83147315, i10, i11, "androidx.compose.material3.ExposedDropdownMenuDefaults.outlinedTextFieldColors (ExposedDropdownMenu.kt:1228)");
        }
        c0.t1 t1Var7 = c0.t1.f67936a;
        long jR17 = r6.r(t1Var7.z(), h0Var, 6);
        long jR18 = r6.r(t1Var7.z(), h0Var, 6);
        long jW7 = androidx.compose.ui.graphics.h2.w(r6.r(t1Var7.e(), h0Var, 6), t1Var7.f(), 0.0f, 0.0f, 0.0f, 14, null);
        long jR19 = r6.r(t1Var7.z(), h0Var, 6);
        long jR20 = r6.r(t1Var7.z(), h0Var, 6);
        long jR21 = r6.r(t1Var7.z(), h0Var, 6);
        long jW8 = androidx.compose.ui.graphics.h2.w(r6.r(t1Var7.e(), h0Var, 6), t1Var7.f(), 0.0f, 0.0f, 0.0f, 14, null);
        long jR22 = r6.r(t1Var7.z(), h0Var, 6);
        int i14 = i10 << 3;
        int i15 = (i10 & 14) | (i14 & org.objectweb.asm.w.Y1) | (i14 & 896);
        int i16 = i10 << 9;
        int i17 = i15 | (i16 & 7168) | ((i10 << 6) & 57344) | (i16 & org.objectweb.asm.w.f117652d) | ((i10 << 12) & 3670016);
        int i18 = i10 << 15;
        int i19 = i17 | (i18 & 29360128) | (i18 & 234881024) | (i18 & androidx.media3.common.z.J);
        int i20 = i11 << 15;
        int i21 = ((i10 >> 15) & androidx.media3.extractor.f1.f55370l) | (i20 & org.objectweb.asm.w.f117652d) | (i20 & 3670016) | (i20 & 29360128) | (i20 & 234881024) | (i20 & androidx.media3.common.z.J);
        int i22 = i12 << 15;
        int i23 = i12 << 18;
        int i24 = ((i11 >> 15) & androidx.media3.extractor.f1.f55370l) | (i22 & org.objectweb.asm.w.f117652d) | (i22 & 3670016) | (i22 & 29360128) | (i23 & 234881024) | (i23 & androidx.media3.common.z.J);
        int i25 = ((i12 >> 6) & 14) | (i22 & androidx.media3.common.z.J);
        long j34 = jR;
        j40 j40VarH = h(j34, jR, jW, j34, j33, j33, j33, j33, jR2, jR3, v5Var2, jR4, jR5, jW2, jR6, jR7, jR8, jW3, jR9, jR10, jR11, jW4, jR12, jR13, jR14, jW5, jR15, jR16, jR16, jW6, jR16, jR17, jR18, jW7, jR19, jR20, jR21, jW8, jR22, h0Var, i19, i21, i24, i25, 0, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return j40VarH;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    @androidx.compose.runtime.q
    public final j40 j(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, androidx.compose.foundation.text.selection.v5 v5Var, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, long j44, long j45, androidx.compose.runtime.h0 h0Var, int i10, int i11, int i12, int i13, int i14, int i15) {
        long jW;
        long j46;
        long j47;
        long jW2;
        long jW3;
        long jW4;
        long jW5;
        long jW6;
        long jW7;
        long jW8;
        long jR = (i14 & 1) != 0 ? r6.r(c0.t1.f67936a.p(), h0Var, 6) : j10;
        long jR2 = (i14 & 2) != 0 ? r6.r(c0.t1.f67936a.v(), h0Var, 6) : j11;
        if ((i14 & 4) != 0) {
            c0.t1 t1Var = c0.t1.f67936a;
            jW = androidx.compose.ui.graphics.h2.w(r6.r(t1Var.a(), h0Var, 6), t1Var.b(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jW = j12;
        }
        long jR3 = (i14 & 8) != 0 ? r6.r(c0.t1.f67936a.m(), h0Var, 6) : j13;
        if ((i14 & 16) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j46 = androidx.compose.ui.graphics.h2.f32506n;
        } else {
            j46 = j14;
        }
        if ((i14 & 32) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j47 = androidx.compose.ui.graphics.h2.f32506n;
        } else {
            j47 = j15;
        }
        long jR4 = (i14 & 64) != 0 ? r6.r(c0.t1.f67936a.E(), h0Var, 6) : j16;
        long jR5 = (i14 & 128) != 0 ? r6.r(c0.t1.f67936a.O(), h0Var, 6) : j17;
        androidx.compose.foundation.text.selection.v5 v5Var2 = (i14 & 256) != 0 ? (androidx.compose.foundation.text.selection.v5) h0Var.f0(androidx.compose.foundation.text.selection.x5.c()) : v5Var;
        long jR6 = (i14 & 512) != 0 ? r6.r(c0.t1.f67936a.Z(), h0Var, 6) : j18;
        long jR7 = (i14 & 1024) != 0 ? r6.r(c0.t1.f67936a.i0(), h0Var, 6) : j19;
        if ((i14 & 2048) != 0) {
            c0.t1 t1Var2 = c0.t1.f67936a;
            jW2 = androidx.compose.ui.graphics.h2.w(r6.r(t1Var2.J(), h0Var, 6), t1Var2.K(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jW2 = j20;
        }
        long jR8 = (i14 & 4096) != 0 ? r6.r(c0.t1.f67936a.W(), h0Var, 6) : j21;
        long jR9 = (i14 & 8192) != 0 ? r6.r(c0.t1.f67936a.Y(), h0Var, 6) : j22;
        long jR10 = (i14 & 16384) != 0 ? r6.r(c0.t1.f67936a.g0(), h0Var, 6) : j23;
        if ((32768 & i14) != 0) {
            c0.t1 t1Var3 = c0.t1.f67936a;
            jW3 = androidx.compose.ui.graphics.h2.w(r6.r(t1Var3.H(), h0Var, 6), t1Var3.I(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jW3 = j24;
        }
        long jR11 = (i14 & 65536) != 0 ? r6.r(c0.t1.f67936a.V(), h0Var, 6) : j25;
        long jR12 = (i14 & 131072) != 0 ? r6.r(c0.t1.f67936a.b0(), h0Var, 6) : j26;
        long jR13 = (i14 & 262144) != 0 ? r6.r(c0.t1.f67936a.k0(), h0Var, 6) : j27;
        if ((i14 & 524288) != 0) {
            c0.t1 t1Var4 = c0.t1.f67936a;
            jW4 = androidx.compose.ui.graphics.h2.w(r6.r(t1Var4.M(), h0Var, 6), t1Var4.N(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jW4 = j28;
        }
        long jR14 = (i14 & 1048576) != 0 ? r6.r(c0.t1.f67936a.X(), h0Var, 6) : j29;
        long jR15 = (i14 & 2097152) != 0 ? r6.r(c0.t1.f67936a.q(), h0Var, 6) : j30;
        long jR16 = (i14 & 4194304) != 0 ? r6.r(c0.t1.f67936a.x(), h0Var, 6) : j31;
        if ((i14 & 8388608) != 0) {
            c0.t1 t1Var5 = c0.t1.f67936a;
            jW5 = androidx.compose.ui.graphics.h2.w(r6.r(t1Var5.c(), h0Var, 6), t1Var5.d(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jW5 = j32;
        }
        long jR17 = (i14 & 16777216) != 0 ? r6.r(c0.t1.f67936a.n(), h0Var, 6) : j33;
        long jR18 = (i14 & androidx.compose.runtime.composer.linkbuffer.f.f30044c) != 0 ? r6.r(c0.t1.f67936a.z(), h0Var, 6) : j34;
        long jR19 = (i14 & 67108864) != 0 ? r6.r(c0.t1.f67936a.z(), h0Var, 6) : j35;
        if ((i14 & 134217728) != 0) {
            c0.t1 t1Var6 = c0.t1.f67936a;
            jW6 = androidx.compose.ui.graphics.h2.w(r6.r(t1Var6.e(), h0Var, 6), t1Var6.f(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jW6 = j36;
        }
        long jR20 = (i14 & 268435456) != 0 ? r6.r(c0.t1.f67936a.z(), h0Var, 6) : j37;
        long jR21 = (i14 & 536870912) != 0 ? r6.r(c0.t1.f67936a.z(), h0Var, 6) : j38;
        long jR22 = (i14 & 1073741824) != 0 ? r6.r(c0.t1.f67936a.z(), h0Var, 6) : j39;
        if ((i15 & 1) != 0) {
            c0.t1 t1Var7 = c0.t1.f67936a;
            jW7 = androidx.compose.ui.graphics.h2.w(r6.r(t1Var7.e(), h0Var, 6), t1Var7.f(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jW7 = j40;
        }
        long jR23 = (i15 & 2) != 0 ? r6.r(c0.t1.f67936a.z(), h0Var, 6) : j41;
        long jR24 = (i15 & 4) != 0 ? r6.r(c0.t1.f67936a.z(), h0Var, 6) : j42;
        long jR25 = (i15 & 8) != 0 ? r6.r(c0.t1.f67936a.z(), h0Var, 6) : j43;
        if ((i15 & 16) != 0) {
            c0.t1 t1Var8 = c0.t1.f67936a;
            jW8 = androidx.compose.ui.graphics.h2.w(r6.r(t1Var8.e(), h0Var, 6), t1Var8.f(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jW8 = j44;
        }
        long jR26 = (i15 & 32) != 0 ? r6.r(c0.t1.f67936a.z(), h0Var, 6) : j45;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-907010558, i10, i11, "androidx.compose.material3.ExposedDropdownMenuDefaults.outlinedTextFieldColors (ExposedDropdownMenu.kt:1035)");
        }
        int i16 = i10 << 6;
        int i17 = (65534 & i10) | ((i10 << 3) & org.objectweb.asm.w.f117652d) | (i16 & 3670016) | (i16 & 29360128) | (i16 & 234881024) | (i16 & androidx.media3.common.z.J);
        int i18 = i11 << 6;
        int i19 = ((i10 >> 24) & 126) | (i18 & 896) | (i18 & 7168) | (i18 & 57344) | (i18 & org.objectweb.asm.w.f117652d) | (i18 & 3670016) | (i18 & 29360128) | (i18 & 234881024) | (i18 & androidx.media3.common.z.J);
        int i20 = i12 << 6;
        int i21 = i13 << 6;
        j40 j40VarH = h(jR, jR2, jW, jR3, j46, j46, j46, j47, jR4, jR5, v5Var2, jR6, jR7, jW2, jR8, jR9, jR10, jW3, jR11, jR12, jR13, jW4, jR14, jR15, jR16, jW5, jR17, jR18, jR19, jW6, jR20, jR21, jR22, jW7, jR23, jR24, jR25, jW8, jR26, h0Var, i17, i19, ((i11 >> 24) & 126) | (i20 & 896) | (i20 & 7168) | (i20 & 57344) | (i20 & org.objectweb.asm.w.f117652d) | (i20 & 3670016) | (i20 & 29360128) | (i20 & 234881024) | (i20 & androidx.media3.common.z.J), (i21 & 896) | ((i12 >> 24) & 126) | (i21 & 7168) | (i21 & 57344) | (i21 & org.objectweb.asm.w.f117652d) | (i21 & 3670016) | (i21 & 29360128) | (i21 & 234881024) | (i21 & androidx.media3.common.z.J), 0, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return j40VarH;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final j40 k(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, @qd.m androidx.compose.foundation.text.selection.v5 v5Var, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, long j44, long j45, long j46, long j47, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11, int i12, int i13, int i14, int i15) {
        long jW;
        androidx.compose.foundation.text.selection.v5 v5Var2;
        int i16;
        long jR;
        long jW2;
        int i17;
        long jR2;
        long jW3;
        long j48;
        int i18;
        long jR3;
        long jW4;
        long j49;
        int i19;
        long jR4;
        long jW5;
        int i20;
        long jR5;
        long jW6;
        int i21;
        long jR6;
        long jW7;
        long jR7 = (i14 & 1) != 0 ? r6.r(c0.r0.f67757a.p(), h0Var, 6) : j10;
        long jR8 = (i14 & 2) != 0 ? r6.r(c0.r0.f67757a.v(), h0Var, 6) : j11;
        if ((i14 & 4) != 0) {
            c0.r0 r0Var = c0.r0.f67757a;
            jW = androidx.compose.ui.graphics.h2.w(r6.r(r0Var.a(), h0Var, 6), r0Var.b(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jW = j12;
        }
        long jR9 = (i14 & 8) != 0 ? r6.r(c0.r0.f67757a.m(), h0Var, 6) : j13;
        long jR10 = (i14 & 16) != 0 ? r6.r(c0.r0.f67757a.H(), h0Var, 6) : j14;
        long jR11 = (i14 & 32) != 0 ? r6.r(c0.r0.f67757a.H(), h0Var, 6) : j15;
        long jR12 = (i14 & 64) != 0 ? r6.r(c0.r0.f67757a.H(), h0Var, 6) : j16;
        long jR13 = (i14 & 128) != 0 ? r6.r(c0.r0.f67757a.H(), h0Var, 6) : j17;
        long jR14 = (i14 & 256) != 0 ? r6.r(c0.r0.f67757a.G(), h0Var, 6) : j18;
        long jR15 = (i14 & 512) != 0 ? r6.r(c0.r0.f67757a.U(), h0Var, 6) : j19;
        androidx.compose.foundation.text.selection.v5 v5Var3 = (i14 & 1024) != 0 ? (androidx.compose.foundation.text.selection.v5) h0Var.f0(androidx.compose.foundation.text.selection.x5.c()) : v5Var;
        if ((i14 & 2048) != 0) {
            v5Var2 = v5Var3;
            i16 = 6;
            jR = r6.r(c0.r0.f67757a.c0(), h0Var, 6);
        } else {
            v5Var2 = v5Var3;
            i16 = 6;
            jR = j20;
        }
        long jR16 = (i14 & 4096) != 0 ? r6.r(c0.r0.f67757a.E(), h0Var, i16) : j21;
        if ((i14 & 8192) != 0) {
            c0.r0 r0Var2 = c0.r0.f67757a;
            jW2 = androidx.compose.ui.graphics.h2.w(r6.r(r0Var2.J(), h0Var, i16), r0Var2.L(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jW2 = j22;
        }
        long j50 = jW2;
        if ((i14 & 16384) != 0) {
            i17 = 6;
            jR2 = r6.r(c0.r0.f67757a.S(), h0Var, 6);
        } else {
            i17 = 6;
            jR2 = j23;
        }
        long jR17 = (32768 & i14) != 0 ? r6.r(c0.r0.f67757a.e0(), h0Var, i17) : j24;
        long jR18 = (65536 & i14) != 0 ? r6.r(c0.r0.f67757a.k0(), h0Var, i17) : j25;
        if ((131072 & i14) != 0) {
            c0.r0 r0Var3 = c0.r0.f67757a;
            jW3 = androidx.compose.ui.graphics.h2.w(r6.r(r0Var3.O(), h0Var, i17), r0Var3.P(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jW3 = j26;
        }
        if ((i14 & 262144) != 0) {
            j48 = jW3;
            i18 = 6;
            jR3 = r6.r(c0.r0.f67757a.a0(), h0Var, 6);
        } else {
            j48 = jW3;
            i18 = 6;
            jR3 = j27;
        }
        long jR19 = (i14 & 524288) != 0 ? r6.r(c0.r0.f67757a.f0(), h0Var, i18) : j28;
        long jR20 = (i14 & 1048576) != 0 ? r6.r(c0.r0.f67757a.m0(), h0Var, i18) : j29;
        if ((i14 & 2097152) != 0) {
            c0.r0 r0Var4 = c0.r0.f67757a;
            jW4 = androidx.compose.ui.graphics.h2.w(r6.r(r0Var4.Q(), h0Var, i18), r0Var4.R(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jW4 = j30;
        }
        if ((i14 & 4194304) != 0) {
            j49 = jW4;
            i19 = 6;
            jR4 = r6.r(c0.r0.f67757a.b0(), h0Var, 6);
        } else {
            j49 = jW4;
            i19 = 6;
            jR4 = j31;
        }
        long jR21 = (i14 & 8388608) != 0 ? r6.r(c0.r0.f67757a.q(), h0Var, i19) : j32;
        long jR22 = (i14 & 16777216) != 0 ? r6.r(c0.r0.f67757a.x(), h0Var, i19) : j33;
        long jR23 = (i14 & androidx.compose.runtime.composer.linkbuffer.f.f30044c) != 0 ? r6.r(c0.r0.f67757a.c(), h0Var, i19) : j34;
        long jR24 = (i14 & 67108864) != 0 ? r6.r(c0.r0.f67757a.n(), h0Var, i19) : j35;
        long jR25 = (i14 & 134217728) != 0 ? r6.r(c0.r0.f67757a.z(), h0Var, i19) : j36;
        long jR26 = (i14 & 268435456) != 0 ? r6.r(c0.r0.f67757a.z(), h0Var, i19) : j37;
        if ((i14 & 536870912) != 0) {
            c0.r0 r0Var5 = c0.r0.f67757a;
            jW5 = androidx.compose.ui.graphics.h2.w(r6.r(r0Var5.e(), h0Var, i19), r0Var5.f(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jW5 = j38;
        }
        if ((i14 & 1073741824) != 0) {
            i20 = 6;
            jR5 = r6.r(c0.r0.f67757a.z(), h0Var, 6);
        } else {
            i20 = 6;
            jR5 = j39;
        }
        long jR27 = (i15 & 1) != 0 ? r6.r(c0.r0.f67757a.z(), h0Var, i20) : j40;
        long jR28 = (i15 & 2) != 0 ? r6.r(c0.r0.f67757a.z(), h0Var, i20) : j41;
        if ((i15 & 4) != 0) {
            c0.r0 r0Var6 = c0.r0.f67757a;
            jW6 = androidx.compose.ui.graphics.h2.w(r6.r(r0Var6.e(), h0Var, i20), r0Var6.f(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jW6 = j42;
        }
        if ((i15 & 8) != 0) {
            i21 = 6;
            jR6 = r6.r(c0.r0.f67757a.z(), h0Var, 6);
        } else {
            i21 = 6;
            jR6 = j43;
        }
        long jR29 = (i15 & 16) != 0 ? r6.r(c0.r0.f67757a.z(), h0Var, i21) : j44;
        long jR30 = (i15 & 32) != 0 ? r6.r(c0.r0.f67757a.z(), h0Var, i21) : j45;
        if ((i15 & 64) != 0) {
            c0.r0 r0Var7 = c0.r0.f67757a;
            jW7 = androidx.compose.ui.graphics.h2.w(r6.r(r0Var7.e(), h0Var, i21), r0Var7.f(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jW7 = j46;
        }
        long jR31 = (i15 & 128) != 0 ? r6.r(c0.r0.f67757a.z(), h0Var, 6) : j47;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-375683630, i10, i11, "androidx.compose.material3.ExposedDropdownMenuDefaults.textFieldColors (ExposedDropdownMenu.kt:634)");
        }
        int i22 = i13 << 12;
        int i23 = i13 >> 18;
        androidx.compose.foundation.text.selection.v5 v5Var4 = v5Var2;
        long j51 = j48;
        j40 j40VarK = n40.f25086a.k(jR7, jR8, jW, jR9, jR10, jR11, jR12, jR13, jR14, jR15, v5Var4, jR, jR16, j50, jR2, jR17, jR18, j51, jR3, jR19, jR20, j49, jR4, jR21, jR22, jR23, jR24, jR25, jR26, jW5, jR5, 0L, 0L, 0L, 0L, jR27, jR28, jW6, jR6, jR29, jR30, jW7, jR31, h0Var, i10 & 2147483646, i11 & 2147483646, i12 & 2147483646, (i13 & 14) | (458752 & i22) | (3670016 & i22) | (29360128 & i22) | (234881024 & i22) | (i22 & androidx.media3.common.z.J), (i23 & 14) | 3072 | (i23 & org.objectweb.asm.w.Y1) | (i23 & 896), 0, 15);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return j40VarK;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    @androidx.compose.runtime.q
    public final /* synthetic */ j40 l(long j10, long j11, long j12, long j13, long j14, androidx.compose.foundation.text.selection.v5 v5Var, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, androidx.compose.runtime.h0 h0Var, int i10, int i11, int i12, int i13) {
        long jW;
        long jW2;
        long jW3;
        long jW4;
        long jW5;
        long jR = (i13 & 1) != 0 ? r6.r(c0.r0.f67757a.v(), h0Var, 6) : j10;
        if ((i13 & 2) != 0) {
            c0.r0 r0Var = c0.r0.f67757a;
            jW = androidx.compose.ui.graphics.h2.w(r6.r(r0Var.a(), h0Var, 6), r0Var.b(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jW = j11;
        }
        long jR2 = (i13 & 4) != 0 ? r6.r(c0.r0.f67757a.H(), h0Var, 6) : j12;
        long jR3 = (i13 & 8) != 0 ? r6.r(c0.r0.f67757a.G(), h0Var, 6) : j13;
        long jR4 = (i13 & 16) != 0 ? r6.r(c0.r0.f67757a.U(), h0Var, 6) : j14;
        androidx.compose.foundation.text.selection.v5 v5Var2 = (i13 & 32) != 0 ? (androidx.compose.foundation.text.selection.v5) h0Var.f0(androidx.compose.foundation.text.selection.x5.c()) : v5Var;
        long jR5 = (i13 & 64) != 0 ? r6.r(c0.r0.f67757a.c0(), h0Var, 6) : j15;
        long jR6 = (i13 & 128) != 0 ? r6.r(c0.r0.f67757a.E(), h0Var, 6) : j16;
        if ((i13 & 256) != 0) {
            c0.r0 r0Var2 = c0.r0.f67757a;
            jW2 = androidx.compose.ui.graphics.h2.w(r6.r(r0Var2.J(), h0Var, 6), r0Var2.L(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jW2 = j17;
        }
        long jR7 = (i13 & 512) != 0 ? r6.r(c0.r0.f67757a.S(), h0Var, 6) : j18;
        long jR8 = (i13 & 1024) != 0 ? r6.r(c0.r0.f67757a.e0(), h0Var, 6) : j19;
        long jR9 = (i13 & 2048) != 0 ? r6.r(c0.r0.f67757a.k0(), h0Var, 6) : j20;
        if ((i13 & 4096) != 0) {
            c0.r0 r0Var3 = c0.r0.f67757a;
            jW3 = androidx.compose.ui.graphics.h2.w(r6.r(r0Var3.O(), h0Var, 6), r0Var3.P(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jW3 = j21;
        }
        long jR10 = (i13 & 8192) != 0 ? r6.r(c0.r0.f67757a.a0(), h0Var, 6) : j22;
        long jR11 = (i13 & 16384) != 0 ? r6.r(c0.r0.f67757a.f0(), h0Var, 6) : j23;
        long jR12 = (32768 & i13) != 0 ? r6.r(c0.r0.f67757a.m0(), h0Var, 6) : j24;
        if ((65536 & i13) != 0) {
            c0.r0 r0Var4 = c0.r0.f67757a;
            jW4 = androidx.compose.ui.graphics.h2.w(r6.r(r0Var4.Q(), h0Var, 6), r0Var4.R(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jW4 = j25;
        }
        long jR13 = (131072 & i13) != 0 ? r6.r(c0.r0.f67757a.b0(), h0Var, 6) : j26;
        long jR14 = (262144 & i13) != 0 ? r6.r(c0.r0.f67757a.q(), h0Var, 6) : j27;
        long jR15 = (524288 & i13) != 0 ? r6.r(c0.r0.f67757a.x(), h0Var, 6) : j28;
        long jR16 = (1048576 & i13) != 0 ? r6.r(c0.r0.f67757a.c(), h0Var, 6) : j29;
        long jR17 = (2097152 & i13) != 0 ? r6.r(c0.r0.f67757a.n(), h0Var, 6) : j30;
        long jR18 = (4194304 & i13) != 0 ? r6.r(c0.r0.f67757a.z(), h0Var, 6) : j31;
        if ((i13 & 8388608) != 0) {
            c0.r0 r0Var5 = c0.r0.f67757a;
            jW5 = androidx.compose.ui.graphics.h2.w(r6.r(r0Var5.a(), h0Var, 6), r0Var5.b(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jW5 = j32;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-2013303349, i10, i11, "androidx.compose.material3.ExposedDropdownMenuDefaults.textFieldColors (ExposedDropdownMenu.kt:1128)");
        }
        c0.t1 t1Var = c0.t1.f67936a;
        long jR19 = r6.r(t1Var.z(), h0Var, 6);
        long jR20 = r6.r(t1Var.z(), h0Var, 6);
        long jW6 = androidx.compose.ui.graphics.h2.w(r6.r(t1Var.e(), h0Var, 6), t1Var.f(), 0.0f, 0.0f, 0.0f, 14, null);
        long jR21 = r6.r(t1Var.z(), h0Var, 6);
        long jR22 = r6.r(t1Var.z(), h0Var, 6);
        long jR23 = r6.r(t1Var.z(), h0Var, 6);
        long jW7 = androidx.compose.ui.graphics.h2.w(r6.r(t1Var.e(), h0Var, 6), t1Var.f(), 0.0f, 0.0f, 0.0f, 14, null);
        long jR24 = r6.r(t1Var.z(), h0Var, 6);
        int i14 = i10 << 3;
        int i15 = (i10 & 14) | (i14 & org.objectweb.asm.w.Y1) | (i14 & 896);
        int i16 = i10 << 9;
        int i17 = i15 | (i16 & 7168) | ((i10 << 6) & 57344) | (i16 & org.objectweb.asm.w.f117652d) | ((i10 << 12) & 3670016);
        int i18 = i10 << 15;
        int i19 = i17 | (i18 & 29360128) | (i18 & 234881024) | (i18 & androidx.media3.common.z.J);
        int i20 = i11 << 15;
        int i21 = ((i10 >> 15) & androidx.media3.extractor.f1.f55370l) | (i20 & org.objectweb.asm.w.f117652d) | (i20 & 3670016) | (i20 & 29360128) | (i20 & 234881024) | (i20 & androidx.media3.common.z.J);
        int i22 = i12 << 15;
        int i23 = i12 << 18;
        int i24 = ((i11 >> 15) & androidx.media3.extractor.f1.f55370l) | (i22 & org.objectweb.asm.w.f117652d) | (i22 & 3670016) | (i22 & 29360128) | (i23 & 234881024) | (i23 & androidx.media3.common.z.J);
        int i25 = ((i12 >> 6) & 14) | (i22 & androidx.media3.common.z.J);
        long j33 = jR;
        j40 j40VarK = k(j33, jR, jW, j33, jR2, jR2, jR2, jR2, jR3, jR4, v5Var2, jR5, jR6, jW2, jR7, jR8, jR9, jW3, jR10, jR11, jR12, jW4, jR13, jR14, jR15, jR16, jR17, jR18, jR18, jW5, jR18, jR19, jR20, jW6, jR21, jR22, jR23, jW7, jR24, h0Var, i19, i21, i24, i25, 0, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return j40VarK;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    @androidx.compose.runtime.q
    public final /* synthetic */ j40 m(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, androidx.compose.foundation.text.selection.v5 v5Var, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, long j44, long j45, androidx.compose.runtime.h0 h0Var, int i10, int i11, int i12, int i13, int i14, int i15) {
        long jW;
        long jW2;
        long jW3;
        long jW4;
        long jW5;
        long jW6;
        long jW7;
        long jR = (i14 & 1) != 0 ? r6.r(c0.r0.f67757a.p(), h0Var, 6) : j10;
        long jR2 = (i14 & 2) != 0 ? r6.r(c0.r0.f67757a.v(), h0Var, 6) : j11;
        if ((i14 & 4) != 0) {
            c0.r0 r0Var = c0.r0.f67757a;
            jW = androidx.compose.ui.graphics.h2.w(r6.r(r0Var.a(), h0Var, 6), r0Var.b(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jW = j12;
        }
        long jR3 = (i14 & 8) != 0 ? r6.r(c0.r0.f67757a.m(), h0Var, 6) : j13;
        long jR4 = (i14 & 16) != 0 ? r6.r(c0.r0.f67757a.H(), h0Var, 6) : j14;
        long jR5 = (i14 & 32) != 0 ? r6.r(c0.r0.f67757a.H(), h0Var, 6) : j15;
        long jR6 = (i14 & 64) != 0 ? r6.r(c0.r0.f67757a.G(), h0Var, 6) : j16;
        long jR7 = (i14 & 128) != 0 ? r6.r(c0.r0.f67757a.U(), h0Var, 6) : j17;
        androidx.compose.foundation.text.selection.v5 v5Var2 = (i14 & 256) != 0 ? (androidx.compose.foundation.text.selection.v5) h0Var.f0(androidx.compose.foundation.text.selection.x5.c()) : v5Var;
        long jR8 = (i14 & 512) != 0 ? r6.r(c0.r0.f67757a.c0(), h0Var, 6) : j18;
        long jR9 = (i14 & 1024) != 0 ? r6.r(c0.r0.f67757a.E(), h0Var, 6) : j19;
        if ((i14 & 2048) != 0) {
            c0.r0 r0Var2 = c0.r0.f67757a;
            jW2 = androidx.compose.ui.graphics.h2.w(r6.r(r0Var2.J(), h0Var, 6), r0Var2.L(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jW2 = j20;
        }
        long jR10 = (i14 & 4096) != 0 ? r6.r(c0.r0.f67757a.S(), h0Var, 6) : j21;
        long jR11 = (i14 & 8192) != 0 ? r6.r(c0.r0.f67757a.e0(), h0Var, 6) : j22;
        long jR12 = (i14 & 16384) != 0 ? r6.r(c0.r0.f67757a.k0(), h0Var, 6) : j23;
        if ((32768 & i14) != 0) {
            c0.r0 r0Var3 = c0.r0.f67757a;
            jW3 = androidx.compose.ui.graphics.h2.w(r6.r(r0Var3.O(), h0Var, 6), r0Var3.P(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jW3 = j24;
        }
        long jR13 = (i14 & 65536) != 0 ? r6.r(c0.r0.f67757a.a0(), h0Var, 6) : j25;
        long jR14 = (i14 & 131072) != 0 ? r6.r(c0.r0.f67757a.f0(), h0Var, 6) : j26;
        long jR15 = (i14 & 262144) != 0 ? r6.r(c0.r0.f67757a.m0(), h0Var, 6) : j27;
        if ((i14 & 524288) != 0) {
            c0.r0 r0Var4 = c0.r0.f67757a;
            jW4 = androidx.compose.ui.graphics.h2.w(r6.r(r0Var4.Q(), h0Var, 6), r0Var4.R(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jW4 = j28;
        }
        long jR16 = (i14 & 1048576) != 0 ? r6.r(c0.r0.f67757a.b0(), h0Var, 6) : j29;
        long jR17 = (i14 & 2097152) != 0 ? r6.r(c0.r0.f67757a.q(), h0Var, 6) : j30;
        long jR18 = (i14 & 4194304) != 0 ? r6.r(c0.r0.f67757a.x(), h0Var, 6) : j31;
        long jR19 = (i14 & 8388608) != 0 ? r6.r(c0.r0.f67757a.c(), h0Var, 6) : j32;
        long jR20 = (i14 & 16777216) != 0 ? r6.r(c0.r0.f67757a.n(), h0Var, 6) : j33;
        long jR21 = (i14 & androidx.compose.runtime.composer.linkbuffer.f.f30044c) != 0 ? r6.r(c0.r0.f67757a.z(), h0Var, 6) : j34;
        long jR22 = (i14 & 67108864) != 0 ? r6.r(c0.r0.f67757a.z(), h0Var, 6) : j35;
        if ((i14 & 134217728) != 0) {
            c0.r0 r0Var5 = c0.r0.f67757a;
            jW5 = androidx.compose.ui.graphics.h2.w(r6.r(r0Var5.e(), h0Var, 6), r0Var5.f(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jW5 = j36;
        }
        long jR23 = (i14 & 268435456) != 0 ? r6.r(c0.r0.f67757a.z(), h0Var, 6) : j37;
        long jR24 = (i14 & 536870912) != 0 ? r6.r(c0.r0.f67757a.z(), h0Var, 6) : j38;
        long jR25 = (i14 & 1073741824) != 0 ? r6.r(c0.r0.f67757a.z(), h0Var, 6) : j39;
        if ((i15 & 1) != 0) {
            c0.r0 r0Var6 = c0.r0.f67757a;
            jW6 = androidx.compose.ui.graphics.h2.w(r6.r(r0Var6.e(), h0Var, 6), r0Var6.f(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jW6 = j40;
        }
        long jR26 = (i15 & 2) != 0 ? r6.r(c0.r0.f67757a.z(), h0Var, 6) : j41;
        long jR27 = (i15 & 4) != 0 ? r6.r(c0.r0.f67757a.z(), h0Var, 6) : j42;
        long jR28 = (i15 & 8) != 0 ? r6.r(c0.r0.f67757a.z(), h0Var, 6) : j43;
        if ((i15 & 16) != 0) {
            c0.r0 r0Var7 = c0.r0.f67757a;
            jW7 = androidx.compose.ui.graphics.h2.w(r6.r(r0Var7.e(), h0Var, 6), r0Var7.f(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jW7 = j44;
        }
        long jR29 = (i15 & 32) != 0 ? r6.r(c0.r0.f67757a.z(), h0Var, 6) : j45;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1357676928, i10, i11, "androidx.compose.material3.ExposedDropdownMenuDefaults.textFieldColors (ExposedDropdownMenu.kt:921)");
        }
        int i16 = i10 << 6;
        int i17 = (65534 & i10) | ((i10 << 3) & org.objectweb.asm.w.f117652d) | (i16 & 3670016) | (i16 & 29360128) | (i16 & 234881024) | (i16 & androidx.media3.common.z.J);
        int i18 = i11 << 6;
        int i19 = ((i10 >> 24) & 126) | (i18 & 896) | (i18 & 7168) | (i18 & 57344) | (i18 & org.objectweb.asm.w.f117652d) | (i18 & 3670016) | (i18 & 29360128) | (i18 & 234881024) | (i18 & androidx.media3.common.z.J);
        int i20 = i12 << 6;
        int i21 = i13 << 6;
        j40 j40VarK = k(jR, jR2, jW, jR3, jR4, jR4, jR4, jR5, jR6, jR7, v5Var2, jR8, jR9, jW2, jR10, jR11, jR12, jW3, jR13, jR14, jR15, jW4, jR16, jR17, jR18, jR19, jR20, jR21, jR22, jW5, jR23, jR24, jR25, jW6, jR26, jR27, jR28, jW7, jR29, h0Var, i17, i19, ((i11 >> 24) & 126) | (i20 & 896) | (i20 & 7168) | (i20 & 57344) | (i20 & org.objectweb.asm.w.f117652d) | (i20 & 3670016) | (i20 & 29360128) | (i20 & 234881024) | (i20 & androidx.media3.common.z.J), (i21 & 896) | ((i12 >> 24) & 126) | (i21 & 7168) | (i21 & 57344) | (i21 & org.objectweb.asm.w.f117652d) | (i21 & 3670016) | (i21 & 29360128) | (i21 & 234881024) | (i21 & androidx.media3.common.z.J), 0, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return j40VarK;
    }
}