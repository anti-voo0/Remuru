package t0;

import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;

/* JADX INFO: compiled from: VelocityTracker.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0015B\u001d\b\u0000\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\bJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u000e¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u000e¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0014¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010!R\u0014\u0010#\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\"R\u001c\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010%0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010&R\u0016\u0010(\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\"R\u0014\u0010*\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010)R\u0014\u0010,\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010)R\u0014\u0010.\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010)¨\u0006/"}, d2 = {"Lt0/g;", "", "", "isDataDifferential", "Lt0/g$a;", "strategy", "<init>", "(ZLt0/g$a;)V", "(Z)V", "", "dataPoints", "time", "", "sampleCount", "", "b", "([F[FI)F", "", "timeMillis", "dataPoint", "", "a", "(JF)V", "c", "()F", "maximumVelocity", "d", "(F)F", "f", "()V", "Z", "e", "()Z", "Lt0/g$a;", "I", "minSampleSize", "", "Lt0/a;", "[Lt0/a;", "samples", "index", "[F", "reusableDataPointsArray", "g", "reusableTimeArray", "h", "reusableVelocityCoefficients", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nVelocityTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VelocityTracker.kt\nandroidx/compose/ui/input/pointer/util/VelocityTracker1D\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,621:1\n57#2,4:622\n*S KotlinDebug\n*F\n+ 1 VelocityTracker.kt\nandroidx/compose/ui/input/pointer/util/VelocityTracker1D\n*L\n304#1:622,4\n*E\n"})
public final class g {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f118590i = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f118591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final a f118592b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f118593c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private final t0.a[] f118594d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f118595e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @l
    private final float[] f118596f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @l
    private final float[] f118597g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @l
    private final float[] f118598h;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: VelocityTracker.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lt0/g$a;", "", "<init>", "(Ljava/lang/String;I)V", "Lsq2", "Impulse", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a Lsq2 = new a("Lsq2", 0);
        public static final a Impulse = new a("Impulse", 1);

        static {
            a[] aVarArrA = a();
            $VALUES = aVarArrA;
            $ENTRIES = EnumEntriesKt.c(aVarArrA);
        }

        private a(String str, int i10) {
        }

        private static final /* synthetic */ a[] a() {
            return new a[]{Lsq2, Impulse};
        }

        @l
        public static EnumEntries<a> b() {
            return $ENTRIES;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: VelocityTracker.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f118599a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.Impulse.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.Lsq2.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f118599a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public g() {
        this(false, null, 3, 0 == true ? 1 : 0);
    }

    private final float b(float[] fArr, float[] fArr2, int i10) {
        try {
            float[] fArr3 = this.f118598h;
            i.m(fArr2, fArr, i10, 2, fArr3);
            return fArr3[1];
        } catch (IllegalArgumentException unused) {
            return 0.0f;
        }
    }

    public final void a(long j10, float f10) {
        int i10 = (this.f118595e + 1) % 20;
        this.f118595e = i10;
        i.o(this.f118594d, i10, j10, f10);
    }

    public final float c() {
        float f10;
        float[] fArr = this.f118596f;
        float[] fArr2 = this.f118597g;
        int i10 = this.f118595e;
        t0.a aVar = this.f118594d[i10];
        if (aVar == null) {
            return 0.0f;
        }
        int i11 = 0;
        t0.a aVar2 = aVar;
        while (true) {
            t0.a aVar3 = this.f118594d[i10];
            if (aVar3 == null) {
                break;
            }
            float f11 = aVar.f() - aVar3.f();
            float fAbs = Math.abs(aVar3.f() - aVar2.f());
            t0.a aVar4 = (this.f118592b == a.Lsq2 || this.f118591a) ? aVar3 : aVar;
            if (f11 > 100.0f || fAbs > 40.0f) {
                break;
            }
            fArr[i11] = aVar3.e();
            fArr2[i11] = -f11;
            if (i10 == 0) {
                i10 = 20;
            }
            i10--;
            i11++;
            if (i11 >= 20) {
                break;
            }
            aVar2 = aVar4;
        }
        if (i11 < this.f118593c) {
            return 0.0f;
        }
        int i12 = b.f118599a[this.f118592b.ordinal()];
        if (i12 == 1) {
            f10 = i.f(fArr, fArr2, i11, this.f118591a);
        } else {
            if (i12 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            f10 = b(fArr, fArr2, i11);
        }
        return f10 * 1000;
    }

    public final float d(float f10) {
        if (!(f10 > 0.0f)) {
            u0.a.i("maximumVelocity should be a positive value. You specified=" + f10);
        }
        float fC = c();
        if (fC == 0.0f || Float.isNaN(fC)) {
            return 0.0f;
        }
        if (fC <= 0.0f) {
            float f11 = -f10;
            if (fC < f11) {
                return f11;
            }
        } else if (fC > f10) {
            return f10;
        }
        return fC;
    }

    public final boolean e() {
        return this.f118591a;
    }

    public final void f() {
        ArraysKt.V1(this.f118594d, null, 0, 0, 6, null);
        this.f118595e = 0;
    }

    public g(boolean z10, @l a aVar) {
        this.f118591a = z10;
        this.f118592b = aVar;
        if (z10 && aVar.equals(a.Lsq2)) {
            throw new IllegalStateException("Lsq2 not (yet) supported for differential axes");
        }
        int i10 = b.f118599a[aVar.ordinal()];
        int i11 = 2;
        if (i10 != 1) {
            if (i10 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            i11 = 3;
        }
        this.f118593c = i11;
        this.f118594d = new t0.a[20];
        this.f118596f = new float[20];
        this.f118597g = new float[20];
        this.f118598h = new float[3];
    }

    public /* synthetic */ g(boolean z10, a aVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? a.Lsq2 : aVar);
    }

    public g(boolean z10) {
        this(z10, a.Impulse);
    }
}