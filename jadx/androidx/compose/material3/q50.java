package androidx.compose.material3;

import androidx.compose.ui.text.c0;
import androidx.compose.ui.text.f;
import androidx.profileinstaller.n;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Text.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aÛ\u0001\u0010#\u001a\u00020\u001f2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0015\u001a\u00020\b2\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001c\u001a\u00020\u001a2\u0016\b\u0002\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001d2\b\b\u0002\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b#\u0010$\u001aï\u0001\u0010)\u001a\u00020\u001f2\u0006\u0010\u0001\u001a\u00020%2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0015\u001a\u00020\b2\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001c\u001a\u00020\u001a2\u0014\b\u0002\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020'0&2\u0014\b\u0002\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u001d2\b\b\u0002\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b)\u0010*\u001aÏ\u0001\u0010+\u001a\u00020\u001f2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0015\u001a\u00020\b2\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001c\u001a\u00020\u001a2\u0016\b\u0002\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001d2\b\b\u0002\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b+\u0010,\u001aã\u0001\u0010-\u001a\u00020\u001f2\u0006\u0010\u0001\u001a\u00020%2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0015\u001a\u00020\b2\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001c\u001a\u00020\u001a2\u0014\b\u0002\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020'0&2\u0014\b\u0002\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u001d2\b\b\u0002\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b-\u0010.\u001aÃ\u0001\u0010/\u001a\u00020\u001f2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0015\u001a\u00020\b2\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\u0014\b\u0002\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u001d2\b\b\u0002\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b/\u00100\u001aÙ\u0001\u00101\u001a\u00020\u001f2\u0006\u0010\u0001\u001a\u00020%2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0015\u001a\u00020\b2\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\u0014\b\u0002\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020'0&2\u0014\b\u0002\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u001d2\b\b\u0002\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b1\u00102\u001a*\u00107\u001a\u00020\u001f2\u0006\u00103\u001a\u00020!2\u0011\u00106\u001a\r\u0012\u0004\u0012\u00020\u001f04¢\u0006\u0002\b5H\u0007¢\u0006\u0004\b7\u00108\u001a\u001f\u0010;\u001a\u00020%2\u0006\u0010\u0001\u001a\u00020%2\u0006\u0010:\u001a\u000209H\u0002¢\u0006\u0004\b;\u0010<\u001a\u000f\u0010=\u001a\u000209H\u0003¢\u0006\u0004\b=\u0010>\"\u001d\u0010D\u001a\b\u0012\u0004\u0012\u00020!0?8\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C¨\u0006E"}, d2 = {"", "text", "Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/ui/graphics/h2;", "color", "Landroidx/compose/foundation/text/m6;", "autoSize", "Landroidx/compose/ui/unit/a0;", "fontSize", "Landroidx/compose/ui/text/font/q0;", "fontStyle", "Landroidx/compose/ui/text/font/v0;", "fontWeight", "Landroidx/compose/ui/text/font/y;", "fontFamily", "letterSpacing", "Landroidx/compose/ui/text/style/n;", "textDecoration", "Landroidx/compose/ui/text/style/l;", "textAlign", "lineHeight", "Landroidx/compose/ui/text/style/z;", "overflow", "", "softWrap", "", "maxLines", "minLines", "Lkotlin/Function1;", "Landroidx/compose/ui/text/m4;", "", "onTextLayout", "Landroidx/compose/ui/text/v4;", "style", "t", "(Ljava/lang/String;Landroidx/compose/ui/g0;JLandroidx/compose/foundation/text/m6;JLandroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/y;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/text/style/l;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/v4;Landroidx/compose/runtime/h0;III)V", "Landroidx/compose/ui/text/f;", "", "Landroidx/compose/foundation/text/y4;", "inlineContent", "u", "(Landroidx/compose/ui/text/f;Landroidx/compose/ui/g0;JLandroidx/compose/foundation/text/m6;JLandroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/y;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/text/style/l;JIZIILjava/util/Map;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/v4;Landroidx/compose/runtime/h0;III)V", "r", "(Ljava/lang/String;Landroidx/compose/ui/g0;JJLandroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/y;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/text/style/l;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/v4;Landroidx/compose/runtime/h0;III)V", "s", "(Landroidx/compose/ui/text/f;Landroidx/compose/ui/g0;JJLandroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/y;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/text/style/l;JIZIILjava/util/Map;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/v4;Landroidx/compose/runtime/h0;III)V", "v", "(Ljava/lang/String;Landroidx/compose/ui/g0;JJLandroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/y;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/text/style/l;JIZILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/v4;Landroidx/compose/runtime/h0;III)V", "q", "(Landroidx/compose/ui/text/f;Landroidx/compose/ui/g0;JJLandroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/y;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/text/style/l;JIZILjava/util/Map;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/v4;Landroidx/compose/runtime/h0;III)V", "value", "Lkotlin/Function0;", "Landroidx/compose/runtime/q;", "content", "o", "(Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "Landroidx/compose/ui/text/n4;", "linkStyles", "G", "(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/n4;)Landroidx/compose/ui/text/f;", "J", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/text/n4;", "Landroidx/compose/runtime/g6;", "a", "Landroidx/compose/runtime/g6;", "I", "()Landroidx/compose/runtime/g6;", "LocalTextStyle", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nText.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Text.kt\nandroidx/compose/material3/TextKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,490:1\n75#2:491\n75#2:494\n75#2:501\n75#2:504\n75#2:511\n75#2:518\n75#2:525\n75#2:532\n75#2:533\n646#3:492\n635#3:493\n646#3:502\n635#3:503\n1282#4,6:495\n1282#4,6:505\n1282#4,6:512\n1282#4,6:519\n1282#4,6:526\n1282#4,6:534\n*S KotlinDebug\n*F\n+ 1 Text.kt\nandroidx/compose/material3/TextKt\n*L\n120#1:491\n123#1:494\n228#1:501\n230#1:504\n282#1:511\n328#1:518\n373#1:525\n418#1:532\n461#1:533\n123#1:492\n123#1:493\n230#1:502\n230#1:503\n227#1:495,6\n233#1:505,6\n327#1:512,6\n372#1:519,6\n417#1:526,6\n484#1:534,6\n*E\n"})
public final class q50 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.g6<androidx.compose.ui.text.v4> f26353a = new androidx.compose.runtime.v1(androidx.compose.runtime.t8.A(), new d50());

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(androidx.compose.ui.text.f fVar, androidx.compose.ui.g0 g0Var, long j10, androidx.compose.foundation.text.m6 m6Var, long j11, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.y yVar, long j12, androidx.compose.ui.text.style.n nVar, androidx.compose.ui.text.style.l lVar, long j13, int i10, boolean z10, int i11, int i12, Map map, Function1 function1, androidx.compose.ui.text.v4 v4Var, int i13, int i14, int i15, androidx.compose.runtime.h0 h0Var, int i16) {
        u(fVar, g0Var, j10, m6Var, j11, q0Var, v0Var, yVar, j12, nVar, lVar, j13, i10, z10, i11, i12, map, function1, v4Var, h0Var, androidx.compose.runtime.n6.a(i13 | 1), androidx.compose.runtime.n6.a(i14), i15);
        return Unit.f107790a;
    }

    private static final Unit B(androidx.compose.ui.text.m4 m4Var) {
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C(androidx.compose.ui.text.f fVar, androidx.compose.ui.g0 g0Var, long j10, long j11, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.y yVar, long j12, androidx.compose.ui.text.style.n nVar, androidx.compose.ui.text.style.l lVar, long j13, int i10, boolean z10, int i11, Map map, Function1 function1, androidx.compose.ui.text.v4 v4Var, int i12, int i13, int i14, androidx.compose.runtime.h0 h0Var, int i15) {
        q(fVar, g0Var, j10, j11, q0Var, v0Var, yVar, j12, nVar, lVar, j13, i10, z10, i11, map, function1, v4Var, h0Var, androidx.compose.runtime.n6.a(i12 | 1), androidx.compose.runtime.n6.a(i13), i14);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D(String str, androidx.compose.ui.g0 g0Var, long j10, long j11, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.y yVar, long j12, androidx.compose.ui.text.style.n nVar, androidx.compose.ui.text.style.l lVar, long j13, int i10, boolean z10, int i11, int i12, Function1 function1, androidx.compose.ui.text.v4 v4Var, int i13, int i14, int i15, androidx.compose.runtime.h0 h0Var, int i16) {
        r(str, g0Var, j10, j11, q0Var, v0Var, yVar, j12, nVar, lVar, j13, i10, z10, i11, i12, function1, v4Var, h0Var, androidx.compose.runtime.n6.a(i13 | 1), androidx.compose.runtime.n6.a(i14), i15);
        return Unit.f107790a;
    }

    private static final Unit E(androidx.compose.ui.text.m4 m4Var) {
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F(String str, androidx.compose.ui.g0 g0Var, long j10, long j11, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.y yVar, long j12, androidx.compose.ui.text.style.n nVar, androidx.compose.ui.text.style.l lVar, long j13, int i10, boolean z10, int i11, Function1 function1, androidx.compose.ui.text.v4 v4Var, int i12, int i13, int i14, androidx.compose.runtime.h0 h0Var, int i15) {
        v(str, g0Var, j10, j11, q0Var, v0Var, yVar, j12, nVar, lVar, j13, i10, z10, i11, function1, v4Var, h0Var, androidx.compose.runtime.n6.a(i12 | 1), androidx.compose.runtime.n6.a(i13), i14);
        return Unit.f107790a;
    }

    private static final androidx.compose.ui.text.f G(androidx.compose.ui.text.f fVar, final androidx.compose.ui.text.n4 n4Var) {
        return fVar.s(new Function1() { // from class: androidx.compose.material3.o50
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return q50.H(n4Var, (f.e) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f.e H(androidx.compose.ui.text.n4 n4Var, f.e eVar) {
        f.a aVar = (f.a) eVar.h();
        if (aVar instanceof c0.b) {
            c0.b bVar = (c0.b) aVar;
            if (bVar.b() == null) {
                return f.e.f(eVar, c0.b.d(bVar, null, n4Var, null, 5, null), 0, 0, null, 14, null);
            }
        }
        if (aVar instanceof c0.a) {
            c0.a aVar2 = (c0.a) aVar;
            if (aVar2.b() == null) {
                return f.e.f(eVar, c0.a.d(aVar2, null, n4Var, null, 5, null), 0, 0, null, 14, null);
            }
        }
        return eVar;
    }

    @qd.l
    public static final androidx.compose.runtime.g6<androidx.compose.ui.text.v4> I() {
        return f26353a;
    }

    @androidx.compose.runtime.q
    private static final androidx.compose.ui.text.n4 J(androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1113329403, i10, -1, "androidx.compose.material3.rememberTextLinkStyles (Text.kt:481)");
        }
        long jD0 = qj.f26453a.a(h0Var, 6).D0();
        boolean zU = h0Var.U(jD0);
        Object objR0 = h0Var.r0();
        if (zU || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            androidx.compose.ui.text.style.n.f37056b.getClass();
            androidx.compose.ui.text.n4 n4Var = new androidx.compose.ui.text.n4(new androidx.compose.ui.text.z3(jD0, 0L, (androidx.compose.ui.text.font.v0) null, (androidx.compose.ui.text.font.q0) null, (androidx.compose.ui.text.font.r0) null, (androidx.compose.ui.text.font.y) null, (String) null, 0L, (androidx.compose.ui.text.style.a) null, (androidx.compose.ui.text.style.u) null, (a1.e) null, 0L, androidx.compose.ui.text.style.n.f37059e, (androidx.compose.ui.graphics.h5) null, (androidx.compose.ui.text.z0) null, (androidx.compose.ui.graphics.drawscope.i) null, 61438, (DefaultConstructorMarker) null), null, null, null, 14, null);
            h0Var.h0(n4Var);
            objR0 = n4Var;
        }
        androidx.compose.ui.text.n4 n4Var2 = (androidx.compose.ui.text.n4) objR0;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return n4Var2;
    }

    public static androidx.compose.ui.text.v4 c() {
        return c0.h3.b();
    }

    public static Unit e(androidx.compose.ui.text.m4 m4Var) {
        return Unit.f107790a;
    }

    public static Unit h(androidx.compose.ui.text.m4 m4Var) {
        return Unit.f107790a;
    }

    public static Unit l(androidx.compose.ui.text.m4 m4Var) {
        return Unit.f107790a;
    }

    public static Unit m(androidx.compose.ui.text.m4 m4Var) {
        return Unit.f107790a;
    }

    private static final androidx.compose.ui.text.v4 n() {
        return c0.h3.b();
    }

    @androidx.compose.runtime.r(scheme = "[0[0]]")
    @androidx.compose.runtime.q
    public static final void o(@qd.l final androidx.compose.ui.text.v4 v4Var, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(15327438);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.M(v4Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.t0(function2) ? 32 : 16;
        }
        if (h0VarA0.r((i11 & 19) != 18, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(15327438, i11, -1, "androidx.compose.material3.ProvideTextStyle (Text.kt:459)");
            }
            androidx.compose.runtime.g6<androidx.compose.ui.text.v4> g6Var = f26353a;
            androidx.compose.runtime.y0.f(g6Var.e(((androidx.compose.ui.text.v4) h0VarA0.f0(g6Var)).e0(v4Var)), function2, h0VarA0, (i11 & org.objectweb.asm.w.Y1) | androidx.compose.runtime.h6.f30453i);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.n50
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return q50.p(v4Var, function2, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(androidx.compose.ui.text.v4 v4Var, Function2 function2, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        o(v4Var, function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:264:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x011c  */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility. Use version with minLines instead")
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void q(final androidx.compose.ui.text.f fVar, androidx.compose.ui.g0 g0Var, long j10, long j11, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.y yVar, long j12, androidx.compose.ui.text.style.n nVar, androidx.compose.ui.text.style.l lVar, long j13, int i10, boolean z10, int i11, Map map, Function1 function1, androidx.compose.ui.text.v4 v4Var, androidx.compose.runtime.h0 h0Var, final int i12, final int i13, final int i14) {
        int i15;
        int i16;
        long j14;
        int i17;
        int i18;
        long j15;
        int i19;
        androidx.compose.ui.text.font.q0 q0Var2;
        int i20;
        androidx.compose.ui.text.font.v0 v0Var2;
        int i21;
        androidx.compose.ui.text.font.y yVar2;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        boolean z11;
        int i34;
        int i35;
        int i36;
        int i37;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var2;
        final androidx.compose.ui.text.style.l lVar2;
        final int i38;
        final int i39;
        final Map map2;
        final Function1 function12;
        final androidx.compose.ui.text.v4 v4Var2;
        final boolean z12;
        final long j16;
        final androidx.compose.ui.text.font.q0 q0Var3;
        final long j17;
        final androidx.compose.ui.text.font.v0 v0Var3;
        final androidx.compose.ui.text.font.y yVar3;
        final long j18;
        final androidx.compose.ui.text.style.n nVar2;
        final long j19;
        androidx.compose.runtime.o7 o7VarC0;
        long j20;
        long j21;
        int i40;
        androidx.compose.ui.g0 g0Var3;
        int i41;
        Function1 function13;
        androidx.compose.ui.text.v4 v4Var3;
        Function1 function14;
        androidx.compose.ui.text.style.l lVar3;
        long j22;
        Map map3;
        androidx.compose.ui.g0 g0Var4;
        int i42;
        long j23;
        boolean z13;
        int i43;
        androidx.compose.ui.text.style.n nVar3;
        androidx.compose.ui.text.font.y yVar4;
        androidx.compose.ui.text.font.q0 q0Var4;
        long j24;
        androidx.compose.ui.text.font.v0 v0Var4;
        long j25;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(224529679);
        if ((i14 & 1) != 0) {
            i15 = i12 | 6;
        } else if ((i12 & 6) == 0) {
            i15 = (h0VarA0.M(fVar) ? 4 : 2) | i12;
        } else {
            i15 = i12;
        }
        int i44 = i14 & 2;
        if (i44 != 0) {
            i15 |= 48;
        } else {
            if ((i12 & 48) == 0) {
                i15 |= h0VarA0.M(g0Var) ? 32 : 16;
            }
            i16 = i14 & 4;
            if (i16 == 0) {
                i17 = i15 | androidx.media3.exoplayer.i5.R0;
                j14 = j10;
            } else {
                int i45 = i15;
                j14 = j10;
                if ((i12 & androidx.media3.exoplayer.i5.R0) == 0) {
                    i45 |= h0VarA0.U(j14) ? 256 : 128;
                }
                i17 = i45;
            }
            i18 = i14 & 8;
            if (i18 == 0) {
                i17 |= 3072;
                j15 = j11;
            } else {
                j15 = j11;
                if ((i12 & 3072) == 0) {
                    i17 |= h0VarA0.U(j15) ? 2048 : 1024;
                }
            }
            i19 = i14 & 16;
            if (i19 == 0) {
                i17 |= 24576;
            } else {
                if ((i12 & 24576) == 0) {
                    q0Var2 = q0Var;
                    i17 |= h0VarA0.M(q0Var2) ? 16384 : 8192;
                }
                i20 = i14 & 32;
                if (i20 != 0) {
                    i17 |= n.c.f61245m;
                    v0Var2 = v0Var;
                } else {
                    v0Var2 = v0Var;
                    if ((i12 & n.c.f61245m) == 0) {
                        i17 |= h0VarA0.M(v0Var2) ? 131072 : 65536;
                    }
                }
                i21 = i14 & 64;
                int i46 = 524288;
                if (i21 != 0) {
                    i17 |= 1572864;
                    yVar2 = yVar;
                } else {
                    yVar2 = yVar;
                    if ((i12 & 1572864) == 0) {
                        i17 |= h0VarA0.M(yVar2) ? 1048576 : 524288;
                    }
                }
                i22 = i14 & 128;
                if (i22 != 0) {
                    i17 |= 12582912;
                } else {
                    if ((i12 & 12582912) == 0) {
                        i23 = i17 | (h0VarA0.U(j12) ? 8388608 : 4194304);
                    }
                    i24 = i14 & 256;
                    if (i24 == 0) {
                        i23 |= 100663296;
                    } else {
                        if ((i12 & 100663296) == 0) {
                            i25 = i24;
                            i23 |= h0VarA0.M(nVar) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        i26 = i14 & 512;
                        if (i26 != 0) {
                            i23 |= 805306368;
                            i27 = i26;
                        } else if ((i12 & 805306368) == 0) {
                            i27 = i26;
                            i23 |= h0VarA0.M(lVar) ? 536870912 : 268435456;
                        } else {
                            i27 = i26;
                        }
                        i28 = i23;
                        i29 = i14 & 1024;
                        if (i29 != 0) {
                            i30 = i13 | 6;
                        } else if ((i13 & 6) == 0) {
                            i30 = i13 | (h0VarA0.U(j13) ? 4 : 2);
                        } else {
                            i30 = i13;
                        }
                        i31 = i14 & 2048;
                        if (i31 != 0) {
                            i30 |= 48;
                            i32 = i31;
                        } else if ((i13 & 48) == 0) {
                            i32 = i31;
                            i30 |= h0VarA0.T(i10) ? 32 : 16;
                        } else {
                            i32 = i31;
                        }
                        int i47 = i30;
                        i33 = i14 & 4096;
                        if (i33 != 0) {
                            i47 |= androidx.media3.exoplayer.i5.R0;
                        } else {
                            if ((i13 & androidx.media3.exoplayer.i5.R0) == 0) {
                                z11 = z10;
                                i47 |= h0VarA0.P(z11) ? 256 : 128;
                            }
                            i34 = i14 & 8192;
                            if (i34 == 0) {
                                i35 = i47 | 3072;
                            } else {
                                int i48 = i47;
                                if ((i13 & 3072) == 0) {
                                    i35 = i48 | (h0VarA0.T(i11) ? 2048 : 1024);
                                } else {
                                    i35 = i48;
                                }
                            }
                            i36 = i14 & 16384;
                            if (i36 != 0) {
                                if ((i13 & 24576) == 0) {
                                    i35 |= h0VarA0.t0(map) ? 16384 : 8192;
                                }
                                i37 = i14 & 32768;
                                if (i37 != 0) {
                                    i35 |= n.c.f61245m;
                                } else if ((i13 & n.c.f61245m) == 0) {
                                    i35 |= h0VarA0.t0(function1) ? 131072 : 65536;
                                }
                                if ((i13 & 1572864) == 0) {
                                    if ((i14 & 65536) == 0 && h0VarA0.M(v4Var)) {
                                        i46 = 1048576;
                                    }
                                    i35 |= i46;
                                }
                                if (h0VarA0.r(((i28 & 306783379) == 306783378 && (599187 & i35) == 599186) ? false : true, i28 & 1)) {
                                    h0VarA0.u0();
                                    if ((i12 & 1) == 0 || h0VarA0.H()) {
                                        androidx.compose.ui.g0 g0Var5 = i44 != 0 ? androidx.compose.ui.g0.O : g0Var;
                                        if (i16 != 0) {
                                            androidx.compose.ui.graphics.h2.f32494b.getClass();
                                            j14 = androidx.compose.ui.graphics.h2.f32507o;
                                        }
                                        if (i18 != 0) {
                                            androidx.compose.ui.unit.a0.f37194b.getClass();
                                            j15 = androidx.compose.ui.unit.a0.f37196d;
                                        }
                                        if (i19 != 0) {
                                            q0Var2 = null;
                                        }
                                        if (i20 != 0) {
                                            v0Var2 = null;
                                        }
                                        if (i21 != 0) {
                                            yVar2 = null;
                                        }
                                        if (i22 != 0) {
                                            androidx.compose.ui.unit.a0.f37194b.getClass();
                                            j20 = androidx.compose.ui.unit.a0.f37196d;
                                        } else {
                                            j20 = j12;
                                        }
                                        androidx.compose.ui.text.style.n nVar4 = i25 != 0 ? null : nVar;
                                        androidx.compose.ui.text.style.l lVar4 = i27 == 0 ? lVar : null;
                                        if (i29 != 0) {
                                            androidx.compose.ui.unit.a0.f37194b.getClass();
                                            j21 = androidx.compose.ui.unit.a0.f37196d;
                                        } else {
                                            j21 = j13;
                                        }
                                        if (i32 != 0) {
                                            androidx.compose.ui.text.style.z.f37097b.getClass();
                                            i40 = androidx.compose.ui.text.style.z.f37098c;
                                        } else {
                                            i40 = i10;
                                        }
                                        boolean z14 = i33 == 0 ? z11 : true;
                                        int i49 = i34 != 0 ? Integer.MAX_VALUE : i11;
                                        Map mapZ = i36 != 0 ? MapsKt.z() : map;
                                        if (i37 != 0) {
                                            i41 = -3670017;
                                            Object objR0 = h0VarA0.r0();
                                            g0Var3 = g0Var5;
                                            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                                objR0 = new p50();
                                                h0VarA0.h0(objR0);
                                            }
                                            function13 = (Function1) objR0;
                                        } else {
                                            g0Var3 = g0Var5;
                                            i41 = -3670017;
                                            function13 = function1;
                                        }
                                        if ((i14 & 65536) != 0) {
                                            i35 &= i41;
                                            function14 = function13;
                                            v4Var3 = (androidx.compose.ui.text.v4) h0VarA0.f0(f26353a);
                                        } else {
                                            v4Var3 = v4Var;
                                            function14 = function13;
                                        }
                                        lVar3 = lVar4;
                                        j22 = j21;
                                        map3 = mapZ;
                                        g0Var4 = g0Var3;
                                        long j26 = j20;
                                        i42 = i49;
                                        j23 = j14;
                                        z13 = z14;
                                        i43 = i40;
                                        nVar3 = nVar4;
                                        yVar4 = yVar2;
                                        long j27 = j15;
                                        q0Var4 = q0Var2;
                                        j24 = j27;
                                        v0Var4 = v0Var2;
                                        j25 = j26;
                                    } else {
                                        h0VarA0.E();
                                        if ((i14 & 65536) != 0) {
                                            i35 &= -3670017;
                                        }
                                        long j28 = j15;
                                        q0Var4 = q0Var2;
                                        j24 = j28;
                                        g0Var4 = g0Var;
                                        nVar3 = nVar;
                                        lVar3 = lVar;
                                        j22 = j13;
                                        i43 = i10;
                                        i42 = i11;
                                        map3 = map;
                                        function14 = function1;
                                        v4Var3 = v4Var;
                                        z13 = z11;
                                        j23 = j14;
                                        v0Var4 = v0Var2;
                                        yVar4 = yVar2;
                                        j25 = j12;
                                    }
                                    h0VarA0.i0();
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.Q(224529679, i28, i35, "androidx.compose.material3.Text (Text.kt:418)");
                                    }
                                    int i50 = i28 << 3;
                                    int i51 = (i28 & androidx.media3.exoplayer.analytics.b.f50371b0) | (57344 & i50) | (458752 & i50) | (3670016 & i50) | (29360128 & i50) | (234881024 & i50) | (i50 & androidx.media3.common.z.J);
                                    int i52 = i35 << 3;
                                    int i53 = ((i28 >> 27) & 14) | n.c.f61245m | (i52 & org.objectweb.asm.w.Y1) | (i52 & 896) | (i52 & 7168) | (i52 & 57344);
                                    int i54 = i35 << 6;
                                    h0Var2 = h0VarA0;
                                    u(fVar, g0Var4, j23, null, j24, q0Var4, v0Var4, yVar4, j25, nVar3, lVar3, j22, i43, z13, i42, 1, map3, function14, v4Var3, h0Var2, i51, i53 | (3670016 & i54) | (29360128 & i54) | (i54 & 234881024), 8);
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.P();
                                    }
                                    g0Var2 = g0Var4;
                                    j16 = j23;
                                    j17 = j24;
                                    q0Var3 = q0Var4;
                                    v0Var3 = v0Var4;
                                    yVar3 = yVar4;
                                    j18 = j25;
                                    nVar2 = nVar3;
                                    lVar2 = lVar3;
                                    j19 = j22;
                                    i38 = i43;
                                    z12 = z13;
                                    i39 = i42;
                                    map2 = map3;
                                    function12 = function14;
                                    v4Var2 = v4Var3;
                                } else {
                                    h0Var2 = h0VarA0;
                                    h0Var2.E();
                                    g0Var2 = g0Var;
                                    lVar2 = lVar;
                                    i38 = i10;
                                    i39 = i11;
                                    map2 = map;
                                    function12 = function1;
                                    v4Var2 = v4Var;
                                    z12 = z11;
                                    j16 = j14;
                                    q0Var3 = q0Var2;
                                    j17 = j15;
                                    v0Var3 = v0Var2;
                                    yVar3 = yVar2;
                                    j18 = j12;
                                    nVar2 = nVar;
                                    j19 = j13;
                                }
                                o7VarC0 = h0Var2.c0();
                                if (o7VarC0 != null) {
                                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.e50
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return q50.C(fVar, g0Var2, j16, j17, q0Var3, v0Var3, yVar3, j18, nVar2, lVar2, j19, i38, z12, i39, map2, function12, v4Var2, i12, i13, i14, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            i35 |= 24576;
                            i37 = i14 & 32768;
                            if (i37 != 0) {
                            }
                            if ((i13 & 1572864) == 0) {
                            }
                            if (h0VarA0.r(((i28 & 306783379) == 306783378 && (599187 & i35) == 599186) ? false : true, i28 & 1)) {
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 != null) {
                            }
                        }
                        z11 = z10;
                        i34 = i14 & 8192;
                        if (i34 == 0) {
                        }
                        i36 = i14 & 16384;
                        if (i36 != 0) {
                        }
                        i37 = i14 & 32768;
                        if (i37 != 0) {
                        }
                        if ((i13 & 1572864) == 0) {
                        }
                        if (h0VarA0.r(((i28 & 306783379) == 306783378 && (599187 & i35) == 599186) ? false : true, i28 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                        }
                    }
                    i25 = i24;
                    i26 = i14 & 512;
                    if (i26 != 0) {
                    }
                    i28 = i23;
                    i29 = i14 & 1024;
                    if (i29 != 0) {
                    }
                    i31 = i14 & 2048;
                    if (i31 != 0) {
                    }
                    int i472 = i30;
                    i33 = i14 & 4096;
                    if (i33 != 0) {
                    }
                    z11 = z10;
                    i34 = i14 & 8192;
                    if (i34 == 0) {
                    }
                    i36 = i14 & 16384;
                    if (i36 != 0) {
                    }
                    i37 = i14 & 32768;
                    if (i37 != 0) {
                    }
                    if ((i13 & 1572864) == 0) {
                    }
                    if (h0VarA0.r(((i28 & 306783379) == 306783378 && (599187 & i35) == 599186) ? false : true, i28 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                i23 = i17;
                i24 = i14 & 256;
                if (i24 == 0) {
                }
                i25 = i24;
                i26 = i14 & 512;
                if (i26 != 0) {
                }
                i28 = i23;
                i29 = i14 & 1024;
                if (i29 != 0) {
                }
                i31 = i14 & 2048;
                if (i31 != 0) {
                }
                int i4722 = i30;
                i33 = i14 & 4096;
                if (i33 != 0) {
                }
                z11 = z10;
                i34 = i14 & 8192;
                if (i34 == 0) {
                }
                i36 = i14 & 16384;
                if (i36 != 0) {
                }
                i37 = i14 & 32768;
                if (i37 != 0) {
                }
                if ((i13 & 1572864) == 0) {
                }
                if (h0VarA0.r(((i28 & 306783379) == 306783378 && (599187 & i35) == 599186) ? false : true, i28 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            q0Var2 = q0Var;
            i20 = i14 & 32;
            if (i20 != 0) {
            }
            i21 = i14 & 64;
            int i462 = 524288;
            if (i21 != 0) {
            }
            i22 = i14 & 128;
            if (i22 != 0) {
            }
            i23 = i17;
            i24 = i14 & 256;
            if (i24 == 0) {
            }
            i25 = i24;
            i26 = i14 & 512;
            if (i26 != 0) {
            }
            i28 = i23;
            i29 = i14 & 1024;
            if (i29 != 0) {
            }
            i31 = i14 & 2048;
            if (i31 != 0) {
            }
            int i47222 = i30;
            i33 = i14 & 4096;
            if (i33 != 0) {
            }
            z11 = z10;
            i34 = i14 & 8192;
            if (i34 == 0) {
            }
            i36 = i14 & 16384;
            if (i36 != 0) {
            }
            i37 = i14 & 32768;
            if (i37 != 0) {
            }
            if ((i13 & 1572864) == 0) {
            }
            if (h0VarA0.r(((i28 & 306783379) == 306783378 && (599187 & i35) == 599186) ? false : true, i28 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        i16 = i14 & 4;
        if (i16 == 0) {
        }
        i18 = i14 & 8;
        if (i18 == 0) {
        }
        i19 = i14 & 16;
        if (i19 == 0) {
        }
        q0Var2 = q0Var;
        i20 = i14 & 32;
        if (i20 != 0) {
        }
        i21 = i14 & 64;
        int i4622 = 524288;
        if (i21 != 0) {
        }
        i22 = i14 & 128;
        if (i22 != 0) {
        }
        i23 = i17;
        i24 = i14 & 256;
        if (i24 == 0) {
        }
        i25 = i24;
        i26 = i14 & 512;
        if (i26 != 0) {
        }
        i28 = i23;
        i29 = i14 & 1024;
        if (i29 != 0) {
        }
        i31 = i14 & 2048;
        if (i31 != 0) {
        }
        int i472222 = i30;
        i33 = i14 & 4096;
        if (i33 != 0) {
        }
        z11 = z10;
        i34 = i14 & 8192;
        if (i34 == 0) {
        }
        i36 = i14 & 16384;
        if (i36 != 0) {
        }
        i37 = i14 & 32768;
        if (i37 != 0) {
        }
        if ((i13 & 1572864) == 0) {
        }
        if (h0VarA0.r(((i28 & 306783379) == 306783378 && (599187 & i35) == 599186) ? false : true, i28 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:260:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x011c  */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility. Use version with autoSize instead")
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void r(final String str, androidx.compose.ui.g0 g0Var, long j10, long j11, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.y yVar, long j12, androidx.compose.ui.text.style.n nVar, androidx.compose.ui.text.style.l lVar, long j13, int i10, boolean z10, int i11, int i12, Function1 function1, androidx.compose.ui.text.v4 v4Var, androidx.compose.runtime.h0 h0Var, final int i13, final int i14, final int i15) {
        int i16;
        int i17;
        long j14;
        int i18;
        int i19;
        long j15;
        int i20;
        androidx.compose.ui.text.font.q0 q0Var2;
        int i21;
        androidx.compose.ui.text.font.v0 v0Var2;
        int i22;
        androidx.compose.ui.text.font.y yVar2;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        boolean z11;
        int i35;
        int i36;
        int i37;
        int i38;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var2;
        final androidx.compose.ui.text.style.l lVar2;
        final int i39;
        final int i40;
        final int i41;
        final Function1 function12;
        final androidx.compose.ui.text.v4 v4Var2;
        final boolean z12;
        final long j16;
        final androidx.compose.ui.text.font.q0 q0Var3;
        final long j17;
        final androidx.compose.ui.text.font.v0 v0Var3;
        final androidx.compose.ui.text.font.y yVar3;
        final long j18;
        final androidx.compose.ui.text.style.n nVar2;
        final long j19;
        androidx.compose.runtime.o7 o7VarC0;
        long j20;
        long j21;
        int i42;
        androidx.compose.ui.g0 g0Var3;
        long j22;
        Function1 function13;
        int i43;
        int i44;
        androidx.compose.ui.text.v4 v4Var3;
        boolean z13;
        long j23;
        int i45;
        androidx.compose.ui.text.style.l lVar3;
        androidx.compose.ui.text.style.n nVar3;
        androidx.compose.ui.text.font.y yVar4;
        androidx.compose.ui.text.font.q0 q0Var4;
        long j24;
        androidx.compose.ui.text.font.v0 v0Var4;
        long j25;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-2055108902);
        if ((i15 & 1) != 0) {
            i16 = i13 | 6;
        } else if ((i13 & 6) == 0) {
            i16 = (h0VarA0.M(str) ? 4 : 2) | i13;
        } else {
            i16 = i13;
        }
        int i46 = i15 & 2;
        if (i46 != 0) {
            i16 |= 48;
        } else {
            if ((i13 & 48) == 0) {
                i16 |= h0VarA0.M(g0Var) ? 32 : 16;
            }
            i17 = i15 & 4;
            if (i17 == 0) {
                i18 = i16 | androidx.media3.exoplayer.i5.R0;
                j14 = j10;
            } else {
                int i47 = i16;
                j14 = j10;
                if ((i13 & androidx.media3.exoplayer.i5.R0) == 0) {
                    i47 |= h0VarA0.U(j14) ? 256 : 128;
                }
                i18 = i47;
            }
            i19 = i15 & 8;
            if (i19 == 0) {
                i18 |= 3072;
                j15 = j11;
            } else {
                j15 = j11;
                if ((i13 & 3072) == 0) {
                    i18 |= h0VarA0.U(j15) ? 2048 : 1024;
                }
            }
            i20 = i15 & 16;
            if (i20 == 0) {
                i18 |= 24576;
            } else {
                if ((i13 & 24576) == 0) {
                    q0Var2 = q0Var;
                    i18 |= h0VarA0.M(q0Var2) ? 16384 : 8192;
                }
                i21 = i15 & 32;
                if (i21 != 0) {
                    i18 |= n.c.f61245m;
                    v0Var2 = v0Var;
                } else {
                    v0Var2 = v0Var;
                    if ((i13 & n.c.f61245m) == 0) {
                        i18 |= h0VarA0.M(v0Var2) ? 131072 : 65536;
                    }
                }
                i22 = i15 & 64;
                int i48 = 524288;
                if (i22 != 0) {
                    i18 |= 1572864;
                    yVar2 = yVar;
                } else {
                    yVar2 = yVar;
                    if ((i13 & 1572864) == 0) {
                        i18 |= h0VarA0.M(yVar2) ? 1048576 : 524288;
                    }
                }
                i23 = i15 & 128;
                if (i23 != 0) {
                    i18 |= 12582912;
                } else {
                    if ((i13 & 12582912) == 0) {
                        i24 = i18 | (h0VarA0.U(j12) ? 8388608 : 4194304);
                    }
                    i25 = i15 & 256;
                    if (i25 == 0) {
                        i24 |= 100663296;
                    } else {
                        if ((i13 & 100663296) == 0) {
                            i26 = i25;
                            i24 |= h0VarA0.M(nVar) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        i27 = i15 & 512;
                        if (i27 != 0) {
                            i24 |= 805306368;
                            i28 = i27;
                        } else if ((i13 & 805306368) == 0) {
                            i28 = i27;
                            i24 |= h0VarA0.M(lVar) ? 536870912 : 268435456;
                        } else {
                            i28 = i27;
                        }
                        i29 = i24;
                        i30 = i15 & 1024;
                        if (i30 != 0) {
                            i31 = i14 | 6;
                        } else if ((i14 & 6) == 0) {
                            i31 = i14 | (h0VarA0.U(j13) ? 4 : 2);
                        } else {
                            i31 = i14;
                        }
                        i32 = i15 & 2048;
                        if (i32 != 0) {
                            i31 |= 48;
                            i33 = i32;
                        } else if ((i14 & 48) == 0) {
                            i33 = i32;
                            i31 |= h0VarA0.T(i10) ? 32 : 16;
                        } else {
                            i33 = i32;
                        }
                        int i49 = i31;
                        i34 = i15 & 4096;
                        if (i34 != 0) {
                            i49 |= androidx.media3.exoplayer.i5.R0;
                        } else {
                            if ((i14 & androidx.media3.exoplayer.i5.R0) == 0) {
                                z11 = z10;
                                i49 |= h0VarA0.P(z11) ? 256 : 128;
                            }
                            i35 = i15 & 8192;
                            if (i35 == 0) {
                                i36 = i49 | 3072;
                            } else {
                                int i50 = i49;
                                if ((i14 & 3072) == 0) {
                                    i36 = i50 | (h0VarA0.T(i11) ? 2048 : 1024);
                                } else {
                                    i36 = i50;
                                }
                            }
                            i37 = i15 & 16384;
                            if (i37 != 0) {
                                if ((i14 & 24576) == 0) {
                                    i36 |= h0VarA0.T(i12) ? 16384 : 8192;
                                }
                                i38 = i15 & 32768;
                                if (i38 != 0) {
                                    i36 |= n.c.f61245m;
                                } else if ((i14 & n.c.f61245m) == 0) {
                                    i36 |= h0VarA0.t0(function1) ? 131072 : 65536;
                                }
                                if ((i14 & 1572864) == 0) {
                                    if ((i15 & 65536) == 0 && h0VarA0.M(v4Var)) {
                                        i48 = 1048576;
                                    }
                                    i36 |= i48;
                                }
                                if (h0VarA0.r(((i29 & 306783379) == 306783378 && (599187 & i36) == 599186) ? false : true, i29 & 1)) {
                                    h0VarA0.u0();
                                    if ((i13 & 1) == 0 || h0VarA0.H()) {
                                        androidx.compose.ui.g0 g0Var4 = i46 != 0 ? androidx.compose.ui.g0.O : g0Var;
                                        if (i17 != 0) {
                                            androidx.compose.ui.graphics.h2.f32494b.getClass();
                                            j14 = androidx.compose.ui.graphics.h2.f32507o;
                                        }
                                        if (i19 != 0) {
                                            androidx.compose.ui.unit.a0.f37194b.getClass();
                                            j15 = androidx.compose.ui.unit.a0.f37196d;
                                        }
                                        if (i20 != 0) {
                                            q0Var2 = null;
                                        }
                                        if (i21 != 0) {
                                            v0Var2 = null;
                                        }
                                        if (i22 != 0) {
                                            yVar2 = null;
                                        }
                                        if (i23 != 0) {
                                            androidx.compose.ui.unit.a0.f37194b.getClass();
                                            j20 = androidx.compose.ui.unit.a0.f37196d;
                                        } else {
                                            j20 = j12;
                                        }
                                        androidx.compose.ui.text.style.n nVar4 = i26 != 0 ? null : nVar;
                                        androidx.compose.ui.text.style.l lVar4 = i28 != 0 ? null : lVar;
                                        if (i30 != 0) {
                                            androidx.compose.ui.unit.a0.f37194b.getClass();
                                            j21 = androidx.compose.ui.unit.a0.f37196d;
                                        } else {
                                            j21 = j13;
                                        }
                                        if (i33 != 0) {
                                            androidx.compose.ui.text.style.z.f37097b.getClass();
                                            i42 = androidx.compose.ui.text.style.z.f37098c;
                                        } else {
                                            i42 = i10;
                                        }
                                        if (i34 != 0) {
                                            z11 = true;
                                        }
                                        int i51 = i35 != 0 ? Integer.MAX_VALUE : i11;
                                        int i52 = i37 == 0 ? i12 : 1;
                                        Function1 function14 = i38 == 0 ? function1 : null;
                                        if ((i15 & 65536) != 0) {
                                            i36 &= -3670017;
                                            j22 = j21;
                                            function13 = function14;
                                            i43 = i52;
                                            i44 = i42;
                                            v4Var3 = (androidx.compose.ui.text.v4) h0VarA0.f0(f26353a);
                                            g0Var3 = g0Var4;
                                        } else {
                                            g0Var3 = g0Var4;
                                            j22 = j21;
                                            function13 = function14;
                                            i43 = i52;
                                            i44 = i42;
                                            v4Var3 = v4Var;
                                        }
                                        long j26 = j20;
                                        z13 = z11;
                                        j23 = j14;
                                        i45 = i51;
                                        lVar3 = lVar4;
                                        nVar3 = nVar4;
                                        yVar4 = yVar2;
                                        long j27 = j15;
                                        q0Var4 = q0Var2;
                                        j24 = j27;
                                        v0Var4 = v0Var2;
                                        j25 = j26;
                                    } else {
                                        h0VarA0.E();
                                        if ((i15 & 65536) != 0) {
                                            i36 &= -3670017;
                                        }
                                        long j28 = j15;
                                        q0Var4 = q0Var2;
                                        j24 = j28;
                                        g0Var3 = g0Var;
                                        nVar3 = nVar;
                                        lVar3 = lVar;
                                        j22 = j13;
                                        i44 = i10;
                                        i45 = i11;
                                        i43 = i12;
                                        function13 = function1;
                                        v4Var3 = v4Var;
                                        z13 = z11;
                                        j23 = j14;
                                        v0Var4 = v0Var2;
                                        yVar4 = yVar2;
                                        j25 = j12;
                                    }
                                    h0VarA0.i0();
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.Q(-2055108902, i29, i36, "androidx.compose.material3.Text (Text.kt:283)");
                                    }
                                    int i53 = i29 << 3;
                                    int i54 = i36 << 3;
                                    h0Var2 = h0VarA0;
                                    t(str, g0Var3, j23, null, j24, q0Var4, v0Var4, yVar4, j25, nVar3, lVar3, j22, i44, z13, i45, i43, function13, v4Var3, h0Var2, (i29 & 14) | 3072 | (i29 & org.objectweb.asm.w.Y1) | (i29 & 896) | (57344 & i53) | (458752 & i53) | (3670016 & i53) | (29360128 & i53) | (234881024 & i53) | (i53 & androidx.media3.common.z.J), ((i29 >> 27) & 14) | (i54 & org.objectweb.asm.w.Y1) | (i54 & 896) | (i54 & 7168) | (57344 & i54) | (458752 & i54) | (3670016 & i54) | (i54 & 29360128), 0);
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.P();
                                    }
                                    g0Var2 = g0Var3;
                                    j16 = j23;
                                    j17 = j24;
                                    q0Var3 = q0Var4;
                                    v0Var3 = v0Var4;
                                    yVar3 = yVar4;
                                    j18 = j25;
                                    nVar2 = nVar3;
                                    lVar2 = lVar3;
                                    j19 = j22;
                                    i39 = i44;
                                    z12 = z13;
                                    i40 = i45;
                                    i41 = i43;
                                    function12 = function13;
                                    v4Var2 = v4Var3;
                                } else {
                                    h0Var2 = h0VarA0;
                                    h0Var2.E();
                                    g0Var2 = g0Var;
                                    lVar2 = lVar;
                                    i39 = i10;
                                    i40 = i11;
                                    i41 = i12;
                                    function12 = function1;
                                    v4Var2 = v4Var;
                                    z12 = z11;
                                    j16 = j14;
                                    q0Var3 = q0Var2;
                                    j17 = j15;
                                    v0Var3 = v0Var2;
                                    yVar3 = yVar2;
                                    j18 = j12;
                                    nVar2 = nVar;
                                    j19 = j13;
                                }
                                o7VarC0 = h0Var2.c0();
                                if (o7VarC0 != null) {
                                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.f50
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return q50.D(str, g0Var2, j16, j17, q0Var3, v0Var3, yVar3, j18, nVar2, lVar2, j19, i39, z12, i40, i41, function12, v4Var2, i13, i14, i15, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            i36 |= 24576;
                            i38 = i15 & 32768;
                            if (i38 != 0) {
                            }
                            if ((i14 & 1572864) == 0) {
                            }
                            if (h0VarA0.r(((i29 & 306783379) == 306783378 && (599187 & i36) == 599186) ? false : true, i29 & 1)) {
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 != null) {
                            }
                        }
                        z11 = z10;
                        i35 = i15 & 8192;
                        if (i35 == 0) {
                        }
                        i37 = i15 & 16384;
                        if (i37 != 0) {
                        }
                        i38 = i15 & 32768;
                        if (i38 != 0) {
                        }
                        if ((i14 & 1572864) == 0) {
                        }
                        if (h0VarA0.r(((i29 & 306783379) == 306783378 && (599187 & i36) == 599186) ? false : true, i29 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                        }
                    }
                    i26 = i25;
                    i27 = i15 & 512;
                    if (i27 != 0) {
                    }
                    i29 = i24;
                    i30 = i15 & 1024;
                    if (i30 != 0) {
                    }
                    i32 = i15 & 2048;
                    if (i32 != 0) {
                    }
                    int i492 = i31;
                    i34 = i15 & 4096;
                    if (i34 != 0) {
                    }
                    z11 = z10;
                    i35 = i15 & 8192;
                    if (i35 == 0) {
                    }
                    i37 = i15 & 16384;
                    if (i37 != 0) {
                    }
                    i38 = i15 & 32768;
                    if (i38 != 0) {
                    }
                    if ((i14 & 1572864) == 0) {
                    }
                    if (h0VarA0.r(((i29 & 306783379) == 306783378 && (599187 & i36) == 599186) ? false : true, i29 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                i24 = i18;
                i25 = i15 & 256;
                if (i25 == 0) {
                }
                i26 = i25;
                i27 = i15 & 512;
                if (i27 != 0) {
                }
                i29 = i24;
                i30 = i15 & 1024;
                if (i30 != 0) {
                }
                i32 = i15 & 2048;
                if (i32 != 0) {
                }
                int i4922 = i31;
                i34 = i15 & 4096;
                if (i34 != 0) {
                }
                z11 = z10;
                i35 = i15 & 8192;
                if (i35 == 0) {
                }
                i37 = i15 & 16384;
                if (i37 != 0) {
                }
                i38 = i15 & 32768;
                if (i38 != 0) {
                }
                if ((i14 & 1572864) == 0) {
                }
                if (h0VarA0.r(((i29 & 306783379) == 306783378 && (599187 & i36) == 599186) ? false : true, i29 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            q0Var2 = q0Var;
            i21 = i15 & 32;
            if (i21 != 0) {
            }
            i22 = i15 & 64;
            int i482 = 524288;
            if (i22 != 0) {
            }
            i23 = i15 & 128;
            if (i23 != 0) {
            }
            i24 = i18;
            i25 = i15 & 256;
            if (i25 == 0) {
            }
            i26 = i25;
            i27 = i15 & 512;
            if (i27 != 0) {
            }
            i29 = i24;
            i30 = i15 & 1024;
            if (i30 != 0) {
            }
            i32 = i15 & 2048;
            if (i32 != 0) {
            }
            int i49222 = i31;
            i34 = i15 & 4096;
            if (i34 != 0) {
            }
            z11 = z10;
            i35 = i15 & 8192;
            if (i35 == 0) {
            }
            i37 = i15 & 16384;
            if (i37 != 0) {
            }
            i38 = i15 & 32768;
            if (i38 != 0) {
            }
            if ((i14 & 1572864) == 0) {
            }
            if (h0VarA0.r(((i29 & 306783379) == 306783378 && (599187 & i36) == 599186) ? false : true, i29 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        i17 = i15 & 4;
        if (i17 == 0) {
        }
        i19 = i15 & 8;
        if (i19 == 0) {
        }
        i20 = i15 & 16;
        if (i20 == 0) {
        }
        q0Var2 = q0Var;
        i21 = i15 & 32;
        if (i21 != 0) {
        }
        i22 = i15 & 64;
        int i4822 = 524288;
        if (i22 != 0) {
        }
        i23 = i15 & 128;
        if (i23 != 0) {
        }
        i24 = i18;
        i25 = i15 & 256;
        if (i25 == 0) {
        }
        i26 = i25;
        i27 = i15 & 512;
        if (i27 != 0) {
        }
        i29 = i24;
        i30 = i15 & 1024;
        if (i30 != 0) {
        }
        i32 = i15 & 2048;
        if (i32 != 0) {
        }
        int i492222 = i31;
        i34 = i15 & 4096;
        if (i34 != 0) {
        }
        z11 = z10;
        i35 = i15 & 8192;
        if (i35 == 0) {
        }
        i37 = i15 & 16384;
        if (i37 != 0) {
        }
        i38 = i15 & 32768;
        if (i38 != 0) {
        }
        if ((i14 & 1572864) == 0) {
        }
        if (h0VarA0.r(((i29 & 306783379) == 306783378 && (599187 & i36) == 599186) ? false : true, i29 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0414  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:276:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0120  */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility. Use version with autoSize instead")
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void s(final androidx.compose.ui.text.f fVar, androidx.compose.ui.g0 g0Var, long j10, long j11, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.y yVar, long j12, androidx.compose.ui.text.style.n nVar, androidx.compose.ui.text.style.l lVar, long j13, int i10, boolean z10, int i11, int i12, Map map, Function1 function1, androidx.compose.ui.text.v4 v4Var, androidx.compose.runtime.h0 h0Var, final int i13, final int i14, final int i15) {
        int i16;
        int i17;
        long j14;
        int i18;
        int i19;
        long j15;
        int i20;
        androidx.compose.ui.text.font.q0 q0Var2;
        int i21;
        androidx.compose.ui.text.font.v0 v0Var2;
        int i22;
        androidx.compose.ui.text.font.y yVar2;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        boolean z11;
        int i35;
        int i36;
        int i37;
        int i38;
        int i39;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var2;
        final androidx.compose.ui.text.style.l lVar2;
        final int i40;
        final int i41;
        final int i42;
        final Map map2;
        final Function1 function12;
        final androidx.compose.ui.text.v4 v4Var2;
        final boolean z12;
        final long j16;
        final androidx.compose.ui.text.font.q0 q0Var3;
        final long j17;
        final androidx.compose.ui.text.font.v0 v0Var3;
        final androidx.compose.ui.text.font.y yVar3;
        final long j18;
        final androidx.compose.ui.text.style.n nVar2;
        final long j19;
        androidx.compose.runtime.o7 o7VarC0;
        long j20;
        long j21;
        int i43;
        androidx.compose.ui.text.style.l lVar3;
        Function1 function13;
        androidx.compose.ui.text.style.l lVar4;
        boolean z13;
        long j22;
        int i44;
        androidx.compose.ui.text.font.y yVar4;
        long j23;
        androidx.compose.ui.text.v4 v4Var3;
        Function1 function14;
        androidx.compose.ui.g0 g0Var3;
        Map map3;
        int i45;
        int i46;
        androidx.compose.ui.text.style.n nVar3;
        androidx.compose.ui.text.font.q0 q0Var4;
        long j24;
        androidx.compose.ui.text.font.v0 v0Var4;
        long j25;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(2027001676);
        if ((i15 & 1) != 0) {
            i16 = i13 | 6;
        } else if ((i13 & 6) == 0) {
            i16 = (h0VarA0.M(fVar) ? 4 : 2) | i13;
        } else {
            i16 = i13;
        }
        int i47 = i15 & 2;
        if (i47 != 0) {
            i16 |= 48;
        } else {
            if ((i13 & 48) == 0) {
                i16 |= h0VarA0.M(g0Var) ? 32 : 16;
            }
            i17 = i15 & 4;
            if (i17 == 0) {
                i18 = i16 | androidx.media3.exoplayer.i5.R0;
                j14 = j10;
            } else {
                int i48 = i16;
                j14 = j10;
                if ((i13 & androidx.media3.exoplayer.i5.R0) == 0) {
                    i48 |= h0VarA0.U(j14) ? 256 : 128;
                }
                i18 = i48;
            }
            i19 = i15 & 8;
            if (i19 == 0) {
                i18 |= 3072;
                j15 = j11;
            } else {
                j15 = j11;
                if ((i13 & 3072) == 0) {
                    i18 |= h0VarA0.U(j15) ? 2048 : 1024;
                }
            }
            i20 = i15 & 16;
            if (i20 == 0) {
                i18 |= 24576;
            } else {
                if ((i13 & 24576) == 0) {
                    q0Var2 = q0Var;
                    i18 |= h0VarA0.M(q0Var2) ? 16384 : 8192;
                }
                i21 = i15 & 32;
                if (i21 != 0) {
                    i18 |= n.c.f61245m;
                    v0Var2 = v0Var;
                } else {
                    v0Var2 = v0Var;
                    if ((i13 & n.c.f61245m) == 0) {
                        i18 |= h0VarA0.M(v0Var2) ? 131072 : 65536;
                    }
                }
                i22 = i15 & 64;
                if (i22 != 0) {
                    i18 |= 1572864;
                    yVar2 = yVar;
                } else {
                    yVar2 = yVar;
                    if ((i13 & 1572864) == 0) {
                        i18 |= h0VarA0.M(yVar2) ? 1048576 : 524288;
                    }
                }
                i23 = i15 & 128;
                int i49 = 4194304;
                if (i23 != 0) {
                    i18 |= 12582912;
                } else {
                    if ((i13 & 12582912) == 0) {
                        i24 = i18 | (h0VarA0.U(j12) ? 8388608 : 4194304);
                    }
                    i25 = i15 & 256;
                    if (i25 == 0) {
                        i24 |= 100663296;
                    } else {
                        if ((i13 & 100663296) == 0) {
                            i26 = i25;
                            i24 |= h0VarA0.M(nVar) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        i27 = i15 & 512;
                        if (i27 != 0) {
                            i24 |= 805306368;
                            i28 = i27;
                        } else if ((i13 & 805306368) == 0) {
                            i28 = i27;
                            i24 |= h0VarA0.M(lVar) ? 536870912 : 268435456;
                        } else {
                            i28 = i27;
                        }
                        i29 = i24;
                        i30 = i15 & 1024;
                        if (i30 != 0) {
                            i31 = i14 | 6;
                        } else if ((i14 & 6) == 0) {
                            i31 = i14 | (h0VarA0.U(j13) ? 4 : 2);
                        } else {
                            i31 = i14;
                        }
                        i32 = i15 & 2048;
                        if (i32 != 0) {
                            i31 |= 48;
                            i33 = i32;
                        } else if ((i14 & 48) == 0) {
                            i33 = i32;
                            i31 |= h0VarA0.T(i10) ? 32 : 16;
                        } else {
                            i33 = i32;
                        }
                        int i50 = i31;
                        i34 = i15 & 4096;
                        if (i34 != 0) {
                            i50 |= androidx.media3.exoplayer.i5.R0;
                        } else {
                            if ((i14 & androidx.media3.exoplayer.i5.R0) == 0) {
                                z11 = z10;
                                i50 |= h0VarA0.P(z11) ? 256 : 128;
                            }
                            i35 = i15 & 8192;
                            if (i35 == 0) {
                                i36 = i50 | 3072;
                            } else {
                                int i51 = i50;
                                if ((i14 & 3072) == 0) {
                                    i36 = i51 | (h0VarA0.T(i11) ? 2048 : 1024);
                                } else {
                                    i36 = i51;
                                }
                            }
                            i37 = i15 & 16384;
                            if (i37 != 0) {
                                if ((i14 & 24576) == 0) {
                                    i36 |= h0VarA0.T(i12) ? 16384 : 8192;
                                }
                                i38 = i15 & 32768;
                                if (i38 != 0) {
                                    i36 |= n.c.f61245m;
                                } else if ((i14 & n.c.f61245m) == 0) {
                                    i36 |= h0VarA0.t0(map) ? 131072 : 65536;
                                }
                                i39 = i15 & 65536;
                                if (i39 != 0) {
                                    i36 |= 1572864;
                                } else if ((i14 & 1572864) == 0) {
                                    i36 |= h0VarA0.t0(function1) ? 1048576 : 524288;
                                }
                                if ((i14 & 12582912) == 0) {
                                    if ((i15 & 131072) == 0 && h0VarA0.M(v4Var)) {
                                        i49 = 8388608;
                                    }
                                    i36 |= i49;
                                }
                                if (h0VarA0.r(((i29 & 306783379) == 306783378 && (4793491 & i36) == 4793490) ? false : true, i29 & 1)) {
                                    h0VarA0.u0();
                                    if ((i13 & 1) == 0 || h0VarA0.H()) {
                                        androidx.compose.ui.g0 g0Var4 = i47 != 0 ? androidx.compose.ui.g0.O : g0Var;
                                        if (i17 != 0) {
                                            androidx.compose.ui.graphics.h2.f32494b.getClass();
                                            j14 = androidx.compose.ui.graphics.h2.f32507o;
                                        }
                                        if (i19 != 0) {
                                            androidx.compose.ui.unit.a0.f37194b.getClass();
                                            j15 = androidx.compose.ui.unit.a0.f37196d;
                                        }
                                        if (i20 != 0) {
                                            q0Var2 = null;
                                        }
                                        if (i21 != 0) {
                                            v0Var2 = null;
                                        }
                                        if (i22 != 0) {
                                            yVar2 = null;
                                        }
                                        if (i23 != 0) {
                                            androidx.compose.ui.unit.a0.f37194b.getClass();
                                            j20 = androidx.compose.ui.unit.a0.f37196d;
                                        } else {
                                            j20 = j12;
                                        }
                                        androidx.compose.ui.text.style.n nVar4 = i26 != 0 ? null : nVar;
                                        androidx.compose.ui.text.style.l lVar5 = i28 == 0 ? lVar : null;
                                        if (i30 != 0) {
                                            androidx.compose.ui.unit.a0.f37194b.getClass();
                                            j21 = androidx.compose.ui.unit.a0.f37196d;
                                        } else {
                                            j21 = j13;
                                        }
                                        if (i33 != 0) {
                                            androidx.compose.ui.text.style.z.f37097b.getClass();
                                            i43 = androidx.compose.ui.text.style.z.f37098c;
                                        } else {
                                            i43 = i10;
                                        }
                                        if (i34 != 0) {
                                            z11 = true;
                                        }
                                        int i52 = i35 != 0 ? Integer.MAX_VALUE : i11;
                                        int i53 = i37 == 0 ? i12 : 1;
                                        Map mapZ = i38 != 0 ? MapsKt.z() : map;
                                        androidx.compose.ui.g0 g0Var5 = g0Var4;
                                        if (i39 != 0) {
                                            Object objR0 = h0VarA0.r0();
                                            lVar3 = lVar5;
                                            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                                objR0 = new l50();
                                                h0VarA0.h0(objR0);
                                            }
                                            function13 = (Function1) objR0;
                                        } else {
                                            lVar3 = lVar5;
                                            function13 = function1;
                                        }
                                        if ((i15 & 131072) != 0) {
                                            i36 &= -29360129;
                                            lVar4 = lVar3;
                                            z13 = z11;
                                            j22 = j14;
                                            i44 = i43;
                                            yVar4 = yVar2;
                                            j23 = j21;
                                            function14 = function13;
                                            v4Var3 = (androidx.compose.ui.text.v4) h0VarA0.f0(f26353a);
                                        } else {
                                            lVar4 = lVar3;
                                            z13 = z11;
                                            j22 = j14;
                                            i44 = i43;
                                            yVar4 = yVar2;
                                            j23 = j21;
                                            v4Var3 = v4Var;
                                            function14 = function13;
                                        }
                                        Map map4 = mapZ;
                                        g0Var3 = g0Var5;
                                        long j26 = j20;
                                        map3 = map4;
                                        i45 = i53;
                                        i46 = i52;
                                        nVar3 = nVar4;
                                        long j27 = j15;
                                        q0Var4 = q0Var2;
                                        j24 = j27;
                                        v0Var4 = v0Var2;
                                        j25 = j26;
                                    } else {
                                        h0VarA0.E();
                                        if ((i15 & 131072) != 0) {
                                            i36 &= -29360129;
                                        }
                                        long j28 = j15;
                                        q0Var4 = q0Var2;
                                        j24 = j28;
                                        g0Var3 = g0Var;
                                        nVar3 = nVar;
                                        lVar4 = lVar;
                                        j23 = j13;
                                        i44 = i10;
                                        i46 = i11;
                                        i45 = i12;
                                        map3 = map;
                                        function14 = function1;
                                        v4Var3 = v4Var;
                                        z13 = z11;
                                        j22 = j14;
                                        v0Var4 = v0Var2;
                                        yVar4 = yVar2;
                                        j25 = j12;
                                    }
                                    h0VarA0.i0();
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.Q(2027001676, i29, i36, "androidx.compose.material3.Text (Text.kt:329)");
                                    }
                                    int i54 = i29 << 3;
                                    int i55 = i36 << 3;
                                    h0Var2 = h0VarA0;
                                    u(fVar, g0Var3, j22, null, j24, q0Var4, v0Var4, yVar4, j25, nVar3, lVar4, j23, i44, z13, i46, i45, map3, function14, v4Var3, h0Var2, (i29 & 14) | 3072 | (i29 & org.objectweb.asm.w.Y1) | (i29 & 896) | (57344 & i54) | (458752 & i54) | (3670016 & i54) | (29360128 & i54) | (234881024 & i54) | (i54 & androidx.media3.common.z.J), ((i29 >> 27) & 14) | (i55 & org.objectweb.asm.w.Y1) | (i55 & 896) | (i55 & 7168) | (57344 & i55) | (458752 & i55) | (3670016 & i55) | (29360128 & i55) | (i55 & 234881024), 0);
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.P();
                                    }
                                    g0Var2 = g0Var3;
                                    j16 = j22;
                                    j17 = j24;
                                    q0Var3 = q0Var4;
                                    v0Var3 = v0Var4;
                                    yVar3 = yVar4;
                                    j18 = j25;
                                    nVar2 = nVar3;
                                    lVar2 = lVar4;
                                    j19 = j23;
                                    i40 = i44;
                                    z12 = z13;
                                    i41 = i46;
                                    i42 = i45;
                                    map2 = map3;
                                    function12 = function14;
                                    v4Var2 = v4Var3;
                                } else {
                                    h0Var2 = h0VarA0;
                                    h0Var2.E();
                                    g0Var2 = g0Var;
                                    lVar2 = lVar;
                                    i40 = i10;
                                    i41 = i11;
                                    i42 = i12;
                                    map2 = map;
                                    function12 = function1;
                                    v4Var2 = v4Var;
                                    z12 = z11;
                                    j16 = j14;
                                    q0Var3 = q0Var2;
                                    j17 = j15;
                                    v0Var3 = v0Var2;
                                    yVar3 = yVar2;
                                    j18 = j12;
                                    nVar2 = nVar;
                                    j19 = j13;
                                }
                                o7VarC0 = h0Var2.c0();
                                if (o7VarC0 != null) {
                                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.m50
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return q50.x(fVar, g0Var2, j16, j17, q0Var3, v0Var3, yVar3, j18, nVar2, lVar2, j19, i40, z12, i41, i42, map2, function12, v4Var2, i13, i14, i15, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            i36 |= 24576;
                            i38 = i15 & 32768;
                            if (i38 != 0) {
                            }
                            i39 = i15 & 65536;
                            if (i39 != 0) {
                            }
                            if ((i14 & 12582912) == 0) {
                            }
                            if (h0VarA0.r(((i29 & 306783379) == 306783378 && (4793491 & i36) == 4793490) ? false : true, i29 & 1)) {
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 != null) {
                            }
                        }
                        z11 = z10;
                        i35 = i15 & 8192;
                        if (i35 == 0) {
                        }
                        i37 = i15 & 16384;
                        if (i37 != 0) {
                        }
                        i38 = i15 & 32768;
                        if (i38 != 0) {
                        }
                        i39 = i15 & 65536;
                        if (i39 != 0) {
                        }
                        if ((i14 & 12582912) == 0) {
                        }
                        if (h0VarA0.r(((i29 & 306783379) == 306783378 && (4793491 & i36) == 4793490) ? false : true, i29 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                        }
                    }
                    i26 = i25;
                    i27 = i15 & 512;
                    if (i27 != 0) {
                    }
                    i29 = i24;
                    i30 = i15 & 1024;
                    if (i30 != 0) {
                    }
                    i32 = i15 & 2048;
                    if (i32 != 0) {
                    }
                    int i502 = i31;
                    i34 = i15 & 4096;
                    if (i34 != 0) {
                    }
                    z11 = z10;
                    i35 = i15 & 8192;
                    if (i35 == 0) {
                    }
                    i37 = i15 & 16384;
                    if (i37 != 0) {
                    }
                    i38 = i15 & 32768;
                    if (i38 != 0) {
                    }
                    i39 = i15 & 65536;
                    if (i39 != 0) {
                    }
                    if ((i14 & 12582912) == 0) {
                    }
                    if (h0VarA0.r(((i29 & 306783379) == 306783378 && (4793491 & i36) == 4793490) ? false : true, i29 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                i24 = i18;
                i25 = i15 & 256;
                if (i25 == 0) {
                }
                i26 = i25;
                i27 = i15 & 512;
                if (i27 != 0) {
                }
                i29 = i24;
                i30 = i15 & 1024;
                if (i30 != 0) {
                }
                i32 = i15 & 2048;
                if (i32 != 0) {
                }
                int i5022 = i31;
                i34 = i15 & 4096;
                if (i34 != 0) {
                }
                z11 = z10;
                i35 = i15 & 8192;
                if (i35 == 0) {
                }
                i37 = i15 & 16384;
                if (i37 != 0) {
                }
                i38 = i15 & 32768;
                if (i38 != 0) {
                }
                i39 = i15 & 65536;
                if (i39 != 0) {
                }
                if ((i14 & 12582912) == 0) {
                }
                if (h0VarA0.r(((i29 & 306783379) == 306783378 && (4793491 & i36) == 4793490) ? false : true, i29 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            q0Var2 = q0Var;
            i21 = i15 & 32;
            if (i21 != 0) {
            }
            i22 = i15 & 64;
            if (i22 != 0) {
            }
            i23 = i15 & 128;
            int i492 = 4194304;
            if (i23 != 0) {
            }
            i24 = i18;
            i25 = i15 & 256;
            if (i25 == 0) {
            }
            i26 = i25;
            i27 = i15 & 512;
            if (i27 != 0) {
            }
            i29 = i24;
            i30 = i15 & 1024;
            if (i30 != 0) {
            }
            i32 = i15 & 2048;
            if (i32 != 0) {
            }
            int i50222 = i31;
            i34 = i15 & 4096;
            if (i34 != 0) {
            }
            z11 = z10;
            i35 = i15 & 8192;
            if (i35 == 0) {
            }
            i37 = i15 & 16384;
            if (i37 != 0) {
            }
            i38 = i15 & 32768;
            if (i38 != 0) {
            }
            i39 = i15 & 65536;
            if (i39 != 0) {
            }
            if ((i14 & 12582912) == 0) {
            }
            if (h0VarA0.r(((i29 & 306783379) == 306783378 && (4793491 & i36) == 4793490) ? false : true, i29 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        i17 = i15 & 4;
        if (i17 == 0) {
        }
        i19 = i15 & 8;
        if (i19 == 0) {
        }
        i20 = i15 & 16;
        if (i20 == 0) {
        }
        q0Var2 = q0Var;
        i21 = i15 & 32;
        if (i21 != 0) {
        }
        i22 = i15 & 64;
        if (i22 != 0) {
        }
        i23 = i15 & 128;
        int i4922 = 4194304;
        if (i23 != 0) {
        }
        i24 = i18;
        i25 = i15 & 256;
        if (i25 == 0) {
        }
        i26 = i25;
        i27 = i15 & 512;
        if (i27 != 0) {
        }
        i29 = i24;
        i30 = i15 & 1024;
        if (i30 != 0) {
        }
        i32 = i15 & 2048;
        if (i32 != 0) {
        }
        int i502222 = i31;
        i34 = i15 & 4096;
        if (i34 != 0) {
        }
        z11 = z10;
        i35 = i15 & 8192;
        if (i35 == 0) {
        }
        i37 = i15 & 16384;
        if (i37 != 0) {
        }
        i38 = i15 & 32768;
        if (i38 != 0) {
        }
        i39 = i15 & 65536;
        if (i39 != 0) {
        }
        if ((i14 & 12582912) == 0) {
        }
        if (h0VarA0.r(((i29 & 306783379) == 306783378 && (4793491 & i36) == 4793490) ? false : true, i29 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0449  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0470  */
    /* JADX WARN: Removed duplicated region for block: B:284:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0120  */
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void t(@qd.l final String str, @qd.m androidx.compose.ui.g0 g0Var, long j10, @qd.m androidx.compose.foundation.text.m6 m6Var, long j11, @qd.m androidx.compose.ui.text.font.q0 q0Var, @qd.m androidx.compose.ui.text.font.v0 v0Var, @qd.m androidx.compose.ui.text.font.y yVar, long j12, @qd.m androidx.compose.ui.text.style.n nVar, @qd.m androidx.compose.ui.text.style.l lVar, long j13, int i10, boolean z10, int i11, int i12, @qd.m Function1<? super androidx.compose.ui.text.m4, Unit> function1, @qd.m androidx.compose.ui.text.v4 v4Var, @qd.m androidx.compose.runtime.h0 h0Var, final int i13, final int i14, final int i15) {
        int i16;
        androidx.compose.ui.g0 g0Var2;
        int i17;
        long j14;
        int i18;
        int i19;
        androidx.compose.foundation.text.m6 m6Var2;
        int i20;
        long j15;
        int i21;
        androidx.compose.ui.text.font.q0 q0Var2;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        int i38;
        int i39;
        int i40;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.text.font.v0 v0Var2;
        final androidx.compose.ui.text.style.n nVar2;
        final boolean z11;
        final int i41;
        final int i42;
        final Function1<? super androidx.compose.ui.text.m4, Unit> function12;
        final androidx.compose.ui.text.v4 v4Var2;
        final int i43;
        final long j16;
        final androidx.compose.foundation.text.m6 m6Var3;
        final androidx.compose.ui.text.font.q0 q0Var3;
        final androidx.compose.ui.g0 g0Var3;
        final long j17;
        final androidx.compose.ui.text.font.y yVar2;
        final long j18;
        final androidx.compose.ui.text.style.l lVar2;
        final long j19;
        androidx.compose.runtime.o7 o7VarC0;
        long j20;
        long j21;
        androidx.compose.ui.text.style.l lVar3;
        long j22;
        boolean z12;
        int i44;
        int i45;
        Function1<? super androidx.compose.ui.text.m4, Unit> function13;
        androidx.compose.ui.text.v4 v4Var3;
        androidx.compose.ui.text.font.v0 v0Var3;
        androidx.compose.ui.text.font.y yVar3;
        androidx.compose.ui.text.font.q0 q0Var4;
        long j23;
        long j24;
        androidx.compose.ui.text.style.n nVar3;
        long j25;
        long j26;
        int iO;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1809465675);
        if ((i15 & 1) != 0) {
            i16 = i13 | 6;
        } else if ((i13 & 6) == 0) {
            i16 = (h0VarA0.M(str) ? 4 : 2) | i13;
        } else {
            i16 = i13;
        }
        int i46 = i15 & 2;
        if (i46 != 0) {
            i16 |= 48;
        } else {
            if ((i13 & 48) == 0) {
                g0Var2 = g0Var;
                i16 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i17 = i15 & 4;
            if (i17 == 0) {
                i18 = i16 | androidx.media3.exoplayer.i5.R0;
                j14 = j10;
            } else {
                int i47 = i16;
                j14 = j10;
                if ((i13 & androidx.media3.exoplayer.i5.R0) == 0) {
                    i47 |= h0VarA0.U(j14) ? 256 : 128;
                }
                i18 = i47;
            }
            i19 = i15 & 8;
            if (i19 == 0) {
                i18 |= 3072;
            } else {
                if ((i13 & 3072) == 0) {
                    m6Var2 = m6Var;
                    i18 |= h0VarA0.t0(m6Var2) ? 2048 : 1024;
                }
                i20 = i15 & 16;
                if (i20 != 0) {
                    i18 |= 24576;
                    j15 = j11;
                } else {
                    j15 = j11;
                    if ((i13 & 24576) == 0) {
                        i18 |= h0VarA0.U(j15) ? 16384 : 8192;
                    }
                }
                i21 = i15 & 32;
                if (i21 != 0) {
                    i18 |= n.c.f61245m;
                    q0Var2 = q0Var;
                } else {
                    q0Var2 = q0Var;
                    if ((i13 & n.c.f61245m) == 0) {
                        i18 |= h0VarA0.M(q0Var2) ? 131072 : 65536;
                    }
                }
                i22 = i15 & 64;
                if (i22 != 0) {
                    i18 |= 1572864;
                } else if ((i13 & 1572864) == 0) {
                    i18 |= h0VarA0.M(v0Var) ? 1048576 : 524288;
                }
                i23 = i15 & 128;
                int i48 = 4194304;
                if (i23 != 0) {
                    i18 |= 12582912;
                } else {
                    if ((i13 & 12582912) == 0) {
                        i24 = i23;
                        i18 |= h0VarA0.M(yVar) ? 8388608 : 4194304;
                    }
                    i25 = i15 & 256;
                    if (i25 == 0) {
                        i18 |= 100663296;
                    } else {
                        if ((i13 & 100663296) == 0) {
                            i26 = i18 | (h0VarA0.U(j12) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c);
                        }
                        i27 = i15 & 512;
                        if (i27 != 0) {
                            i26 |= 805306368;
                            i28 = i27;
                        } else if ((i13 & 805306368) == 0) {
                            i28 = i27;
                            i26 |= h0VarA0.M(nVar) ? 536870912 : 268435456;
                        } else {
                            i28 = i27;
                        }
                        i29 = i26;
                        i30 = i15 & 1024;
                        if (i30 != 0) {
                            i32 = i14 | 6;
                            i31 = i30;
                        } else if ((i14 & 6) == 0) {
                            i31 = i30;
                            i32 = i14 | (h0VarA0.M(lVar) ? 4 : 2);
                        } else {
                            i31 = i30;
                            i32 = i14;
                        }
                        i33 = i15 & 2048;
                        if (i33 != 0) {
                            i32 |= 48;
                        } else if ((i14 & 48) == 0) {
                            i32 |= h0VarA0.U(j13) ? 32 : 16;
                        }
                        int i49 = i32;
                        i34 = i15 & 4096;
                        if (i34 != 0) {
                            i49 |= androidx.media3.exoplayer.i5.R0;
                        } else {
                            if ((i14 & androidx.media3.exoplayer.i5.R0) == 0) {
                                i35 = i10;
                                i49 |= h0VarA0.T(i35) ? 256 : 128;
                            }
                            i36 = i15 & 8192;
                            if (i36 == 0) {
                                i37 = i49 | 3072;
                            } else {
                                int i50 = i49;
                                if ((i14 & 3072) == 0) {
                                    i37 = i50 | (h0VarA0.P(z10) ? 2048 : 1024);
                                } else {
                                    i37 = i50;
                                }
                            }
                            i38 = i15 & 16384;
                            if (i38 != 0) {
                                if ((i14 & 24576) == 0) {
                                    i37 |= h0VarA0.T(i11) ? 16384 : 8192;
                                }
                                i39 = i15 & 32768;
                                if (i39 != 0) {
                                    i37 |= n.c.f61245m;
                                } else if ((i14 & n.c.f61245m) == 0) {
                                    i37 |= h0VarA0.T(i12) ? 131072 : 65536;
                                }
                                i40 = i15 & 65536;
                                if (i40 != 0) {
                                    i37 |= 1572864;
                                } else if ((i14 & 1572864) == 0) {
                                    i37 |= h0VarA0.t0(function1) ? 1048576 : 524288;
                                }
                                if ((i14 & 12582912) == 0) {
                                    if ((i15 & 131072) == 0 && h0VarA0.M(v4Var)) {
                                        i48 = 8388608;
                                    }
                                    i37 |= i48;
                                }
                                if (h0VarA0.r(((i29 & 306783379) == 306783378 && (4793491 & i37) == 4793490) ? false : true, i29 & 1)) {
                                    h0VarA0.u0();
                                    if ((i13 & 1) == 0 || h0VarA0.H()) {
                                        if (i46 != 0) {
                                            g0Var2 = androidx.compose.ui.g0.O;
                                        }
                                        if (i17 != 0) {
                                            androidx.compose.ui.graphics.h2.f32494b.getClass();
                                            j14 = androidx.compose.ui.graphics.h2.f32507o;
                                        }
                                        if (i19 != 0) {
                                            m6Var2 = null;
                                        }
                                        if (i20 != 0) {
                                            androidx.compose.ui.unit.a0.f37194b.getClass();
                                            j20 = androidx.compose.ui.unit.a0.f37196d;
                                        } else {
                                            j20 = j15;
                                        }
                                        if (i21 != 0) {
                                            q0Var2 = null;
                                        }
                                        androidx.compose.ui.text.font.v0 v0Var4 = i22 != 0 ? null : v0Var;
                                        androidx.compose.ui.text.font.y yVar4 = i24 != 0 ? null : yVar;
                                        if (i25 != 0) {
                                            androidx.compose.ui.unit.a0.f37194b.getClass();
                                            j21 = androidx.compose.ui.unit.a0.f37196d;
                                        } else {
                                            j21 = j12;
                                        }
                                        androidx.compose.ui.text.style.n nVar4 = i28 != 0 ? null : nVar;
                                        lVar3 = i31 != 0 ? null : lVar;
                                        if (i33 != 0) {
                                            androidx.compose.ui.unit.a0.f37194b.getClass();
                                            j22 = androidx.compose.ui.unit.a0.f37196d;
                                        } else {
                                            j22 = j13;
                                        }
                                        if (i34 != 0) {
                                            androidx.compose.ui.text.style.z.f37097b.getClass();
                                            i35 = androidx.compose.ui.text.style.z.f37098c;
                                        }
                                        z12 = i36 != 0 ? true : z10;
                                        i44 = i38 != 0 ? Integer.MAX_VALUE : i11;
                                        i45 = i39 == 0 ? i12 : 1;
                                        function13 = i40 == 0 ? function1 : null;
                                        Function1<? super androidx.compose.ui.text.m4, Unit> function14 = function13;
                                        if ((i15 & 131072) != 0) {
                                            i37 &= -29360129;
                                            v4Var3 = (androidx.compose.ui.text.v4) h0VarA0.f0(f26353a);
                                            v0Var3 = v0Var4;
                                            yVar3 = yVar4;
                                            q0Var4 = q0Var2;
                                            j23 = j20;
                                            j24 = j21;
                                            nVar3 = nVar4;
                                            j25 = j22;
                                            function13 = function14;
                                        } else {
                                            v4Var3 = v4Var;
                                            v0Var3 = v0Var4;
                                            yVar3 = yVar4;
                                            q0Var4 = q0Var2;
                                            j23 = j20;
                                            j24 = j21;
                                            nVar3 = nVar4;
                                            j25 = j22;
                                        }
                                    } else {
                                        h0VarA0.E();
                                        if ((i15 & 131072) != 0) {
                                            i37 &= -29360129;
                                        }
                                        v0Var3 = v0Var;
                                        yVar3 = yVar;
                                        j24 = j12;
                                        nVar3 = nVar;
                                        lVar3 = lVar;
                                        j25 = j13;
                                        z12 = z10;
                                        i44 = i11;
                                        i45 = i12;
                                        function13 = function1;
                                        v4Var3 = v4Var;
                                        q0Var4 = q0Var2;
                                        j23 = j15;
                                    }
                                    h0VarA0.i0();
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.Q(1809465675, i29, i37, "androidx.compose.material3.Text (Text.kt:120)");
                                    }
                                    h0VarA0.N(-565217106);
                                    if (j14 != 16) {
                                        j26 = j14;
                                    } else {
                                        h0VarA0.N(-565216333);
                                        long jT = v4Var3.t();
                                        if (jT == 16) {
                                            jT = ((androidx.compose.ui.graphics.h2) h0VarA0.f0(f7.a())).M();
                                        }
                                        h0VarA0.J();
                                        j26 = jT;
                                    }
                                    h0VarA0.J();
                                    if (lVar3 != null) {
                                        iO = lVar3.o();
                                    } else {
                                        androidx.compose.ui.text.style.l.f37047b.getClass();
                                        iO = androidx.compose.ui.text.style.l.f37054i;
                                    }
                                    int i51 = (i29 & 126) | ((i37 >> 9) & 7168);
                                    int i52 = i37 << 6;
                                    androidx.compose.foundation.text.y1.A(str, g0Var2, androidx.compose.ui.text.v4.j0(v4Var3, j26, j23, v0Var3, q0Var4, null, yVar3, null, j24, null, null, null, 0L, nVar3, null, null, iO, 0, j25, null, null, 0, 0, null, null, 16609104, null), function13, i35, z12, i44, i45, null, m6Var2, h0VarA0, ((i29 << 18) & androidx.media3.common.z.J) | (i52 & 29360128) | i51 | (57344 & i52) | (458752 & i52) | (3670016 & i52), 256);
                                    h0Var2 = h0VarA0;
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.P();
                                    }
                                    function12 = function13;
                                    i41 = i44;
                                    j16 = j14;
                                    m6Var3 = m6Var2;
                                    g0Var3 = g0Var2;
                                    z11 = z12;
                                    i42 = i45;
                                    lVar2 = lVar3;
                                    v4Var2 = v4Var3;
                                    v0Var2 = v0Var3;
                                    q0Var3 = q0Var4;
                                    yVar2 = yVar3;
                                    j18 = j24;
                                    nVar2 = nVar3;
                                    j19 = j25;
                                    i43 = i35;
                                    j17 = j23;
                                } else {
                                    h0Var2 = h0VarA0;
                                    h0Var2.E();
                                    v0Var2 = v0Var;
                                    nVar2 = nVar;
                                    z11 = z10;
                                    i41 = i11;
                                    i42 = i12;
                                    function12 = function1;
                                    v4Var2 = v4Var;
                                    i43 = i35;
                                    j16 = j14;
                                    m6Var3 = m6Var2;
                                    q0Var3 = q0Var2;
                                    g0Var3 = g0Var2;
                                    j17 = j15;
                                    yVar2 = yVar;
                                    j18 = j12;
                                    lVar2 = lVar;
                                    j19 = j13;
                                }
                                o7VarC0 = h0Var2.c0();
                                if (o7VarC0 != null) {
                                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.g50
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return q50.y(str, g0Var3, j16, m6Var3, j17, q0Var3, v0Var2, yVar2, j18, nVar2, lVar2, j19, i43, z11, i41, i42, function12, v4Var2, i13, i14, i15, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            i37 |= 24576;
                            i39 = i15 & 32768;
                            if (i39 != 0) {
                            }
                            i40 = i15 & 65536;
                            if (i40 != 0) {
                            }
                            if ((i14 & 12582912) == 0) {
                            }
                            if (h0VarA0.r(((i29 & 306783379) == 306783378 && (4793491 & i37) == 4793490) ? false : true, i29 & 1)) {
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 != null) {
                            }
                        }
                        i35 = i10;
                        i36 = i15 & 8192;
                        if (i36 == 0) {
                        }
                        i38 = i15 & 16384;
                        if (i38 != 0) {
                        }
                        i39 = i15 & 32768;
                        if (i39 != 0) {
                        }
                        i40 = i15 & 65536;
                        if (i40 != 0) {
                        }
                        if ((i14 & 12582912) == 0) {
                        }
                        if (h0VarA0.r(((i29 & 306783379) == 306783378 && (4793491 & i37) == 4793490) ? false : true, i29 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                        }
                    }
                    i26 = i18;
                    i27 = i15 & 512;
                    if (i27 != 0) {
                    }
                    i29 = i26;
                    i30 = i15 & 1024;
                    if (i30 != 0) {
                    }
                    i33 = i15 & 2048;
                    if (i33 != 0) {
                    }
                    int i492 = i32;
                    i34 = i15 & 4096;
                    if (i34 != 0) {
                    }
                    i35 = i10;
                    i36 = i15 & 8192;
                    if (i36 == 0) {
                    }
                    i38 = i15 & 16384;
                    if (i38 != 0) {
                    }
                    i39 = i15 & 32768;
                    if (i39 != 0) {
                    }
                    i40 = i15 & 65536;
                    if (i40 != 0) {
                    }
                    if ((i14 & 12582912) == 0) {
                    }
                    if (h0VarA0.r(((i29 & 306783379) == 306783378 && (4793491 & i37) == 4793490) ? false : true, i29 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                i24 = i23;
                i25 = i15 & 256;
                if (i25 == 0) {
                }
                i26 = i18;
                i27 = i15 & 512;
                if (i27 != 0) {
                }
                i29 = i26;
                i30 = i15 & 1024;
                if (i30 != 0) {
                }
                i33 = i15 & 2048;
                if (i33 != 0) {
                }
                int i4922 = i32;
                i34 = i15 & 4096;
                if (i34 != 0) {
                }
                i35 = i10;
                i36 = i15 & 8192;
                if (i36 == 0) {
                }
                i38 = i15 & 16384;
                if (i38 != 0) {
                }
                i39 = i15 & 32768;
                if (i39 != 0) {
                }
                i40 = i15 & 65536;
                if (i40 != 0) {
                }
                if ((i14 & 12582912) == 0) {
                }
                if (h0VarA0.r(((i29 & 306783379) == 306783378 && (4793491 & i37) == 4793490) ? false : true, i29 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            m6Var2 = m6Var;
            i20 = i15 & 16;
            if (i20 != 0) {
            }
            i21 = i15 & 32;
            if (i21 != 0) {
            }
            i22 = i15 & 64;
            if (i22 != 0) {
            }
            i23 = i15 & 128;
            int i482 = 4194304;
            if (i23 != 0) {
            }
            i24 = i23;
            i25 = i15 & 256;
            if (i25 == 0) {
            }
            i26 = i18;
            i27 = i15 & 512;
            if (i27 != 0) {
            }
            i29 = i26;
            i30 = i15 & 1024;
            if (i30 != 0) {
            }
            i33 = i15 & 2048;
            if (i33 != 0) {
            }
            int i49222 = i32;
            i34 = i15 & 4096;
            if (i34 != 0) {
            }
            i35 = i10;
            i36 = i15 & 8192;
            if (i36 == 0) {
            }
            i38 = i15 & 16384;
            if (i38 != 0) {
            }
            i39 = i15 & 32768;
            if (i39 != 0) {
            }
            i40 = i15 & 65536;
            if (i40 != 0) {
            }
            if ((i14 & 12582912) == 0) {
            }
            if (h0VarA0.r(((i29 & 306783379) == 306783378 && (4793491 & i37) == 4793490) ? false : true, i29 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i17 = i15 & 4;
        if (i17 == 0) {
        }
        i19 = i15 & 8;
        if (i19 == 0) {
        }
        m6Var2 = m6Var;
        i20 = i15 & 16;
        if (i20 != 0) {
        }
        i21 = i15 & 32;
        if (i21 != 0) {
        }
        i22 = i15 & 64;
        if (i22 != 0) {
        }
        i23 = i15 & 128;
        int i4822 = 4194304;
        if (i23 != 0) {
        }
        i24 = i23;
        i25 = i15 & 256;
        if (i25 == 0) {
        }
        i26 = i18;
        i27 = i15 & 512;
        if (i27 != 0) {
        }
        i29 = i26;
        i30 = i15 & 1024;
        if (i30 != 0) {
        }
        i33 = i15 & 2048;
        if (i33 != 0) {
        }
        int i492222 = i32;
        i34 = i15 & 4096;
        if (i34 != 0) {
        }
        i35 = i10;
        i36 = i15 & 8192;
        if (i36 == 0) {
        }
        i38 = i15 & 16384;
        if (i38 != 0) {
        }
        i39 = i15 & 32768;
        if (i39 != 0) {
        }
        i40 = i15 & 65536;
        if (i40 != 0) {
        }
        if ((i14 & 12582912) == 0) {
        }
        if (h0VarA0.r(((i29 & 306783379) == 306783378 && (4793491 & i37) == 4793490) ? false : true, i29 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0441  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x04c4  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x04e8  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0511  */
    /* JADX WARN: Removed duplicated region for block: B:308:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x012f  */
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void u(@qd.l final androidx.compose.ui.text.f fVar, @qd.m androidx.compose.ui.g0 g0Var, long j10, @qd.m androidx.compose.foundation.text.m6 m6Var, long j11, @qd.m androidx.compose.ui.text.font.q0 q0Var, @qd.m androidx.compose.ui.text.font.v0 v0Var, @qd.m androidx.compose.ui.text.font.y yVar, long j12, @qd.m androidx.compose.ui.text.style.n nVar, @qd.m androidx.compose.ui.text.style.l lVar, long j13, int i10, boolean z10, int i11, int i12, @qd.m Map<String, androidx.compose.foundation.text.y4> map, @qd.m Function1<? super androidx.compose.ui.text.m4, Unit> function1, @qd.m androidx.compose.ui.text.v4 v4Var, @qd.m androidx.compose.runtime.h0 h0Var, final int i13, final int i14, final int i15) {
        int i16;
        androidx.compose.ui.g0 g0Var2;
        int i17;
        long j14;
        int i18;
        int i19;
        int i20;
        long j15;
        int i21;
        androidx.compose.ui.text.font.q0 q0Var2;
        int i22;
        androidx.compose.ui.text.font.v0 v0Var2;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        int i38;
        int i39;
        int i40;
        int i41;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.foundation.text.m6 m6Var2;
        final androidx.compose.ui.text.style.n nVar2;
        final boolean z11;
        final int i42;
        final int i43;
        final Map<String, androidx.compose.foundation.text.y4> map2;
        final Function1<? super androidx.compose.ui.text.m4, Unit> function12;
        final androidx.compose.ui.text.v4 v4Var2;
        final int i44;
        final long j16;
        final long j17;
        final androidx.compose.ui.g0 g0Var3;
        final androidx.compose.ui.text.font.q0 q0Var3;
        final androidx.compose.ui.text.font.v0 v0Var3;
        final androidx.compose.ui.text.font.y yVar2;
        final long j18;
        final androidx.compose.ui.text.style.l lVar2;
        final long j19;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.foundation.text.m6 m6Var3;
        long j20;
        long j21;
        boolean z12;
        int i45;
        int i46;
        Map<String, androidx.compose.foundation.text.y4> mapZ;
        androidx.compose.ui.text.style.l lVar3;
        Function1<? super androidx.compose.ui.text.m4, Unit> function13;
        androidx.compose.ui.text.v4 v4Var3;
        Function1<? super androidx.compose.ui.text.m4, Unit> function14;
        long j22;
        androidx.compose.ui.text.font.y yVar3;
        androidx.compose.ui.text.font.q0 q0Var4;
        androidx.compose.ui.text.font.v0 v0Var4;
        androidx.compose.ui.text.style.n nVar3;
        long j23;
        long j24;
        androidx.compose.ui.text.style.l lVar4;
        int i47;
        long j25;
        androidx.compose.ui.text.n4 n4VarJ;
        boolean zM;
        Object objR0;
        int iO;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(292247417);
        if ((i15 & 1) != 0) {
            i16 = i13 | 6;
        } else if ((i13 & 6) == 0) {
            i16 = (h0VarA0.M(fVar) ? 4 : 2) | i13;
        } else {
            i16 = i13;
        }
        int i48 = i15 & 2;
        if (i48 != 0) {
            i16 |= 48;
        } else {
            if ((i13 & 48) == 0) {
                g0Var2 = g0Var;
                i16 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i17 = i15 & 4;
            if (i17 == 0) {
                i16 |= androidx.media3.exoplayer.i5.R0;
                j14 = j10;
            } else {
                j14 = j10;
                if ((i13 & androidx.media3.exoplayer.i5.R0) == 0) {
                    i16 |= h0VarA0.U(j14) ? 256 : 128;
                }
            }
            i18 = i15 & 8;
            if (i18 == 0) {
                i16 |= 3072;
            } else {
                if ((i13 & 3072) == 0) {
                    i16 |= h0VarA0.t0(m6Var) ? 2048 : 1024;
                }
                i19 = i15 & 16;
                if (i19 != 0) {
                    i16 |= 24576;
                    i20 = i48;
                    j15 = j11;
                } else {
                    i20 = i48;
                    j15 = j11;
                    if ((i13 & 24576) == 0) {
                        i16 |= h0VarA0.U(j15) ? 16384 : 8192;
                    }
                }
                i21 = i15 & 32;
                if (i21 != 0) {
                    i16 |= n.c.f61245m;
                    q0Var2 = q0Var;
                } else {
                    q0Var2 = q0Var;
                    if ((i13 & n.c.f61245m) == 0) {
                        i16 |= h0VarA0.M(q0Var2) ? 131072 : 65536;
                    }
                }
                i22 = i15 & 64;
                if (i22 != 0) {
                    i16 |= 1572864;
                    v0Var2 = v0Var;
                } else {
                    v0Var2 = v0Var;
                    if ((i13 & 1572864) == 0) {
                        i16 |= h0VarA0.M(v0Var2) ? 1048576 : 524288;
                    }
                }
                i23 = i15 & 128;
                if (i23 != 0) {
                    i16 |= 12582912;
                } else if ((i13 & 12582912) == 0) {
                    i16 |= h0VarA0.M(yVar) ? 8388608 : 4194304;
                }
                i24 = i15 & 256;
                if (i24 != 0) {
                    i16 |= 100663296;
                } else {
                    if ((i13 & 100663296) == 0) {
                        i25 = i16 | (h0VarA0.U(j12) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c);
                    }
                    i26 = i15 & 512;
                    if (i26 == 0) {
                        i25 |= 805306368;
                        i27 = i26;
                    } else if ((i13 & 805306368) == 0) {
                        i27 = i26;
                        i25 |= h0VarA0.M(nVar) ? 536870912 : 268435456;
                    } else {
                        i27 = i26;
                    }
                    i28 = i25;
                    i29 = i15 & 1024;
                    if (i29 == 0) {
                        i31 = i14 | 6;
                        i30 = i29;
                    } else if ((i14 & 6) == 0) {
                        i30 = i29;
                        i31 = i14 | (h0VarA0.M(lVar) ? 4 : 2);
                    } else {
                        i30 = i29;
                        i31 = i14;
                    }
                    i32 = i15 & 2048;
                    if (i32 == 0) {
                        i31 |= 48;
                    } else if ((i14 & 48) == 0) {
                        i31 |= h0VarA0.U(j13) ? 32 : 16;
                    }
                    int i49 = i31;
                    i33 = i15 & 4096;
                    if (i33 == 0) {
                        i49 |= androidx.media3.exoplayer.i5.R0;
                    } else {
                        if ((i14 & androidx.media3.exoplayer.i5.R0) == 0) {
                            i34 = i10;
                            i49 |= h0VarA0.T(i34) ? 256 : 128;
                        }
                        i35 = i15 & 8192;
                        if (i35 != 0) {
                            i36 = i49 | 3072;
                        } else {
                            int i50 = i49;
                            if ((i14 & 3072) == 0) {
                                i36 = i50 | (h0VarA0.P(z10) ? 2048 : 1024);
                            } else {
                                i36 = i50;
                            }
                        }
                        i37 = i15 & 16384;
                        if (i37 == 0) {
                            if ((i14 & 24576) == 0) {
                                i36 |= h0VarA0.T(i11) ? 16384 : 8192;
                            }
                            i38 = i15 & 32768;
                            if (i38 == 0) {
                                i36 |= n.c.f61245m;
                            } else if ((i14 & n.c.f61245m) == 0) {
                                i36 |= h0VarA0.T(i12) ? 131072 : 65536;
                            }
                            i39 = i15 & 65536;
                            if (i39 == 0) {
                                i36 |= 1572864;
                            } else if ((i14 & 1572864) == 0) {
                                i36 |= h0VarA0.t0(map) ? 1048576 : 524288;
                            }
                            i40 = i15 & 131072;
                            if (i40 == 0) {
                                i36 |= 12582912;
                            } else if ((i14 & 12582912) == 0) {
                                i36 |= h0VarA0.t0(function1) ? 8388608 : 4194304;
                            }
                            if ((i14 & 100663296) == 0) {
                                i36 |= ((i15 & 262144) == 0 && h0VarA0.M(v4Var)) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                            }
                            i41 = i36;
                            if (h0VarA0.r((i28 & 306783379) == 306783378 || (i41 & 38347923) != 38347922, i28 & 1)) {
                                h0Var2 = h0VarA0;
                                h0Var2.E();
                                m6Var2 = m6Var;
                                nVar2 = nVar;
                                z11 = z10;
                                i42 = i11;
                                i43 = i12;
                                map2 = map;
                                function12 = function1;
                                v4Var2 = v4Var;
                                i44 = i34;
                                j16 = j15;
                                j17 = j14;
                                g0Var3 = g0Var2;
                                q0Var3 = q0Var2;
                                v0Var3 = v0Var2;
                                yVar2 = yVar;
                                j18 = j12;
                                lVar2 = lVar;
                                j19 = j13;
                            } else {
                                h0VarA0.u0();
                                if ((i13 & 1) == 0 || h0VarA0.H()) {
                                    if (i20 != 0) {
                                        g0Var2 = androidx.compose.ui.g0.O;
                                    }
                                    if (i17 != 0) {
                                        androidx.compose.ui.graphics.h2.f32494b.getClass();
                                        j14 = androidx.compose.ui.graphics.h2.f32507o;
                                    }
                                    m6Var3 = i18 != 0 ? null : m6Var;
                                    if (i19 != 0) {
                                        androidx.compose.ui.unit.a0.f37194b.getClass();
                                        j15 = androidx.compose.ui.unit.a0.f37196d;
                                    }
                                    if (i21 != 0) {
                                        q0Var2 = null;
                                    }
                                    if (i22 != 0) {
                                        v0Var2 = null;
                                    }
                                    androidx.compose.ui.text.font.y yVar4 = i23 != 0 ? null : yVar;
                                    if (i24 != 0) {
                                        androidx.compose.ui.unit.a0.f37194b.getClass();
                                        j20 = androidx.compose.ui.unit.a0.f37196d;
                                    } else {
                                        j20 = j12;
                                    }
                                    androidx.compose.ui.text.style.n nVar4 = i27 != 0 ? null : nVar;
                                    androidx.compose.ui.text.style.l lVar5 = i30 == 0 ? lVar : null;
                                    if (i32 != 0) {
                                        androidx.compose.ui.unit.a0.f37194b.getClass();
                                        j21 = androidx.compose.ui.unit.a0.f37196d;
                                    } else {
                                        j21 = j13;
                                    }
                                    if (i33 != 0) {
                                        androidx.compose.ui.text.style.z.f37097b.getClass();
                                        i34 = androidx.compose.ui.text.style.z.f37098c;
                                    }
                                    z12 = i35 != 0 ? true : z10;
                                    i45 = i37 != 0 ? Integer.MAX_VALUE : i11;
                                    i46 = i38 != 0 ? 1 : i12;
                                    mapZ = i39 != 0 ? MapsKt.z() : map;
                                    if (i40 != 0) {
                                        Object objR02 = h0VarA0.r0();
                                        lVar3 = lVar5;
                                        if (objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                                            objR02 = new h50();
                                            h0VarA0.h0(objR02);
                                        }
                                        function13 = (Function1) objR02;
                                    } else {
                                        lVar3 = lVar5;
                                        function13 = function1;
                                    }
                                    if ((i15 & 262144) != 0) {
                                        v4Var3 = (androidx.compose.ui.text.v4) h0VarA0.f0(f26353a);
                                        j22 = j15;
                                        yVar3 = yVar4;
                                        q0Var4 = q0Var2;
                                        v0Var4 = v0Var2;
                                        nVar3 = nVar4;
                                        i47 = i41 & (-234881025);
                                        j23 = j20;
                                        j24 = j21;
                                        function14 = function13;
                                        lVar4 = lVar3;
                                        h0VarA0.i0();
                                        if (androidx.compose.runtime.j0.G()) {
                                            androidx.compose.runtime.j0.Q(292247417, i28, i47, "androidx.compose.material3.Text (Text.kt:228)");
                                        }
                                        h0VarA0.N(1676919644);
                                        if (j14 == 16) {
                                            j25 = j14;
                                        } else {
                                            h0VarA0.N(1676920417);
                                            long jT = v4Var3.t();
                                            if (jT == 16) {
                                                jT = ((androidx.compose.ui.graphics.h2) h0VarA0.f0(f7.a())).M();
                                            }
                                            h0VarA0.J();
                                            j25 = jT;
                                        }
                                        h0VarA0.J();
                                        n4VarJ = J(h0VarA0, 0);
                                        zM = ((i28 & 14) == 4) | h0VarA0.M(n4VarJ);
                                        objR0 = h0VarA0.r0();
                                        if (!zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                            objR0 = G(fVar, n4VarJ);
                                            h0VarA0.h0(objR0);
                                        }
                                        androidx.compose.ui.text.f fVar2 = (androidx.compose.ui.text.f) objR0;
                                        if (lVar4 == null) {
                                            iO = lVar4.o();
                                        } else {
                                            androidx.compose.ui.text.style.l.f37047b.getClass();
                                            iO = androidx.compose.ui.text.style.l.f37054i;
                                        }
                                        androidx.compose.ui.text.v4 v4VarJ0 = androidx.compose.ui.text.v4.j0(v4Var3, j25, j22, v0Var4, q0Var4, null, yVar3, null, j23, null, null, null, 0L, nVar3, null, null, iO, 0, j24, null, null, 0, 0, null, null, 16609104, null);
                                        int i51 = (i28 & org.objectweb.asm.w.Y1) | ((i47 >> 12) & 7168);
                                        int i52 = i47 << 6;
                                        androidx.compose.foundation.text.m6 m6Var4 = m6Var3;
                                        Function1<? super androidx.compose.ui.text.m4, Unit> function15 = function14;
                                        androidx.compose.foundation.text.y1.y(fVar2, g0Var2, v4VarJ0, function15, i34, z12, i45, i46, mapZ, null, m6Var4, h0VarA0, (i52 & 234881024) | i51 | (57344 & i52) | (458752 & i52) | (3670016 & i52) | (29360128 & i52), (i28 >> 9) & 14, 512);
                                        h0Var2 = h0VarA0;
                                        if (androidx.compose.runtime.j0.G()) {
                                            androidx.compose.runtime.j0.P();
                                        }
                                        lVar2 = lVar4;
                                        function12 = function15;
                                        m6Var2 = m6Var4;
                                        i44 = i34;
                                        j17 = j14;
                                        g0Var3 = g0Var2;
                                        i43 = i46;
                                        map2 = mapZ;
                                        v4Var2 = v4Var3;
                                        v0Var3 = v0Var4;
                                        q0Var3 = q0Var4;
                                        yVar2 = yVar3;
                                        j18 = j23;
                                        nVar2 = nVar3;
                                        i42 = i45;
                                        z11 = z12;
                                        j16 = j22;
                                        j19 = j24;
                                    } else {
                                        v4Var3 = v4Var;
                                        function14 = function13;
                                        j22 = j15;
                                        yVar3 = yVar4;
                                        q0Var4 = q0Var2;
                                        v0Var4 = v0Var2;
                                        nVar3 = nVar4;
                                        j23 = j20;
                                        j24 = j21;
                                        lVar4 = lVar3;
                                        i47 = i41;
                                        h0VarA0.i0();
                                        if (androidx.compose.runtime.j0.G()) {
                                        }
                                        h0VarA0.N(1676919644);
                                        if (j14 == 16) {
                                        }
                                        h0VarA0.J();
                                        n4VarJ = J(h0VarA0, 0);
                                        zM = ((i28 & 14) == 4) | h0VarA0.M(n4VarJ);
                                        objR0 = h0VarA0.r0();
                                        if (!zM) {
                                            objR0 = G(fVar, n4VarJ);
                                            h0VarA0.h0(objR0);
                                            androidx.compose.ui.text.f fVar22 = (androidx.compose.ui.text.f) objR0;
                                            if (lVar4 == null) {
                                            }
                                            androidx.compose.ui.text.v4 v4VarJ02 = androidx.compose.ui.text.v4.j0(v4Var3, j25, j22, v0Var4, q0Var4, null, yVar3, null, j23, null, null, null, 0L, nVar3, null, null, iO, 0, j24, null, null, 0, 0, null, null, 16609104, null);
                                            int i512 = (i28 & org.objectweb.asm.w.Y1) | ((i47 >> 12) & 7168);
                                            int i522 = i47 << 6;
                                            androidx.compose.foundation.text.m6 m6Var42 = m6Var3;
                                            Function1<? super androidx.compose.ui.text.m4, Unit> function152 = function14;
                                            androidx.compose.foundation.text.y1.y(fVar22, g0Var2, v4VarJ02, function152, i34, z12, i45, i46, mapZ, null, m6Var42, h0VarA0, (i522 & 234881024) | i512 | (57344 & i522) | (458752 & i522) | (3670016 & i522) | (29360128 & i522), (i28 >> 9) & 14, 512);
                                            h0Var2 = h0VarA0;
                                            if (androidx.compose.runtime.j0.G()) {
                                            }
                                            lVar2 = lVar4;
                                            function12 = function152;
                                            m6Var2 = m6Var42;
                                            i44 = i34;
                                            j17 = j14;
                                            g0Var3 = g0Var2;
                                            i43 = i46;
                                            map2 = mapZ;
                                            v4Var2 = v4Var3;
                                            v0Var3 = v0Var4;
                                            q0Var3 = q0Var4;
                                            yVar2 = yVar3;
                                            j18 = j23;
                                            nVar2 = nVar3;
                                            i42 = i45;
                                            z11 = z12;
                                            j16 = j22;
                                            j19 = j24;
                                        }
                                    }
                                } else {
                                    h0VarA0.E();
                                    if ((i15 & 262144) != 0) {
                                        m6Var3 = m6Var;
                                        yVar3 = yVar;
                                        j23 = j12;
                                        nVar3 = nVar;
                                        j24 = j13;
                                        z12 = z10;
                                        i45 = i11;
                                        i46 = i12;
                                        mapZ = map;
                                        function14 = function1;
                                        v4Var3 = v4Var;
                                        j22 = j15;
                                        q0Var4 = q0Var2;
                                        v0Var4 = v0Var2;
                                        i47 = i41 & (-234881025);
                                        lVar4 = lVar;
                                        h0VarA0.i0();
                                        if (androidx.compose.runtime.j0.G()) {
                                        }
                                        h0VarA0.N(1676919644);
                                        if (j14 == 16) {
                                        }
                                        h0VarA0.J();
                                        n4VarJ = J(h0VarA0, 0);
                                        zM = ((i28 & 14) == 4) | h0VarA0.M(n4VarJ);
                                        objR0 = h0VarA0.r0();
                                        if (!zM) {
                                        }
                                    } else {
                                        m6Var3 = m6Var;
                                        yVar3 = yVar;
                                        j23 = j12;
                                        nVar3 = nVar;
                                        lVar4 = lVar;
                                        j24 = j13;
                                        z12 = z10;
                                        i45 = i11;
                                        i46 = i12;
                                        mapZ = map;
                                        function14 = function1;
                                        v4Var3 = v4Var;
                                        j22 = j15;
                                        q0Var4 = q0Var2;
                                        v0Var4 = v0Var2;
                                        i47 = i41;
                                        h0VarA0.i0();
                                        if (androidx.compose.runtime.j0.G()) {
                                        }
                                        h0VarA0.N(1676919644);
                                        if (j14 == 16) {
                                        }
                                        h0VarA0.J();
                                        n4VarJ = J(h0VarA0, 0);
                                        zM = ((i28 & 14) == 4) | h0VarA0.M(n4VarJ);
                                        objR0 = h0VarA0.r0();
                                        if (!zM) {
                                        }
                                    }
                                }
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 == null) {
                                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.i50
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return q50.A(fVar, g0Var3, j17, m6Var2, j16, q0Var3, v0Var3, yVar2, j18, nVar2, lVar2, j19, i44, z11, i42, i43, map2, function12, v4Var2, i13, i14, i15, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i36 |= 24576;
                        i38 = i15 & 32768;
                        if (i38 == 0) {
                        }
                        i39 = i15 & 65536;
                        if (i39 == 0) {
                        }
                        i40 = i15 & 131072;
                        if (i40 == 0) {
                        }
                        if ((i14 & 100663296) == 0) {
                        }
                        i41 = i36;
                        if (h0VarA0.r((i28 & 306783379) == 306783378 || (i41 & 38347923) != 38347922, i28 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    i34 = i10;
                    i35 = i15 & 8192;
                    if (i35 != 0) {
                    }
                    i37 = i15 & 16384;
                    if (i37 == 0) {
                    }
                    i38 = i15 & 32768;
                    if (i38 == 0) {
                    }
                    i39 = i15 & 65536;
                    if (i39 == 0) {
                    }
                    i40 = i15 & 131072;
                    if (i40 == 0) {
                    }
                    if ((i14 & 100663296) == 0) {
                    }
                    i41 = i36;
                    if (h0VarA0.r((i28 & 306783379) == 306783378 || (i41 & 38347923) != 38347922, i28 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                    }
                }
                i25 = i16;
                i26 = i15 & 512;
                if (i26 == 0) {
                }
                i28 = i25;
                i29 = i15 & 1024;
                if (i29 == 0) {
                }
                i32 = i15 & 2048;
                if (i32 == 0) {
                }
                int i492 = i31;
                i33 = i15 & 4096;
                if (i33 == 0) {
                }
                i34 = i10;
                i35 = i15 & 8192;
                if (i35 != 0) {
                }
                i37 = i15 & 16384;
                if (i37 == 0) {
                }
                i38 = i15 & 32768;
                if (i38 == 0) {
                }
                i39 = i15 & 65536;
                if (i39 == 0) {
                }
                i40 = i15 & 131072;
                if (i40 == 0) {
                }
                if ((i14 & 100663296) == 0) {
                }
                i41 = i36;
                if (h0VarA0.r((i28 & 306783379) == 306783378 || (i41 & 38347923) != 38347922, i28 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            i19 = i15 & 16;
            if (i19 != 0) {
            }
            i21 = i15 & 32;
            if (i21 != 0) {
            }
            i22 = i15 & 64;
            if (i22 != 0) {
            }
            i23 = i15 & 128;
            if (i23 != 0) {
            }
            i24 = i15 & 256;
            if (i24 != 0) {
            }
            i25 = i16;
            i26 = i15 & 512;
            if (i26 == 0) {
            }
            i28 = i25;
            i29 = i15 & 1024;
            if (i29 == 0) {
            }
            i32 = i15 & 2048;
            if (i32 == 0) {
            }
            int i4922 = i31;
            i33 = i15 & 4096;
            if (i33 == 0) {
            }
            i34 = i10;
            i35 = i15 & 8192;
            if (i35 != 0) {
            }
            i37 = i15 & 16384;
            if (i37 == 0) {
            }
            i38 = i15 & 32768;
            if (i38 == 0) {
            }
            i39 = i15 & 65536;
            if (i39 == 0) {
            }
            i40 = i15 & 131072;
            if (i40 == 0) {
            }
            if ((i14 & 100663296) == 0) {
            }
            i41 = i36;
            if (h0VarA0.r((i28 & 306783379) == 306783378 || (i41 & 38347923) != 38347922, i28 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i17 = i15 & 4;
        if (i17 == 0) {
        }
        i18 = i15 & 8;
        if (i18 == 0) {
        }
        i19 = i15 & 16;
        if (i19 != 0) {
        }
        i21 = i15 & 32;
        if (i21 != 0) {
        }
        i22 = i15 & 64;
        if (i22 != 0) {
        }
        i23 = i15 & 128;
        if (i23 != 0) {
        }
        i24 = i15 & 256;
        if (i24 != 0) {
        }
        i25 = i16;
        i26 = i15 & 512;
        if (i26 == 0) {
        }
        i28 = i25;
        i29 = i15 & 1024;
        if (i29 == 0) {
        }
        i32 = i15 & 2048;
        if (i32 == 0) {
        }
        int i49222 = i31;
        i33 = i15 & 4096;
        if (i33 == 0) {
        }
        i34 = i10;
        i35 = i15 & 8192;
        if (i35 != 0) {
        }
        i37 = i15 & 16384;
        if (i37 == 0) {
        }
        i38 = i15 & 32768;
        if (i38 == 0) {
        }
        i39 = i15 & 65536;
        if (i39 == 0) {
        }
        i40 = i15 & 131072;
        if (i40 == 0) {
        }
        if ((i14 & 100663296) == 0) {
        }
        i41 = i36;
        if (h0VarA0.r((i28 & 306783379) == 306783378 || (i41 & 38347923) != 38347922, i28 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:251:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0118  */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility. Use version with minLines instead")
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void v(final String str, androidx.compose.ui.g0 g0Var, long j10, long j11, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.y yVar, long j12, androidx.compose.ui.text.style.n nVar, androidx.compose.ui.text.style.l lVar, long j13, int i10, boolean z10, int i11, Function1 function1, androidx.compose.ui.text.v4 v4Var, androidx.compose.runtime.h0 h0Var, final int i12, final int i13, final int i14) {
        int i15;
        int i16;
        long j14;
        int i17;
        int i18;
        long j15;
        int i19;
        androidx.compose.ui.text.font.q0 q0Var2;
        int i20;
        androidx.compose.ui.text.font.v0 v0Var2;
        int i21;
        androidx.compose.ui.text.font.y yVar2;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        boolean z11;
        int i34;
        int i35;
        int i36;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var2;
        final androidx.compose.ui.text.style.l lVar2;
        final int i37;
        final int i38;
        final Function1 function12;
        final androidx.compose.ui.text.v4 v4Var2;
        final boolean z12;
        final long j16;
        final androidx.compose.ui.text.font.q0 q0Var3;
        final long j17;
        final androidx.compose.ui.text.font.v0 v0Var3;
        final androidx.compose.ui.text.font.y yVar3;
        final long j18;
        final androidx.compose.ui.text.style.n nVar2;
        final long j19;
        androidx.compose.runtime.o7 o7VarC0;
        long j20;
        long j21;
        int i39;
        int i40;
        Function1 function13;
        androidx.compose.ui.text.v4 v4Var3;
        androidx.compose.ui.g0 g0Var3;
        androidx.compose.ui.text.style.l lVar3;
        int i41;
        androidx.compose.ui.text.style.n nVar3;
        androidx.compose.ui.text.font.y yVar4;
        Function1 function14;
        int i42;
        long j22;
        boolean z13;
        long j23;
        androidx.compose.ui.text.font.q0 q0Var4;
        long j24;
        androidx.compose.ui.text.font.v0 v0Var4;
        long j25;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1968784669);
        if ((i14 & 1) != 0) {
            i15 = i12 | 6;
        } else if ((i12 & 6) == 0) {
            i15 = (h0VarA0.M(str) ? 4 : 2) | i12;
        } else {
            i15 = i12;
        }
        int i43 = i14 & 2;
        if (i43 != 0) {
            i15 |= 48;
        } else {
            if ((i12 & 48) == 0) {
                i15 |= h0VarA0.M(g0Var) ? 32 : 16;
            }
            i16 = i14 & 4;
            if (i16 == 0) {
                i17 = i15 | androidx.media3.exoplayer.i5.R0;
                j14 = j10;
            } else {
                int i44 = i15;
                j14 = j10;
                if ((i12 & androidx.media3.exoplayer.i5.R0) == 0) {
                    i44 |= h0VarA0.U(j14) ? 256 : 128;
                }
                i17 = i44;
            }
            i18 = i14 & 8;
            if (i18 == 0) {
                i17 |= 3072;
                j15 = j11;
            } else {
                j15 = j11;
                if ((i12 & 3072) == 0) {
                    i17 |= h0VarA0.U(j15) ? 2048 : 1024;
                }
            }
            i19 = i14 & 16;
            if (i19 == 0) {
                i17 |= 24576;
            } else {
                if ((i12 & 24576) == 0) {
                    q0Var2 = q0Var;
                    i17 |= h0VarA0.M(q0Var2) ? 16384 : 8192;
                }
                i20 = i14 & 32;
                int i45 = 65536;
                if (i20 != 0) {
                    i17 |= n.c.f61245m;
                    v0Var2 = v0Var;
                } else {
                    v0Var2 = v0Var;
                    if ((i12 & n.c.f61245m) == 0) {
                        i17 |= h0VarA0.M(v0Var2) ? 131072 : 65536;
                    }
                }
                i21 = i14 & 64;
                if (i21 != 0) {
                    i17 |= 1572864;
                    yVar2 = yVar;
                } else {
                    yVar2 = yVar;
                    if ((i12 & 1572864) == 0) {
                        i17 |= h0VarA0.M(yVar2) ? 1048576 : 524288;
                    }
                }
                i22 = i14 & 128;
                if (i22 != 0) {
                    i17 |= 12582912;
                } else {
                    if ((i12 & 12582912) == 0) {
                        i23 = i17 | (h0VarA0.U(j12) ? 8388608 : 4194304);
                    }
                    i24 = i14 & 256;
                    if (i24 == 0) {
                        i23 |= 100663296;
                    } else {
                        if ((i12 & 100663296) == 0) {
                            i25 = i24;
                            i23 |= h0VarA0.M(nVar) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        i26 = i14 & 512;
                        if (i26 != 0) {
                            i23 |= 805306368;
                            i27 = i26;
                        } else if ((i12 & 805306368) == 0) {
                            i27 = i26;
                            i23 |= h0VarA0.M(lVar) ? 536870912 : 268435456;
                        } else {
                            i27 = i26;
                        }
                        i28 = i23;
                        i29 = i14 & 1024;
                        if (i29 != 0) {
                            i30 = i13 | 6;
                        } else if ((i13 & 6) == 0) {
                            i30 = i13 | (h0VarA0.U(j13) ? 4 : 2);
                        } else {
                            i30 = i13;
                        }
                        i31 = i14 & 2048;
                        if (i31 != 0) {
                            i30 |= 48;
                            i32 = i31;
                        } else if ((i13 & 48) == 0) {
                            i32 = i31;
                            i30 |= h0VarA0.T(i10) ? 32 : 16;
                        } else {
                            i32 = i31;
                        }
                        int i46 = i30;
                        i33 = i14 & 4096;
                        if (i33 != 0) {
                            i46 |= androidx.media3.exoplayer.i5.R0;
                        } else {
                            if ((i13 & androidx.media3.exoplayer.i5.R0) == 0) {
                                z11 = z10;
                                i46 |= h0VarA0.P(z11) ? 256 : 128;
                            }
                            i34 = i14 & 8192;
                            if (i34 == 0) {
                                i35 = i46 | 3072;
                            } else {
                                int i47 = i46;
                                if ((i13 & 3072) == 0) {
                                    i35 = i47 | (h0VarA0.T(i11) ? 2048 : 1024);
                                } else {
                                    i35 = i47;
                                }
                            }
                            i36 = i14 & 16384;
                            if (i36 != 0) {
                                if ((i13 & 24576) == 0) {
                                    i35 |= h0VarA0.t0(function1) ? 16384 : 8192;
                                }
                                if ((i13 & n.c.f61245m) == 0) {
                                    if ((i14 & 32768) == 0 && h0VarA0.M(v4Var)) {
                                        i45 = 131072;
                                    }
                                    i35 |= i45;
                                }
                                if (h0VarA0.r(((i28 & 306783379) == 306783378 && (74899 & i35) == 74898) ? false : true, i28 & 1)) {
                                    h0VarA0.u0();
                                    if ((i12 & 1) == 0 || h0VarA0.H()) {
                                        androidx.compose.ui.g0 g0Var4 = i43 != 0 ? androidx.compose.ui.g0.O : g0Var;
                                        if (i16 != 0) {
                                            androidx.compose.ui.graphics.h2.f32494b.getClass();
                                            j14 = androidx.compose.ui.graphics.h2.f32507o;
                                        }
                                        if (i18 != 0) {
                                            androidx.compose.ui.unit.a0.f37194b.getClass();
                                            j15 = androidx.compose.ui.unit.a0.f37196d;
                                        }
                                        if (i19 != 0) {
                                            q0Var2 = null;
                                        }
                                        if (i20 != 0) {
                                            v0Var2 = null;
                                        }
                                        if (i21 != 0) {
                                            yVar2 = null;
                                        }
                                        if (i22 != 0) {
                                            androidx.compose.ui.unit.a0.f37194b.getClass();
                                            j20 = androidx.compose.ui.unit.a0.f37196d;
                                        } else {
                                            j20 = j12;
                                        }
                                        androidx.compose.ui.text.style.n nVar4 = i25 != 0 ? null : nVar;
                                        androidx.compose.ui.text.style.l lVar4 = i27 == 0 ? lVar : null;
                                        if (i29 != 0) {
                                            androidx.compose.ui.unit.a0.f37194b.getClass();
                                            j21 = androidx.compose.ui.unit.a0.f37196d;
                                        } else {
                                            j21 = j13;
                                        }
                                        if (i32 != 0) {
                                            androidx.compose.ui.text.style.z.f37097b.getClass();
                                            i39 = androidx.compose.ui.text.style.z.f37098c;
                                        } else {
                                            i39 = i10;
                                        }
                                        boolean z14 = i33 == 0 ? z11 : true;
                                        int i48 = i34 != 0 ? Integer.MAX_VALUE : i11;
                                        if (i36 != 0) {
                                            Object objR0 = h0VarA0.r0();
                                            i40 = -458753;
                                            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                                objR0 = new j50();
                                                h0VarA0.h0(objR0);
                                            }
                                            function13 = (Function1) objR0;
                                        } else {
                                            i40 = -458753;
                                            function13 = function1;
                                        }
                                        if ((i14 & 32768) != 0) {
                                            i35 &= i40;
                                            v4Var3 = (androidx.compose.ui.text.v4) h0VarA0.f0(f26353a);
                                            lVar3 = lVar4;
                                            i41 = i39;
                                            g0Var3 = g0Var4;
                                        } else {
                                            v4Var3 = v4Var;
                                            g0Var3 = g0Var4;
                                            lVar3 = lVar4;
                                            i41 = i39;
                                        }
                                        nVar3 = nVar4;
                                        yVar4 = yVar2;
                                        function14 = function13;
                                        long j26 = j20;
                                        i42 = i48;
                                        j22 = j14;
                                        z13 = z14;
                                        j23 = j21;
                                        long j27 = j15;
                                        q0Var4 = q0Var2;
                                        j24 = j27;
                                        v0Var4 = v0Var2;
                                        j25 = j26;
                                    } else {
                                        h0VarA0.E();
                                        if ((i14 & 32768) != 0) {
                                            i35 &= -458753;
                                        }
                                        long j28 = j15;
                                        q0Var4 = q0Var2;
                                        j24 = j28;
                                        g0Var3 = g0Var;
                                        nVar3 = nVar;
                                        lVar3 = lVar;
                                        j23 = j13;
                                        i41 = i10;
                                        i42 = i11;
                                        function14 = function1;
                                        v4Var3 = v4Var;
                                        z13 = z11;
                                        j22 = j14;
                                        v0Var4 = v0Var2;
                                        yVar4 = yVar2;
                                        j25 = j12;
                                    }
                                    h0VarA0.i0();
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.Q(1968784669, i28, i35, "androidx.compose.material3.Text (Text.kt:373)");
                                    }
                                    int i49 = i28 << 3;
                                    int i50 = (i28 & androidx.media3.exoplayer.analytics.b.f50371b0) | (57344 & i49) | (458752 & i49) | (3670016 & i49) | (29360128 & i49) | (234881024 & i49) | (i49 & androidx.media3.common.z.J);
                                    int i51 = i35 << 3;
                                    int i52 = ((i28 >> 27) & 14) | n.c.f61245m | (i51 & org.objectweb.asm.w.Y1) | (i51 & 896) | (i51 & 7168) | (i51 & 57344);
                                    int i53 = i35 << 6;
                                    h0Var2 = h0VarA0;
                                    t(str, g0Var3, j22, null, j24, q0Var4, v0Var4, yVar4, j25, nVar3, lVar3, j23, i41, z13, i42, 1, function14, v4Var3, h0Var2, i50, i52 | (3670016 & i53) | (i53 & 29360128), 8);
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.P();
                                    }
                                    g0Var2 = g0Var3;
                                    j16 = j22;
                                    j17 = j24;
                                    q0Var3 = q0Var4;
                                    v0Var3 = v0Var4;
                                    yVar3 = yVar4;
                                    j18 = j25;
                                    nVar2 = nVar3;
                                    lVar2 = lVar3;
                                    j19 = j23;
                                    i37 = i41;
                                    z12 = z13;
                                    i38 = i42;
                                    function12 = function14;
                                    v4Var2 = v4Var3;
                                } else {
                                    h0Var2 = h0VarA0;
                                    h0Var2.E();
                                    g0Var2 = g0Var;
                                    lVar2 = lVar;
                                    i37 = i10;
                                    i38 = i11;
                                    function12 = function1;
                                    v4Var2 = v4Var;
                                    z12 = z11;
                                    j16 = j14;
                                    q0Var3 = q0Var2;
                                    j17 = j15;
                                    v0Var3 = v0Var2;
                                    yVar3 = yVar2;
                                    j18 = j12;
                                    nVar2 = nVar;
                                    j19 = j13;
                                }
                                o7VarC0 = h0Var2.c0();
                                if (o7VarC0 != null) {
                                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.k50
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return q50.F(str, g0Var2, j16, j17, q0Var3, v0Var3, yVar3, j18, nVar2, lVar2, j19, i37, z12, i38, function12, v4Var2, i12, i13, i14, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            i35 |= 24576;
                            if ((i13 & n.c.f61245m) == 0) {
                            }
                            if (h0VarA0.r(((i28 & 306783379) == 306783378 && (74899 & i35) == 74898) ? false : true, i28 & 1)) {
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 != null) {
                            }
                        }
                        z11 = z10;
                        i34 = i14 & 8192;
                        if (i34 == 0) {
                        }
                        i36 = i14 & 16384;
                        if (i36 != 0) {
                        }
                        if ((i13 & n.c.f61245m) == 0) {
                        }
                        if (h0VarA0.r(((i28 & 306783379) == 306783378 && (74899 & i35) == 74898) ? false : true, i28 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                        }
                    }
                    i25 = i24;
                    i26 = i14 & 512;
                    if (i26 != 0) {
                    }
                    i28 = i23;
                    i29 = i14 & 1024;
                    if (i29 != 0) {
                    }
                    i31 = i14 & 2048;
                    if (i31 != 0) {
                    }
                    int i462 = i30;
                    i33 = i14 & 4096;
                    if (i33 != 0) {
                    }
                    z11 = z10;
                    i34 = i14 & 8192;
                    if (i34 == 0) {
                    }
                    i36 = i14 & 16384;
                    if (i36 != 0) {
                    }
                    if ((i13 & n.c.f61245m) == 0) {
                    }
                    if (h0VarA0.r(((i28 & 306783379) == 306783378 && (74899 & i35) == 74898) ? false : true, i28 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                i23 = i17;
                i24 = i14 & 256;
                if (i24 == 0) {
                }
                i25 = i24;
                i26 = i14 & 512;
                if (i26 != 0) {
                }
                i28 = i23;
                i29 = i14 & 1024;
                if (i29 != 0) {
                }
                i31 = i14 & 2048;
                if (i31 != 0) {
                }
                int i4622 = i30;
                i33 = i14 & 4096;
                if (i33 != 0) {
                }
                z11 = z10;
                i34 = i14 & 8192;
                if (i34 == 0) {
                }
                i36 = i14 & 16384;
                if (i36 != 0) {
                }
                if ((i13 & n.c.f61245m) == 0) {
                }
                if (h0VarA0.r(((i28 & 306783379) == 306783378 && (74899 & i35) == 74898) ? false : true, i28 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            q0Var2 = q0Var;
            i20 = i14 & 32;
            int i452 = 65536;
            if (i20 != 0) {
            }
            i21 = i14 & 64;
            if (i21 != 0) {
            }
            i22 = i14 & 128;
            if (i22 != 0) {
            }
            i23 = i17;
            i24 = i14 & 256;
            if (i24 == 0) {
            }
            i25 = i24;
            i26 = i14 & 512;
            if (i26 != 0) {
            }
            i28 = i23;
            i29 = i14 & 1024;
            if (i29 != 0) {
            }
            i31 = i14 & 2048;
            if (i31 != 0) {
            }
            int i46222 = i30;
            i33 = i14 & 4096;
            if (i33 != 0) {
            }
            z11 = z10;
            i34 = i14 & 8192;
            if (i34 == 0) {
            }
            i36 = i14 & 16384;
            if (i36 != 0) {
            }
            if ((i13 & n.c.f61245m) == 0) {
            }
            if (h0VarA0.r(((i28 & 306783379) == 306783378 && (74899 & i35) == 74898) ? false : true, i28 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        i16 = i14 & 4;
        if (i16 == 0) {
        }
        i18 = i14 & 8;
        if (i18 == 0) {
        }
        i19 = i14 & 16;
        if (i19 == 0) {
        }
        q0Var2 = q0Var;
        i20 = i14 & 32;
        int i4522 = 65536;
        if (i20 != 0) {
        }
        i21 = i14 & 64;
        if (i21 != 0) {
        }
        i22 = i14 & 128;
        if (i22 != 0) {
        }
        i23 = i17;
        i24 = i14 & 256;
        if (i24 == 0) {
        }
        i25 = i24;
        i26 = i14 & 512;
        if (i26 != 0) {
        }
        i28 = i23;
        i29 = i14 & 1024;
        if (i29 != 0) {
        }
        i31 = i14 & 2048;
        if (i31 != 0) {
        }
        int i462222 = i30;
        i33 = i14 & 4096;
        if (i33 != 0) {
        }
        z11 = z10;
        i34 = i14 & 8192;
        if (i34 == 0) {
        }
        i36 = i14 & 16384;
        if (i36 != 0) {
        }
        if ((i13 & n.c.f61245m) == 0) {
        }
        if (h0VarA0.r(((i28 & 306783379) == 306783378 && (74899 & i35) == 74898) ? false : true, i28 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    private static final Unit w(androidx.compose.ui.text.m4 m4Var) {
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x(androidx.compose.ui.text.f fVar, androidx.compose.ui.g0 g0Var, long j10, long j11, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.y yVar, long j12, androidx.compose.ui.text.style.n nVar, androidx.compose.ui.text.style.l lVar, long j13, int i10, boolean z10, int i11, int i12, Map map, Function1 function1, androidx.compose.ui.text.v4 v4Var, int i13, int i14, int i15, androidx.compose.runtime.h0 h0Var, int i16) {
        s(fVar, g0Var, j10, j11, q0Var, v0Var, yVar, j12, nVar, lVar, j13, i10, z10, i11, i12, map, function1, v4Var, h0Var, androidx.compose.runtime.n6.a(i13 | 1), androidx.compose.runtime.n6.a(i14), i15);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y(String str, androidx.compose.ui.g0 g0Var, long j10, androidx.compose.foundation.text.m6 m6Var, long j11, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.y yVar, long j12, androidx.compose.ui.text.style.n nVar, androidx.compose.ui.text.style.l lVar, long j13, int i10, boolean z10, int i11, int i12, Function1 function1, androidx.compose.ui.text.v4 v4Var, int i13, int i14, int i15, androidx.compose.runtime.h0 h0Var, int i16) {
        t(str, g0Var, j10, m6Var, j11, q0Var, v0Var, yVar, j12, nVar, lVar, j13, i10, z10, i11, i12, function1, v4Var, h0Var, androidx.compose.runtime.n6.a(i13 | 1), androidx.compose.runtime.n6.a(i14), i15);
        return Unit.f107790a;
    }

    private static final Unit z(androidx.compose.ui.text.m4 m4Var) {
        return Unit.f107790a;
    }
}