package com.bumptech.glide;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.v;
import androidx.annotation.v0;
import com.bumptech.glide.request.target.p;
import com.bumptech.glide.request.target.r;
import com.bumptech.glide.util.m;
import java.io.File;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: RequestBuilder.java */
/* JADX INFO: loaded from: classes3.dex */
public class j<TranscodeType> extends com.bumptech.glide.request.a<j<TranscodeType>> implements Cloneable, g<j<TranscodeType>> {
    protected static final com.bumptech.glide.request.h M2 = new com.bumptech.glide.request.h().q(com.bumptech.glide.load.engine.j.f75336c).A0(h.LOW).J0(true);
    private final Class<TranscodeType> A2;
    private final b B2;
    private final d C2;

    @o0
    private l<?, ? super TranscodeType> D2;

    @q0
    private Object E2;

    @q0
    private List<com.bumptech.glide.request.g<TranscodeType>> F2;

    @q0
    private j<TranscodeType> G2;

    @q0
    private j<TranscodeType> H2;

    @q0
    private Float I2;
    private boolean J2;
    private boolean K2;
    private boolean L2;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private final Context f74988y2;

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    private final k f74989z2;

    /* JADX INFO: compiled from: RequestBuilder.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f74990a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f74991b;

        static {
            int[] iArr = new int[h.values().length];
            f74991b = iArr;
            try {
                iArr[h.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f74991b[h.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f74991b[h.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f74991b[h.IMMEDIATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ImageView.ScaleType.values().length];
            f74990a = iArr2;
            try {
                iArr2[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f74990a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f74990a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f74990a[ImageView.ScaleType.FIT_START.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f74990a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f74990a[ImageView.ScaleType.FIT_XY.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f74990a[ImageView.ScaleType.CENTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f74990a[ImageView.ScaleType.MATRIX.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    @SuppressLint({"CheckResult"})
    protected j(@o0 b bVar, k kVar, Class<TranscodeType> cls, Context context) {
        this.J2 = true;
        this.B2 = bVar;
        this.f74989z2 = kVar;
        this.A2 = cls;
        this.f74988y2 = context;
        this.D2 = kVar.v(cls);
        this.C2 = bVar.j();
        i1(kVar.t());
        i(kVar.u());
    }

    @o0
    private j<TranscodeType> A1(@q0 Object obj) {
        this.E2 = obj;
        this.K2 = true;
        return this;
    }

    private com.bumptech.glide.request.d B1(Object obj, p<TranscodeType> pVar, com.bumptech.glide.request.g<TranscodeType> gVar, com.bumptech.glide.request.a<?> aVar, com.bumptech.glide.request.e eVar, l<?, ? super TranscodeType> lVar, h hVar, int i10, int i11, Executor executor) {
        Context context = this.f74988y2;
        d dVar = this.C2;
        return com.bumptech.glide.request.j.x(context, dVar, obj, this.E2, this.A2, aVar, i10, i11, hVar, pVar, gVar, this.F2, eVar, dVar.f(), lVar.c(), executor);
    }

    private com.bumptech.glide.request.d Y0(p<TranscodeType> pVar, @q0 com.bumptech.glide.request.g<TranscodeType> gVar, com.bumptech.glide.request.a<?> aVar, Executor executor) {
        return Z0(new Object(), pVar, gVar, null, this.D2, aVar.R(), aVar.O(), aVar.N(), aVar, executor);
    }

    private com.bumptech.glide.request.d Z0(Object obj, p<TranscodeType> pVar, @q0 com.bumptech.glide.request.g<TranscodeType> gVar, @q0 com.bumptech.glide.request.e eVar, l<?, ? super TranscodeType> lVar, h hVar, int i10, int i11, com.bumptech.glide.request.a<?> aVar, Executor executor) {
        com.bumptech.glide.request.b bVar;
        com.bumptech.glide.request.e eVar2;
        Object obj2;
        p<TranscodeType> pVar2;
        com.bumptech.glide.request.g<TranscodeType> gVar2;
        l<?, ? super TranscodeType> lVar2;
        h hVar2;
        int i12;
        int i13;
        com.bumptech.glide.request.a<?> aVar2;
        Executor executor2;
        j<TranscodeType> jVar;
        if (this.H2 != null) {
            bVar = new com.bumptech.glide.request.b(obj, eVar);
            eVar2 = bVar;
            jVar = this;
            obj2 = obj;
            pVar2 = pVar;
            gVar2 = gVar;
            lVar2 = lVar;
            hVar2 = hVar;
            i12 = i10;
            i13 = i11;
            aVar2 = aVar;
            executor2 = executor;
        } else {
            bVar = null;
            eVar2 = eVar;
            obj2 = obj;
            pVar2 = pVar;
            gVar2 = gVar;
            lVar2 = lVar;
            hVar2 = hVar;
            i12 = i10;
            i13 = i11;
            aVar2 = aVar;
            executor2 = executor;
            jVar = this;
        }
        com.bumptech.glide.request.d dVarA1 = jVar.a1(obj2, pVar2, gVar2, eVar2, lVar2, hVar2, i12, i13, aVar2, executor2);
        if (bVar == null) {
            return dVarA1;
        }
        int iO = this.H2.O();
        int iN = this.H2.N();
        if (m.v(i10, i11) && !this.H2.l0()) {
            iO = aVar.O();
            iN = aVar.N();
        }
        j<TranscodeType> jVar2 = this.H2;
        com.bumptech.glide.request.b bVar2 = bVar;
        bVar2.o(dVarA1, jVar2.Z0(obj, pVar, gVar, bVar2, jVar2.D2, jVar2.R(), iO, iN, this.H2, executor));
        return bVar2;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private com.bumptech.glide.request.d a1(Object obj, p<TranscodeType> pVar, com.bumptech.glide.request.g<TranscodeType> gVar, @q0 com.bumptech.glide.request.e eVar, l<?, ? super TranscodeType> lVar, h hVar, int i10, int i11, com.bumptech.glide.request.a<?> aVar, Executor executor) {
        j<TranscodeType> jVar = this.G2;
        if (jVar == null) {
            if (this.I2 == null) {
                return B1(obj, pVar, gVar, aVar, eVar, lVar, hVar, i10, i11, executor);
            }
            com.bumptech.glide.request.k kVar = new com.bumptech.glide.request.k(obj, eVar);
            kVar.n(B1(obj, pVar, gVar, aVar, kVar, lVar, hVar, i10, i11, executor), B1(obj, pVar, gVar, aVar.clone().I0(this.I2.floatValue()), kVar, lVar, h1(hVar), i10, i11, executor));
            return kVar;
        }
        if (this.L2) {
            throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
        }
        l<?, ? super TranscodeType> lVar2 = jVar.J2 ? lVar : jVar.D2;
        h hVarR = jVar.d0() ? this.G2.R() : h1(hVar);
        int iO = this.G2.O();
        int iN = this.G2.N();
        if (m.v(i10, i11) && !this.G2.l0()) {
            iO = aVar.O();
            iN = aVar.N();
        }
        com.bumptech.glide.request.k kVar2 = new com.bumptech.glide.request.k(obj, eVar);
        com.bumptech.glide.request.d dVarB1 = B1(obj, pVar, gVar, aVar, kVar2, lVar, hVar, i10, i11, executor);
        this.L2 = true;
        j jVar2 = (j<TranscodeType>) this.G2;
        com.bumptech.glide.request.d dVarZ0 = jVar2.Z0(obj, pVar, gVar, kVar2, lVar2, hVarR, iO, iN, jVar2, executor);
        this.L2 = false;
        kVar2.n(dVarB1, dVarZ0);
        return kVar2;
    }

    @o0
    private h h1(@o0 h hVar) {
        int i10 = a.f74991b[hVar.ordinal()];
        if (i10 == 1) {
            return h.NORMAL;
        }
        if (i10 == 2) {
            return h.HIGH;
        }
        if (i10 == 3 || i10 == 4) {
            return h.IMMEDIATE;
        }
        throw new IllegalArgumentException("unknown priority: " + R());
    }

    @SuppressLint({"CheckResult"})
    private void i1(List<com.bumptech.glide.request.g<Object>> list) {
        Iterator<com.bumptech.glide.request.g<Object>> it = list.iterator();
        while (it.hasNext()) {
            V0((com.bumptech.glide.request.g) it.next());
        }
    }

    private <Y extends p<TranscodeType>> Y l1(@o0 Y y10, @q0 com.bumptech.glide.request.g<TranscodeType> gVar, com.bumptech.glide.request.a<?> aVar, Executor executor) {
        com.bumptech.glide.util.k.d(y10);
        if (!this.K2) {
            throw new IllegalArgumentException("You must call #load() before calling #into()");
        }
        com.bumptech.glide.request.d dVarY0 = Y0(y10, gVar, aVar, executor);
        com.bumptech.glide.request.d request = y10.getRequest();
        if (!dVarY0.g(request) || o1(aVar, request)) {
            this.f74989z2.q(y10);
            y10.setRequest(dVarY0);
            this.f74989z2.P(y10, dVarY0);
            return y10;
        }
        com.bumptech.glide.util.k.e(request, "Argument must not be null");
        if (!request.isRunning()) {
            request.i();
        }
        return y10;
    }

    private boolean o1(com.bumptech.glide.request.a<?> aVar, com.bumptech.glide.request.d dVar) {
        return !aVar.c0() && dVar.b();
    }

    @o0
    public p<TranscodeType> C1() {
        return D1(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @o0
    public p<TranscodeType> D1(int i10, int i11) {
        return k1(com.bumptech.glide.request.target.m.b(this.f74989z2, i10, i11));
    }

    @o0
    public com.bumptech.glide.request.c<TranscodeType> E1() {
        return F1(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @o0
    public com.bumptech.glide.request.c<TranscodeType> F1(int i10, int i11) {
        com.bumptech.glide.request.f fVar = new com.bumptech.glide.request.f(i10, i11);
        return (com.bumptech.glide.request.c) m1(fVar, fVar, com.bumptech.glide.util.e.a());
    }

    @androidx.annotation.j
    @o0
    public j<TranscodeType> G1(float f10) {
        if (f10 < 0.0f || f10 > 1.0f) {
            throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
        }
        this.I2 = Float.valueOf(f10);
        return this;
    }

    @androidx.annotation.j
    @o0
    public j<TranscodeType> H1(@q0 j<TranscodeType> jVar) {
        this.G2 = jVar;
        return this;
    }

    @androidx.annotation.j
    @o0
    public j<TranscodeType> I1(@q0 j<TranscodeType>... jVarArr) {
        j<TranscodeType> jVarH1 = null;
        if (jVarArr == null || jVarArr.length == 0) {
            return H1(null);
        }
        for (int length = jVarArr.length - 1; length >= 0; length--) {
            j<TranscodeType> jVar = jVarArr[length];
            if (jVar != null) {
                jVarH1 = jVarH1 == null ? jVar : jVar.H1(jVarH1);
            }
        }
        return H1(jVarH1);
    }

    @androidx.annotation.j
    @o0
    public j<TranscodeType> K1(@o0 l<?, ? super TranscodeType> lVar) {
        com.bumptech.glide.util.k.e(lVar, "Argument must not be null");
        this.D2 = lVar;
        this.J2 = false;
        return this;
    }

    @androidx.annotation.j
    @o0
    public j<TranscodeType> V0(@q0 com.bumptech.glide.request.g<TranscodeType> gVar) {
        if (gVar != null) {
            if (this.F2 == null) {
                this.F2 = new ArrayList();
            }
            this.F2.add(gVar);
        }
        return this;
    }

    @Override // com.bumptech.glide.request.a
    @androidx.annotation.j
    @o0
    /* JADX INFO: renamed from: X0, reason: merged with bridge method [inline-methods] */
    public j<TranscodeType> i(@o0 com.bumptech.glide.request.a<?> aVar) {
        com.bumptech.glide.util.k.d(aVar);
        return (j) super.i(aVar);
    }

