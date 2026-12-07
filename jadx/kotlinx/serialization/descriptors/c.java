package kotlinx.serialization.descriptors;

import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: ContextAware.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\fH\u0097\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u000fH\u0097\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u0012\u001a\u00020\fH\u0097\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\fH\u0097\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0018\u0010\u001e\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\fH\u0097\u0001¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001a\u0010&\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010$\u001a\u0004\b%\u0010\u0011R\u0014\u0010*\u001a\u00020'8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0014\u0010,\u001a\u00020\t8VX\u0097\u0005¢\u0006\u0006\u001a\u0004\b\"\u0010+R\u0014\u0010-\u001a\u00020\t8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b-\u0010+R\u0014\u0010/\u001a\u00020\f8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b.\u0010\u000eR\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188VX\u0097\u0005¢\u0006\u0006\u001a\u0004\b0\u00101¨\u00063"}, d2 = {"Lkotlinx/serialization/descriptors/c;", "Lkotlinx/serialization/descriptors/f;", "original", "Lkotlin/reflect/KClass;", "kClass", "<init>", "(Lkotlinx/serialization/descriptors/f;Lkotlin/reflect/KClass;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "index", "f", "(I)Ljava/lang/String;", "name", "c", "(Ljava/lang/String;)I", "", "", "g", "(I)Ljava/util/List;", "d", "(I)Lkotlinx/serialization/descriptors/f;", "i", "(I)Z", "a", "Lkotlinx/serialization/descriptors/f;", "b", "Lkotlin/reflect/KClass;", "Ljava/lang/String;", "h", "serialName", "Lkotlinx/serialization/descriptors/n;", "U", "()Lkotlinx/serialization/descriptors/n;", "kind", "()Z", "isNullable", "isInline", "e", "elementsCount", "getAnnotations", "()Ljava/util/List;", "annotations", "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class c implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final f f110874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    @JvmField
    public final KClass<?> f110875b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final String f110876c;

    public c(@qd.l f original, @qd.l KClass<?> kClass) {
        Intrinsics.p(original, "original");
        Intrinsics.p(kClass, "kClass");
        this.f110874a = original;
        this.f110875b = kClass;
        this.f110876c = original.h() + '<' + kClass.V() + '>';
    }

    @Override // kotlinx.serialization.descriptors.f
    @qd.l
    public n U() {
        return this.f110874a.U();
    }

    @Override // kotlinx.serialization.descriptors.f
    public boolean b() {
        return this.f110874a.b();
    }

    @Override // kotlinx.serialization.descriptors.f
    @kotlinx.serialization.g
    public int c(@qd.l String name) {
        Intrinsics.p(name, "name");
        return this.f110874a.c(name);
    }

    @Override // kotlinx.serialization.descriptors.f
    @qd.l
    @kotlinx.serialization.g
    public f d(int i10) {
        return this.f110874a.d(i10);
    }

    @Override // kotlinx.serialization.descriptors.f
    public int e() {
        return this.f110874a.e();
    }

    public boolean equals(@qd.m Object obj) {
        c cVar = obj instanceof c ? (c) obj : null;
        return cVar != null && Intrinsics.g(this.f110874a, cVar.f110874a) && Intrinsics.g(cVar.f110875b, this.f110875b);
    }

    @Override // kotlinx.serialization.descriptors.f
    @qd.l
    @kotlinx.serialization.g
    public String f(int i10) {
        return this.f110874a.f(i10);
    }

    @Override // kotlinx.serialization.descriptors.f
    @qd.l
    @kotlinx.serialization.g
    public List<Annotation> g(int i10) {
        return this.f110874a.g(i10);
    }

    @Override // kotlinx.serialization.descriptors.f
    @qd.l
    public List<Annotation> getAnnotations() {
        return this.f110874a.getAnnotations();
    }

    @Override // kotlinx.serialization.descriptors.f
    @qd.l
    public String h() {
        return this.f110876c;
    }

    public int hashCode() {
        return this.f110876c.hashCode() + (this.f110875b.hashCode() * 31);
    }

    @Override // kotlinx.serialization.descriptors.f
    @kotlinx.serialization.g
    public boolean i(int i10) {
        return this.f110874a.i(i10);
    }

    @Override // kotlinx.serialization.descriptors.f
    public boolean isInline() {
        return this.f110874a.isInline();
    }

    @qd.l
    public String toString() {
        return "ContextDescriptor(kClass: " + this.f110875b + ", original: " + this.f110874a + ')';
    }
}