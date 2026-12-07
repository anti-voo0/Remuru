package androidx.compose.material3;

import androidx.compose.foundation.text.input.p;
import androidx.compose.material3.n40;
import androidx.compose.material3.nq;
import androidx.compose.material3.v40;
import androidx.compose.ui.g0;
import androidx.profileinstaller.n;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TextFieldDefaults.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b3\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J¢\u0002\u0010$\u001a\u00020#2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2 \b\u0002\u0010\u0015\u001a\u001a\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0010¢\u0006\u0002\b\u0013¢\u0006\u0002\b\u00142\u0015\b\u0002\u0010\u0017\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0016¢\u0006\u0002\b\u00132\u0015\b\u0002\u0010\u0018\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0016¢\u0006\u0002\b\u00132\u0015\b\u0002\u0010\u0019\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0016¢\u0006\u0002\b\u00132\u0015\b\u0002\u0010\u001a\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0016¢\u0006\u0002\b\u00132\u0015\b\u0002\u0010\u001b\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0016¢\u0006\u0002\b\u00132\u0015\b\u0002\u0010\u001c\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0016¢\u0006\u0002\b\u00132\b\b\u0002\u0010\u001d\u001a\u00020\u00062\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010!\u001a\u00020 2\u0013\b\u0002\u0010\"\u001a\r\u0012\u0004\u0012\u00020\u00120\u0016¢\u0006\u0002\b\u0013H\u0007¢\u0006\u0004\b$\u0010%JY\u0010-\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010'\u001a\u00020&2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010)\u001a\u00020(2\b\b\u0002\u0010+\u001a\u00020*2\b\b\u0002\u0010,\u001a\u00020*H\u0007¢\u0006\u0004\b-\u0010.J\u009e\u0002\u00105\u001a\u00020\u00122\u0006\u00100\u001a\u00020/2\u0011\u00101\u001a\r\u0012\u0004\u0012\u00020\u00120\u0016¢\u0006\u0002\b\u00132\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u00102\u001a\u00020\u00062\u0006\u00104\u001a\u0002032\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u001d\u001a\u00020\u00062\u0015\b\u0002\u0010\u0015\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0016¢\u0006\u0002\b\u00132\u0015\b\u0002\u0010\u0017\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0016¢\u0006\u0002\b\u00132\u0015\b\u0002\u0010\u0018\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0016¢\u0006\u0002\b\u00132\u0015\b\u0002\u0010\u0019\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0016¢\u0006\u0002\b\u00132\u0015\b\u0002\u0010\u001a\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0016¢\u0006\u0002\b\u00132\u0015\b\u0002\u0010\u001b\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0016¢\u0006\u0002\b\u00132\u0015\b\u0002\u0010\u001c\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0016¢\u0006\u0002\b\u00132\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010!\u001a\u00020 2\u0013\b\u0002\u0010\"\u001a\r\u0012\u0004\u0012\u00020\u00120\u0016¢\u0006\u0002\b\u0013H\u0007¢\u0006\u0004\b5\u00106J5\u0010;\u001a\u00020 2\b\b\u0002\u00107\u001a\u00020*2\b\b\u0002\u00108\u001a\u00020*2\b\b\u0002\u00109\u001a\u00020*2\b\b\u0002\u0010:\u001a\u00020*¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u001eH\u0007¢\u0006\u0004\b=\u0010>J¿\u0003\u0010l\u001a\u00020\u001e2\b\b\u0002\u0010@\u001a\u00020?2\b\b\u0002\u0010A\u001a\u00020?2\b\b\u0002\u0010B\u001a\u00020?2\b\b\u0002\u0010C\u001a\u00020?2\b\b\u0002\u0010D\u001a\u00020?2\b\b\u0002\u0010E\u001a\u00020?2\b\b\u0002\u0010F\u001a\u00020?2\b\b\u0002\u0010G\u001a\u00020?2\b\b\u0002\u0010H\u001a\u00020?2\b\b\u0002\u0010I\u001a\u00020?2\n\b\u0002\u0010K\u001a\u0004\u0018\u00010J2\b\b\u0002\u0010L\u001a\u00020?2\b\b\u0002\u0010M\u001a\u00020?2\b\b\u0002\u0010N\u001a\u00020?2\b\b\u0002\u0010O\u001a\u00020?2\b\b\u0002\u0010P\u001a\u00020?2\b\b\u0002\u0010Q\u001a\u00020?2\b\b\u0002\u0010R\u001a\u00020?2\b\b\u0002\u0010S\u001a\u00020?2\b\b\u0002\u0010T\u001a\u00020?2\b\b\u0002\u0010U\u001a\u00020?2\b\b\u0002\u0010V\u001a\u00020?2\b\b\u0002\u0010W\u001a\u00020?2\b\b\u0002\u0010X\u001a\u00020?2\b\b\u0002\u0010Y\u001a\u00020?2\b\b\u0002\u0010Z\u001a\u00020?2\b\b\u0002\u0010[\u001a\u00020?2\b\b\u0002\u0010\\\u001a\u00020?2\b\b\u0002\u0010]\u001a\u00020?2\b\b\u0002\u0010^\u001a\u00020?2\b\b\u0002\u0010_\u001a\u00020?2\b\b\u0002\u0010`\u001a\u00020?2\b\b\u0002\u0010a\u001a\u00020?2\b\b\u0002\u0010b\u001a\u00020?2\b\b\u0002\u0010c\u001a\u00020?2\b\b\u0002\u0010d\u001a\u00020?2\b\b\u0002\u0010e\u001a\u00020?2\b\b\u0002\u0010f\u001a\u00020?2\b\b\u0002\u0010g\u001a\u00020?2\b\b\u0002\u0010h\u001a\u00020?2\b\b\u0002\u0010i\u001a\u00020?2\b\b\u0002\u0010j\u001a\u00020?2\b\b\u0002\u0010k\u001a\u00020?H\u0007¢\u0006\u0004\bl\u0010mJO\u0010n\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010)\u001a\u00020(2\b\b\u0002\u0010+\u001a\u00020*2\b\b\u0002\u0010,\u001a\u00020*H\u0007¢\u0006\u0004\bn\u0010oR\u0017\u0010t\u001a\u00020*8\u0006¢\u0006\f\n\u0004\bp\u0010q\u001a\u0004\br\u0010sR\u0017\u0010w\u001a\u00020*8\u0006¢\u0006\f\n\u0004\bu\u0010q\u001a\u0004\bv\u0010sR\u0017\u0010y\u001a\u00020*8\u0006¢\u0006\f\n\u0004\b-\u0010q\u001a\u0004\bx\u0010sR\u0017\u0010{\u001a\u00020*8\u0006¢\u0006\f\n\u0004\bn\u0010q\u001a\u0004\bz\u0010sR\u0011\u0010)\u001a\u00020(8G¢\u0006\u0006\u001a\u0004\b|\u0010}R\u001a\u0010\u0081\u0001\u001a\u00020\u001e*\u00020~8AX\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u007f\u0010\u0080\u0001¨\u0006\u0082\u0001"}, d2 = {"Landroidx/compose/material3/nq;", "", "<init>", "()V", "Landroidx/compose/foundation/text/input/q;", "state", "", "enabled", "Landroidx/compose/foundation/text/input/p;", "lineLimits", "Landroidx/compose/foundation/text/input/h;", "outputTransformation", "Landroidx/compose/foundation/interaction/h;", "interactionSource", "Landroidx/compose/material3/v40;", "labelPosition", "Lkotlin/Function1;", "Landroidx/compose/material3/w40;", "", "Landroidx/compose/runtime/q;", "Lkotlin/ExtensionFunctionType;", "label", "Lkotlin/Function0;", "placeholder", "leadingIcon", "trailingIcon", "prefix", "suffix", "supportingText", "isError", "Landroidx/compose/material3/j40;", "colors", "Landroidx/compose/foundation/layout/g8;", "contentPadding", "container", "Landroidx/compose/foundation/text/input/o;", "n", "(Landroidx/compose/foundation/text/input/q;ZLandroidx/compose/foundation/text/input/p;Landroidx/compose/foundation/text/input/h;Landroidx/compose/foundation/interaction/h;Landroidx/compose/material3/v40;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/j40;Landroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;III)Landroidx/compose/foundation/text/input/o;", "Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/ui/graphics/j5;", "shape", "Landroidx/compose/ui/unit/i;", "focusedBorderThickness", "unfocusedBorderThickness", "d", "(ZZLandroidx/compose/foundation/interaction/h;Landroidx/compose/ui/g0;Landroidx/compose/material3/j40;Landroidx/compose/ui/graphics/j5;FFLandroidx/compose/runtime/h0;II)V", "", "value", "innerTextField", "singleLine", "Landroidx/compose/ui/text/input/j1;", "visualTransformation", "h", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;ZZLandroidx/compose/ui/text/input/j1;Landroidx/compose/foundation/interaction/h;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/j40;Landroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;III)V", "start", "top", "end", "bottom", "l", "(FFFF)Landroidx/compose/foundation/layout/g8;", "j", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/j40;", "Landroidx/compose/ui/graphics/h2;", "focusedTextColor", "unfocusedTextColor", "disabledTextColor", "errorTextColor", "focusedContainerColor", "unfocusedContainerColor", "disabledContainerColor", "errorContainerColor", "cursorColor", "errorCursorColor", "Landroidx/compose/foundation/text/selection/v5;", "selectionColors", "focusedBorderColor", "unfocusedBorderColor", "disabledBorderColor", "errorBorderColor", "focusedLeadingIconColor", "unfocusedLeadingIconColor", "disabledLeadingIconColor", "errorLeadingIconColor", "focusedTrailingIconColor", "unfocusedTrailingIconColor", "disabledTrailingIconColor", "errorTrailingIconColor", "focusedLabelColor", "unfocusedLabelColor", "disabledLabelColor", "errorLabelColor", "focusedPlaceholderColor", "unfocusedPlaceholderColor", "disabledPlaceholderColor", "errorPlaceholderColor", "focusedSupportingTextColor", "unfocusedSupportingTextColor", "disabledSupportingTextColor", "errorSupportingTextColor", "focusedPrefixColor", "unfocusedPrefixColor", "disabledPrefixColor", "errorPrefixColor", "focusedSuffixColor", "unfocusedSuffixColor", "disabledSuffixColor", "errorSuffixColor", "k", "(JJJJJJJJJJLandroidx/compose/foundation/text/selection/v5;JJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJLandroidx/compose/runtime/h0;IIIIIII)Landroidx/compose/material3/j40;", "e", "(ZZLandroidx/compose/foundation/interaction/h;Landroidx/compose/material3/j40;Landroidx/compose/ui/graphics/j5;FFLandroidx/compose/runtime/h0;II)V", "b", "F", "q", "()F", "MinHeight", "c", "r", "MinWidth", "t", "UnfocusedBorderThickness", "p", "FocusedBorderThickness", "s", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;", "Landroidx/compose/material3/o6;", "o", "(Landroidx/compose/material3/o6;Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/j40;", "defaultOutlinedTextFieldColors", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextFieldDefaults.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldDefaults.kt\nandroidx/compose/material3/OutlinedTextFieldDefaults\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,2045:1\n1282#2,6:2046\n1#3:2052\n75#4:2053\n75#4:2054\n113#5:2055\n113#5:2056\n113#5:2057\n113#5:2058\n*S KotlinDebug\n*F\n+ 1 TextFieldDefaults.kt\nandroidx/compose/material3/OutlinedTextFieldDefaults\n*L\n1171#1:2046,6\n1368#1:2053\n1390#1:2054\n894#1:2055\n900#1:2056\n903#1:2057\n906#1:2058\n*E\n"})
public final class nq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final nq f25238a = new nq();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f25239b = 56;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f25240c = 280;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f25241d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f25242e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f25243f = 0;

    /* JADX INFO: compiled from: TextFieldDefaults.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f25244a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f25245b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.h f25246c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ j40 f25247d;

        b(boolean z10, boolean z11, androidx.compose.foundation.interaction.h hVar, j40 j40Var) {
            this.f25244a = z10;
            this.f25245b = z11;
            this.f25246c = hVar;
            this.f25247d = j40Var;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-896270173, i10, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
            }
            nq nqVar = nq.f25238a;
            nqVar.d(this.f25244a, this.f25245b, this.f25246c, androidx.compose.ui.g0.O, this.f25247d, nqVar.s(h0Var, 6), nqVar.p(), nqVar.t(), h0Var, 114822144, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: TextFieldDefaults.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c implements Function3<w40, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f25248a;

        /* JADX WARN: Multi-variable type inference failed */
        c(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
            this.f25248a = function2;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(w40 w40Var, androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 17) != 16, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1459717586, i10, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:1182)");
            }
            if (androidx.compose.foundation.s0.a(0, this.f25248a, h0Var)) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(w40 w40Var, androidx.compose.runtime.h0 h0Var, Integer num) {
            d(w40Var, h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: TextFieldDefaults.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class d implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f25249a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f25250b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.h f25251c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ j40 f25252d;

        d(boolean z10, boolean z11, androidx.compose.foundation.interaction.h hVar, j40 j40Var) {
            this.f25249a = z10;
            this.f25250b = z11;
            this.f25251c = hVar;
            this.f25252d = j40Var;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-163468598, i10, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.decorator.<anonymous> (TextFieldDefaults.kt:983)");
            }
            nq nqVar = nq.f25238a;
            nqVar.d(this.f25249a, this.f25250b, this.f25251c, null, this.f25252d, nqVar.s(h0Var, 6), nqVar.p(), nqVar.t(), h0Var, 114819072, 8);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: TextFieldDefaults.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00012\u0011\u0010\u0003\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "innerTextField", "<anonymous>", "(Lkotlin/jvm/functions/Function0;)V"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nTextFieldDefaults.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldDefaults.kt\nandroidx/compose/material3/OutlinedTextFieldDefaults$decorator$2\n+ 2 TextFieldState.kt\nandroidx/compose/foundation/text/input/TextFieldState\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2045:1\n170#2,8:2046\n1#3:2054\n*S KotlinDebug\n*F\n+ 1 TextFieldDefaults.kt\nandroidx/compose/material3/OutlinedTextFieldDefaults$decorator$2\n*L\n1001#1:2046,8\n*E\n"})
    static final class e implements androidx.compose.foundation.text.input.o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.input.h f25253a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.input.q f25254b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.input.p f25255c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ v40 f25256d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function3<w40, androidx.compose.runtime.h0, Integer, Unit> f25257e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f25258f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f25259g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f25260h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f25261i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f25262j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f25263k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ boolean f25264l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ boolean f25265m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.h f25266n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.layout.g8 f25267o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ j40 f25268p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f25269q;

        /* JADX WARN: Multi-variable type inference failed */
        e(androidx.compose.foundation.text.input.h hVar, androidx.compose.foundation.text.input.q qVar, androidx.compose.foundation.text.input.p pVar, v40 v40Var, Function3<? super w40, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26, boolean z10, boolean z11, androidx.compose.foundation.interaction.h hVar2, androidx.compose.foundation.layout.g8 g8Var, j40 j40Var, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27) {
            this.f25253a = hVar;
            this.f25254b = qVar;
            this.f25255c = pVar;
            this.f25256d = v40Var;
            this.f25257e = function3;
            this.f25258f = function2;
            this.f25259g = function22;
            this.f25260h = function23;
            this.f25261i = function24;
            this.f25262j = function25;
            this.f25263k = function26;
            this.f25264l = z10;
            this.f25265m = z11;
            this.f25266n = hVar2;
            this.f25267o = g8Var;
            this.f25268p = j40Var;
            this.f25269q = function27;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(e eVar, Function2 function2, int i10, androidx.compose.runtime.h0 h0Var, int i11) throws Throwable {
            eVar.a(function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
            return Unit.f107790a;
        }

        @Override // androidx.compose.foundation.text.input.o
        @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
        @androidx.compose.runtime.q
        public final void a(final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, androidx.compose.runtime.h0 h0Var, final int i10) throws Throwable {
            int i11;
            androidx.compose.runtime.h0 h0Var2;
            CharSequence charSequenceE;
            androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(794272399);
            if ((i10 & 6) == 0) {
                i11 = (h0VarA0.t0(function2) ? 4 : 2) | i10;
            } else {
                i11 = i10;
            }
            if ((i10 & 48) == 0) {
                i11 |= h0VarA0.M(this) ? 32 : 16;
            }
            if (h0VarA0.r((i11 & 19) != 18, i11 & 1)) {
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(794272399, i11, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.decorator.<no name provided>.Decoration (TextFieldDefaults.kt:994)");
                }
                if (this.f25253a == null) {
                    charSequenceE = this.f25254b.q();
                } else {
                    androidx.compose.foundation.text.input.q qVar = this.f25254b;
                    androidx.compose.foundation.text.input.k kVarD = qVar.D();
                    try {
                        qVar.e(kVarD);
                        qVar.l();
                        this.f25253a.a(kVarD);
                        charSequenceE = kVarD.e();
                    } catch (Throwable th) {
                        qVar.l();
                        throw th;
                    }
                }
                h0Var2 = h0VarA0;
                androidx.compose.material3.internal.b4.l(androidx.compose.material3.internal.f4.Outlined, charSequenceE, function2, this.f25256d, this.f25257e, this.f25258f, this.f25259g, this.f25260h, this.f25261i, this.f25262j, this.f25263k, Intrinsics.g(this.f25255c, p.c.f14630b), this.f25264l, this.f25265m, this.f25266n, this.f25267o, this.f25268p, this.f25269q, h0Var2, ((i11 << 6) & 896) | 6, 0);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            } else {
                h0Var2 = h0VarA0;
                h0Var2.E();
            }
            androidx.compose.runtime.o7 o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.oq
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return nq.e.c(this.f25684a, function2, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
    }

    private nq() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(nq nqVar, boolean z10, boolean z11, androidx.compose.foundation.interaction.h hVar, j40 j40Var, androidx.compose.ui.graphics.j5 j5Var, float f10, float f11, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        nqVar.e(z10, z11, hVar, j40Var, j5Var, f10, f11, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(nq nqVar, boolean z10, boolean z11, androidx.compose.foundation.interaction.h hVar, androidx.compose.ui.g0 g0Var, j40 j40Var, androidx.compose.ui.graphics.j5 j5Var, float f10, float f11, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        nqVar.d(z10, z11, hVar, g0Var, j40Var, j5Var, f10, f11, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(nq nqVar, String str, Function2 function2, boolean z10, boolean z11, androidx.compose.ui.text.input.j1 j1Var, androidx.compose.foundation.interaction.h hVar, boolean z12, Function2 function22, Function2 function23, Function2 function24, Function2 function25, Function2 function26, Function2 function27, Function2 function28, j40 j40Var, androidx.compose.foundation.layout.g8 g8Var, Function2 function29, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        nqVar.h(str, function2, z10, z11, j1Var, hVar, z12, function22, function23, function24, function25, function26, function27, function28, j40Var, g8Var, function29, h0Var, androidx.compose.runtime.n6.a(i10 | 1), androidx.compose.runtime.n6.a(i11), i12);
        return Unit.f107790a;
    }

    public static androidx.compose.foundation.layout.g8 m(nq nqVar, float f10, float f11, float f12, float f13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = androidx.compose.material3.internal.b4.M();
        }
        if ((i10 & 2) != 0) {
            f11 = androidx.compose.material3.internal.b4.M();
        }
        if ((i10 & 4) != 0) {
            f12 = androidx.compose.material3.internal.b4.M();
        }
        if ((i10 & 8) != 0) {
            f13 = androidx.compose.material3.internal.b4.M();
        }
        nqVar.getClass();
        return androidx.compose.foundation.layout.d8.i(f10, f11, f12, f13);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:154:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00ed  */
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(final boolean z10, final boolean z11, @qd.l final androidx.compose.foundation.interaction.h hVar, @qd.m androidx.compose.ui.g0 g0Var, @qd.m j40 j40Var, @qd.m androidx.compose.ui.graphics.j5 j5Var, float f10, float f11, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        j40 j40Var2;
        androidx.compose.ui.graphics.j5 j5Var2;
        float f12;
        float f13;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final j40 j40Var3;
        final androidx.compose.ui.graphics.j5 j5Var3;
        final float f14;
        final float f15;
        androidx.compose.runtime.o7 o7VarC0;
        j40 j40VarJ;
        androidx.compose.ui.graphics.j5 j5VarS;
        float f16;
        androidx.compose.ui.g0 g0Var4;
        int i13;
        j40 j40Var4;
        androidx.compose.ui.graphics.j5 j5Var4;
        float f17;
        float f18;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1035477640);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.P(z10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= h0VarA0.P(z11) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= androidx.media3.exoplayer.i5.R0;
        } else if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i12 |= h0VarA0.M(hVar) ? 256 : 128;
        }
        int i14 = i11 & 8;
        if (i14 == 0) {
            if ((i10 & 3072) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 2048 : 1024;
            }
            if ((i10 & 24576) != 0) {
                if ((i11 & 16) == 0) {
                    j40Var2 = j40Var;
                    int i15 = h0VarA0.M(j40Var2) ? 16384 : 8192;
                    i12 |= i15;
                } else {
                    j40Var2 = j40Var;
                }
                i12 |= i15;
            } else {
                j40Var2 = j40Var;
            }
            if ((196608 & i10) != 0) {
                if ((i11 & 32) == 0) {
                    j5Var2 = j5Var;
                    int i16 = h0VarA0.M(j5Var2) ? 131072 : 65536;
                    i12 |= i16;
                } else {
                    j5Var2 = j5Var;
                }
                i12 |= i16;
            } else {
                j5Var2 = j5Var;
            }
            if ((1572864 & i10) != 0) {
                if ((i11 & 64) == 0) {
                    f12 = f10;
                    int i17 = h0VarA0.R(f12) ? 1048576 : 524288;
                    i12 |= i17;
                } else {
                    f12 = f10;
                }
                i12 |= i17;
            } else {
                f12 = f10;
            }
            if ((12582912 & i10) != 0) {
                if ((i11 & 128) == 0) {
                    f13 = f11;
                    int i18 = h0VarA0.R(f13) ? 8388608 : 4194304;
                    i12 |= i18;
                } else {
                    f13 = f11;
                }
                i12 |= i18;
            } else {
                f13 = f11;
            }
            if ((i11 & 256) == 0) {
                i12 |= 100663296;
            } else if ((i10 & 100663296) == 0) {
                i12 |= h0VarA0.M(this) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
            }
            if (h0VarA0.r((38347923 & i12) == 38347922, i12 & 1)) {
                h0Var2 = h0VarA0;
                h0Var2.E();
                g0Var3 = g0Var2;
                j40Var3 = j40Var2;
                j5Var3 = j5Var2;
                f14 = f12;
                f15 = f13;
            } else {
                h0VarA0.u0();
                if ((i10 & 1) == 0 || h0VarA0.H()) {
                    androidx.compose.ui.g0 g0Var5 = i14 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                    if ((i11 & 16) != 0) {
                        j40VarJ = j(h0VarA0, (i12 >> 24) & 14);
                        i12 &= -57345;
                    } else {
                        j40VarJ = j40Var2;
                    }
                    if ((i11 & 32) != 0) {
                        j5VarS = f25238a.s(h0VarA0, 6);
                        i12 &= -458753;
                    } else {
                        j5VarS = j5Var2;
                    }
                    if ((i11 & 64) != 0) {
                        f16 = f25242e;
                        i12 &= -3670017;
                    } else {
                        f16 = f12;
                    }
                    if ((i11 & 128) != 0) {
                        j5Var4 = j5VarS;
                        f18 = f25241d;
                        g0Var4 = g0Var5;
                        i13 = i12 & (-29360129);
                        j40Var4 = j40VarJ;
                        f17 = f16;
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(1035477640, i13, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.Container (TextFieldDefaults.kt:1054)");
                        }
                        int i19 = i13 >> 6;
                        boolean zBooleanValue = ((Boolean) androidx.compose.foundation.interaction.d.a(hVar, h0VarA0, i19 & 14).getValue()).booleanValue();
                        androidx.compose.runtime.d9<androidx.compose.foundation.l1> d9VarZ = androidx.compose.material3.internal.b4.z(z10, z11, zBooleanValue, j40Var4, f17, f18, h0VarA0, (i19 & org.objectweb.asm.w.f117652d) | ((i13 >> 3) & 7168) | (i13 & 126) | (57344 & i19));
                        androidx.compose.ui.g0 g0Var6 = g0Var4;
                        androidx.compose.ui.graphics.j5 j5Var5 = j5Var4;
                        h0Var2 = h0VarA0;
                        androidx.compose.foundation.layout.c0.b(androidx.compose.material3.internal.b4.O(androidx.compose.foundation.c1.g(g0Var6, d9VarZ.getValue(), j5Var5), new n40.f(new PropertyReference0Impl(androidx.compose.animation.i2.c(j40Var4.b(z10, z11, zBooleanValue), jm.b(c0.h1.FastEffects, h0VarA0, 6), null, null, h0VarA0, 0, 12)) { // from class: androidx.compose.material3.nq.a
                            @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
                            public Object get() {
                                return ((androidx.compose.runtime.d9) this.receiver).getValue();
                            }
                        }), j5Var5), h0Var2, 0);
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        f14 = f17;
                        f15 = f18;
                        j5Var3 = j5Var5;
                        j40Var3 = j40Var4;
                        g0Var3 = g0Var6;
                    } else {
                        g0Var4 = g0Var5;
                        i13 = i12;
                        j40Var4 = j40VarJ;
                        j5Var4 = j5VarS;
                        f17 = f16;
                    }
                } else {
                    h0VarA0.E();
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                    }
                    if ((i11 & 32) != 0) {
                        i12 &= -458753;
                    }
                    if ((i11 & 64) != 0) {
                        i12 &= -3670017;
                    }
                    if ((i11 & 128) != 0) {
                        i12 &= -29360129;
                    }
                    i13 = i12;
                    j40Var4 = j40Var2;
                    f17 = f12;
                    j5Var4 = j5Var2;
                    g0Var4 = g0Var2;
                }
                f18 = f13;
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                }
                int i192 = i13 >> 6;
                boolean zBooleanValue2 = ((Boolean) androidx.compose.foundation.interaction.d.a(hVar, h0VarA0, i192 & 14).getValue()).booleanValue();
                androidx.compose.runtime.d9<androidx.compose.foundation.l1> d9VarZ2 = androidx.compose.material3.internal.b4.z(z10, z11, zBooleanValue2, j40Var4, f17, f18, h0VarA0, (i192 & org.objectweb.asm.w.f117652d) | ((i13 >> 3) & 7168) | (i13 & 126) | (57344 & i192));
                androidx.compose.ui.g0 g0Var62 = g0Var4;
                androidx.compose.ui.graphics.j5 j5Var52 = j5Var4;
                h0Var2 = h0VarA0;
                androidx.compose.foundation.layout.c0.b(androidx.compose.material3.internal.b4.O(androidx.compose.foundation.c1.g(g0Var62, d9VarZ2.getValue(), j5Var52), new n40.f(new PropertyReference0Impl(androidx.compose.animation.i2.c(j40Var4.b(z10, z11, zBooleanValue2), jm.b(c0.h1.FastEffects, h0VarA0, 6), null, null, h0VarA0, 0, 12)) { // from class: androidx.compose.material3.nq.a
                    @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
                    public Object get() {
                        return ((androidx.compose.runtime.d9) this.receiver).getValue();
                    }
                }), j5Var52), h0Var2, 0);
                if (androidx.compose.runtime.j0.G()) {
                }
                f14 = f17;
                f15 = f18;
                j5Var3 = j5Var52;
                j40Var3 = j40Var4;
                g0Var3 = g0Var62;
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.kq
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return nq.g(this.f24400a, z10, z11, hVar, g0Var3, j40Var3, j5Var3, f14, f15, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i12 |= 3072;
        g0Var2 = g0Var;
        if ((i10 & 24576) != 0) {
        }
        if ((196608 & i10) != 0) {
        }
        if ((1572864 & i10) != 0) {
        }
        if ((12582912 & i10) != 0) {
        }
        if ((i11 & 256) == 0) {
        }
        if (h0VarA0.r((38347923 & i12) == 38347922, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:135:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00fd  */
    @af
    @Deprecated(level = DeprecationLevel.WARNING, message = "Renamed to OutlinedTextFieldDefaults.Container", replaceWith = @ReplaceWith(expression = "Container(\n    enabled = enabled,\n    isError = isError,\n    interactionSource = interactionSource,\n    colors = colors,\n    shape = shape,\n    focusedBorderThickness = focusedBorderThickness,\n    unfocusedBorderThickness = unfocusedBorderThickness,\n)", imports = {}))
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(final boolean z10, final boolean z11, @qd.l final androidx.compose.foundation.interaction.h hVar, @qd.m j40 j40Var, @qd.m androidx.compose.ui.graphics.j5 j5Var, float f10, float f11, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        boolean z12;
        int i12;
        androidx.compose.foundation.interaction.h hVar2;
        j40 j40VarJ;
        androidx.compose.ui.graphics.j5 j5VarS;
        float f12;
        float f13;
        final j40 j40Var2;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final float f14;
        final float f15;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1461761386);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            z12 = z10;
        } else if ((i10 & 6) == 0) {
            z12 = z10;
            i12 = (h0VarA0.P(z12) ? 4 : 2) | i10;
        } else {
            z12 = z10;
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                i12 |= h0VarA0.P(z11) ? 32 : 16;
            }
            if ((i11 & 4) != 0) {
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    hVar2 = hVar;
                    i12 |= h0VarA0.M(hVar2) ? 256 : 128;
                }
                if ((i10 & 3072) == 0) {
                    if ((i11 & 8) == 0) {
                        j40VarJ = j40Var;
                        int i13 = h0VarA0.M(j40VarJ) ? 2048 : 1024;
                        i12 |= i13;
                    } else {
                        j40VarJ = j40Var;
                    }
                    i12 |= i13;
                } else {
                    j40VarJ = j40Var;
                }
                if ((i10 & 24576) == 0) {
                    if ((i11 & 16) == 0) {
                        j5VarS = j5Var;
                        int i14 = h0VarA0.M(j5VarS) ? 16384 : 8192;
                        i12 |= i14;
                    } else {
                        j5VarS = j5Var;
                    }
                    i12 |= i14;
                } else {
                    j5VarS = j5Var;
                }
                if ((196608 & i10) == 0) {
                    if ((i11 & 32) == 0) {
                        f12 = f10;
                        int i15 = h0VarA0.R(f12) ? 131072 : 65536;
                        i12 |= i15;
                    } else {
                        f12 = f10;
                    }
                    i12 |= i15;
                } else {
                    f12 = f10;
                }
                if ((1572864 & i10) == 0) {
                    if ((i11 & 64) == 0) {
                        f13 = f11;
                        int i16 = h0VarA0.R(f13) ? 1048576 : 524288;
                        i12 |= i16;
                    } else {
                        f13 = f11;
                    }
                    i12 |= i16;
                } else {
                    f13 = f11;
                }
                if ((i11 & 128) != 0) {
                    i12 |= 12582912;
                } else if ((i10 & 12582912) == 0) {
                    i12 |= h0VarA0.M(this) ? 8388608 : 4194304;
                }
                if (h0VarA0.r((4793491 & i12) != 4793490, i12 & 1)) {
                    h0VarA0.u0();
                    if ((i10 & 1) == 0 || h0VarA0.H()) {
                        if ((i11 & 8) != 0) {
                            j40VarJ = j(h0VarA0, (i12 >> 21) & 14);
                            i12 &= -7169;
                        }
                        if ((i11 & 16) != 0) {
                            j5VarS = f25238a.s(h0VarA0, 6);
                            i12 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            f12 = f25242e;
                            i12 &= -458753;
                        }
                        if ((i11 & 64) != 0) {
                            f13 = f25241d;
                            i12 &= -3670017;
                        }
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(1461761386, i12, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.ContainerBox (TextFieldDefaults.kt:1482)");
                        }
                        g0.a aVar = androidx.compose.ui.g0.O;
                        int i17 = (i12 & 14) | 3072 | (i12 & org.objectweb.asm.w.Y1) | (i12 & 896);
                        int i18 = i12 << 3;
                        int i19 = i17 | (57344 & i18) | (458752 & i18) | (3670016 & i18) | (29360128 & i18) | (i18 & 234881024);
                        androidx.compose.foundation.interaction.h hVar3 = hVar2;
                        j40Var2 = j40VarJ;
                        j5Var2 = j5VarS;
                        f14 = f12;
                        f15 = f13;
                        d(z12, z11, hVar3, aVar, j40Var2, j5Var2, f14, f15, h0VarA0, i19, 0);
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                    } else {
                        h0VarA0.E();
                        if ((i11 & 8) != 0) {
                            i12 &= -7169;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            i12 &= -458753;
                        }
                        if ((i11 & 64) != 0) {
                            i12 &= -3670017;
                        }
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                        }
                        g0.a aVar2 = androidx.compose.ui.g0.O;
                        int i172 = (i12 & 14) | 3072 | (i12 & org.objectweb.asm.w.Y1) | (i12 & 896);
                        int i182 = i12 << 3;
                        int i192 = i172 | (57344 & i182) | (458752 & i182) | (3670016 & i182) | (29360128 & i182) | (i182 & 234881024);
                        androidx.compose.foundation.interaction.h hVar32 = hVar2;
                        j40Var2 = j40VarJ;
                        j5Var2 = j5VarS;
                        f14 = f12;
                        f15 = f13;
                        d(z12, z11, hVar32, aVar2, j40Var2, j5Var2, f14, f15, h0VarA0, i192, 0);
                        if (androidx.compose.runtime.j0.G()) {
                        }
                    }
                } else {
                    h0VarA0.E();
                    j40Var2 = j40VarJ;
                    j5Var2 = j5VarS;
                    f14 = f12;
                    f15 = f13;
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.mq
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return nq.f(this.f24991a, z10, z11, hVar, j40Var2, j5Var2, f14, f15, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i12 |= androidx.media3.exoplayer.i5.R0;
            hVar2 = hVar;
            if ((i10 & 3072) == 0) {
            }
            if ((i10 & 24576) == 0) {
            }
            if ((196608 & i10) == 0) {
            }
            if ((1572864 & i10) == 0) {
            }
            if ((i11 & 128) != 0) {
            }
            if (h0VarA0.r((4793491 & i12) != 4793490, i12 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        if ((i11 & 4) != 0) {
        }
        hVar2 = hVar;
        if ((i10 & 3072) == 0) {
        }
        if ((i10 & 24576) == 0) {
        }
        if ((196608 & i10) == 0) {
        }
        if ((1572864 & i10) == 0) {
        }
        if ((i11 & 128) != 0) {
        }
        if (h0VarA0.r((4793491 & i12) != 4793490, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x047c  */
    /* JADX WARN: Removed duplicated region for block: B:279:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0123  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(@qd.l final String str, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, final boolean z10, final boolean z11, @qd.l final androidx.compose.ui.text.input.j1 j1Var, @qd.l final androidx.compose.foundation.interaction.h hVar, boolean z12, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function28, @qd.m j40 j40Var, @qd.m androidx.compose.foundation.layout.g8 g8Var, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function29, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11, final int i12) {
        int i13;
        int i14;
        boolean z13;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        androidx.compose.runtime.h0 h0Var2;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function210;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function211;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function212;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function213;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function214;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function215;
        final j40 j40Var2;
        final androidx.compose.foundation.layout.g8 g8Var2;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function216;
        final boolean z14;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function217;
        androidx.compose.runtime.o7 o7VarC0;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function218;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function219;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function220;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function221;
        j40 j40VarJ;
        androidx.compose.foundation.layout.g8 g8VarM;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function222;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2E;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function223;
        int i30;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function224;
        j40 j40Var3;
        int i31;
        androidx.compose.foundation.layout.g8 g8Var3;
        Object objA;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function225;
        androidx.compose.runtime.internal.g gVarE;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1732281618);
        if ((i12 & 1) != 0) {
            i13 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i13 = (h0VarA0.M(str) ? 4 : 2) | i10;
        } else {
            i13 = i10;
        }
        if ((i12 & 2) != 0) {
            i13 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                i13 |= h0VarA0.t0(function2) ? 32 : 16;
            }
            if ((i12 & 4) == 0) {
                i13 |= androidx.media3.exoplayer.i5.R0;
            } else if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                i13 |= h0VarA0.P(z10) ? 256 : 128;
            }
            if ((i12 & 8) == 0) {
                i13 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    i13 |= h0VarA0.P(z11) ? 2048 : 1024;
                }
                int i32 = 8192;
                if ((i12 & 16) != 0) {
                    i13 |= 24576;
                } else if ((i10 & 24576) == 0) {
                    i13 |= h0VarA0.M(j1Var) ? 16384 : 8192;
                }
                if ((i12 & 32) != 0) {
                    i13 |= n.c.f61245m;
                } else if ((i10 & n.c.f61245m) == 0) {
                    i13 |= h0VarA0.M(hVar) ? 131072 : 65536;
                }
                i14 = i12 & 64;
                if (i14 != 0) {
                    i13 |= 1572864;
                    z13 = z12;
                } else {
                    z13 = z12;
                    if ((i10 & 1572864) == 0) {
                        i13 |= h0VarA0.P(z13) ? 1048576 : 524288;
                    }
                }
                i15 = i12 & 128;
                if (i15 != 0) {
                    i13 |= 12582912;
                } else if ((i10 & 12582912) == 0) {
                    i13 |= h0VarA0.t0(function22) ? 8388608 : 4194304;
                }
                i16 = i12 & 256;
                if (i16 != 0) {
                    i13 |= 100663296;
                } else {
                    if ((i10 & 100663296) == 0) {
                        i17 = i16;
                        i13 |= h0VarA0.t0(function23) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                    }
                    i18 = i12 & 512;
                    if (i18 != 0) {
                        if ((i10 & 805306368) == 0) {
                            i19 = i18;
                            i13 |= h0VarA0.t0(function24) ? 536870912 : 268435456;
                        }
                        i20 = i12 & 1024;
                        if (i20 != 0) {
                            i22 = i11 | 6;
                            i21 = i20;
                        } else if ((i11 & 6) == 0) {
                            i21 = i20;
                            i22 = i11 | (h0VarA0.t0(function25) ? 4 : 2);
                        } else {
                            i21 = i20;
                            i22 = i11;
                        }
                        i23 = i12 & 2048;
                        if (i23 != 0) {
                            i22 |= 48;
                            i24 = i23;
                        } else if ((i11 & 48) == 0) {
                            i24 = i23;
                            i22 |= h0VarA0.t0(function26) ? 32 : 16;
                        } else {
                            i24 = i23;
                        }
                        int i33 = i22;
                        i25 = i12 & 4096;
                        if (i25 != 0) {
                            i26 = i33 | androidx.media3.exoplayer.i5.R0;
                        } else if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
                            i26 = i33 | (h0VarA0.t0(function27) ? 256 : 128);
                        } else {
                            i26 = i33;
                        }
                        i27 = i12 & 8192;
                        if (i27 != 0) {
                            i28 = i26 | 3072;
                        } else {
                            int i34 = i26;
                            if ((i11 & 3072) == 0) {
                                i28 = i34 | (h0VarA0.t0(function28) ? 2048 : 1024);
                            } else {
                                i28 = i34;
                            }
                        }
                        if ((i11 & 24576) == 0) {
                            if ((i12 & 16384) == 0 && h0VarA0.M(j40Var)) {
                                i32 = 16384;
                            }
                            i28 |= i32;
                        }
                        if ((i11 & n.c.f61245m) == 0) {
                            i28 |= ((i12 & 32768) == 0 && h0VarA0.M(g8Var)) ? 131072 : 65536;
                        }
                        i29 = i12 & 65536;
                        if (i29 != 0) {
                            i28 |= 1572864;
                        } else if ((i11 & 1572864) == 0) {
                            i28 |= h0VarA0.t0(function29) ? 1048576 : 524288;
                        }
                        if ((i12 & 131072) != 0) {
                            i28 |= 12582912;
                        } else if ((i11 & 12582912) == 0) {
                            i28 |= h0VarA0.M(this) ? 8388608 : 4194304;
                        }
                        if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i28 & 4793491) == 4793490) ? false : true, i13 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                if (i14 != 0) {
                                    z13 = false;
                                }
                                Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function226 = i15 != 0 ? null : function22;
                                function218 = i17 != 0 ? null : function23;
                                function219 = i19 != 0 ? null : function24;
                                function220 = i21 != 0 ? null : function25;
                                function221 = i24 != 0 ? null : function26;
                                Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function227 = i25 != 0 ? null : function27;
                                Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function228 = i27 != 0 ? null : function28;
                                if ((i12 & 16384) != 0) {
                                    j40VarJ = j(h0VarA0, (i28 >> 21) & 14);
                                    i28 &= -57345;
                                } else {
                                    j40VarJ = j40Var;
                                }
                                if ((i12 & 32768) != 0) {
                                    g8VarM = m(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    i28 &= -458753;
                                } else {
                                    g8VarM = g8Var;
                                }
                                androidx.compose.foundation.layout.g8 g8Var4 = g8VarM;
                                if (i29 != 0) {
                                    Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function229 = function226;
                                    function2E = androidx.compose.runtime.internal.a0.e(-896270173, true, new b(z10, z13, hVar, j40VarJ), h0VarA0, 54);
                                    function223 = function228;
                                    i30 = i28;
                                    function224 = function227;
                                    j40Var3 = j40VarJ;
                                    i31 = 2;
                                    g8Var3 = g8Var4;
                                    function222 = function229;
                                } else {
                                    function222 = function226;
                                    function2E = function29;
                                    function223 = function228;
                                    i30 = i28;
                                    function224 = function227;
                                    j40Var3 = j40VarJ;
                                    i31 = 2;
                                    g8Var3 = g8Var4;
                                }
                            } else {
                                h0VarA0.E();
                                if ((i12 & 16384) != 0) {
                                    i28 &= -57345;
                                }
                                if ((i12 & 32768) != 0) {
                                    i28 &= -458753;
                                }
                                function222 = function22;
                                function218 = function23;
                                function219 = function24;
                                function220 = function25;
                                function221 = function26;
                                function224 = function27;
                                function223 = function28;
                                j40Var3 = j40Var;
                                g8Var3 = g8Var;
                                function2E = function29;
                                i30 = i28;
                                i31 = 2;
                            }
                            boolean z15 = z13;
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(-1732281618, i13, i30, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                            }
                            boolean z16 = ((i13 & 14) == 4) | ((57344 & i13) == 16384);
                            Object objR0 = h0VarA0.r0();
                            if (z16 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                objA = j1Var.a(new androidx.compose.ui.text.f(str, null, i31, null));
                                h0VarA0.h0(objA);
                            } else {
                                objA = objR0;
                            }
                            String strM = ((androidx.compose.ui.text.input.h1) objA).b().m();
                            int i35 = i30;
                            androidx.compose.material3.internal.f4 f4Var = androidx.compose.material3.internal.f4.Outlined;
                            v40.b bVar = new v40.b(false, null, null, 7, null);
                            if (function222 == null) {
                                h0VarA0.N(1927058812);
                                h0VarA0.J();
                                function225 = function222;
                                gVarE = null;
                            } else {
                                h0VarA0.N(1927058813);
                                function225 = function222;
                                gVarE = androidx.compose.runtime.internal.a0.e(-1459717586, true, new c(function222), h0VarA0, 54);
                                h0VarA0.J();
                            }
                            int i36 = i13 >> 9;
                            int i37 = i35 << 21;
                            int i38 = ((i13 << 3) & 896) | 6 | (458752 & i36) | (3670016 & i36) | (i37 & 29360128) | (i37 & 234881024) | (i37 & androidx.media3.common.z.J);
                            androidx.compose.runtime.internal.g gVar = gVarE;
                            int i39 = (i13 & 896) | ((i35 >> 9) & 14) | ((i13 >> 6) & org.objectweb.asm.w.Y1) | (i36 & 7168) | ((i13 >> 3) & 57344) | (458752 & i35) | ((i35 << 6) & 3670016) | ((i35 << 3) & 29360128);
                            h0Var2 = h0VarA0;
                            Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function230 = function218;
                            Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function231 = function219;
                            Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function232 = function220;
                            Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function233 = function221;
                            androidx.compose.material3.internal.b4.l(f4Var, strM, function2, bVar, gVar, function230, function231, function232, function233, function224, function223, z11, z10, z15, hVar, g8Var3, j40Var3, function2E, h0Var2, i38, i39);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            function217 = function224;
                            function215 = function223;
                            g8Var2 = g8Var3;
                            function216 = function2E;
                            function213 = function232;
                            function214 = function233;
                            function211 = function230;
                            function212 = function231;
                            z14 = z15;
                            j40Var2 = j40Var3;
                            function210 = function225;
                        } else {
                            h0Var2 = h0VarA0;
                            h0Var2.E();
                            function210 = function22;
                            function211 = function23;
                            function212 = function24;
                            function213 = function25;
                            function214 = function26;
                            function215 = function28;
                            j40Var2 = j40Var;
                            g8Var2 = g8Var;
                            function216 = function29;
                            z14 = z13;
                            function217 = function27;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.lq
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return nq.i(this.f24727a, str, function2, z10, z11, j1Var, hVar, z14, function210, function211, function212, function213, function214, function217, function215, j40Var2, g8Var2, function216, i10, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i13 |= 805306368;
                    i19 = i18;
                    i20 = i12 & 1024;
                    if (i20 != 0) {
                    }
                    i23 = i12 & 2048;
                    if (i23 != 0) {
                    }
                    int i332 = i22;
                    i25 = i12 & 4096;
                    if (i25 != 0) {
                    }
                    i27 = i12 & 8192;
                    if (i27 != 0) {
                    }
                    if ((i11 & 24576) == 0) {
                    }
                    if ((i11 & n.c.f61245m) == 0) {
                    }
                    i29 = i12 & 65536;
                    if (i29 != 0) {
                    }
                    if ((i12 & 131072) != 0) {
                    }
                    if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i28 & 4793491) == 4793490) ? false : true, i13 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                i17 = i16;
                i18 = i12 & 512;
                if (i18 != 0) {
                }
                i19 = i18;
                i20 = i12 & 1024;
                if (i20 != 0) {
                }
                i23 = i12 & 2048;
                if (i23 != 0) {
                }
                int i3322 = i22;
                i25 = i12 & 4096;
                if (i25 != 0) {
                }
                i27 = i12 & 8192;
                if (i27 != 0) {
                }
                if ((i11 & 24576) == 0) {
                }
                if ((i11 & n.c.f61245m) == 0) {
                }
                i29 = i12 & 65536;
                if (i29 != 0) {
                }
                if ((i12 & 131072) != 0) {
                }
                if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i28 & 4793491) == 4793490) ? false : true, i13 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            int i322 = 8192;
            if ((i12 & 16) != 0) {
            }
            if ((i12 & 32) != 0) {
            }
            i14 = i12 & 64;
            if (i14 != 0) {
            }
            i15 = i12 & 128;
            if (i15 != 0) {
            }
            i16 = i12 & 256;
            if (i16 != 0) {
            }
            i17 = i16;
            i18 = i12 & 512;
            if (i18 != 0) {
            }
            i19 = i18;
            i20 = i12 & 1024;
            if (i20 != 0) {
            }
            i23 = i12 & 2048;
            if (i23 != 0) {
            }
            int i33222 = i22;
            i25 = i12 & 4096;
            if (i25 != 0) {
            }
            i27 = i12 & 8192;
            if (i27 != 0) {
            }
            if ((i11 & 24576) == 0) {
            }
            if ((i11 & n.c.f61245m) == 0) {
            }
            i29 = i12 & 65536;
            if (i29 != 0) {
            }
            if ((i12 & 131072) != 0) {
            }
            if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i28 & 4793491) == 4793490) ? false : true, i13 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        if ((i12 & 4) == 0) {
        }
        if ((i12 & 8) == 0) {
        }
        int i3222 = 8192;
        if ((i12 & 16) != 0) {
        }
        if ((i12 & 32) != 0) {
        }
        i14 = i12 & 64;
        if (i14 != 0) {
        }
        i15 = i12 & 128;
        if (i15 != 0) {
        }
        i16 = i12 & 256;
        if (i16 != 0) {
        }
        i17 = i16;
        i18 = i12 & 512;
        if (i18 != 0) {
        }
        i19 = i18;
        i20 = i12 & 1024;
        if (i20 != 0) {
        }
        i23 = i12 & 2048;
        if (i23 != 0) {
        }
        int i332222 = i22;
        i25 = i12 & 4096;
        if (i25 != 0) {
        }
        i27 = i12 & 8192;
        if (i27 != 0) {
        }
        if ((i11 & 24576) == 0) {
        }
        if ((i11 & n.c.f61245m) == 0) {
        }
        i29 = i12 & 65536;
        if (i29 != 0) {
        }
        if ((i12 & 131072) != 0) {
        }
        if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i28 & 4793491) == 4793490) ? false : true, i13 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    @qd.l
    @androidx.compose.runtime.q
    public final j40 j(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-471651810, i10, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.colors (TextFieldDefaults.kt:1215)");
        }
        j40 j40VarO = o(qj.f26453a.a(h0Var, 6), h0Var, (i10 << 3) & org.objectweb.asm.w.Y1);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return j40VarO;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final j40 k(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, @qd.m androidx.compose.foundation.text.selection.v5 v5Var, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, long j44, long j45, long j46, long j47, long j48, long j49, long j50, long j51, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        long j52;
        long j53;
        long j54;
        long j55;
        long j56;
        long j57;
        long j58;
        long j59;
        long j60;
        long j61;
        long j62;
        long j63;
        long j64;
        long j65;
        long j66;
        long j67;
        long j68;
        long j69;
        long j70;
        long j71;
        long j72;
        long j73;
        long j74;
        long j75;
        long j76;
        long j77;
        long j78;
        long j79;
        long j80;
        long j81;
        long j82;
        long j83;
        long j84;
        long j85;
        long j86;
        long j87;
        long j88;
        long j89;
        long j90;
        long j91;
        long j92;
        long j93;
        long j94;
        androidx.compose.foundation.text.selection.v5 v5Var2;
        if ((i15 & 1) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j52 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j52 = j10;
        }
        if ((i15 & 2) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j53 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j53 = j11;
        }
        if ((i15 & 4) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j54 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j54 = j12;
        }
        if ((i15 & 8) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j55 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j55 = j13;
        }
        if ((i15 & 16) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j56 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j56 = j14;
        }
        if ((i15 & 32) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j57 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j57 = j15;
        }
        if ((i15 & 64) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j58 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j58 = j16;
        }
        long j95 = j52;
        if ((i15 & 128) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j59 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j59 = j17;
        }
        long j96 = j59;
        if ((i15 & 256) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j60 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j60 = j18;
        }
        long j97 = j60;
        if ((i15 & 512) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j61 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j61 = j19;
        }
        long j98 = j61;
        androidx.compose.foundation.text.selection.v5 v5Var3 = (i15 & 1024) != 0 ? null : v5Var;
        if ((i15 & 2048) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j62 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j62 = j20;
        }
        if ((i15 & 4096) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j63 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j63 = j21;
        }
        if ((i15 & 8192) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j64 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j64 = j22;
        }
        if ((i15 & 16384) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j65 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j65 = j23;
        }
        if ((32768 & i15) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j66 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j66 = j24;
        }
        if ((65536 & i15) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j67 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j67 = j25;
        }
        if ((131072 & i15) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j68 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j68 = j26;
        }
        if ((262144 & i15) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j69 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j69 = j27;
        }
        if ((524288 & i15) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j70 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j70 = j28;
        }
        if ((1048576 & i15) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j71 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j71 = j29;
        }
        if ((2097152 & i15) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j72 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j72 = j30;
        }
        if ((4194304 & i15) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j73 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j73 = j31;
        }
        if ((8388608 & i15) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j74 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j74 = j32;
        }
        if ((16777216 & i15) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j75 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j75 = j33;
        }
        if ((33554432 & i15) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j76 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j76 = j34;
        }
        if ((67108864 & i15) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j77 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j77 = j35;
        }
        if ((134217728 & i15) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j78 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j78 = j36;
        }
        if ((268435456 & i15) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j79 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j79 = j37;
        }
        if ((536870912 & i15) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j80 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j80 = j38;
        }
        if ((i15 & 1073741824) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j81 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j81 = j39;
        }
        if ((i16 & 1) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j82 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j82 = j40;
        }
        if ((i16 & 2) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j83 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j83 = j41;
        }
        if ((i16 & 4) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j84 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j84 = j42;
        }
        if ((i16 & 8) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j85 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j85 = j43;
        }
        if ((i16 & 16) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j86 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j86 = j44;
        }
        if ((i16 & 32) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j87 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j87 = j45;
        }
        if ((i16 & 64) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j88 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j88 = j46;
        }
        if ((i16 & 128) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j89 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j89 = j47;
        }
        if ((i16 & 256) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j90 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j90 = j48;
        }
        if ((i16 & 512) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j91 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j91 = j49;
        }
        if ((i16 & 1024) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j92 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j92 = j50;
        }
        if ((i16 & 2048) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j93 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j93 = j51;
        }
        if (androidx.compose.runtime.j0.G()) {
            j94 = j93;
            v5Var2 = v5Var3;
            androidx.compose.runtime.j0.Q(1767617725, i10, i11, "androidx.compose.material3.OutlinedTextFieldDefaults.colors (TextFieldDefaults.kt:1317)");
        } else {
            j94 = j93;
            v5Var2 = v5Var3;
        }
        j40 j40VarC = o(qj.f26453a.a(h0Var, 6), h0Var, (i14 >> 6) & org.objectweb.asm.w.Y1).c(j95, j53, j54, j55, j56, j57, j58, j96, j97, j98, v5Var2, j62, j63, j64, j65, j66, j67, j68, j69, j70, j71, j72, j73, j74, j75, j76, j77, j78, j79, j80, j81, j82, j83, j84, j85, j86, j87, j88, j89, j90, j91, j92, j94);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return j40VarC;
    }

    @qd.l
    public final androidx.compose.foundation.layout.g8 l(float f10, float f11, float f12, float f13) {
        return androidx.compose.foundation.layout.d8.i(f10, f11, f12, f13);
    }

    @androidx.compose.runtime.r(scheme = "[_[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]:[_]]")
    @qd.l
    @androidx.compose.runtime.q
    public final androidx.compose.foundation.text.input.o n(@qd.l androidx.compose.foundation.text.input.q qVar, boolean z10, @qd.l androidx.compose.foundation.text.input.p pVar, @qd.m androidx.compose.foundation.text.input.h hVar, @qd.l androidx.compose.foundation.interaction.h hVar2, @qd.m v40 v40Var, @qd.m Function3<? super w40, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26, boolean z11, @qd.m j40 j40Var, @qd.m androidx.compose.foundation.layout.g8 g8Var, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11, int i12) {
        nq nqVar;
        j40 j40VarJ;
        androidx.compose.foundation.interaction.h hVar3;
        boolean z12;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2E;
        v40 bVar = (i12 & 32) != 0 ? new v40.b(false, null, null, 7, null) : v40Var;
        Function3<? super w40, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function32 = (i12 & 64) != 0 ? null : function3;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function28 = (i12 & 128) != 0 ? null : function2;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function29 = (i12 & 256) != 0 ? null : function22;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function210 = (i12 & 512) != 0 ? null : function23;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function211 = (i12 & 1024) != 0 ? null : function24;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function212 = (i12 & 2048) != 0 ? null : function25;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function213 = (i12 & 4096) != 0 ? null : function26;
        boolean z13 = (i12 & 8192) != 0 ? false : z11;
        if ((i12 & 16384) != 0) {
            nqVar = this;
            j40VarJ = nqVar.j(h0Var, (i11 >> 21) & 14);
        } else {
            nqVar = this;
            j40VarJ = j40Var;
        }
        androidx.compose.foundation.layout.g8 g8VarM = (32768 & i12) != 0 ? m(nqVar, 0.0f, 0.0f, 0.0f, 0.0f, 15, null) : g8Var;
        if ((i12 & 65536) != 0) {
            hVar3 = hVar2;
            z12 = z13;
            function2E = androidx.compose.runtime.internal.a0.e(-163468598, true, new d(z10, z13, hVar3, j40VarJ), h0Var, 54);
        } else {
            hVar3 = hVar2;
            z12 = z13;
            function2E = function27;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-449059361, i10, i11, "androidx.compose.material3.OutlinedTextFieldDefaults.decorator (TextFieldDefaults.kt:993)");
        }
        e eVar = new e(hVar, qVar, pVar, bVar, function32, function28, function29, function210, function211, function212, function213, z10, z12, hVar3, g8VarM, j40VarJ, function2E);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return eVar;
    }

    @qd.l
    @androidx.compose.runtime.q
    @JvmName(name = "getDefaultOutlinedTextFieldColors")
    public final j40 o(@qd.l o6 o6Var, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        j40 j40Var;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-292363577, i10, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.<get-defaultOutlinedTextFieldColors> (TextFieldDefaults.kt:1365)");
        }
        j40 j40VarN = o6Var.N();
        if (j40VarN == null) {
            h0Var.N(390452338);
            h0Var.J();
            j40Var = null;
        } else {
            h0Var.N(390452339);
            androidx.compose.foundation.text.selection.v5 v5Var = (androidx.compose.foundation.text.selection.v5) h0Var.f0(androidx.compose.foundation.text.selection.x5.c());
            if (!Intrinsics.g(j40VarN.M(), v5Var)) {
                j40VarN = j40.d(j40VarN, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, v5Var, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -1025, 2047, null);
                o6Var.F1(j40VarN);
            }
            h0Var.J();
            j40Var = j40VarN;
        }
        if (j40Var == null) {
            h0Var.N(-1788321191);
            c0.y1 y1Var = c0.y1.f68365a;
            long jO = r6.o(o6Var, y1Var.D());
            long jO2 = r6.o(o6Var, y1Var.R());
            long jW = androidx.compose.ui.graphics.h2.w(r6.o(o6Var, y1Var.d()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null);
            long jO3 = r6.o(o6Var, y1Var.x());
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j40 j40Var2 = new j40(jO, jO2, jW, jO3, androidx.compose.ui.graphics.h2.f32506n, androidx.compose.ui.graphics.h2.f32506n, androidx.compose.ui.graphics.h2.f32506n, androidx.compose.ui.graphics.h2.f32506n, r6.o(o6Var, y1Var.a()), r6.o(o6Var, y1Var.k()), (androidx.compose.foundation.text.selection.v5) h0Var.f0(androidx.compose.foundation.text.selection.x5.c()), r6.o(o6Var, y1Var.G()), r6.o(o6Var, y1Var.a0()), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, y1Var.g()), 0.12f, 0.0f, 0.0f, 0.0f, 14, null), r6.o(o6Var, y1Var.A()), r6.o(o6Var, y1Var.F()), r6.o(o6Var, y1Var.Y()), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, y1Var.f()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), r6.o(o6Var, y1Var.z()), r6.o(o6Var, y1Var.J()), r6.o(o6Var, y1Var.e0()), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, y1Var.j()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), r6.o(o6Var, y1Var.C()), r6.o(o6Var, y1Var.E()), r6.o(o6Var, y1Var.W()), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, y1Var.e()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), r6.o(o6Var, y1Var.y()), r6.o(o6Var, y1Var.T()), r6.o(o6Var, y1Var.T()), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, y1Var.d()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), r6.o(o6Var, y1Var.T()), r6.o(o6Var, y1Var.I()), r6.o(o6Var, y1Var.c0()), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, y1Var.i()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), r6.o(o6Var, y1Var.B()), r6.o(o6Var, y1Var.U()), r6.o(o6Var, y1Var.U()), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, y1Var.U()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), r6.o(o6Var, y1Var.U()), r6.o(o6Var, y1Var.V()), r6.o(o6Var, y1Var.V()), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, y1Var.V()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), r6.o(o6Var, y1Var.V()), null);
            o6Var.F1(j40Var2);
            h0Var.J();
            j40Var = j40Var2;
        } else {
            h0Var.N(-1788515437);
            h0Var.J();
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return j40Var;
    }

    public final float p() {
        return f25242e;
    }

    public final float q() {
        return f25239b;
    }

    public final float r() {
        return f25240c;
    }

    @qd.l
    @androidx.compose.runtime.q
    @JvmName(name = "getShape")
    public final androidx.compose.ui.graphics.j5 s(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1066756961, i10, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.<get-shape> (TextFieldDefaults.kt:887)");
        }
        androidx.compose.ui.graphics.j5 j5VarI = dx.i(c0.y1.f68365a.c(), h0Var, 6);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return j5VarI;
    }

    public final float t() {
        return f25241d;
    }
}