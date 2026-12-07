package kotlinx.serialization.descriptors;

import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SerialDescriptors.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0097\u0001¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0002H\u0097\u0001¢\u0006\u0004\b\f\u0010\rJ\u001e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\b\u001a\u00020\u0007H\u0097\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0012\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u0007H\u0097\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0015\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u0007H\u0097\u0001¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001b8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010 \u001a\u00020\u00148VX\u0097\u0005¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u001fR\u0014\u0010!\u001a\u00020\u00148VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b!\u0010\u001fR\u0014\u0010$\u001a\u00020\u00078\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8VX\u0097\u0005¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006("}, d2 = {"Lkotlinx/serialization/descriptors/p;", "Lkotlinx/serialization/descriptors/f;", "", "serialName", "original", "<init>", "(Ljava/lang/String;Lkotlinx/serialization/descriptors/f;)V", "", "index", "f", "(I)Ljava/lang/String;", "name", "c", "(Ljava/lang/String;)I", "", "", "g", "(I)Ljava/util/List;", "d", "(I)Lkotlinx/serialization/descriptors/f;", "", "i", "(I)Z", "b", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "Lkotlinx/serialization/descriptors/n;", "U", "()Lkotlinx/serialization/descriptors/n;", "kind", "()Z", "isNullable", "isInline", "e", "()I", "elementsCount", "getAnnotations", "()Ljava/util/List;", "annotations", "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class p implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ f f110914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final String f110915b;

    public p(@qd.l String serialName, @qd.l f original) {
        Intrinsics.p(serialName, "serialName");
        Intrinsics.p(original, "original");
        this.f110914a = original;
        this.f110915b = serialName;
    }

    @Override // kotlinx.serialization.descriptors.f
    @qd.l
    public n U() {
        return this.f110914a.U();
    }

    @Override // kotlinx.serialization.descriptors.f
    public boolean b() {
        return this.f110914a.b();
    }

    @Override // kotlinx.serialization.descriptors.f
    @kotlinx.serialization.g
    public int c(@qd.l String name) {
        Intrinsics.p(name, "name");
        return this.f110914a.c(name);
    }

    @Override // kotlinx.serialization.descriptors.f
    @qd.l
    @kotlinx.serialization.g
    public f d(int i10) {
        return this.f110914a.d(i10);
    }

    @Override // kotlinx.serialization.descriptors.f
    public int e() {
        return this.f110914a.e();
    }

    @Override // kotlinx.serialization.descriptors.f
    @qd.l
    @kotlinx.serialization.g
    public String f(int i10) {
        return this.f110914a.f(i10);
    }

    @Override // kotlinx.serialization.descriptors.f
    @qd.l
    @kotlinx.serialization.g
    public List<Annotation> g(int i10) {
        return this.f110914a.g(i10);
    }

    @Override // kotlinx.serialization.descriptors.f
    @qd.l
    public List<Annotation> getAnnotations() {
        return this.f110914a.getAnnotations();
    }

    @Override // kotlinx.serialization.descriptors.f
    @qd.l
    public String h() {
        return this.f110915b;
    }

    @Override // kotlinx.serialization.descriptors.f
    @kotlinx.serialization.g
    public boolean i(int i10) {
        return this.f110914a.i(i10);
    }

    @Override // kotlinx.serialization.descriptors.f
    public boolean isInline() {
        return this.f110914a.isInline();
    }
}