package androidx.compose.foundation.text.input.internal;

import android.content.ClipData;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.text.Spanned;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.view.inputmethod.ExtractedText;
import androidx.compose.ui.text.f;
import androidx.compose.ui.text.font.y;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import v.h;

/* JADX INFO: compiled from: StatelessInputConnection.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001d\u0010\b\u001a\u00020\u0007*\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\b\b\u0010\t\u001a%\u0010\u000f\u001a\u0014\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\r0\fj\u0002`\u000e\u0018\u00010\u000b*\u00020\nH\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0015\u0010\u0012\u001a\u0004\u0018\u00010\r*\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0015*\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0013\u0010\u0019\u001a\u00020\u0015*\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001f\"\u001a\u0010%\u001a\u00020 8\u0000X\u0081T¢\u0006\f\n\u0004\b!\u0010\"\u0012\u0004\b#\u0010$\"\u0014\u0010'\u001a\u00020\u001b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b#\u0010&\"\u0014\u0010(\u001a\u00020\u001b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010&\"\u0014\u0010)\u001a\u00020\u001b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010&¨\u0006*"}, d2 = {"Landroidx/compose/foundation/text/input/m;", "Landroid/view/inputmethod/ExtractedText;", "f", "(Landroidx/compose/foundation/text/input/m;)Landroid/view/inputmethod/ExtractedText;", "Landroidx/core/view/inputmethod/d;", "Landroid/os/Bundle;", "extras", "Lv/h;", "i", "(Landroidx/core/view/inputmethod/d;Landroid/os/Bundle;)Lv/h;", "Landroid/text/Spanned;", "", "Landroidx/compose/ui/text/f$e;", "Landroidx/compose/ui/text/f$a;", "Landroidx/compose/foundation/text/input/PlacedAnnotation;", "e", "(Landroid/text/Spanned;)Ljava/util/List;", "", "d", "(Ljava/lang/Object;)Landroidx/compose/ui/text/f$a;", "Landroid/text/style/StyleSpan;", "Landroidx/compose/ui/text/z3;", "g", "(Landroid/text/style/StyleSpan;)Landroidx/compose/ui/text/z3;", "Landroid/text/style/TypefaceSpan;", "h", "(Landroid/text/style/TypefaceSpan;)Landroidx/compose/ui/text/z3;", "", "familyName", "Landroidx/compose/ui/text/font/y;", "c", "(Ljava/lang/String;)Landroidx/compose/ui/text/font/y;", "", "a", "Z", "b", "()V", "SIC_DEBUG", "Ljava/lang/String;", "STATELESS_TAG", "DEBUG_CLASS", "EXTRA_INPUT_CONTENT_INFO", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStatelessInputConnection.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StatelessInputConnection.android.kt\nandroidx/compose/foundation/text/input/internal/StatelessInputConnection_androidKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,661:1\n13472#2,2:662\n1#3:664\n*S KotlinDebug\n*F\n+ 1 StatelessInputConnection.android.kt\nandroidx/compose/foundation/text/input/internal/StatelessInputConnection_androidKt\n*L\n571#1:662,2\n*E\n"})
public final class x4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f14565a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final String f14566b = "StatelessIC";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final String f14567c = "StatelessInputConnection";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final String f14568d = "EXTRA_INPUT_CONTENT_INFO";

    @androidx.annotation.m1
    public static /* synthetic */ void b() {
    }

    private static final androidx.compose.ui.text.font.y c(String str) {
        if (str != null && str.length() != 0) {
            Typeface typefaceCreate = Typeface.create(str, 0);
            Typeface typeface = Typeface.DEFAULT;
            if (Intrinsics.g(typefaceCreate, typeface) || Intrinsics.g(typefaceCreate, Typeface.create(typeface, 0))) {
                typefaceCreate = null;
            }
            if (typefaceCreate != null) {
                return androidx.compose.ui.text.font.m.a(typefaceCreate);
            }
        }
        return null;
    }

    private static final f.a d(Object obj) {
        if (obj instanceof BackgroundColorSpan) {
            return new androidx.compose.ui.text.z3(0L, 0L, (androidx.compose.ui.text.font.v0) null, (androidx.compose.ui.text.font.q0) null, (androidx.compose.ui.text.font.r0) null, (androidx.compose.ui.text.font.y) null, (String) null, 0L, (androidx.compose.ui.text.style.a) null, (androidx.compose.ui.text.style.u) null, (a1.e) null, androidx.compose.ui.graphics.j2.b(((BackgroundColorSpan) obj).getBackgroundColor()), (androidx.compose.ui.text.style.n) null, (androidx.compose.ui.graphics.h5) null, (androidx.compose.ui.text.z0) null, (androidx.compose.ui.graphics.drawscope.i) null, 63487, (DefaultConstructorMarker) null);
        }
        if (obj instanceof ForegroundColorSpan) {
            return new androidx.compose.ui.text.z3(androidx.compose.ui.graphics.j2.b(((ForegroundColorSpan) obj).getForegroundColor()), 0L, (androidx.compose.ui.text.font.v0) null, (androidx.compose.ui.text.font.q0) null, (androidx.compose.ui.text.font.r0) null, (androidx.compose.ui.text.font.y) null, (String) null, 0L, (androidx.compose.ui.text.style.a) null, (androidx.compose.ui.text.style.u) null, (a1.e) null, 0L, (androidx.compose.ui.text.style.n) null, (androidx.compose.ui.graphics.h5) null, (androidx.compose.ui.text.z0) null, (androidx.compose.ui.graphics.drawscope.i) null, androidx.media3.extractor.f1.f55370l, (DefaultConstructorMarker) null);
        }
        if (obj instanceof StrikethroughSpan) {
            androidx.compose.ui.text.style.n.f37056b.getClass();
            return new androidx.compose.ui.text.z3(0L, 0L, (androidx.compose.ui.text.font.v0) null, (androidx.compose.ui.text.font.q0) null, (androidx.compose.ui.text.font.r0) null, (androidx.compose.ui.text.font.y) null, (String) null, 0L, (androidx.compose.ui.text.style.a) null, (androidx.compose.ui.text.style.u) null, (a1.e) null, 0L, androidx.compose.ui.text.style.n.f37060f, (androidx.compose.ui.graphics.h5) null, (androidx.compose.ui.text.z0) null, (androidx.compose.ui.graphics.drawscope.i) null, 61439, (DefaultConstructorMarker) null);
        }
        if (obj instanceof StyleSpan) {
            return g((StyleSpan) obj);
        }
        if (obj instanceof TypefaceSpan) {
            return h((TypefaceSpan) obj);
        }
        if (!(obj instanceof UnderlineSpan)) {
            return null;
        }
        androidx.compose.ui.text.style.n.f37056b.getClass();
        return new androidx.compose.ui.text.z3(0L, 0L, (androidx.compose.ui.text.font.v0) null, (androidx.compose.ui.text.font.q0) null, (androidx.compose.ui.text.font.r0) null, (androidx.compose.ui.text.font.y) null, (String) null, 0L, (androidx.compose.ui.text.style.a) null, (androidx.compose.ui.text.style.u) null, (a1.e) null, 0L, androidx.compose.ui.text.style.n.f37059e, (androidx.compose.ui.graphics.h5) null, (androidx.compose.ui.text.z0) null, (androidx.compose.ui.graphics.drawscope.i) null, 61439, (DefaultConstructorMarker) null);
    }

    @qd.m
    @androidx.annotation.m1
    public static final List<f.e<f.a>> e(@qd.l Spanned spanned) {
        ArrayList arrayList = null;
        for (Object obj : spanned.getSpans(0, spanned.length(), Object.class)) {
            f.a aVarD = d(obj);
            if (aVarD != null) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(new f.e<>(aVarD, spanned.getSpanStart(obj), spanned.getSpanEnd(obj)));
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExtractedText f(androidx.compose.foundation.text.input.m mVar) {
        ExtractedText extractedText = new ExtractedText();
        extractedText.text = mVar;
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = mVar.length();
        extractedText.partialStartOffset = -1;
        extractedText.selectionStart = androidx.compose.ui.text.t4.l(mVar.h());
        extractedText.selectionEnd = androidx.compose.ui.text.t4.k(mVar.h());
        extractedText.flags = !StringsKt.m3(mVar, '\n', false, 2, null) ? 1 : 0;
        return extractedText;
    }

    private static final androidx.compose.ui.text.z3 g(StyleSpan styleSpan) {
        int style = styleSpan.getStyle();
        if (style == 1) {
            androidx.compose.ui.text.font.v0.f36556b.getClass();
            return new androidx.compose.ui.text.z3(0L, 0L, androidx.compose.ui.text.font.v0.f36573s, (androidx.compose.ui.text.font.q0) null, (androidx.compose.ui.text.font.r0) null, (androidx.compose.ui.text.font.y) null, (String) null, 0L, (androidx.compose.ui.text.style.a) null, (androidx.compose.ui.text.style.u) null, (a1.e) null, 0L, (androidx.compose.ui.text.style.n) null, (androidx.compose.ui.graphics.h5) null, (androidx.compose.ui.text.z0) null, (androidx.compose.ui.graphics.drawscope.i) null, 65531, (DefaultConstructorMarker) null);
        }
        if (style == 2) {
            androidx.compose.ui.text.font.q0.f36507b.getClass();
            return new androidx.compose.ui.text.z3(0L, 0L, (androidx.compose.ui.text.font.v0) null, androidx.compose.ui.text.font.q0.c(androidx.compose.ui.text.font.q0.f36509d), (androidx.compose.ui.text.font.r0) null, (androidx.compose.ui.text.font.y) null, (String) null, 0L, (androidx.compose.ui.text.style.a) null, (androidx.compose.ui.text.style.u) null, (a1.e) null, 0L, (androidx.compose.ui.text.style.n) null, (androidx.compose.ui.graphics.h5) null, (androidx.compose.ui.text.z0) null, (androidx.compose.ui.graphics.drawscope.i) null, 65527, (DefaultConstructorMarker) null);
        }
        if (style != 3) {
            return null;
        }
        androidx.compose.ui.text.font.v0.f36556b.getClass();
        androidx.compose.ui.text.font.v0 v0Var = androidx.compose.ui.text.font.v0.f36573s;
        androidx.compose.ui.text.font.q0.f36507b.getClass();
        return new androidx.compose.ui.text.z3(0L, 0L, v0Var, androidx.compose.ui.text.font.q0.c(androidx.compose.ui.text.font.q0.f36509d), (androidx.compose.ui.text.font.r0) null, (androidx.compose.ui.text.font.y) null, (String) null, 0L, (androidx.compose.ui.text.style.a) null, (androidx.compose.ui.text.style.u) null, (a1.e) null, 0L, (androidx.compose.ui.text.style.n) null, (androidx.compose.ui.graphics.h5) null, (androidx.compose.ui.text.z0) null, (androidx.compose.ui.graphics.drawscope.i) null, 65523, (DefaultConstructorMarker) null);
    }

    private static final androidx.compose.ui.text.z3 h(TypefaceSpan typefaceSpan) {
        androidx.compose.ui.text.font.y yVarC;
        String family = typefaceSpan.getFamily();
        y.a aVar = androidx.compose.ui.text.font.y.f36592b;
        aVar.getClass();
        if (Intrinsics.g(family, androidx.compose.ui.text.font.y.f36598h.n())) {
            aVar.getClass();
            yVarC = androidx.compose.ui.text.font.y.f36598h;
        } else {
            aVar.getClass();
            if (Intrinsics.g(family, androidx.compose.ui.text.font.y.f36597g.n())) {
                aVar.getClass();
                yVarC = androidx.compose.ui.text.font.y.f36597g;
            } else {
                aVar.getClass();
                if (Intrinsics.g(family, androidx.compose.ui.text.font.y.f36595e.n())) {
                    aVar.getClass();
                    yVarC = androidx.compose.ui.text.font.y.f36595e;
                } else {
                    aVar.getClass();
                    if (Intrinsics.g(family, androidx.compose.ui.text.font.y.f36596f.n())) {
                        aVar.getClass();
                        yVarC = androidx.compose.ui.text.font.y.f36596f;
                    } else {
                        yVarC = c(typefaceSpan.getFamily());
                    }
                }
            }
        }
        return new androidx.compose.ui.text.z3(0L, 0L, (androidx.compose.ui.text.font.v0) null, (androidx.compose.ui.text.font.q0) null, (androidx.compose.ui.text.font.r0) null, yVarC, (String) null, 0L, (androidx.compose.ui.text.style.a) null, (androidx.compose.ui.text.style.u) null, (a1.e) null, 0L, (androidx.compose.ui.text.style.n) null, (androidx.compose.ui.graphics.h5) null, (androidx.compose.ui.text.z0) null, (androidx.compose.ui.graphics.drawscope.i) null, 65503, (DefaultConstructorMarker) null);
    }

    @qd.l
    public static final v.h i(@qd.l androidx.core.view.inputmethod.d dVar, @qd.m Bundle bundle) {
        androidx.compose.ui.platform.f1 f1Var = new androidx.compose.ui.platform.f1(new ClipData(dVar.b(), new ClipData.Item(dVar.a())));
        h.a.f119190b.getClass();
        int i10 = h.a.f119191c;
        androidx.compose.ui.platform.g1 g1Var = new androidx.compose.ui.platform.g1(dVar.b());
        Uri uriC = dVar.c();
        if (bundle == null) {
            bundle = Bundle.EMPTY;
        }
        return new v.h(f1Var, g1Var, i10, new v.b(uriC, bundle), null);
    }
}