    @Override // com.bumptech.glide.request.a
    @androidx.annotation.j
    /* JADX INFO: renamed from: b1, reason: merged with bridge method [inline-methods] */
    public j<TranscodeType> clone() {
        j<TranscodeType> jVar = (j) super.clone();
        jVar.D2 = jVar.D2.clone();
        return jVar;
    }

    @androidx.annotation.j
    @Deprecated
    public com.bumptech.glide.request.c<File> c1(int i10, int i11) {
        return f1().F1(i10, i11);
    }

    @androidx.annotation.j
    @Deprecated
    public <Y extends p<File>> Y d1(@o0 Y y10) {
        return (Y) f1().k1(y10);
    }

    @o0
    public j<TranscodeType> e1(@q0 j<TranscodeType> jVar) {
        this.H2 = jVar;
        return this;
    }

    @androidx.annotation.j
    @o0
    protected j<File> f1() {
        return new j(File.class, this).i(M2);
    }

    @Deprecated
    public com.bumptech.glide.request.c<TranscodeType> j1(int i10, int i11) {
        return F1(i10, i11);
    }

    @o0
    public <Y extends p<TranscodeType>> Y k1(@o0 Y y10) {
        return (Y) m1(y10, null, com.bumptech.glide.util.e.b());
    }

    @o0
    <Y extends p<TranscodeType>> Y m1(@o0 Y y10, @q0 com.bumptech.glide.request.g<TranscodeType> gVar, Executor executor) {
        l1(y10, gVar, this, executor);
        return y10;
    }

