package kotlinx.serialization.descriptors;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SerialDescriptors.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0014\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J7\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R(\u0010\u001c\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0014\u0010\u0015\u0012\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R.\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001d\u0010\u001e\u0012\u0004\b\"\u0010\u001b\u001a\u0004\b\u001d\u0010\u001f\"\u0004\b \u0010!R \u0010%\u001a\b\u0012\u0004\u0012\u00020\u00020#8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\"\u0010\u001e\u001a\u0004\b$\u0010\u001fR\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R \u0010+\u001a\b\u0012\u0004\u0012\u00020\u00070#8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b*\u0010\u001e\u001a\u0004\b*\u0010\u001fR&\u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0#8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b$\u0010\u001e\u001a\u0004\b'\u0010\u001fR \u0010.\u001a\b\u0012\u0004\u0012\u00020\f0#8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b-\u0010\u001e\u001a\u0004\b-\u0010\u001f¨\u0006/"}, d2 = {"Lkotlinx/serialization/descriptors/a;", "", "", "serialName", "<init>", "(Ljava/lang/String;)V", "elementName", "Lkotlinx/serialization/descriptors/f;", "descriptor", "", "", "annotations", "", "isOptional", "", "a", "(Ljava/lang/String;Lkotlinx/serialization/descriptors/f;Ljava/util/List;Z)V", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "b", "Z", "j", "()Z", "m", "(Z)V", "k", "()V", "isNullable", "c", "Ljava/util/List;", "()Ljava/util/List;", "l", "(Ljava/util/List;)V", "d", "", "g", "elementNames", "", "e", "Ljava/util/Set;", "uniqueNames", "f", "elementDescriptors", "elementAnnotations", "h", "elementOptionality", "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSerialDescriptors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SerialDescriptors.kt\nkotlinx/serialization/descriptors/ClassSerialDescriptorBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,366:1\n1#2:367\n*E\n"})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final String f110866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f110867b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private List<? extends Annotation> f110868c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final List<String> f110869d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final Set<String> f110870e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final List<f> f110871f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final List<List<Annotation>> f110872g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final List<Boolean> f110873h;

    public a(@qd.l String serialName) {
        Intrinsics.p(serialName, "serialName");
        this.f110866a = serialName;
        this.f110868c = EmptyList.f107855a;
        this.f110869d = new ArrayList();
        this.f110870e = new HashSet();
        this.f110871f = new ArrayList();
        this.f110872g = new ArrayList();
        this.f110873h = new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void b(a aVar, String str, f fVar, List list, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            list = EmptyList.f107855a;
        }
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        aVar.a(str, fVar, list, z10);
    }

    @kotlinx.serialization.g
    public static /* synthetic */ void d() {
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "isNullable inside buildSerialDescriptor is deprecated. Please use SerialDescriptor.nullable extension on a builder result.")
    @kotlinx.serialization.g
    public static /* synthetic */ void k() {
    }

    public final void a(@qd.l String elementName, @qd.l f descriptor, @qd.l List<? extends Annotation> annotations, boolean z10) {
        Intrinsics.p(elementName, "elementName");
        Intrinsics.p(descriptor, "descriptor");
        Intrinsics.p(annotations, "annotations");
        if (!this.f110870e.add(elementName)) {
            StringBuilder sbA = androidx.appcompat.view.g.a("Element with name '", elementName, "' is already registered in ");
            sbA.append(this.f110866a);
            throw new IllegalArgumentException(sbA.toString().toString());
        }
        this.f110869d.add(elementName);
        this.f110871f.add(descriptor);
        this.f110872g.add(annotations);
        this.f110873h.add(Boolean.valueOf(z10));
    }

    @qd.l
    public final List<Annotation> c() {
        return this.f110868c;
    }

    @qd.l
    public final List<List<Annotation>> e() {
        return this.f110872g;
    }

    @qd.l
    public final List<f> f() {
        return this.f110871f;
    }

    @qd.l
    public final List<String> g() {
        return this.f110869d;
    }

    @qd.l
    public final List<Boolean> h() {
        return this.f110873h;
    }

    @qd.l
    public final String i() {
        return this.f110866a;
    }

    public final boolean j() {
        return this.f110867b;
    }

    public final void l(@qd.l List<? extends Annotation> list) {
        Intrinsics.p(list, "<set-?>");
        this.f110868c = list;
    }

    public final void m(boolean z10) {
        this.f110867b = z10;
    }
}