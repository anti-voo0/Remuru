package kotlinx.serialization.descriptors;

import androidx.compose.foundation.layout.bc;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.IndexingIterable;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.serialization.internal.f2;
import kotlinx.serialization.internal.m2;

/* JADX INFO: compiled from: SerialDescriptors.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u001b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0014\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0010\u0018\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B5\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\t2\u0006\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001a2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0096\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0007H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0003H\u0016¢\u0006\u0004\b#\u0010$R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010$R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010,\u001a\u0004\b-\u0010\"R \u00101\u001a\b\u0012\u0004\u0012\u00020\u00150\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010.\u001a\u0004\b/\u00100R \u00105\u001a\b\u0012\u0004\u0012\u00020\u0003028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b-\u00103\u001a\u0004\b%\u00104R\u001a\u00108\u001a\b\u0012\u0004\u0012\u00020\u0003068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u00107R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020\u0001068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u00109R \u0010<\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\t068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010;R\u0014\u0010?\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010>R \u0010C\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00020\u0001068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u00109R\u001b\u0010I\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010\"¨\u0006J"}, d2 = {"Lkotlinx/serialization/descriptors/i;", "Lkotlinx/serialization/descriptors/f;", "Lkotlinx/serialization/internal/n;", "", "serialName", "Lkotlinx/serialization/descriptors/n;", "kind", "", "elementsCount", "", "typeParameters", "Lkotlinx/serialization/descriptors/a;", "builder", "<init>", "(Ljava/lang/String;Lkotlinx/serialization/descriptors/n;ILjava/util/List;Lkotlinx/serialization/descriptors/a;)V", "index", "f", "(I)Ljava/lang/String;", "name", "c", "(Ljava/lang/String;)I", "", "g", "(I)Ljava/util/List;", "d", "(I)Lkotlinx/serialization/descriptors/f;", "", "i", "(I)Z", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "a", "Ljava/lang/String;", "h", "b", "Lkotlinx/serialization/descriptors/n;", "U", "()Lkotlinx/serialization/descriptors/n;", "I", "e", "Ljava/util/List;", "getAnnotations", "()Ljava/util/List;", "annotations", "", "Ljava/util/Set;", "()Ljava/util/Set;", "serialNames", "", "[Ljava/lang/String;", "elementNames", "[Lkotlinx/serialization/descriptors/f;", "elementDescriptors", "[Ljava/util/List;", "elementAnnotations", "", "[Z", "elementOptionality", "", "j", "Ljava/util/Map;", "name2Index", "k", "typeParametersDescriptors", "l", "Lkotlin/Lazy;", "m", "_hashCode", "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSerialDescriptors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SerialDescriptors.kt\nkotlinx/serialization/descriptors/SerialDescriptorImpl\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Platform.kt\nkotlinx/serialization/internal/PlatformKt\n+ 5 PluginGeneratedSerialDescriptor.kt\nkotlinx/serialization/internal/PluginGeneratedSerialDescriptorKt\n*L\n1#1,366:1\n37#2,2:367\n37#2,2:369\n1557#3:371\n1628#3,3:372\n16#4:375\n16#4:376\n16#4:377\n21#4:378\n111#5,10:379\n*S KotlinDebug\n*F\n+ 1 SerialDescriptors.kt\nkotlinx/serialization/descriptors/SerialDescriptorImpl\n*L\n336#1:367,2\n338#1:369,2\n340#1:371\n340#1:372,3\n344#1:375\n346#1:376\n347#1:377\n348#1:378\n351#1:379,10\n*E\n"})
public final class i implements f, kotlinx.serialization.internal.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final String f110890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final n f110891b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f110892c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final List<Annotation> f110893d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final Set<String> f110894e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final String[] f110895f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final f[] f110896g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final List<Annotation>[] f110897h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final boolean[] f110898i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final Map<String, Integer> f110899j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final f[] f110900k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final Lazy f110901l;

    public i(@qd.l String serialName, @qd.l n kind, int i10, @qd.l List<? extends f> typeParameters, @qd.l a builder) {
        Intrinsics.p(serialName, "serialName");
        Intrinsics.p(kind, "kind");
        Intrinsics.p(typeParameters, "typeParameters");
        Intrinsics.p(builder, "builder");
        this.f110890a = serialName;
        this.f110891b = kind;
        this.f110892c = i10;
        this.f110893d = builder.c();
        this.f110894e = CollectionsKt.Y5(builder.g());
        String[] strArr = (String[]) builder.g().toArray(new String[0]);
        this.f110895f = strArr;
        this.f110896g = f2.e(builder.f());
        this.f110897h = (List[]) builder.e().toArray(new List[0]);
        this.f110898i = CollectionsKt.S5(builder.h());
        Iterable iterableXz = ArraysKt.Xz(strArr);
        ArrayList arrayList = new ArrayList(CollectionsKt.d0(iterableXz, 10));
        for (IndexedValue indexedValue : (IndexingIterable) iterableXz) {
            arrayList.add(new Pair(indexedValue.f(), Integer.valueOf(indexedValue.e())));
        }
        this.f110899j = MapsKt.B0(arrayList);
        this.f110900k = f2.e(typeParameters);
        this.f110901l = LazyKt.c(new Function0() { // from class: kotlinx.serialization.descriptors.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(i.j(this.f110888a));
            }
        });
    }

    public static int j(i iVar) {
        return m2.b(iVar, iVar.f110900k);
    }

    private static final int l(i iVar) {
        return m2.b(iVar, iVar.f110900k);
    }

    private final int m() {
        return ((Number) this.f110901l.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence n(i iVar, int i10) {
        return iVar.f110895f[i10] + ": " + iVar.f110896g[i10].h();
    }

    @Override // kotlinx.serialization.descriptors.f
    @qd.l
    public n U() {
        return this.f110891b;
    }

    @Override // kotlinx.serialization.internal.n
    @qd.l
    public Set<String> a() {
        return this.f110894e;
    }

    @Override // kotlinx.serialization.descriptors.f
    public boolean b() {
        return false;
    }

    @Override // kotlinx.serialization.descriptors.f
    public int c(@qd.l String name) {
        Intrinsics.p(name, "name");
        Integer num = this.f110899j.get(name);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // kotlinx.serialization.descriptors.f
    @qd.l
    public f d(int i10) {
        return this.f110896g[i10];
    }

    @Override // kotlinx.serialization.descriptors.f
    public int e() {
        return this.f110892c;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof i) {
            f fVar = (f) obj;
            if (Intrinsics.g(this.f110890a, fVar.h()) && Arrays.equals(this.f110900k, ((i) obj).f110900k) && this.f110892c == fVar.e()) {
                int i10 = this.f110892c;
                for (int i11 = 0; i11 < i10; i11++) {
                    if (Intrinsics.g(this.f110896g[i11].h(), fVar.d(i11).h()) && Intrinsics.g(this.f110896g[i11].U(), fVar.d(i11).U())) {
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
        return this.f110895f[i10];
    }

    @Override // kotlinx.serialization.descriptors.f
    @qd.l
    public List<Annotation> g(int i10) {
        return this.f110897h[i10];
    }

    @Override // kotlinx.serialization.descriptors.f
    @qd.l
    public List<Annotation> getAnnotations() {
        return this.f110893d;
    }

    @Override // kotlinx.serialization.descriptors.f
    @qd.l
    public String h() {
        return this.f110890a;
    }

    public int hashCode() {
        return m();
    }

    @Override // kotlinx.serialization.descriptors.f
    public boolean i(int i10) {
        return this.f110898i[i10];
    }

    @Override // kotlinx.serialization.descriptors.f
    public boolean isInline() {
        return false;
    }

    @qd.l
    public String toString() {
        return CollectionsKt.r3(RangesKt.W1(0, this.f110892c), ", ", bc.a(new StringBuilder(), this.f110890a, '('), ")", 0, null, new Function1() { // from class: kotlinx.serialization.descriptors.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return i.n(this.f110889a, ((Integer) obj).intValue());
            }
        }, 24, null);
    }
}