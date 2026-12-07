package androidx.compose.foundation.text.modifiers;

import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.text.font.y;
import androidx.compose.ui.text.style.z;
import androidx.compose.ui.text.t0;
import androidx.compose.ui.text.v4;
import androidx.compose.ui.text.w4;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MinLinesConstrainer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0001\u0018\u0000 %2\u00020\u0001:\u0001\u0012B)\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0017R\u0016\u0010#\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\"R\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\"¨\u0006&"}, d2 = {"Landroidx/compose/foundation/text/modifiers/d;", "", "Landroidx/compose/ui/unit/x;", "layoutDirection", "Landroidx/compose/ui/text/v4;", "inputTextStyle", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/text/font/y$b;", "fontFamilyResolver", "<init>", "(Landroidx/compose/ui/unit/x;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;)V", "Landroidx/compose/ui/unit/c;", "inConstraints", "", "minLines", "c", "(JI)J", "a", "Landroidx/compose/ui/unit/x;", "g", "()Landroidx/compose/ui/unit/x;", "b", "Landroidx/compose/ui/text/v4;", "f", "()Landroidx/compose/ui/text/v4;", "Landroidx/compose/ui/unit/e;", "d", "()Landroidx/compose/ui/unit/e;", "Landroidx/compose/ui/text/font/y$b;", "e", "()Landroidx/compose/ui/text/font/y$b;", "resolvedStyle", "", "F", "lineHeightCache", "oneLineHeightCache", "h", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nMinLinesConstrainer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MinLinesConstrainer.kt\nandroidx/compose/foundation/text/modifiers/MinLinesConstrainer\n+ 2 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,151:1\n27#2:152\n*S KotlinDebug\n*F\n+ 1 MinLinesConstrainer.kt\nandroidx/compose/foundation/text/modifiers/MinLinesConstrainer\n*L\n133#1:152\n*E\n"})
public final class d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    public static final a f14836h = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f14837i = 8;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.m
    private static d f14838j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.unit.x f14839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final v4 f14840b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.unit.e f14841c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final y.b f14842d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final v4 f14843e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f14844f = Float.NaN;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f14845g = Float.NaN;

    /* JADX INFO: compiled from: MinLinesConstrainer.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\u000e\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Landroidx/compose/foundation/text/modifiers/d$a;", "", "<init>", "()V", "Landroidx/compose/foundation/text/modifiers/d;", "minMaxUtil", "Landroidx/compose/ui/unit/x;", "layoutDirection", "Landroidx/compose/ui/text/v4;", "paramStyle", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/text/font/y$b;", "fontFamilyResolver", "a", "(Landroidx/compose/foundation/text/modifiers/d;Landroidx/compose/ui/unit/x;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;)Landroidx/compose/foundation/text/modifiers/d;", "last", "Landroidx/compose/foundation/text/modifiers/d;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMinLinesConstrainer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MinLinesConstrainer.kt\nandroidx/compose/foundation/text/modifiers/MinLinesConstrainer$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,151:1\n1#2:152\n*E\n"})
    public static final class a {
        private a() {
        }

        @qd.l
        public final d a(@qd.m d dVar, @qd.l androidx.compose.ui.unit.x xVar, @qd.l v4 v4Var, @qd.l androidx.compose.ui.unit.e eVar, @qd.l y.b bVar) {
            if (dVar != null && xVar == dVar.g() && w4.d(v4Var, xVar).equals(dVar.f()) && eVar.a() == dVar.d().a() && bVar == dVar.e()) {
                return dVar;
            }
            d dVar2 = d.f14838j;
            if (dVar2 != null && xVar == dVar2.g() && w4.d(v4Var, xVar).equals(dVar2.f()) && eVar.a() == dVar2.d().a() && bVar == dVar2.e()) {
                return dVar2;
            }
            d dVar3 = new d(xVar, w4.d(v4Var, xVar), androidx.compose.ui.unit.g.a(eVar.a(), eVar.s0()), bVar);
            d.f14838j = dVar3;
            return dVar3;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public d(@qd.l androidx.compose.ui.unit.x xVar, @qd.l v4 v4Var, @qd.l androidx.compose.ui.unit.e eVar, @qd.l y.b bVar) {
        this.f14839a = xVar;
        this.f14840b = v4Var;
        this.f14841c = eVar;
        this.f14842d = bVar;
        this.f14843e = w4.d(v4Var, xVar);
    }

    public final long c(long j10, int i10) {
        int iQ;
        float f10 = this.f14845g;
        float f11 = this.f14844f;
        if (Float.isNaN(f10) || Float.isNaN(f11)) {
            String str = e.f14847b;
            v4 v4Var = this.f14843e;
            long jB = androidx.compose.ui.unit.d.b(0, 0, 0, 0, 15, null);
            androidx.compose.ui.unit.e eVar = this.f14841c;
            y.b bVar = this.f14842d;
            z.a aVar = androidx.compose.ui.text.style.z.f37097b;
            aVar.getClass();
            float height = ((androidx.compose.ui.text.c) t0.j(str, v4Var, jB, eVar, bVar, null, null, 1, androidx.compose.ui.text.style.z.f37098c, 96, null)).getHeight();
            String str2 = e.f14848c;
            v4 v4Var2 = this.f14843e;
            long jB2 = androidx.compose.ui.unit.d.b(0, 0, 0, 0, 15, null);
            androidx.compose.ui.unit.e eVar2 = this.f14841c;
            y.b bVar2 = this.f14842d;
            aVar.getClass();
            float height2 = ((androidx.compose.ui.text.c) t0.j(str2, v4Var2, jB2, eVar2, bVar2, null, null, 2, androidx.compose.ui.text.style.z.f37098c, 96, null)).getHeight() - height;
            this.f14845g = height;
            this.f14844f = height2;
            f11 = height2;
            f10 = height;
        }
        if (i10 != 1) {
            iQ = Math.round((f11 * (i10 - 1)) + f10);
            if (iQ < 0) {
                iQ = 0;
            }
            int iO = androidx.compose.ui.unit.c.o(j10);
            if (iQ > iO) {
                iQ = iO;
            }
        } else {
            iQ = androidx.compose.ui.unit.c.q(j10);
        }
        return androidx.compose.ui.unit.d.a(androidx.compose.ui.unit.c.r(j10), androidx.compose.ui.unit.c.p(j10), iQ, androidx.compose.ui.unit.c.o(j10));
    }

    @qd.l
    public final androidx.compose.ui.unit.e d() {
        return this.f14841c;
    }

    @qd.l
    public final y.b e() {
        return this.f14842d;
    }

    @qd.l
    public final v4 f() {
        return this.f14840b;
    }

    @qd.l
    public final androidx.compose.ui.unit.x g() {
        return this.f14839a;
    }
}