    @o0
    public r<ImageView, TranscodeType> n1(@o0 ImageView imageView) {
        com.bumptech.glide.request.a aVarO0;
        m.b();
        com.bumptech.glide.util.k.d(imageView);
        if (!k0() && i0() && imageView.getScaleType() != null) {
            switch (a.f74990a[imageView.getScaleType().ordinal()]) {
                case 1:
                    aVarO0 = clone().o0();
                    break;
                case 2:
                    aVarO0 = clone().p0();
                    break;
                case 3:
                case 4:
                case 5:
                    aVarO0 = clone().r0();
                    break;
                case 6:
                    aVarO0 = clone().p0();
                    break;
                default:
                    aVarO0 = this;
                    break;
            }
        } else {
            aVarO0 = this;
        }
        r<ImageView, TranscodeType> rVarA = this.C2.a(imageView, this.A2);
        l1(rVarA, null, aVarO0, com.bumptech.glide.util.e.b());
        return rVarA;
    }

    @androidx.annotation.j
    @o0
    public j<TranscodeType> p1(@q0 com.bumptech.glide.request.g<TranscodeType> gVar) {
        this.F2 = null;
        return V0(gVar);
    }

    @Override // com.bumptech.glide.g
    @androidx.annotation.j
    @o0
    /* JADX INFO: renamed from: q1, reason: merged with bridge method [inline-methods] */
    public j<TranscodeType> g(@q0 Bitmap bitmap) {
        this.E2 = bitmap;
        this.K2 = true;
        return i(com.bumptech.glide.request.h.b1(com.bumptech.glide.load.engine.j.f75335b));
    }

