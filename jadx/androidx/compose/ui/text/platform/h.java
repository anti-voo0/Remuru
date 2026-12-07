package androidx.compose.ui.text.platform;

import android.graphics.Typeface;
import androidx.compose.runtime.d9;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.text.android.l0;
import androidx.compose.ui.text.f;
import androidx.compose.ui.text.font.q0;
import androidx.compose.ui.text.font.v0;
import androidx.compose.ui.text.font.v1;
import androidx.compose.ui.text.font.y;
import androidx.compose.ui.text.r0;
import androidx.compose.ui.text.v4;
import androidx.compose.ui.text.w0;
import androidx.compose.ui.text.z3;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AndroidParagraphIntrinsics.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\b0\u00070\u0006\u0012\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00070\u0006\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R%\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\b0\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR#\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001f\u0010\u001dR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u001c\u0010$\u001a\u0004\b%\u0010&R\u001a\u0010,\u001a\u00020'8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001a\u00100\u001a\u00020-8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b%\u0010.\u001a\u0004\b(\u0010/R\u001a\u00105\u001a\u0002018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\"\u00102\u001a\u0004\b3\u00104R\u0018\u00108\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00107R\u0014\u0010;\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010:R\u001a\u0010@\u001a\u00020<8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0018\u0010=\u001a\u0004\b>\u0010?R\u0014\u0010C\u001a\u00020A8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010BR\u0014\u0010D\u001a\u00020A8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010BR\u0014\u0010F\u001a\u0002098VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010E¨\u0006G"}, d2 = {"Landroidx/compose/ui/text/platform/h;", "Landroidx/compose/ui/text/r0;", "", "text", "Landroidx/compose/ui/text/v4;", "style", "", "Landroidx/compose/ui/text/f$e;", "Landroidx/compose/ui/text/f$a;", "annotations", "Landroidx/compose/ui/text/w0;", "placeholders", "Landroidx/compose/ui/text/font/y$b;", "fontFamilyResolver", "Landroidx/compose/ui/unit/e;", "density", "<init>", "(Ljava/lang/String;Landroidx/compose/ui/text/v4;Ljava/util/List;Ljava/util/List;Landroidx/compose/ui/text/font/y$b;Landroidx/compose/ui/unit/e;)V", "a", "Ljava/lang/String;", "m", "()Ljava/lang/String;", "b", "Landroidx/compose/ui/text/v4;", "l", "()Landroidx/compose/ui/text/v4;", "c", "Ljava/util/List;", "f", "()Ljava/util/List;", "d", "k", "e", "Landroidx/compose/ui/text/font/y$b;", "i", "()Landroidx/compose/ui/text/font/y$b;", "Landroidx/compose/ui/unit/e;", "h", "()Landroidx/compose/ui/unit/e;", "Landroidx/compose/ui/text/platform/o;", "g", "Landroidx/compose/ui/text/platform/o;", "o", "()Landroidx/compose/ui/text/platform/o;", "textPaint", "", "Ljava/lang/CharSequence;", "()Ljava/lang/CharSequence;", "charSequence", "Landroidx/compose/ui/text/android/l0;", "Landroidx/compose/ui/text/android/l0;", "j", "()Landroidx/compose/ui/text/android/l0;", "layoutIntrinsics", "Landroidx/compose/ui/text/platform/d0;", "Landroidx/compose/ui/text/platform/d0;", "resolvedTypefaces", "", "Z", "emojiCompatProcessed", "", "I", "n", "()I", "textDirectionHeuristic", "", "()F", "maxIntrinsicWidth", "minIntrinsicWidth", "()Z", "hasStaleResolvedFonts", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nAndroidParagraphIntrinsics.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidParagraphIntrinsics.android.kt\nandroidx/compose/ui/text/platform/AndroidParagraphIntrinsics\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,205:1\n118#2:206\n35#2,5:207\n119#2:212\n*S KotlinDebug\n*F\n+ 1 AndroidParagraphIntrinsics.android.kt\nandroidx/compose/ui/text/platform/AndroidParagraphIntrinsics\n*L\n111#1:206\n111#1:207,5\n111#1:212\n*E\n"})
public final class h implements r0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f36928m = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final String f36929a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final v4 f36930b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final List<f.e<? extends f.a>> f36931c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final List<f.e<w0>> f36932d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final y.b f36933e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.unit.e f36934f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final o f36935g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final CharSequence f36936h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final l0 f36937i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.m
    private d0 f36938j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f36939k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f36940l;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.util.List, java.util.List<? extends androidx.compose.ui.text.f$e<? extends androidx.compose.ui.text.f$a>>, java.util.List<androidx.compose.ui.text.f$e<? extends androidx.compose.ui.text.f$a>>] */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.util.List<androidx.compose.ui.text.f$e<? extends androidx.compose.ui.text.f$a>>] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.List] */
    public h(@qd.l String str, @qd.l v4 v4Var, @qd.l List<? extends f.e<? extends f.a>> list, @qd.l List<f.e<w0>> list2, @qd.l y.b bVar, @qd.l androidx.compose.ui.unit.e eVar) {
        Object obj;
        ?? arrayList;
        this.f36929a = str;
        this.f36930b = v4Var;
        this.f36931c = list;
        this.f36932d = list2;
        this.f36933e = bVar;
        this.f36934f = eVar;
        o oVar = new o(1, eVar.a());
        this.f36935g = oVar;
        this.f36939k = !i.c(v4Var) ? false : x.f36967a.a().getValue().booleanValue();
        this.f36940l = i.d(v4Var.V(), v4Var.K());
        Function4 function4 = new Function4() { // from class: androidx.compose.ui.text.platform.g
            @Override // kotlin.jvm.functions.Function4
            public final Object H(Object obj2, Object obj3, Object obj4, Object obj5) {
                return h.d(this.f36927a, (androidx.compose.ui.text.font.y) obj2, (v0) obj3, (q0) obj4, (androidx.compose.ui.text.font.r0) obj5);
            }
        };
        b1.e.f(oVar, v4Var.Y());
        z3 z3VarO0 = v4Var.o0();
        int size = ((Collection) list).size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i10);
            if (((f.e) obj).h() instanceof z3) {
                break;
            } else {
                i10++;
            }
        }
        z3 z3VarA = b1.e.a(oVar, z3VarO0, function4, eVar, obj != null);
        if (z3VarA != null) {
            int size2 = this.f36931c.size() + 1;
            arrayList = new ArrayList(size2);
            int i11 = 0;
            while (i11 < size2) {
                arrayList.add(i11 == 0 ? new f.e<>(z3VarA, 0, this.f36929a.length()) : this.f36931c.get(i11 - 1));
                i11++;
            }
        } else {
            arrayList = this.f36931c;
        }
        CharSequence charSequenceA = f.a(this.f36929a, this.f36935g.getTextSize(), this.f36930b, arrayList, this.f36932d, this.f36934f, function4, this.f36939k);
        this.f36936h = charSequenceA;
        this.f36937i = new l0(charSequenceA, this.f36935g, this.f36940l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Typeface d(h hVar, androidx.compose.ui.text.font.y yVar, v0 v0Var, q0 q0Var, androidx.compose.ui.text.font.r0 r0Var) {
        d9<Object> d9VarB = hVar.f36933e.b(yVar, v0Var, q0Var.j(), r0Var.n());
        if (d9VarB instanceof v1.b) {
            Object value = ((v1.b) d9VarB).getValue();
            Intrinsics.n(value, "null cannot be cast to non-null type android.graphics.Typeface");
            return (Typeface) value;
        }
        d0 d0Var = new d0(d9VarB, hVar.f36938j);
        hVar.f36938j = d0Var;
        return d0Var.b();
    }

    @Override // androidx.compose.ui.text.r0
    public boolean a() {
        d0 d0Var = this.f36938j;
        if (d0Var != null ? d0Var.c() : false) {
            return true;
        }
        return !this.f36939k && i.c(this.f36930b) && x.f36967a.a().getValue().booleanValue();
    }

    @Override // androidx.compose.ui.text.r0
    public float b() {
        return this.f36937i.h();
    }

    @Override // androidx.compose.ui.text.r0
    public float e() {
        return this.f36937i.g();
    }

    @qd.l
    public final List<f.e<? extends f.a>> f() {
        return this.f36931c;
    }

    @qd.l
    public final CharSequence g() {
        return this.f36936h;
    }

    @qd.l
    public final androidx.compose.ui.unit.e h() {
        return this.f36934f;
    }

    @qd.l
    public final y.b i() {
        return this.f36933e;
    }

    @qd.l
    public final l0 j() {
        return this.f36937i;
    }

    @qd.l
    public final List<f.e<w0>> k() {
        return this.f36932d;
    }

    @qd.l
    public final v4 l() {
        return this.f36930b;
    }

    @qd.l
    public final String m() {
        return this.f36929a;
    }

    public final int n() {
        return this.f36940l;
    }

    @qd.l
    public final o o() {
        return this.f36935g;
    }
}