package androidx.compose.ui.graphics.colorspace;

import androidx.annotation.e1;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.graphics.colorspace.b;
import androidx.compose.ui.graphics.h2;
import androidx.compose.ui.graphics.j2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Connector.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0017\u0018\u0000 \u00112\u00020\u0001:\u0002\u0012\u001cB;\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fB!\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\u000eJ'\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u00020\t2\b\b\u0001\u0010\u0015\u001a\u00020\tH\u0017¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0010¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u001d\u001a\u0004\b\u001c\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0016\u0010 \u001a\u0004\b\u0012\u0010!R\u0016\u0010\n\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\"¨\u0006#"}, d2 = {"Landroidx/compose/ui/graphics/colorspace/l;", "", "Landroidx/compose/ui/graphics/colorspace/c;", "source", "destination", "transformSource", "transformDestination", "Landroidx/compose/ui/graphics/colorspace/r;", "renderIntent", "", "transform", "<init>", "(Landroidx/compose/ui/graphics/colorspace/c;Landroidx/compose/ui/graphics/colorspace/c;Landroidx/compose/ui/graphics/colorspace/c;Landroidx/compose/ui/graphics/colorspace/c;I[FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "intent", "(Landroidx/compose/ui/graphics/colorspace/c;Landroidx/compose/ui/graphics/colorspace/c;ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "r", "g", "b", "d", "(FFF)[F", "v", "e", "([F)[F", "Landroidx/compose/ui/graphics/h2;", "color", "f", "(J)J", "a", "Landroidx/compose/ui/graphics/colorspace/c;", "c", "()Landroidx/compose/ui/graphics/colorspace/c;", "I", "()I", "[F", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nConnector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Connector.kt\nandroidx/compose/ui/graphics/colorspace/Connector\n+ 2 Color.kt\nandroidx/compose/ui/graphics/Color\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,328:1\n219#2,7:329\n60#3:336\n70#3:338\n23#4:337\n23#4:339\n*S KotlinDebug\n*F\n+ 1 Connector.kt\nandroidx/compose/ui/graphics/colorspace/Connector\n*L\n147#1:329,7\n149#1:336\n150#1:338\n149#1:337\n150#1:339\n*E\n"})
public class l {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    public static final a f32307g = new a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f32308h = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final c f32309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final c f32310b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final c f32311c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final c f32312d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f32313e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private final float[] f32314f;

    /* JADX INFO: compiled from: Connector.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/compose/ui/graphics/colorspace/l$a;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/colorspace/c;", "source", "destination", "Landroidx/compose/ui/graphics/colorspace/r;", "intent", "", "b", "(Landroidx/compose/ui/graphics/colorspace/c;Landroidx/compose/ui/graphics/colorspace/c;I)[F", "Landroidx/compose/ui/graphics/colorspace/l;", "c", "(Landroidx/compose/ui/graphics/colorspace/c;)Landroidx/compose/ui/graphics/colorspace/l;", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: androidx.compose.ui.graphics.colorspace.l$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Connector.kt */
        @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"androidx/compose/ui/graphics/colorspace/l$a$a", "Landroidx/compose/ui/graphics/colorspace/l;", "", "v", "e", "([F)[F", "Landroidx/compose/ui/graphics/h2;", "color", "f", "(J)J", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class C0232a extends l {
            C0232a(c cVar, int i10) {
                super(cVar, cVar, i10, null);
            }

            @Override // androidx.compose.ui.graphics.colorspace.l
            public float[] e(float[] fArr) {
                return fArr;
            }

            @Override // androidx.compose.ui.graphics.colorspace.l
            public long f(long j10) {
                return j10;
            }
        }

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final float[] b(c cVar, c cVar2, int i10) {
            r.f32358b.getClass();
            if (i10 != r.f32362f) {
                return null;
            }
            long jG = cVar.g();
            b.a aVar = androidx.compose.ui.graphics.colorspace.b.f32240b;
            aVar.getClass();
            boolean zH = androidx.compose.ui.graphics.colorspace.b.h(jG, androidx.compose.ui.graphics.colorspace.b.c());
            long jG2 = cVar2.g();
            aVar.getClass();
            boolean zH2 = androidx.compose.ui.graphics.colorspace.b.h(jG2, androidx.compose.ui.graphics.colorspace.b.c());
            if (zH && zH2) {
                return null;
            }
            if (!zH && !zH2) {
                return null;
            }
            if (!zH) {
                cVar = cVar2;
            }
            j0 j0Var = (j0) cVar;
            float[] fArrG = zH ? j0Var.a0().g() : o.f32330a.e();
            float[] fArrG2 = zH2 ? j0Var.a0().g() : o.f32330a.e();
            return new float[]{fArrG[0] / fArrG2[0], fArrG[1] / fArrG2[1], fArrG[2] / fArrG2[2]};
        }

