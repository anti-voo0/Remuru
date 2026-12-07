package androidx.navigation.serialization;

import androidx.navigation.g3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KType;
import kotlin.text.StringsKt;
import kotlinx.serialization.descriptors.n;
import kotlinx.serialization.k0;

/* JADX INFO: compiled from: NavTypeConverter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0017\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0000H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001b\u0010\n\u001a\u00020\t*\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lkotlinx/serialization/descriptors/f;", "Landroidx/navigation/g3;", "a", "(Lkotlinx/serialization/descriptors/f;)Landroidx/navigation/g3;", "Landroidx/navigation/serialization/d;", "c", "(Lkotlinx/serialization/descriptors/f;)Landroidx/navigation/serialization/d;", "Lkotlin/reflect/KType;", "kType", "", "b", "(Lkotlinx/serialization/descriptors/f;Lkotlin/reflect/KType;)Z", "navigation-common_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class e {

    /* JADX INFO: compiled from: NavTypeConverter.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f59326a;

        static {
            int[] iArr = new int[d.values().length];
            try {
                iArr[d.STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d.STRING_NULLABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[d.INT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[d.BOOL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[d.DOUBLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[d.FLOAT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[d.LONG.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[d.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[d.INT_NULLABLE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[d.BOOL_NULLABLE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[d.DOUBLE_NULLABLE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[d.FLOAT_NULLABLE.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[d.LONG_NULLABLE.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[d.INT_ARRAY.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[d.BOOL_ARRAY.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[d.DOUBLE_ARRAY.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[d.FLOAT_ARRAY.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[d.LONG_ARRAY.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[d.ARRAY.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[d.LIST.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[d.ENUM_NULLABLE.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            f59326a = iArr;
        }
    }

    @qd.l
    public static final g3<?> a(@qd.l kotlinx.serialization.descriptors.f fVar) {
        Intrinsics.p(fVar, "<this>");
        d dVarC = c(fVar);
        int[] iArr = a.f59326a;
        switch (iArr[dVarC.ordinal()]) {
            case 1:
                return c.f59314a.i();
            case 2:
                return g3.f59083q;
            case 3:
                return g3.f59070d;
            case 4:
                return g3.f59080n;
            case 5:
                return c.f59314a.e();
            case 6:
                return g3.f59077k;
            case 7:
                return g3.f59074h;
            case 8:
                return f.b(fVar);
            case 9:
                return c.f59314a.g();
            case 10:
                return c.f59314a.a();
            case 11:
                return c.f59314a.d();
            case 12:
                return c.f59314a.f();
            case 13:
                return c.f59314a.h();
            case 14:
                return g3.f59072f;
            case 15:
                return g3.f59081o;
            case 16:
                return c.f59314a.b();
            case 17:
                return g3.f59078l;
            case 18:
                return g3.f59075i;
            case 19:
                int i10 = iArr[c(fVar.d(0)).ordinal()];
                return i10 != 1 ? i10 != 2 ? s.f59354t : c.f59314a.j() : g3.f59084r;
            case 20:
                switch (iArr[c(fVar.d(0)).ordinal()]) {
                    case 1:
                        return g3.f59085s;
                    case 2:
                        return c.f59314a.k();
                    case 3:
                        return g3.f59073g;
                    case 4:
                        return g3.f59082p;
                    case 5:
                        return c.f59314a.c();
                    case 6:
                        return g3.f59079m;
                    case 7:
                        return g3.f59076j;
                    case 8:
                        return f.c(fVar);
                    default:
                        return s.f59354t;
                }
            case 21:
                return f.d(fVar);
            default:
                return s.f59354t;
        }
    }

    public static final boolean b(@qd.l kotlinx.serialization.descriptors.f fVar, @qd.l KType kType) {
        Intrinsics.p(fVar, "<this>");
        Intrinsics.p(kType, "kType");
        if (fVar.b() != kType.B()) {
            return false;
        }
        kotlinx.serialization.j<Object> jVarR = k0.r(kType);
        if (jVarR != null) {
            return fVar.equals(jVarR.a());
        }
        throw new IllegalStateException(("Cannot find KSerializer for [" + fVar.h() + "]. If applicable, custom KSerializers for custom and third-party KType is currently not supported when declared directly on a class field via @Serializable(with = ...). Please use @Serializable or @Serializable(with = ...) on the class or object declaration.").toString());
    }

    private static final d c(kotlinx.serialization.descriptors.f fVar) {
        String strZ2 = StringsKt.z2(fVar.h(), "?", "", false, 4, null);
        return Intrinsics.g(fVar.U(), n.b.f110909a) ? fVar.b() ? d.ENUM_NULLABLE : d.ENUM : strZ2.equals("kotlin.Int") ? fVar.b() ? d.INT_NULLABLE : d.INT : strZ2.equals("kotlin.Boolean") ? fVar.b() ? d.BOOL_NULLABLE : d.BOOL : strZ2.equals("kotlin.Double") ? fVar.b() ? d.DOUBLE_NULLABLE : d.DOUBLE : strZ2.equals("kotlin.Float") ? fVar.b() ? d.FLOAT_NULLABLE : d.FLOAT : strZ2.equals("kotlin.Long") ? fVar.b() ? d.LONG_NULLABLE : d.LONG : strZ2.equals("kotlin.String") ? fVar.b() ? d.STRING_NULLABLE : d.STRING : strZ2.equals("kotlin.IntArray") ? d.INT_ARRAY : strZ2.equals("kotlin.DoubleArray") ? d.DOUBLE_ARRAY : strZ2.equals("kotlin.BooleanArray") ? d.BOOL_ARRAY : strZ2.equals("kotlin.FloatArray") ? d.FLOAT_ARRAY : strZ2.equals("kotlin.LongArray") ? d.LONG_ARRAY : strZ2.equals("kotlin.Array") ? d.ARRAY : StringsKt.J2(strZ2, "kotlin.collections.ArrayList", false, 2, null) ? d.LIST : d.UNKNOWN;
    }
}