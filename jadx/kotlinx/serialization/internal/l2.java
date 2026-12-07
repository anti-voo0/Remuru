package kotlinx.serialization.internal;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.serialization.descriptors.o;

/* JADX INFO: compiled from: PluginGeneratedSerialDescriptor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u001b\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u000e\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010\u0018\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\b\u0003\b\u0011\u0018\u00002\u00020\u00012\u00020\u0002B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0014¢\u0006\u0004\b\u0019\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00140\u001f2\u0006\u0010\u001a\u001a\u00020\u0007H\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b$\u0010%J\u001a\u0010(\u001a\u00020\u000f2\b\u0010'\u001a\u0004\u0018\u00010&H\u0096\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0007H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0003H\u0016¢\u0006\u0004\b,\u0010-R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010.\u001a\u0004\b/\u0010-R\u001a\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b$\u00102\u001a\u0004\b3\u0010+R\u0016\u00104\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u00102R\u001a\u00107\u001a\b\u0012\u0004\u0012\u00020\u0003058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00106R\"\u0010:\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0014\u0018\u000108058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u00109R\u001e\u0010<\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010;R\u0014\u0010?\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010>R\"\u0010A\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010@R%\u0010G\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030B058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR!\u0010K\u001a\b\u0012\u0004\u0012\u00020\u0001058@X\u0080\u0084\u0002¢\u0006\f\n\u0004\bH\u0010D\u001a\u0004\bI\u0010JR\u001b\u0010N\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bL\u0010D\u001a\u0004\bM\u0010+R\u0014\u0010R\u001a\u00020O8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bP\u0010QR\u001a\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00140\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bS\u0010TR\u001a\u0010X\u001a\b\u0012\u0004\u0012\u00020\u00030V8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010W¨\u0006Y"}, d2 = {"Lkotlinx/serialization/internal/l2;", "Lkotlinx/serialization/descriptors/f;", "Lkotlinx/serialization/internal/n;", "", "serialName", "Lkotlinx/serialization/internal/p0;", "generatedSerializer", "", "elementsCount", "<init>", "(Ljava/lang/String;Lkotlinx/serialization/internal/p0;I)V", "", "q", "()Ljava/util/Map;", "name", "", "isOptional", "", "o", "(Ljava/lang/String;Z)V", "", "annotation", "v", "(Ljava/lang/annotation/Annotation;)V", "a", "w", "index", "d", "(I)Lkotlinx/serialization/descriptors/f;", "i", "(I)Z", "", "g", "(I)Ljava/util/List;", "f", "(I)Ljava/lang/String;", "c", "(Ljava/lang/String;)I", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "Ljava/lang/String;", "h", "b", "Lkotlinx/serialization/internal/p0;", "I", "e", "added", "", "[Ljava/lang/String;", "names", "", "[Ljava/util/List;", "propertiesAnnotations", "Ljava/util/List;", "classAnnotations", "", "[Z", "elementsOptionality", "Ljava/util/Map;", "indices", "Lkotlinx/serialization/j;", "j", "Lkotlin/Lazy;", "s", "()[Lkotlinx/serialization/j;", "childSerializers", "k", "t", "()[Lkotlinx/serialization/descriptors/f;", "typeParameterDescriptors", "l", "u", "_hashCode", "Lkotlinx/serialization/descriptors/n;", "U", "()Lkotlinx/serialization/descriptors/n;", "kind", "getAnnotations", "()Ljava/util/List;", "annotations", "", "()Ljava/util/Set;", "serialNames", "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@PublishedApi
@SourceDebugExtension({"SMAP\nPluginGeneratedSerialDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PluginGeneratedSerialDescriptor.kt\nkotlinx/serialization/internal/PluginGeneratedSerialDescriptor\n+ 2 Platform.kt\nkotlinx/serialization/internal/PlatformKt\n+ 3 PluginGeneratedSerialDescriptor.kt\nkotlinx/serialization/internal/PluginGeneratedSerialDescriptorKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,134:1\n16#2:135\n21#2:136\n16#2:137\n16#2:138\n111#3,10:139\n11165#4:149\n11500#4,3:150\n*S KotlinDebug\n*F\n+ 1 PluginGeneratedSerialDescriptor.kt\nkotlinx/serialization/internal/PluginGeneratedSerialDescriptor\n*L\n76#1:135\n79#1:136\n81#1:137\n82#1:138\n93#1:139,10\n40#1:149\n40#1:150,3\n*E\n"})
public class l2 implements kotlinx.serialization.descriptors.f, n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final String f111004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final p0<?> f111005b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f111006c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f111007d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final String[] f111008e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final List<Annotation>[] f111009f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private List<Annotation> f111010g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final boolean[] f111011h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private Map<String, Integer> f111012i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final Lazy f111013j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final Lazy f111014k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final Lazy f111015l;

    public l2(@qd.l String serialName, @qd.m p0<?> p0Var, int i10) {
        Intrinsics.p(serialName, "serialName");
        this.f111004a = serialName;
        this.f111005b = p0Var;
        this.f111006c = i10;
        this.f111007d = -1;
        String[] strArr = new String[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            strArr[i11] = "[UNINITIALIZED]";
        }
        this.f111008e = strArr;
        int i12 = this.f111006c;
        this.f111009f = new List[i12];
        this.f111011h = new boolean[i12];
        this.f111012i = MapsKt.z();
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.f111013j = LazyKt.b(lazyThreadSafetyMode, new Function0() { // from class: kotlinx.serialization.internal.i2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return l2.r(this.f110979a);
            }
        });
        this.f111014k = LazyKt.b(lazyThreadSafetyMode, new Function0() { // from class: kotlinx.serialization.internal.j2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return l2.y(this.f110986a);
            }
        });
        this.f111015l = LazyKt.b(lazyThreadSafetyMode, new Function0() { // from class: kotlinx.serialization.internal.k2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(l2.n(this.f110997a));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int n(l2 l2Var) {
        return m2.b(l2Var, l2Var.t());
    }

    public static /* synthetic */ void p(l2 l2Var, String str, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addElement");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        l2Var.o(str, z10);
    }

    private final Map<String, Integer> q() {
        HashMap map = new HashMap();
        int length = this.f111008e.length;
        for (int i10 = 0; i10 < length; i10++) {
            map.put(this.f111008e[i10], Integer.valueOf(i10));
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlinx.serialization.j[] r(l2 l2Var) {
        p0<?> p0Var = l2Var.f111005b;
        return p0Var != null ? p0Var.e() : n2.f111030a;
    }

    private final kotlinx.serialization.j<?>[] s() {
        return (kotlinx.serialization.j[]) this.f111013j.getValue();
    }

    private final int u() {
        return ((Number) this.f111015l.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence x(l2 l2Var, int i10) {
        return l2Var.f(i10) + ": " + l2Var.d(i10).h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlinx.serialization.descriptors.f[] y(l2 l2Var) {
        ArrayList arrayList;
        kotlinx.serialization.j<?>[] jVarArrC;
        p0<?> p0Var = l2Var.f111005b;
        if (p0Var == null || (jVarArrC = p0Var.c()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(jVarArrC.length);
            for (kotlinx.serialization.j<?> jVar : jVarArrC) {
                arrayList.add(jVar.a());
            }
        }
        return f2.e(arrayList);
    }

    @Override // kotlinx.serialization.descriptors.f
    @qd.l
    public kotlinx.serialization.descriptors.n U() {
        return o.a.f110910a;
    }

    @Override // kotlinx.serialization.internal.n
    @qd.l
    public Set<String> a() {
        return this.f111012i.keySet();
    }

    @Override // kotlinx.serialization.descriptors.f
    public boolean b() {
        return false;
    }

    @Override // kotlinx.serialization.descriptors.f
    public int c(@qd.l String name) {
        Intrinsics.p(name, "name");
        Integer num = this.f111012i.get(name);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // kotlinx.serialization.descriptors.f
    @qd.l
    public kotlinx.serialization.descriptors.f d(int i10) {
        return s()[i10].a();
    }

    @Override // kotlinx.serialization.descriptors.f
    public final int e() {
        return this.f111006c;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof l2) {
            kotlinx.serialization.descriptors.f fVar = (kotlinx.serialization.descriptors.f) obj;
            if (Intrinsics.g(h(), fVar.h()) && Arrays.equals(t(), ((l2) obj).t()) && e() == fVar.e()) {
                int iE = e();
                for (int i10 = 0; i10 < iE; i10++) {
                    if (Intrinsics.g(d(i10).h(), fVar.d(i10).h()) && Intrinsics.g(d(i10).U(), fVar.d(i10).U())) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // kotlinx.serialization.descriptors.f
    @qd.l
    public String f(int i10) {
        return this.f111008e[i10];
    }

    @Override // kotlinx.serialization.descriptors.f
    @qd.l
    public List<Annotation> g(int i10) {
        List<Annotation> list = this.f111009f[i10];
        return list == null ? EmptyList.f107855a : list;
    }

    @Override // kotlinx.serialization.descriptors.f
    @qd.l
    public List<Annotation> getAnnotations() {
        List<Annotation> list = this.f111010g;
        return list == null ? EmptyList.f107855a : list;
    }

    @Override // kotlinx.serialization.descriptors.f
    @qd.l
    public String h() {
        return this.f111004a;
    }

    public int hashCode() {
        return u();
    }

    @Override // kotlinx.serialization.descriptors.f
    public boolean i(int i10) {
        return this.f111011h[i10];
    }

    @Override // kotlinx.serialization.descriptors.f
    public boolean isInline() {
        return false;
    }

    public final void o(@qd.l String name, boolean z10) {
        Intrinsics.p(name, "name");
        String[] strArr = this.f111008e;
        int i10 = this.f111007d + 1;
        this.f111007d = i10;
        strArr[i10] = name;
        this.f111011h[i10] = z10;
        this.f111009f[i10] = null;
        if (i10 == this.f111006c - 1) {
            this.f111012i = q();
        }
    }

    @qd.l
    public final kotlinx.serialization.descriptors.f[] t() {
        return (kotlinx.serialization.descriptors.f[]) this.f111014k.getValue();
    }

    @qd.l
    public String toString() {
        return CollectionsKt.r3(RangesKt.W1(0, this.f111006c), ", ", h() + '(', ")", 0, null, new Function1() { // from class: kotlinx.serialization.internal.h2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return l2.x(this.f110971a, ((Integer) obj).intValue());
            }
        }, 24, null);
    }

    public final void v(@qd.l Annotation annotation) {
        Intrinsics.p(annotation, "annotation");
        List<Annotation> arrayList = this.f111009f[this.f111007d];
        if (arrayList == null) {
            arrayList = new ArrayList<>(1);
            this.f111009f[this.f111007d] = arrayList;
        }
        arrayList.add(annotation);
    }

    public final void w(@qd.l Annotation a10) {
        Intrinsics.p(a10, "a");
        if (this.f111010g == null) {
            this.f111010g = new ArrayList(1);
        }
        List<Annotation> list = this.f111010g;
        Intrinsics.m(list);
        list.add(a10);
    }

    public /* synthetic */ l2(String str, p0 p0Var, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i11 & 2) != 0 ? null : p0Var, i10);
    }
}