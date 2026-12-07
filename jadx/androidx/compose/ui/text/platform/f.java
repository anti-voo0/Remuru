package androidx.compose.ui.text.platform;

import android.graphics.Typeface;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import androidx.compose.ui.text.b1;
import androidx.compose.ui.text.f;
import androidx.compose.ui.text.font.q0;
import androidx.compose.ui.text.font.r0;
import androidx.compose.ui.text.font.v0;
import androidx.compose.ui.text.v4;
import androidx.compose.ui.text.w0;
import androidx.compose.ui.text.y0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AndroidParagraphHelper.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000[\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\b\u0004*\u0001\u001c\u001a\u0089\u0001\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0014\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\b0\u00070\u00062\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00070\u00062\u0006\u0010\r\u001a\u00020\f2&\u0010\u0014\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u000e2\u0006\u0010\u0016\u001a\u00020\u0015H\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0013\u0010\u001a\u001a\u00020\u0015*\u00020\u0004H\u0000¢\u0006\u0004\b\u001a\u0010\u001b\"\u0014\u0010\u001e\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001d¨\u0006\u001f"}, d2 = {"", "text", "", "contextFontSize", "Landroidx/compose/ui/text/v4;", "contextTextStyle", "", "Landroidx/compose/ui/text/f$e;", "Landroidx/compose/ui/text/f$a;", "annotations", "Landroidx/compose/ui/text/w0;", "placeholders", "Landroidx/compose/ui/unit/e;", "density", "Lkotlin/Function4;", "Landroidx/compose/ui/text/font/y;", "Landroidx/compose/ui/text/font/v0;", "Landroidx/compose/ui/text/font/q0;", "Landroidx/compose/ui/text/font/r0;", "Landroid/graphics/Typeface;", "resolveTypeface", "", "useEmojiCompat", "", "a", "(Ljava/lang/String;FLandroidx/compose/ui/text/v4;Ljava/util/List;Ljava/util/List;Landroidx/compose/ui/unit/e;Lkotlin/jvm/functions/Function4;Z)Ljava/lang/CharSequence;", "b", "(Landroidx/compose/ui/text/v4;)Z", "androidx/compose/ui/text/platform/f$a", "Landroidx/compose/ui/text/platform/f$a;", "NoopSpan", "ui-text"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidParagraphHelper.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidParagraphHelper.android.kt\nandroidx/compose/ui/text/platform/AndroidParagraphHelper_androidKt\n+ 2 TextUnit.kt\nandroidx/compose/ui/unit/TextUnitKt\n*L\n1#1,145:1\n252#2:146\n*S KotlinDebug\n*F\n+ 1 AndroidParagraphHelper.android.kt\nandroidx/compose/ui/text/platform/AndroidParagraphHelper_androidKt\n*L\n79#1:146\n*E\n"})
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final a f36926a = new a();

    /* JADX INFO: compiled from: AndroidParagraphHelper.android.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"androidx/compose/ui/text/platform/f$a", "Landroid/text/style/CharacterStyle;", "Landroid/text/TextPaint;", "p0", "", "updateDrawState", "(Landroid/text/TextPaint;)V", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends CharacterStyle {
        a() {
        }

        @Override // android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
        }
    }

    @qd.l
    public static final CharSequence a(@qd.l String str, float f10, @qd.l v4 v4Var, @qd.l List<? extends f.e<? extends f.a>> list, @qd.l List<f.e<w0>> list2, @qd.l androidx.compose.ui.unit.e eVar, @qd.l Function4<? super androidx.compose.ui.text.font.y, ? super v0, ? super q0, ? super r0, ? extends Typeface> function4, boolean z10) {
        String str2;
        CharSequence charSequenceA;
        float f11;
        androidx.compose.ui.unit.e eVar2;
        int i10;
        y0 y0VarA;
        if (z10 && androidx.emoji2.text.g.q()) {
            b1 b1VarM = v4Var.M();
            androidx.compose.ui.text.w wVarD = (b1VarM == null || (y0VarA = b1VarM.a()) == null) ? null : androidx.compose.ui.text.w.d(y0VarA.b());
            androidx.compose.ui.text.w.f37133b.getClass();
            int i11 = androidx.compose.ui.text.w.f37136e;
            if (wVarD == null) {
                i10 = 0;
            } else {
                i10 = wVarD.j() == i11 ? 1 : 0;
            }
            str2 = str;
            charSequenceA = androidx.emoji2.text.g.c().A(str2, 0, str.length(), Integer.MAX_VALUE, i10);
            Intrinsics.m(charSequenceA);
        } else {
            str2 = str;
            charSequenceA = str2;
        }
        if (list.isEmpty() && list2.isEmpty()) {
            androidx.compose.ui.text.style.w wVarX = v4Var.X();
            androidx.compose.ui.text.style.w.f37081c.getClass();
            if (Intrinsics.g(wVarX, androidx.compose.ui.text.style.w.f37083e) && (v4Var.I() & 1095216660480L) == 0) {
                return charSequenceA;
            }
        }
        Spannable spannableString = charSequenceA instanceof Spannable ? (Spannable) charSequenceA : new SpannableString(charSequenceA);
        androidx.compose.ui.text.style.n nVarS = v4Var.S();
        androidx.compose.ui.text.style.n.f37056b.getClass();
        if (Intrinsics.g(nVarS, androidx.compose.ui.text.style.n.f37059e)) {
            b1.d.y(spannableString, f36926a, 0, str2.length());
        }
        if (b(v4Var) && v4Var.J() == null) {
            b1.d.v(spannableString, v4Var.I(), f10, eVar);
            f11 = f10;
            eVar2 = eVar;
        } else {
            androidx.compose.ui.text.style.j jVarJ = v4Var.J();
            if (jVarJ == null) {
                androidx.compose.ui.text.style.j.f37022d.getClass();
                jVarJ = androidx.compose.ui.text.style.j.f37024f;
            }
            f11 = f10;
            eVar2 = eVar;
            b1.d.u(spannableString, v4Var.I(), f11, eVar2, jVarJ);
        }
        b1.d.C(spannableString, v4Var.X(), f11, eVar2);
        b1.d.A(spannableString, v4Var, list, eVar2, function4);
        b1.d.m(spannableString, list, f11, eVar2, v4Var.X());
        b1.b.f(spannableString, list2, eVar2);
        return spannableString;
    }

    public static final boolean b(@qd.l v4 v4Var) {
        y0 y0VarA;
        b1 b1VarM = v4Var.M();
        if (b1VarM == null || (y0VarA = b1VarM.a()) == null) {
            return false;
        }
        return y0VarA.c();
    }
}