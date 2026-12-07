package androidx.compose.foundation.text;

import androidx.compose.ui.text.font.y;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TextFieldDelegate.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u001a;\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a5\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\u0012H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\"\u0014\u0010\u0018\u001a\u00020\b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0017\"\u001a\u0010\u001d\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Landroidx/compose/ui/text/v4;", "style", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/text/font/y$b;", "fontFamilyResolver", "", "text", "", "maxLines", "Landroidx/compose/ui/unit/v;", "a", "(Landroidx/compose/ui/text/v4;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;Ljava/lang/String;I)J", "Landroidx/compose/ui/text/m4;", "layoutResult", "Landroidx/compose/ui/layout/j0;", "layoutCoordinates", "focusOffset", "Lkotlin/Function0;", "sizeForDefaultText", "Lo0/j;", "c", "(Landroidx/compose/ui/text/m4;Landroidx/compose/ui/layout/j0;ILkotlin/jvm/functions/Function0;)Lo0/j;", "I", "DefaultWidthCharCount", "b", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "EmptyTextReplacement", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextFieldDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldDelegate.kt\nandroidx/compose/foundation/text/TextFieldDelegateKt\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 7 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 8 Rect.kt\nandroidx/compose/ui/geometry/Rect\n+ 9 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n*L\n1#1,455:1\n30#2:456\n80#3:457\n90#3:459\n53#3,3:461\n60#3:465\n70#3:468\n53#3,3:470\n59#4:458\n30#5:460\n30#5:469\n65#6:464\n69#6:467\n23#7:466\n57#8,6:473\n33#9:479\n*S KotlinDebug\n*F\n+ 1 TextFieldDelegate.kt\nandroidx/compose/foundation/text/TextFieldDelegateKt\n*L\n91#1:456\n91#1:457\n449#1:459\n452#1:461,3\n453#1:465\n453#1:468\n453#1:470,3\n449#1:458\n452#1:460\n453#1:469\n453#1:464\n453#1:467\n453#1:466\n453#1:473,6\n453#1:479\n*E\n"})
public final class z6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f16102a = 10;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final String f16103b = StringsKt.v2("H", 10);

    public static final long a(@qd.l androidx.compose.ui.text.v4 v4Var, @qd.l androidx.compose.ui.unit.e eVar, @qd.l y.b bVar, @qd.l String str, int i10) {
        EmptyList emptyList = EmptyList.f107855a;
        androidx.compose.ui.text.style.z.f37097b.getClass();
        androidx.compose.ui.text.c cVar = (androidx.compose.ui.text.c) androidx.compose.ui.text.t0.j(str, v4Var, androidx.compose.ui.unit.d.b(0, 0, 0, 0, 15, null), eVar, bVar, emptyList, null, i10, androidx.compose.ui.text.style.z.f37098c, 64, null);
        return (((long) q6.a(cVar.b())) << 32) | (((long) q6.a(cVar.getHeight())) & 4294967295L);
    }

    public static /* synthetic */ long b(androidx.compose.ui.text.v4 v4Var, androidx.compose.ui.unit.e eVar, y.b bVar, String str, int i10, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            str = f16103b;
        }
        if ((i11 & 16) != 0) {
            i10 = 1;
        }
        return a(v4Var, eVar, bVar, str, i10);
    }

    @qd.l
    public static final o0.j c(@qd.l androidx.compose.ui.text.m4 m4Var, @qd.l androidx.compose.ui.layout.j0 j0Var, int i10, @qd.l Function0<androidx.compose.ui.unit.v> function0) {
        o0.j jVarD = i10 < m4Var.l().n().length() ? m4Var.d(i10) : i10 != 0 ? m4Var.d(i10 - 1) : new o0.j(0.0f, 0.0f, 1.0f, (int) (function0.invoke().q() & 4294967295L));
        long jJ0 = j0Var.j0((((long) Float.floatToRawIntBits(jVarD.B())) & 4294967295L) | (((long) Float.floatToRawIntBits(jVarD.t())) << 32));
        return o0.k.c((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jJ0 >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jJ0 & 4294967295L)))) & 4294967295L), (((long) Float.floatToRawIntBits(jVarD.j() - jVarD.B())) & 4294967295L) | (((long) Float.floatToRawIntBits(jVarD.x() - jVarD.t())) << 32));
    }

    @qd.l
    public static final String d() {
        return f16103b;
    }
}