        @qd.l
        public final l c(@qd.l c cVar) {
            r.f32358b.getClass();
            return new C0232a(cVar, cVar, r.f32360d, null);
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: Connector.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0014\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0010¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Landroidx/compose/ui/graphics/colorspace/l$b;", "Landroidx/compose/ui/graphics/colorspace/l;", "Landroidx/compose/ui/graphics/colorspace/j0;", "mSource", "mDestination", "Landroidx/compose/ui/graphics/colorspace/r;", "intent", "<init>", "(Landroidx/compose/ui/graphics/colorspace/j0;Landroidx/compose/ui/graphics/colorspace/j0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "source", "destination", "", "g", "(Landroidx/compose/ui/graphics/colorspace/j0;Landroidx/compose/ui/graphics/colorspace/j0;I)[F", "v", "e", "([F)[F", "Landroidx/compose/ui/graphics/h2;", "color", "f", "(J)J", "i", "Landroidx/compose/ui/graphics/colorspace/j0;", "j", "k", "[F", "mTransform", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 0)
    @SourceDebugExtension({"SMAP\nConnector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Connector.kt\nandroidx/compose/ui/graphics/colorspace/Connector$RgbConnector\n+ 2 Color.kt\nandroidx/compose/ui/graphics/Color\n+ 3 ColorSpace.kt\nandroidx/compose/ui/graphics/colorspace/ColorSpaceKt\n*L\n1#1,328:1\n219#2,7:329\n638#3:336\n653#3:337\n668#3:338\n*S KotlinDebug\n*F\n+ 1 Connector.kt\nandroidx/compose/ui/graphics/colorspace/Connector$RgbConnector\n*L\n185#1:329,7\n189#1:336\n190#1:337\n191#1:338\n*E\n"})
    public static final class b extends l {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final int f32315l = 8;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @qd.l
        private final j0 f32316i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @qd.l
        private final j0 f32317j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @qd.l
        private final float[] f32318k;

        public /* synthetic */ b(j0 j0Var, j0 j0Var2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(j0Var, j0Var2, i10);
        }

        private final float[] g(j0 j0Var, j0 j0Var2, int i10) {
            if (d.h(j0Var.a0(), j0Var2.a0())) {
                return d.n(j0Var2.P(), j0Var.Z());
            }
            float[] fArrZ = j0Var.Z();
            float[] fArrP = j0Var2.P();
            float[] fArrG = j0Var.a0().g();
            float[] fArrG2 = j0Var2.a0().g();
            o0 o0VarA0 = j0Var.a0();
            o oVar = o.f32330a;
            if (!d.h(o0VarA0, oVar.d())) {
                androidx.compose.ui.graphics.colorspace.a.f32233b.getClass();
                fArrZ = d.n(d.f(androidx.compose.ui.graphics.colorspace.a.a().d(), fArrG, oVar.k()), j0Var.Z());
            }
            if (!d.h(j0Var2.a0(), oVar.d())) {
                androidx.compose.ui.graphics.colorspace.a.f32233b.getClass();
                fArrP = d.m(d.n(d.f(androidx.compose.ui.graphics.colorspace.a.a().d(), fArrG2, oVar.k()), j0Var2.Z()));
            }
            r.f32358b.getClass();
            if (i10 == r.f32362f) {
                fArrZ = d.o(new float[]{fArrG[0] / fArrG2[0], fArrG[1] / fArrG2[1], fArrG[2] / fArrG2[2]}, fArrZ);
            }
            return d.n(fArrP, fArrZ);
        }

        @Override // androidx.compose.ui.graphics.colorspace.l
        @qd.l
        public float[] e(@qd.l float[] fArr) {
            fArr[0] = (float) this.f32316i.L().a(fArr[0]);
            fArr[1] = (float) this.f32316i.L().a(fArr[1]);
            fArr[2] = (float) this.f32316i.L().a(fArr[2]);
            d.p(this.f32318k, fArr);
            fArr[0] = (float) this.f32317j.R().a(fArr[0]);
            fArr[1] = (float) this.f32317j.R().a(fArr[1]);
            fArr[2] = (float) this.f32317j.R().a(fArr[2]);
            return fArr;
        }

        @Override // androidx.compose.ui.graphics.colorspace.l
        public long f(long j10) {
            float fI = h2.I(j10);
            float fG = h2.G(j10);
            float fC = h2.C(j10);
            float fA = h2.A(j10);
            float fA2 = (float) this.f32316i.L().a(fI);
            float fA3 = (float) this.f32316i.L().a(fG);
            float fA4 = (float) this.f32316i.L().a(fC);
            float[] fArr = this.f32318k;
            return j2.a((float) this.f32317j.R().a((fArr[6] * fA4) + (fArr[3] * fA3) + (fArr[0] * fA2)), (float) this.f32317j.R().a((fArr[7] * fA4) + (fArr[4] * fA3) + (fArr[1] * fA2)), (float) this.f32317j.R().a((fArr[8] * fA4) + (fArr[5] * fA3) + (fArr[2] * fA2)), fA, this.f32317j);
        }

        private b(j0 j0Var, j0 j0Var2, int i10) {
            super(j0Var, j0Var2, j0Var, j0Var2, i10, null, null);
            this.f32316i = j0Var;
            this.f32317j = j0Var2;
            this.f32318k = g(j0Var, j0Var2, i10);
        }
    }

    public /* synthetic */ l(c cVar, c cVar2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(cVar, cVar2, i10);
    }

    @qd.l
    public final c a() {
        return this.f32310b;
    }

    public final int b() {
        return this.f32313e;
    }

    @qd.l
    public final c c() {
        return this.f32309a;
    }

    @e1(3)
    @qd.l
    public final float[] d(float f10, float f11, float f12) {
        return e(new float[]{f10, f11, f12});
    }

    @e1(min = 3)
    @qd.l
    public float[] e(@e1(min = 3) @qd.l float[] fArr) {
        float[] fArrM = this.f32311c.m(fArr);
        float[] fArr2 = this.f32314f;
        if (fArr2 != null) {
            fArrM[0] = fArrM[0] * fArr2[0];
            fArrM[1] = fArrM[1] * fArr2[1];
            fArrM[2] = fArrM[2] * fArr2[2];
        }
        return this.f32312d.b(fArrM);
    }

    public long f(long j10) {
        float fI = h2.I(j10);
        float fG = h2.G(j10);
        float fC = h2.C(j10);
        float fA = h2.A(j10);
        long jK = this.f32311c.k(fI, fG, fC);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jK >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jK & 4294967295L));
        float fN = this.f32311c.n(fI, fG, fC);
        float[] fArr = this.f32314f;
        if (fArr != null) {
            fIntBitsToFloat *= fArr[0];
            fIntBitsToFloat2 *= fArr[1];
            fN *= fArr[2];
        }
        float f10 = fIntBitsToFloat;
        return this.f32312d.o(f10, fIntBitsToFloat2, fN, fA, this.f32310b);
    }

    public /* synthetic */ l(c cVar, c cVar2, c cVar3, c cVar4, int i10, float[] fArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(cVar, cVar2, cVar3, cVar4, i10, fArr);
    }

    private l(c cVar, c cVar2, c cVar3, c cVar4, int i10, float[] fArr) {
        this.f32309a = cVar;
        this.f32310b = cVar2;
        this.f32311c = cVar3;
        this.f32312d = cVar4;
        this.f32313e = i10;
        this.f32314f = fArr;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private l(c cVar, c cVar2, int i10) {
        long jG = cVar.g();
        b.a aVar = androidx.compose.ui.graphics.colorspace.b.f32240b;
        aVar.getClass();
        c cVarE = androidx.compose.ui.graphics.colorspace.b.h(jG, androidx.compose.ui.graphics.colorspace.b.c()) ? d.e(cVar, o.f32330a.d(), null, 2, null) : cVar;
        long jG2 = cVar2.g();
        aVar.getClass();
        this(cVar, cVar2, cVarE, androidx.compose.ui.graphics.colorspace.b.h(jG2, androidx.compose.ui.graphics.colorspace.b.c()) ? d.e(cVar2, o.f32330a.d(), null, 2, null) : cVar2, i10, f32307g.b(cVar, cVar2, i10));
    }
}