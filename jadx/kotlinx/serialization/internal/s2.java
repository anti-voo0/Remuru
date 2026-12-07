package kotlinx.serialization.internal;

import androidx.compose.foundation.layout.bc;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Primitives.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u00122\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0096\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u000bH\u0016¢\u0006\u0004\b!\u0010\"R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010#\u001a\u0004\b$\u0010\u001cR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0014\u0010*\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010\"¨\u0006+"}, d2 = {"Lkotlinx/serialization/internal/s2;", "Lkotlinx/serialization/descriptors/f;", "", "serialName", "Lkotlinx/serialization/descriptors/e;", "kind", "<init>", "(Ljava/lang/String;Lkotlinx/serialization/descriptors/e;)V", "", "a", "()Ljava/lang/Void;", "", "index", "f", "(I)Ljava/lang/String;", "name", "c", "(Ljava/lang/String;)I", "", "i", "(I)Z", "d", "(I)Lkotlinx/serialization/descriptors/f;", "", "", "g", "(I)Ljava/util/List;", "toString", "()Ljava/lang/String;", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Ljava/lang/String;", "h", "b", "Lkotlinx/serialization/descriptors/e;", "j", "()Lkotlinx/serialization/descriptors/e;", "e", "elementsCount", "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class s2 implements kotlinx.serialization.descriptors.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final String f111055a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final kotlinx.serialization.descriptors.e f111056b;

    public s2(@qd.l String serialName, @qd.l kotlinx.serialization.descriptors.e kind) {
        Intrinsics.p(serialName, "serialName");
        Intrinsics.p(kind, "kind");
        this.f111055a = serialName;
        this.f111056b = kind;
    }

    private final Void a() {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // kotlinx.serialization.descriptors.f
    public kotlinx.serialization.descriptors.n U() {
        return this.f111056b;
    }

    @Override // kotlinx.serialization.descriptors.f
    public boolean b() {
        return false;
    }

    @Override // kotlinx.serialization.descriptors.f
    public int c(@qd.l String name) {
        Intrinsics.p(name, "name");
        a();
        throw null;
    }

    @Override // kotlinx.serialization.descriptors.f
    @qd.l
    public kotlinx.serialization.descriptors.f d(int i10) {
        a();
        throw null;
    }

    @Override // kotlinx.serialization.descriptors.f
    public int e() {
        return 0;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s2)) {
            return false;
        }
        s2 s2Var = (s2) obj;
        return Intrinsics.g(this.f111055a, s2Var.f111055a) && Intrinsics.g(this.f111056b, s2Var.f111056b);
    }

    @Override // kotlinx.serialization.descriptors.f
    @qd.l
    public String f(int i10) {
        a();
        throw null;
    }

    @Override // kotlinx.serialization.descriptors.f
    @qd.l
    public List<Annotation> g(int i10) {
        a();
        throw null;
    }

    @Override // kotlinx.serialization.descriptors.f
    @qd.l
    public List<Annotation> getAnnotations() {
        return EmptyList.f107855a;
    }

    @Override // kotlinx.serialization.descriptors.f
    @qd.l
    public String h() {
        return this.f111055a;
    }

    public int hashCode() {
        return (this.f111056b.hashCode() * 31) + this.f111055a.hashCode();
    }

    @Override // kotlinx.serialization.descriptors.f
    public boolean i(int i10) {
        a();
        throw null;
    }

    @Override // kotlinx.serialization.descriptors.f
    public boolean isInline() {
        return false;
    }

    @qd.l
    public kotlinx.serialization.descriptors.e j() {
        return this.f111056b;
    }

    @qd.l
    public String toString() {
        return bc.a(new StringBuilder("PrimitiveDescriptor("), this.f111055a, ')');
    }
}