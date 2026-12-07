package androidx.compose.ui.text;

import android.graphics.Typeface;
import android.text.Editable;
import android.text.Html;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.AlignmentSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.SubscriptSpan;
import android.text.style.SuperscriptSpan;
import android.text.style.TypefaceSpan;
import android.text.style.URLSpan;
import android.text.style.UnderlineSpan;
import androidx.compose.ui.graphics.h5;
import androidx.compose.ui.text.c0;
import androidx.compose.ui.text.f;
import androidx.compose.ui.text.font.y;
import androidx.constraintlayout.core.motion.utils.v;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.xml.sax.XMLReader;

/* JADX INFO: compiled from: Html.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000q\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\n*\u0001(\u001a1\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\t\u001a+\u0010\u000b\u001a\u00020\u0007*\u00020\n2\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a/\u0010\u0010\u001a\u00020\u000f*\u00020\r2\u0006\u0010\u000e\u001a\u00020\n2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a?\u0010\u0017\u001a\u00020\u000f*\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0013\u0010\u001b\u001a\u00020\u001a*\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0015\u0010\u001f\u001a\u0004\u0018\u00010\u001e*\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 \u001a\u0013\u0010\"\u001a\u00020\u001e*\u00020!H\u0002¢\u0006\u0004\b\"\u0010#\u001a\u001b\u0010&\u001a\u0004\u0018\u00010%2\b\u0010$\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b&\u0010'\"\u0014\u0010*\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010)\"\u0014\u0010,\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010+\"\u0014\u0010-\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010+\"\u0014\u0010/\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\b.\u0010+\"\u0014\u00100\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\b&\u0010+¨\u00061"}, d2 = {"Landroidx/compose/ui/text/f$c;", "", "htmlString", "Landroidx/compose/ui/text/n4;", "linkStyles", "Landroidx/compose/ui/text/d0;", "linkInteractionListener", "Landroidx/compose/ui/text/f;", "c", "(Landroidx/compose/ui/text/f$c;Ljava/lang/String;Landroidx/compose/ui/text/n4;Landroidx/compose/ui/text/d0;)Landroidx/compose/ui/text/f;", "Landroid/text/Spanned;", "f", "(Landroid/text/Spanned;Landroidx/compose/ui/text/n4;Landroidx/compose/ui/text/d0;)Landroidx/compose/ui/text/f;", "Landroidx/compose/ui/text/f$b;", "spanned", "", "b", "(Landroidx/compose/ui/text/f$b;Landroid/text/Spanned;Landroidx/compose/ui/text/n4;Landroidx/compose/ui/text/d0;)V", "", "span", "", "start", "end", "a", "(Landroidx/compose/ui/text/f$b;Ljava/lang/Object;IILandroidx/compose/ui/text/n4;Landroidx/compose/ui/text/d0;)V", "Landroid/text/style/AlignmentSpan;", "Landroidx/compose/ui/text/u0;", "h", "(Landroid/text/style/AlignmentSpan;)Landroidx/compose/ui/text/u0;", "Landroid/text/style/StyleSpan;", "Landroidx/compose/ui/text/z3;", "i", "(Landroid/text/style/StyleSpan;)Landroidx/compose/ui/text/z3;", "Landroid/text/style/TypefaceSpan;", "j", "(Landroid/text/style/TypefaceSpan;)Landroidx/compose/ui/text/z3;", "familyName", "Landroidx/compose/ui/text/font/y;", "e", "(Ljava/lang/String;)Landroidx/compose/ui/text/font/y;", "androidx/compose/ui/text/y$a", "Landroidx/compose/ui/text/y$a;", "TagHandler", "Ljava/lang/String;", "ContentHandlerReplacementTag", "AnnotationTag", "d", "Li", "Ul", "ui-text"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHtml.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Html.android.kt\nandroidx/compose/ui/text/Html_androidKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 TextUnit.kt\nandroidx/compose/ui/unit/TextUnit\n*L\n1#1,378:1\n1#2:379\n13472#3,2:380\n173#4,2:382\n*S KotlinDebug\n*F\n+ 1 Html.android.kt\nandroidx/compose/ui/text/Html_androidKt\n*L\n115#1:380,2\n145#1:382,2\n*E\n"})
public final class y {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final String f37154b = "ContentHandlerReplacementTag";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final String f37155c = "annotation";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final String f37156d = "li";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final String f37157e = "ul";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final a f37153a = new a();

    /* JADX INFO: compiled from: Html.android.kt */
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J5\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"androidx/compose/ui/text/y$a", "Landroid/text/Html$TagHandler;", "", "opening", "", "tag", "Landroid/text/Editable;", "output", "Lorg/xml/sax/XMLReader;", "xmlReader", "", "handleTag", "(ZLjava/lang/String;Landroid/text/Editable;Lorg/xml/sax/XMLReader;)V", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements Html.TagHandler {
        a() {
        }

        @Override // android.text.Html.TagHandler
        public void handleTag(boolean z10, String str, Editable editable, XMLReader xMLReader) {
            if (xMLReader == null || editable == null || !z10 || !Intrinsics.g(str, "ContentHandlerReplacementTag")) {
                return;
            }
            xMLReader.setContentHandler(new m(xMLReader.getContentHandler(), editable));
        }
    }

    /* JADX INFO: compiled from: Html.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f37158a;

        static {
            int[] iArr = new int[Layout.Alignment.values().length];
            try {
                iArr[Layout.Alignment.ALIGN_NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Layout.Alignment.ALIGN_CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Layout.Alignment.ALIGN_OPPOSITE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f37158a = iArr;
        }
    }

    private static final void a(f.b bVar, Object obj, int i10, int i11, n4 n4Var, d0 d0Var) {
        String url;
        if (obj instanceof AbsoluteSizeSpan) {
            return;
        }
        if (obj instanceof AlignmentSpan) {
            bVar.f(h((AlignmentSpan) obj), i10, i11);
            return;
        }
        if (obj instanceof n) {
            n nVar = (n) obj;
            bVar.e(nVar.a(), nVar.b(), i10, i11);
            return;
        }
        if (obj instanceof BackgroundColorSpan) {
            bVar.g(new z3(0L, 0L, (androidx.compose.ui.text.font.v0) null, (androidx.compose.ui.text.font.q0) null, (androidx.compose.ui.text.font.r0) null, (androidx.compose.ui.text.font.y) null, (String) null, 0L, (androidx.compose.ui.text.style.a) null, (androidx.compose.ui.text.style.u) null, (a1.e) null, androidx.compose.ui.graphics.j2.b(((BackgroundColorSpan) obj).getBackgroundColor()), (androidx.compose.ui.text.style.n) null, (h5) null, (z0) null, (androidx.compose.ui.graphics.drawscope.i) null, 63487, (DefaultConstructorMarker) null), i10, i11);
            return;
        }
        if (obj instanceof q) {
            p.f36884h.getClass();
            long jB = p.b();
            q qVar = (q) obj;
            int iG = qVar.g();
            androidx.compose.ui.unit.b0.b(jB);
            bVar.b(qVar.f(), androidx.compose.ui.unit.b0.v(1095216660480L & jB, androidx.compose.ui.unit.a0.n(jB) * iG), i10, i11);
            return;
        }
        if (obj instanceof ForegroundColorSpan) {
            bVar.g(new z3(androidx.compose.ui.graphics.j2.b(((ForegroundColorSpan) obj).getForegroundColor()), 0L, (androidx.compose.ui.text.font.v0) null, (androidx.compose.ui.text.font.q0) null, (androidx.compose.ui.text.font.r0) null, (androidx.compose.ui.text.font.y) null, (String) null, 0L, (androidx.compose.ui.text.style.a) null, (androidx.compose.ui.text.style.u) null, (a1.e) null, 0L, (androidx.compose.ui.text.style.n) null, (h5) null, (z0) null, (androidx.compose.ui.graphics.drawscope.i) null, androidx.media3.extractor.f1.f55370l, (DefaultConstructorMarker) null), i10, i11);
            return;
        }
        if (obj instanceof RelativeSizeSpan) {
            bVar.g(new z3(0L, androidx.compose.ui.unit.b0.v(8589934592L, ((RelativeSizeSpan) obj).getSizeChange()), (androidx.compose.ui.text.font.v0) null, (androidx.compose.ui.text.font.q0) null, (androidx.compose.ui.text.font.r0) null, (androidx.compose.ui.text.font.y) null, (String) null, 0L, (androidx.compose.ui.text.style.a) null, (androidx.compose.ui.text.style.u) null, (a1.e) null, 0L, (androidx.compose.ui.text.style.n) null, (h5) null, (z0) null, (androidx.compose.ui.graphics.drawscope.i) null, okio.h1.f115766c, (DefaultConstructorMarker) null), i10, i11);
            return;
        }
        if (obj instanceof StrikethroughSpan) {
            androidx.compose.ui.text.style.n.f37056b.getClass();
            bVar.g(new z3(0L, 0L, (androidx.compose.ui.text.font.v0) null, (androidx.compose.ui.text.font.q0) null, (androidx.compose.ui.text.font.r0) null, (androidx.compose.ui.text.font.y) null, (String) null, 0L, (androidx.compose.ui.text.style.a) null, (androidx.compose.ui.text.style.u) null, (a1.e) null, 0L, androidx.compose.ui.text.style.n.a(), (h5) null, (z0) null, (androidx.compose.ui.graphics.drawscope.i) null, 61439, (DefaultConstructorMarker) null), i10, i11);
            return;
        }
        if (obj instanceof StyleSpan) {
            z3 z3VarI = i((StyleSpan) obj);
            if (z3VarI != null) {
                bVar.g(z3VarI, i10, i11);
                return;
            }
            return;
        }
        if (obj instanceof SubscriptSpan) {
            androidx.compose.ui.text.style.a.f36984b.getClass();
            bVar.g(new z3(0L, 0L, (androidx.compose.ui.text.font.v0) null, (androidx.compose.ui.text.font.q0) null, (androidx.compose.ui.text.font.r0) null, (androidx.compose.ui.text.font.y) null, (String) null, 0L, androidx.compose.ui.text.style.a.e(androidx.compose.ui.text.style.a.b()), (androidx.compose.ui.text.style.u) null, (a1.e) null, 0L, (androidx.compose.ui.text.style.n) null, (h5) null, (z0) null, (androidx.compose.ui.graphics.drawscope.i) null, 65279, (DefaultConstructorMarker) null), i10, i11);
            return;
        }
        if (obj instanceof SuperscriptSpan) {
            androidx.compose.ui.text.style.a.f36984b.getClass();
            bVar.g(new z3(0L, 0L, (androidx.compose.ui.text.font.v0) null, (androidx.compose.ui.text.font.q0) null, (androidx.compose.ui.text.font.r0) null, (androidx.compose.ui.text.font.y) null, (String) null, 0L, androidx.compose.ui.text.style.a.e(androidx.compose.ui.text.style.a.c()), (androidx.compose.ui.text.style.u) null, (a1.e) null, 0L, (androidx.compose.ui.text.style.n) null, (h5) null, (z0) null, (androidx.compose.ui.graphics.drawscope.i) null, 65279, (DefaultConstructorMarker) null), i10, i11);
            return;
        }
        if (obj instanceof TypefaceSpan) {
            bVar.g(j((TypefaceSpan) obj), i10, i11);
            return;
        }
        if (obj instanceof UnderlineSpan) {
            androidx.compose.ui.text.style.n.f37056b.getClass();
            bVar.g(new z3(0L, 0L, (androidx.compose.ui.text.font.v0) null, (androidx.compose.ui.text.font.q0) null, (androidx.compose.ui.text.font.r0) null, (androidx.compose.ui.text.font.y) null, (String) null, 0L, (androidx.compose.ui.text.style.a) null, (androidx.compose.ui.text.style.u) null, (a1.e) null, 0L, androidx.compose.ui.text.style.n.c(), (h5) null, (z0) null, (androidx.compose.ui.graphics.drawscope.i) null, 61439, (DefaultConstructorMarker) null), i10, i11);
        } else {
            if (!(obj instanceof URLSpan) || (url = ((URLSpan) obj).getURL()) == null) {
                return;
            }
            bVar.d(new c0.b(url, n4Var, d0Var), i10, i11);
        }
    }

    private static final void b(f.b bVar, Spanned spanned, n4 n4Var, d0 d0Var) {
        int i10 = 0;
        Object[] spans = spanned.getSpans(0, bVar.r(), Object.class);
        int length = spans.length;
        while (i10 < length) {
            Object obj = spans[i10];
            long jB = u4.b(spanned.getSpanStart(obj), spanned.getSpanEnd(obj));
            n4 n4Var2 = n4Var;
            d0 d0Var2 = d0Var;
            f.b bVar2 = bVar;
            a(bVar2, obj, (int) (jB >> 32), (int) (jB & 4294967295L), n4Var2, d0Var2);
            i10++;
            bVar = bVar2;
            n4Var = n4Var2;
            d0Var = d0Var2;
        }
    }

    @qd.l
    public static final f c(@qd.l f.c cVar, @qd.l String str, @qd.m n4 n4Var, @qd.m d0 d0Var) {
        return f(Html.fromHtml(androidx.camera.camera2.internal.q2.a("<ContentHandlerReplacementTag />", str), 63, null, f37153a), n4Var, d0Var);
    }

    public static /* synthetic */ f d(f.c cVar, String str, n4 n4Var, d0 d0Var, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            n4Var = null;
        }
        if ((i10 & 4) != 0) {
            d0Var = null;
        }
        return c(cVar, str, n4Var, d0Var);
    }

    private static final androidx.compose.ui.text.font.y e(String str) {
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

    @qd.l
    @androidx.annotation.m1
    public static final f f(@qd.l Spanned spanned, @qd.m n4 n4Var, @qd.m d0 d0Var) {
        f.b bVar = new f.b(spanned.length());
        bVar.k(spanned);
        b(bVar, spanned, n4Var, d0Var);
        return bVar.C();
    }

    public static /* synthetic */ f g(Spanned spanned, n4 n4Var, d0 d0Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            n4Var = null;
        }
        if ((i10 & 2) != 0) {
            d0Var = null;
        }
        return f(spanned, n4Var, d0Var);
    }

    private static final u0 h(AlignmentSpan alignmentSpan) {
        int iF;
        Layout.Alignment alignment = alignmentSpan.getAlignment();
        int i10 = alignment == null ? -1 : b.f37158a[alignment.ordinal()];
        if (i10 == 1) {
            androidx.compose.ui.text.style.l.f37047b.getClass();
            iF = androidx.compose.ui.text.style.l.f();
        } else if (i10 == 2) {
            androidx.compose.ui.text.style.l.f37047b.getClass();
            iF = androidx.compose.ui.text.style.l.a();
        } else if (i10 != 3) {
            androidx.compose.ui.text.style.l.f37047b.getClass();
            iF = androidx.compose.ui.text.style.l.g();
        } else {
            androidx.compose.ui.text.style.l.f37047b.getClass();
            iF = androidx.compose.ui.text.style.l.b();
        }
        return new u0(iF, 0, 0L, (androidx.compose.ui.text.style.w) null, (y0) null, (androidx.compose.ui.text.style.j) null, 0, 0, (androidx.compose.ui.text.style.y) null, v.g.f39488r, (DefaultConstructorMarker) null);
    }

    private static final z3 i(StyleSpan styleSpan) {
        int style = styleSpan.getStyle();
        if (style == 1) {
            androidx.compose.ui.text.font.v0.f36556b.getClass();
            return new z3(0L, 0L, androidx.compose.ui.text.font.v0.b(), (androidx.compose.ui.text.font.q0) null, (androidx.compose.ui.text.font.r0) null, (androidx.compose.ui.text.font.y) null, (String) null, 0L, (androidx.compose.ui.text.style.a) null, (androidx.compose.ui.text.style.u) null, (a1.e) null, 0L, (androidx.compose.ui.text.style.n) null, (h5) null, (z0) null, (androidx.compose.ui.graphics.drawscope.i) null, 65531, (DefaultConstructorMarker) null);
        }
        if (style == 2) {
            androidx.compose.ui.text.font.q0.f36507b.getClass();
            return new z3(0L, 0L, (androidx.compose.ui.text.font.v0) null, androidx.compose.ui.text.font.q0.c(androidx.compose.ui.text.font.q0.a()), (androidx.compose.ui.text.font.r0) null, (androidx.compose.ui.text.font.y) null, (String) null, 0L, (androidx.compose.ui.text.style.a) null, (androidx.compose.ui.text.style.u) null, (a1.e) null, 0L, (androidx.compose.ui.text.style.n) null, (h5) null, (z0) null, (androidx.compose.ui.graphics.drawscope.i) null, 65527, (DefaultConstructorMarker) null);
        }
        if (style != 3) {
            return null;
        }
        androidx.compose.ui.text.font.v0.f36556b.getClass();
        androidx.compose.ui.text.font.v0 v0VarB = androidx.compose.ui.text.font.v0.b();
        androidx.compose.ui.text.font.q0.f36507b.getClass();
        return new z3(0L, 0L, v0VarB, androidx.compose.ui.text.font.q0.c(androidx.compose.ui.text.font.q0.a()), (androidx.compose.ui.text.font.r0) null, (androidx.compose.ui.text.font.y) null, (String) null, 0L, (androidx.compose.ui.text.style.a) null, (androidx.compose.ui.text.style.u) null, (a1.e) null, 0L, (androidx.compose.ui.text.style.n) null, (h5) null, (z0) null, (androidx.compose.ui.graphics.drawscope.i) null, 65523, (DefaultConstructorMarker) null);
    }

    private static final z3 j(TypefaceSpan typefaceSpan) {
        androidx.compose.ui.text.font.y yVarE;
        String family = typefaceSpan.getFamily();
        y.a aVar = androidx.compose.ui.text.font.y.f36592b;
        aVar.getClass();
        if (Intrinsics.g(family, androidx.compose.ui.text.font.y.b().n())) {
            aVar.getClass();
            yVarE = androidx.compose.ui.text.font.y.b();
        } else {
            aVar.getClass();
            if (Intrinsics.g(family, androidx.compose.ui.text.font.y.e().n())) {
                aVar.getClass();
                yVarE = androidx.compose.ui.text.font.y.e();
            } else {
                aVar.getClass();
                if (Intrinsics.g(family, androidx.compose.ui.text.font.y.i().n())) {
                    aVar.getClass();
                    yVarE = androidx.compose.ui.text.font.y.i();
                } else {
                    aVar.getClass();
                    if (Intrinsics.g(family, androidx.compose.ui.text.font.y.j().n())) {
                        aVar.getClass();
                        yVarE = androidx.compose.ui.text.font.y.j();
                    } else {
                        yVarE = e(typefaceSpan.getFamily());
                    }
                }
            }
        }
        return new z3(0L, 0L, (androidx.compose.ui.text.font.v0) null, (androidx.compose.ui.text.font.q0) null, (androidx.compose.ui.text.font.r0) null, yVarE, (String) null, 0L, (androidx.compose.ui.text.style.a) null, (androidx.compose.ui.text.style.u) null, (a1.e) null, 0L, (androidx.compose.ui.text.style.n) null, (h5) null, (z0) null, (androidx.compose.ui.graphics.drawscope.i) null, 65503, (DefaultConstructorMarker) null);
    }
}