    @Override // com.bumptech.glide.g
    @androidx.annotation.j
    @o0
    /* JADX INFO: renamed from: r1, reason: merged with bridge method [inline-methods] */
    public j<TranscodeType> c(@q0 Drawable drawable) {
        this.E2 = drawable;
        this.K2 = true;
        return i(com.bumptech.glide.request.h.b1(com.bumptech.glide.load.engine.j.f75335b));
    }

    @Override // com.bumptech.glide.g
    @androidx.annotation.j
    @o0
    /* JADX INFO: renamed from: s1, reason: merged with bridge method [inline-methods] */
    public j<TranscodeType> e(@q0 Uri uri) {
        this.E2 = uri;
        this.K2 = true;
        return this;
    }

    @Override // com.bumptech.glide.g
    @androidx.annotation.j
    @o0
    /* JADX INFO: renamed from: t1, reason: merged with bridge method [inline-methods] */
    public j<TranscodeType> b(@q0 File file) {
        this.E2 = file;
        this.K2 = true;
        return this;
    }

    @Override // com.bumptech.glide.g
    @androidx.annotation.j
    @o0
    /* JADX INFO: renamed from: u1, reason: merged with bridge method [inline-methods] */
    public j<TranscodeType> h(@q0 @v0 @v Integer num) {
        this.E2 = num;
        this.K2 = true;
        return i(com.bumptech.glide.request.h.t1(com.bumptech.glide.signature.a.a(this.f74988y2)));
    }

    @Override // com.bumptech.glide.g
    @androidx.annotation.j
    @o0
    /* JADX INFO: renamed from: v1, reason: merged with bridge method [inline-methods] */
    public j<TranscodeType> d(@q0 Object obj) {
        this.E2 = obj;
        this.K2 = true;
        return this;
    }

    @Override // com.bumptech.glide.g
    @androidx.annotation.j
    @o0
    /* JADX INFO: renamed from: w1, reason: merged with bridge method [inline-methods] */
    public j<TranscodeType> load(@q0 String str) {
        this.E2 = str;
        this.K2 = true;
        return this;
    }

    @Override // com.bumptech.glide.g
    @androidx.annotation.j
    @Deprecated
    /* JADX INFO: renamed from: x1, reason: merged with bridge method [inline-methods] */
    public j<TranscodeType> a(@q0 URL url) {
        this.E2 = url;
        this.K2 = true;
        return this;
    }

    @Override // com.bumptech.glide.g
    @androidx.annotation.j
    @o0
    /* JADX INFO: renamed from: z1, reason: merged with bridge method [inline-methods] */
    public j<TranscodeType> f(@q0 byte[] bArr) {
        this.E2 = bArr;
        this.K2 = true;
        j<TranscodeType> jVarI = !a0() ? i(com.bumptech.glide.request.h.b1(com.bumptech.glide.load.engine.j.f75335b)) : this;
        return !jVarI.h0() ? jVarI.i(com.bumptech.glide.request.h.v1(true)) : jVarI;
    }

    @SuppressLint({"CheckResult"})
    protected j(Class<TranscodeType> cls, j<?> jVar) {
        this(jVar.B2, jVar.f74989z2, cls, jVar.f74988y2);
        this.E2 = jVar.E2;
        this.K2 = jVar.K2;
        i(jVar);
    }
}