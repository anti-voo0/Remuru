package kotlin.jvm.internal;

import androidx.compose.foundation.layout.c5;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.SinceKotlin;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.KVariance;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: TypeReference.kt */
/* JADX INFO: loaded from: classes7.dex */
@SinceKotlin(version = "1.4")
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001b\n\u0002\b\u0006\b\u0007\u0018\u0000 #2\u00020\u0001:\u00018B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bB'\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\n\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u0010*\u00020\u0005H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00018\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b%\u0010&\u0012\u0004\b)\u0010*\u001a\u0004\b'\u0010(R \u0010\t\u001a\u00020\b8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b+\u0010,\u0012\u0004\b.\u0010*\u001a\u0004\b-\u0010\u001aR\u001c\u00102\u001a\u00020\u0010*\u0006\u0012\u0002\b\u00030/8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b0\u00101R\u001a\u00105\u001a\b\u0012\u0004\u0012\u0002030\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u0010$R\u0014\u0010\r\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b6\u00107¨\u00069"}, d2 = {"Lkotlin/jvm/internal/TypeReference;", "Lkotlin/reflect/KType;", "Lkotlin/reflect/KClassifier;", "classifier", "", "Lkotlin/reflect/KTypeProjection;", "arguments", "platformTypeUpperBound", "", "flags", "<init>", "(Lkotlin/reflect/KClassifier;Ljava/util/List;Lkotlin/reflect/KType;I)V", "", "isMarkedNullable", "(Lkotlin/reflect/KClassifier;Ljava/util/List;Z)V", "convertPrimitiveToWrapper", "", "k", "(Z)Ljava/lang/String;", "i", "(Lkotlin/reflect/KTypeProjection;)Ljava/lang/String;", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "a", "Lkotlin/reflect/KClassifier;", "G", "()Lkotlin/reflect/KClassifier;", "b", "Ljava/util/List;", "e", "()Ljava/util/List;", "c", "Lkotlin/reflect/KType;", "u", "()Lkotlin/reflect/KType;", "v", "()V", "d", "I", "s", "t", "Ljava/lang/Class;", "r", "(Ljava/lang/Class;)Ljava/lang/String;", "arrayClassName", "", "getAnnotations", "annotations", "B", "()Z", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TypeReference implements KType {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @l
    public static final Companion f108357e = new Companion(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f108358f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f108359g = 2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f108360h = 4;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final KClassifier f108361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final List<KTypeProjection> f108362b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @m
    private final KType f108363c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f108364d;

    /* JADX INFO: compiled from: TypeReference.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lkotlin/jvm/internal/TypeReference$Companion;", "", "<init>", "()V", "IS_MARKED_NULLABLE", "", "IS_MUTABLE_COLLECTION_TYPE", "IS_NOTHING_TYPE", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: TypeReference.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f108365a;

        static {
            int[] iArr = new int[KVariance.values().length];
            try {
                iArr[KVariance.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[KVariance.IN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[KVariance.OUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f108365a = iArr;
        }
    }

    @SinceKotlin(version = "1.6")
    public TypeReference(@l KClassifier classifier, @l List<KTypeProjection> arguments, @m KType kType, int i10) {
        Intrinsics.p(classifier, "classifier");
        Intrinsics.p(arguments, "arguments");
        this.f108361a = classifier;
        this.f108362b = arguments;
        this.f108363c = kType;
        this.f108364d = i10;
    }

    private final String i(KTypeProjection kTypeProjection) {
        String strValueOf;
        if (kTypeProjection.h() == null) {
            return "*";
        }
        KType kTypeG = kTypeProjection.g();
        TypeReference typeReference = kTypeG instanceof TypeReference ? (TypeReference) kTypeG : null;
        if (typeReference == null || (strValueOf = typeReference.k(true)) == null) {
            strValueOf = String.valueOf(kTypeProjection.g());
        }
        int i10 = WhenMappings.f108365a[kTypeProjection.h().ordinal()];
        if (i10 == 1) {
            return strValueOf;
        }
        if (i10 == 2) {
            return "in ".concat(strValueOf);
        }
        if (i10 == 3) {
            return "out ".concat(strValueOf);
        }
        throw new NoWhenBranchMatchedException();
    }

    private final String k(boolean z10) {
        String name;
        KClassifier kClassifier = this.f108361a;
        KClass kClass = kClassifier instanceof KClass ? (KClass) kClassifier : null;
        Class<?> clsE = kClass != null ? JvmClassMappingKt.e(kClass) : null;
        if (clsE == null) {
            name = this.f108361a.toString();
        } else if ((this.f108364d & 4) != 0) {
            name = "kotlin.Nothing";
        } else if (clsE.isArray()) {
            name = r(clsE);
        } else if (z10 && clsE.isPrimitive()) {
            KClassifier kClassifier2 = this.f108361a;
            Intrinsics.n(kClassifier2, "null cannot be cast to non-null type kotlin.reflect.KClass<*>");
            name = JvmClassMappingKt.g((KClass) kClassifier2).getName();
        } else {
            name = clsE.getName();
        }
        String strA = androidx.camera.core.impl.utils.i.a(name, this.f108362b.isEmpty() ? "" : CollectionsKt.r3(this.f108362b, ", ", "<", ">", 0, null, new Function1() { // from class: kotlin.jvm.internal.j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TypeReference.m(this.f108384a, (KTypeProjection) obj);
            }
        }, 24, null), B() ? "?" : "");
        KType kType = this.f108363c;
        if (!(kType instanceof TypeReference)) {
            return strA;
        }
        String strK = ((TypeReference) kType).k(true);
        if (Intrinsics.g(strK, strA)) {
            return strA;
        }
        if (Intrinsics.g(strK, strA + '?')) {
            return strA + '!';
        }
        return "(" + strA + ".." + strK + ')';
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence m(TypeReference typeReference, KTypeProjection it) {
        Intrinsics.p(it, "it");
        return typeReference.i(it);
    }

    private final String r(Class<?> cls) {
        return Intrinsics.g(cls, boolean[].class) ? "kotlin.BooleanArray" : Intrinsics.g(cls, char[].class) ? "kotlin.CharArray" : Intrinsics.g(cls, byte[].class) ? "kotlin.ByteArray" : Intrinsics.g(cls, short[].class) ? "kotlin.ShortArray" : Intrinsics.g(cls, int[].class) ? "kotlin.IntArray" : Intrinsics.g(cls, float[].class) ? "kotlin.FloatArray" : Intrinsics.g(cls, long[].class) ? "kotlin.LongArray" : Intrinsics.g(cls, double[].class) ? "kotlin.DoubleArray" : "kotlin.Array";
    }

    @SinceKotlin(version = "1.6")
    public static /* synthetic */ void t() {
    }

    @SinceKotlin(version = "1.6")
    public static /* synthetic */ void v() {
    }

    @Override // kotlin.reflect.KType
    public boolean B() {
        return (this.f108364d & 1) != 0;
    }

    @Override // kotlin.reflect.KType
    @l
    public KClassifier G() {
        return this.f108361a;
    }

    @Override // kotlin.reflect.KType
    @l
    public List<KTypeProjection> e() {
        return this.f108362b;
    }

    public boolean equals(@m Object obj) {
        if (!(obj instanceof TypeReference)) {
            return false;
        }
        TypeReference typeReference = (TypeReference) obj;
        return Intrinsics.g(this.f108361a, typeReference.f108361a) && Intrinsics.g(this.f108362b, typeReference.f108362b) && Intrinsics.g(this.f108363c, typeReference.f108363c) && this.f108364d == typeReference.f108364d;
    }

    @Override // kotlin.reflect.KAnnotatedElement
    @l
    public List<Annotation> getAnnotations() {
        return EmptyList.f107855a;
    }

    public int hashCode() {
        return Integer.hashCode(this.f108364d) + c5.a(this.f108362b, this.f108361a.hashCode() * 31, 31);
    }

    public final int s() {
        return this.f108364d;
    }

    @l
    public String toString() {
        return android.support.v4.media.c.a(new StringBuilder(), k(false), " (Kotlin reflection is not available)");
    }

    @m
    public final KType u() {
        return this.f108363c;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TypeReference(@l KClassifier classifier, @l List<KTypeProjection> arguments, boolean z10) {
        this(classifier, arguments, null, z10 ? 1 : 0);
        Intrinsics.p(classifier, "classifier");
        Intrinsics.p(arguments, "arguments");
    }
}