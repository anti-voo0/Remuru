package g1;

import androidx.annotation.c1;
import androidx.annotation.m1;
import androidx.collection.q3;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.unit.q;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: FontScaleConverterFactory.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0014\n\u0002\b\t\n\u0002\u0010\u0011\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\u0019\u001a\u00020\u00142\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u00172\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0012\u001a\u00020\u0007H\u0082\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u000b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010 \u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b \u0010\u001cR\u0014\u0010\"\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010%\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010$R.\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00040\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\r\u0010&\u0012\u0004\b+\u0010\u0003\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001c\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010.R\u0014\u00100\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b+\u0010!¨\u00061"}, d2 = {"Lg1/b;", "", "<init>", "()V", "Lg1/a;", "start", "end", "", "interpolationPoint", "a", "(Lg1/a;Lg1/a;F)Lg1/a;", "fontScale", "", "d", "(F)I", "key", "g", "(I)F", "scaleKey", "fontScaleConverter", "", "i", "(FLg1/a;)V", "Landroidx/collection/q3;", "table", "j", "(Landroidx/collection/q3;FLg1/a;)V", "c", "(F)Lg1/a;", "", "h", "(F)Z", "b", "F", "ScaleKeyMultiplier", "", "[F", "CommonFontSizes", "Landroidx/collection/q3;", "e", "()Landroidx/collection/q3;", "k", "(Landroidx/collection/q3;)V", "f", "sLookupTables", "", "[Ljava/lang/Object;", "LookupTablesWriteLock", "MinScaleForNonLinear", "ui-unit"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@c1({c1.a.LIBRARY_GROUP})
@SourceDebugExtension({"SMAP\nFontScaleConverterFactory.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FontScaleConverterFactory.android.kt\nandroidx/compose/ui/unit/fontscaling/FontScaleConverterFactory\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/unit/InlineClassHelperKt\n*L\n1#1,228:1\n53#2,4:229\n*S KotlinDebug\n*F\n+ 1 FontScaleConverterFactory.android.kt\nandroidx/compose/ui/unit/fontscaling/FontScaleConverterFactory\n*L\n99#1:229,4\n*E\n"})
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    public static final b f96785a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f96786b = 100.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private static final float[] f96787c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    @c1({c1.a.LIBRARY_GROUP})
    private static volatile q3<a> f96788d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @l
    private static final Object[] f96789e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f96790f = 1.03f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f96791g;

    static {
        b bVar = new b();
        f96785a = bVar;
        f96787c = new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, f96786b};
        f96788d = new q3<>(0, 1, null);
        Object[] objArr = new Object[0];
        f96789e = objArr;
        synchronized (objArr) {
            bVar.j(f96788d, 1.15f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, f96786b}, new float[]{9.2f, 11.5f, 13.8f, 16.4f, 19.8f, 21.8f, 25.2f, 30.0f, f96786b}));
            bVar.j(f96788d, 1.3f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, f96786b}, new float[]{10.4f, 13.0f, 15.6f, 18.8f, 21.6f, 23.6f, 26.4f, 30.0f, f96786b}));
            bVar.j(f96788d, 1.5f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, f96786b}, new float[]{12.0f, 15.0f, 18.0f, 22.0f, 24.0f, 26.0f, 28.0f, 30.0f, f96786b}));
            bVar.j(f96788d, 1.8f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, f96786b}, new float[]{14.4f, 18.0f, 21.6f, 24.4f, 27.6f, 30.8f, 32.8f, 34.8f, f96786b}));
            bVar.j(f96788d, 2.0f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, f96786b}, new float[]{16.0f, 20.0f, 24.0f, 26.0f, 30.0f, 34.0f, 36.0f, 38.0f, f96786b}));
            Unit unit = Unit.f107790a;
        }
        if (((((float) f96788d.m(0)) / f96786b) - 0.01f > 1.03f ? 1 : 0) == 0) {
            q.d("You should only apply non-linear scaling to font scales > 1");
        }
        f96791g = 8;
    }

    private b() {
    }

    private final a a(a aVar, a aVar2, float f10) {
        float[] fArr = f96787c;
        float[] fArr2 = new float[fArr.length];
        int length = fArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            float f11 = f96787c[i10];
            fArr2[i10] = d.f96796a.b(aVar.b(f11), aVar2.b(f11), f10);
        }
        return new c(f96787c, fArr2);
    }

    private final a c(float f10) {
        return f96788d.g((int) (f10 * f96786b));
    }

    private final int d(float f10) {
        return (int) (f10 * f96786b);
    }

    @m1
    public static /* synthetic */ void f() {
    }

    private final float g(int i10) {
        return i10 / f96786b;
    }

    private final void i(float f10, a aVar) {
        synchronized (f96789e) {
            q3<a> q3VarClone = f96788d.clone();
            f96785a.getClass();
            q3VarClone.n((int) (f10 * f96786b), aVar);
            f96788d = q3VarClone;
            Unit unit = Unit.f107790a;
        }
    }

    private final void j(q3<a> q3Var, float f10, a aVar) {
        q3Var.n((int) (f10 * f96786b), aVar);
    }

    @androidx.annotation.d
    @m
    public final a b(float f10) {
        a aVarY;
        if (!h(f10)) {
            return null;
        }
        a aVarC = f96785a.c(f10);
        if (aVarC != null) {
            return aVarC;
        }
        int iJ = f96788d.j((int) (f10 * f96786b));
        if (iJ >= 0) {
            return f96788d.y(iJ);
        }
        int i10 = -(iJ + 1);
        int i11 = i10 - 1;
        float fM = 1.0f;
        if (i10 >= f96788d.x()) {
            c cVar = new c(new float[]{1.0f}, new float[]{f10});
            i(f10, cVar);
            return cVar;
        }
        if (i11 < 0) {
            float[] fArr = f96787c;
            aVarY = new c(fArr, fArr);
        } else {
            fM = f96788d.m(i11) / f96786b;
            aVarY = f96788d.y(i11);
        }
        a aVarA = a(aVarY, f96788d.y(i10), d.f96796a.a(0.0f, 1.0f, fM, f96788d.m(i10) / f96786b, f10));
        i(f10, aVarA);
        return aVarA;
    }

    @l
    public final q3<a> e() {
        return f96788d;
    }

    @androidx.annotation.d
    public final boolean h(float f10) {
        return f10 >= 1.03f;
    }

    public final void k(@l q3<a> q3Var) {
        f96788d = q3Var;
    }
}