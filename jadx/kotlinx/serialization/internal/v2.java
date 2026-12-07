package kotlinx.serialization.internal;

import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NullableSerializer.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u000e\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000eH\u0097\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000bH\u0097\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0011\u001a\u00020\u000eH\u0097\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u000eH\u0097\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u000eH\u0097\u0001¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0003\u001a\u00020\u00018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010&\u001a\u00020\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\rR \u0010*\u001a\b\u0012\u0004\u0012\u00020\u000b0'8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010(\u001a\u0004\b\u001f\u0010)R\u0014\u0010,\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010+R\u0014\u00100\u001a\u00020-8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0014\u00101\u001a\u00020\b8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b1\u0010+R\u0014\u00103\u001a\u00020\u000e8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b2\u0010\u0010R\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178VX\u0097\u0005¢\u0006\u0006\u001a\u0004\b4\u00105¨\u00067"}, d2 = {"Lkotlinx/serialization/internal/v2;", "Lkotlinx/serialization/descriptors/f;", "Lkotlinx/serialization/internal/n;", "original", "<init>", "(Lkotlinx/serialization/descriptors/f;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "index", "f", "(I)Ljava/lang/String;", "name", "c", "(Ljava/lang/String;)I", "", "", "g", "(I)Ljava/util/List;", "d", "(I)Lkotlinx/serialization/descriptors/f;", "i", "(I)Z", "a", "Lkotlinx/serialization/descriptors/f;", "j", "()Lkotlinx/serialization/descriptors/f;", "b", "Ljava/lang/String;", "h", "serialName", "", "Ljava/util/Set;", "()Ljava/util/Set;", "serialNames", "()Z", "isNullable", "Lkotlinx/serialization/descriptors/n;", "U", "()Lkotlinx/serialization/descriptors/n;", "kind", "isInline", "e", "elementsCount", "getAnnotations", "()Ljava/util/List;", "annotations", "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class v2 implements kotlinx.serialization.descriptors.f, n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final kotlinx.serialization.descriptors.f f111082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final String f111083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Set<String> f111084c;

    public v2(@qd.l kotlinx.serialization.descriptors.f original) {
        Intrinsics.p(original, "original");
        this.f111082a = original;
        this.f111083b = original.h() + '?';
        this.f111084c = f2.a(original);
    }

    @Override // kotlinx.serialization.descriptors.f
    @qd.l
    public kotlinx.serialization.descriptors.n U() {
        return this.f111082a.U();
    }

    @Override // kotlinx.serialization.internal.n
    @qd.l
    public Set<String> a() {
        return this.f111084c;
    }

    @Override // kotlinx.serialization.descriptors.f
    public boolean b() {
        return true;
    }

    @Override // kotlinx.serialization.descriptors.f
    @kotlinx.serialization.g
    public int c(@qd.l String name) {
        Intrinsics.p(name, "name");
        return this.f111082a.c(name);
    }

    @Override // kotlinx.serialization.descriptors.f
    @qd.l
    @kotlinx.serialization.g
    public kotlinx.serialization.descriptors.f d(int i10) {
        return this.f111082a.d(i10);
    }

    @Override // kotlinx.serialization.descriptors.f
    public int e() {
        return this.f111082a.e();
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof v2) && Intrinsics.g(this.f111082a, ((v2) obj).f111082a);
    }

    @Override // kotlinx.serialization.descriptors.f
    @qd.l
    @kotlinx.serialization.g
    public String f(int i10) {
        return this.f111082a.f(i10);
    }

    @Override // kotlinx.serialization.descriptors.f
    @qd.l
    @kotlinx.serialization.g
    public List<Annotation> g(int i10) {
        return this.f111082a.g(i10);
    }

    @Override // kotlinx.serialization.descriptors.f
    @qd.l
    public List<Annotation> getAnnotations() {
        return this.f111082a.getAnnotations();
    }

    @Override // kotlinx.serialization.descriptors.f
    @qd.l
    public String h() {
        return this.f111083b;
    }

    public int hashCode() {
        return this.f111082a.hashCode() * 31;
    }

    @Override // kotlinx.serialization.descriptors.f
    @kotlinx.serialization.g
    public boolean i(int i10) {
        return this.f111082a.i(i10);
    }

    @Override // kotlinx.serialization.descriptors.f
    public boolean isInline() {
        return this.f111082a.isInline();
    }

    @qd.l
    public final kotlinx.serialization.descriptors.f j() {
        return this.f111082a;
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f111082a);
        sb2.append('?');
        return sb2.toString();
    }
}