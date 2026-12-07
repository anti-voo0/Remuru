package androidx.compose.ui.text;

import androidx.compose.ui.text.f;
import androidx.compose.ui.text.font.x;
import androidx.compose.ui.text.font.y;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MultiParagraphIntrinsics.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fB=\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u000e\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR#\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001b\u0010#\u001a\u00020\u001f8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001b\u0010\"R\u001b\u0010&\u001a\u00020\u001f8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b%\u0010\"R \u0010)\u001a\b\u0012\u0004\u0012\u00020'0\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b%\u0010\u001c\u001a\u0004\b(\u0010\u001eR\u0014\u0010,\u001a\u00020*8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010+¨\u0006-"}, d2 = {"Landroidx/compose/ui/text/j0;", "Landroidx/compose/ui/text/r0;", "Landroidx/compose/ui/text/f;", "annotatedString", "Landroidx/compose/ui/text/v4;", "style", "", "Landroidx/compose/ui/text/f$e;", "Landroidx/compose/ui/text/w0;", "placeholders", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/text/font/y$b;", "fontFamilyResolver", "<init>", "(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;Ljava/util/List;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;)V", "Landroidx/compose/ui/text/font/x$b;", "resourceLoader", "(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;Ljava/util/List;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/x$b;)V", "Landroidx/compose/ui/text/u0;", "defaultStyle", "l", "(Landroidx/compose/ui/text/u0;Landroidx/compose/ui/text/u0;)Landroidx/compose/ui/text/u0;", "a", "Landroidx/compose/ui/text/f;", "g", "()Landroidx/compose/ui/text/f;", "b", "Ljava/util/List;", "i", "()Ljava/util/List;", "", "c", "Lkotlin/Lazy;", "()F", "minIntrinsicWidth", "d", "e", "maxIntrinsicWidth", "Landroidx/compose/ui/text/q0;", "h", "infoList", "", "()Z", "hasStaleResolvedFonts", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nMultiParagraphIntrinsics.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiParagraphIntrinsics.kt\nandroidx/compose/ui/text/MultiParagraphIntrinsics\n+ 2 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,157:1\n1284#2:158\n1286#2:164\n1285#2,3:165\n151#3,2:159\n35#3,3:161\n39#3:168\n153#3:169\n103#3:170\n35#3,5:171\n104#3:176\n169#3,12:177\n169#3,12:189\n*S KotlinDebug\n*F\n+ 1 MultiParagraphIntrinsics.kt\nandroidx/compose/ui/text/MultiParagraphIntrinsics\n*L\n98#1:158\n98#1:164\n98#1:165,3\n98#1:159,2\n98#1:161,3\n98#1:168\n98#1:169\n125#1:170\n125#1:171,5\n125#1:176\n79#1:177,12\n85#1:189,12\n*E\n"})
public final class j0 implements r0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f36799f = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final f f36800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final List<f.e<w0>> f36801b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Lazy f36802c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Lazy f36803d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final List<q0> f36804e;

    public j0(@qd.l f fVar, @qd.l v4 v4Var, @qd.l List<f.e<w0>> list, @qd.l androidx.compose.ui.unit.e eVar, @qd.l y.b bVar) {
        this.f36800a = fVar;
        this.f36801b = list;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.f36802c = LazyKt.b(lazyThreadSafetyMode, new Function0() { // from class: androidx.compose.ui.text.h0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Float.valueOf(j0.k(this.f36614a));
            }
        });
        this.f36803d = LazyKt.b(lazyThreadSafetyMode, new Function0() { // from class: androidx.compose.ui.text.i0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Float.valueOf(j0.j(this.f36616a));
            }
        });
        u0 u0VarN0 = v4Var.n0();
        List<f.e<u0>> listB = l.B(fVar, u0VarN0);
        ArrayList arrayList = (ArrayList) listB;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = listB.size();
        for (int i10 = 0; i10 < size; i10++) {
            f.e eVar2 = (f.e) arrayList.get(i10);
            f fVarC = l.C(fVar, eVar2.i(), eVar2.g());
            u0 u0VarL = l((u0) eVar2.h(), u0VarN0);
            String strM = fVarC.m();
            v4 v4VarC0 = v4Var.c0(u0VarL);
            List<f.e<? extends f.a>> listD = fVarC.d();
            if (listD == null) {
                listD = EmptyList.f107855a;
            }
            arrayList2.add(new q0(new androidx.compose.ui.text.platform.h(strM, v4VarC0, listD, k0.b(this.f36801b, eVar2.i(), eVar2.g()), bVar, eVar), eVar2.i(), eVar2.g()));
        }
        this.f36804e = arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float j(j0 j0Var) {
        q0 q0Var;
        r0 r0VarG;
        List<q0> list = j0Var.f36804e;
        if (list.isEmpty()) {
            q0Var = null;
        } else {
            q0 q0Var2 = list.get(0);
            float fE = q0Var2.g().e();
            int iL = CollectionsKt.L(list);
            int i10 = 1;
            if (1 <= iL) {
                while (true) {
                    q0 q0Var3 = list.get(i10);
                    float fE2 = q0Var3.g().e();
                    if (Float.compare(fE, fE2) < 0) {
                        q0Var2 = q0Var3;
                        fE = fE2;
                    }
                    if (i10 == iL) {
                        break;
                    }
                    i10++;
                }
            }
            q0Var = q0Var2;
        }
        q0 q0Var4 = q0Var;
        if (q0Var4 == null || (r0VarG = q0Var4.g()) == null) {
            return 0.0f;
        }
        return r0VarG.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float k(j0 j0Var) {
        q0 q0Var;
        r0 r0VarG;
        List<q0> list = j0Var.f36804e;
        if (list.isEmpty()) {
            q0Var = null;
        } else {
            q0 q0Var2 = list.get(0);
            float fB = q0Var2.g().b();
            int iL = CollectionsKt.L(list);
            int i10 = 1;
            if (1 <= iL) {
                while (true) {
                    q0 q0Var3 = list.get(i10);
                    float fB2 = q0Var3.g().b();
                    if (Float.compare(fB, fB2) < 0) {
                        q0Var2 = q0Var3;
                        fB = fB2;
                    }
                    if (i10 == iL) {
                        break;
                    }
                    i10++;
                }
            }
            q0Var = q0Var2;
        }
        q0 q0Var4 = q0Var;
        if (q0Var4 == null || (r0VarG = q0Var4.g()) == null) {
            return 0.0f;
        }
        return r0VarG.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final u0 l(u0 u0Var, u0 u0Var2) {
        int iY = u0Var.y();
        androidx.compose.ui.text.style.o.f37062b.getClass();
        return iY == androidx.compose.ui.text.style.o.f37068h ? u0.j(u0Var, 0, u0Var2.y(), 0L, null, null, null, 0, 0, null, 509, null) : u0Var;
    }

    @Override // androidx.compose.ui.text.r0
    public boolean a() {
        List<q0> list = this.f36804e;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (list.get(i10).g().a()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.compose.ui.text.r0
    public float b() {
        return ((Number) this.f36802c.getValue()).floatValue();
    }

    @Override // androidx.compose.ui.text.r0
    public float e() {
        return ((Number) this.f36803d.getValue()).floatValue();
    }

    @qd.l
    public final f g() {
        return this.f36800a;
    }

    @qd.l
    public final List<q0> h() {
        return this.f36804e;
    }

    @qd.l
    public final List<f.e<w0>> i() {
        return this.f36801b;
    }

    @Deprecated(message = "Font.ResourceLoader is deprecated, call with fontFamilyResolver", replaceWith = @ReplaceWith(expression = "MultiParagraphIntrinsics(annotatedString, style, placeholders, density, fontFamilyResolver)", imports = {}))
    public j0(@qd.l f fVar, @qd.l v4 v4Var, @qd.l List<f.e<w0>> list, @qd.l androidx.compose.ui.unit.e eVar, @qd.l x.b bVar) {
        this(fVar, v4Var, list, eVar, androidx.compose.ui.text.font.s.a(bVar));
    }
}