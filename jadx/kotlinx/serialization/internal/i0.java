package kotlinx.serialization.internal;

import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.descriptors.j;
import kotlinx.serialization.descriptors.n;
import kotlinx.serialization.descriptors.o;

/* JADX INFO: compiled from: Enums.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u001a\u001a\u00020\u00158\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R!\u0010 \u001a\b\u0012\u0004\u0012\u00020\t0\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lkotlinx/serialization/internal/i0;", "Lkotlinx/serialization/internal/l2;", "", "name", "", "elementsCount", "<init>", "(Ljava/lang/String;I)V", "index", "Lkotlinx/serialization/descriptors/f;", "d", "(I)Lkotlinx/serialization/descriptors/f;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "toString", "()Ljava/lang/String;", "hashCode", "()I", "Lkotlinx/serialization/descriptors/n;", "m", "Lkotlinx/serialization/descriptors/n;", "U", "()Lkotlinx/serialization/descriptors/n;", "kind", "", "n", "Lkotlin/Lazy;", "B", "()[Lkotlinx/serialization/descriptors/f;", "elementDescriptors", "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@PublishedApi
@SourceDebugExtension({"SMAP\nEnums.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Enums.kt\nkotlinx/serialization/internal/EnumDescriptor\n+ 2 Platform.kt\nkotlinx/serialization/internal/PlatformKt\n+ 3 Platform.common.kt\nkotlinx/serialization/internal/Platform_commonKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,148:1\n16#2:149\n160#3:150\n1797#4,3:151\n*S KotlinDebug\n*F\n+ 1 Enums.kt\nkotlinx/serialization/internal/EnumDescriptor\n*L\n28#1:149\n46#1:150\n46#1:151,3\n*E\n"})
public final class i0 extends l2 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private final kotlinx.serialization.descriptors.n f110975m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private final Lazy f110976n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(@qd.l final String name, final int i10) {
        super(name, null, i10, 2, null);
        Intrinsics.p(name, "name");
        this.f110975m = n.b.f110909a;
        this.f110976n = LazyKt.c(new Function0() { // from class: kotlinx.serialization.internal.h0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return i0.A(i10, name, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlinx.serialization.descriptors.f[] A(int i10, String str, i0 i0Var) {
        kotlinx.serialization.descriptors.f[] fVarArr = new kotlinx.serialization.descriptors.f[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            fVarArr[i11] = kotlinx.serialization.descriptors.m.i(str + org.apache.commons.io.j.f116242a + i0Var.f(i11), o.d.f110913a, new kotlinx.serialization.descriptors.f[0], null, 8, null);
        }
        return fVarArr;
    }

    private final kotlinx.serialization.descriptors.f[] B() {
        return (kotlinx.serialization.descriptors.f[]) this.f110976n.getValue();
    }

    @Override // kotlinx.serialization.internal.l2, kotlinx.serialization.descriptors.f
    @qd.l
    public kotlinx.serialization.descriptors.n U() {
        return this.f110975m;
    }

    @Override // kotlinx.serialization.internal.l2, kotlinx.serialization.descriptors.f
    @qd.l
    public kotlinx.serialization.descriptors.f d(int i10) {
        return B()[i10];
    }

    @Override // kotlinx.serialization.internal.l2
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof kotlinx.serialization.descriptors.f)) {
            return false;
        }
        kotlinx.serialization.descriptors.f fVar = (kotlinx.serialization.descriptors.f) obj;
        return fVar.U() == n.b.f110909a && Intrinsics.g(h(), fVar.h()) && Intrinsics.g(f2.a(this), f2.a(fVar));
    }

    @Override // kotlinx.serialization.internal.l2
    public int hashCode() {
        int iHashCode = h().hashCode();
        Iterator it = ((j.d) kotlinx.serialization.descriptors.j.c(this)).iterator();
        int iHashCode2 = 1;
        while (true) {
            j.b bVar = (j.b) it;
            if (!bVar.hasNext()) {
                return (iHashCode * 31) + iHashCode2;
            }
            String next = bVar.next();
            iHashCode2 = (iHashCode2 * 31) + (next != null ? next.hashCode() : 0);
        }
    }

    @Override // kotlinx.serialization.internal.l2
    @qd.l
    public String toString() {
        return CollectionsKt.r3(kotlinx.serialization.descriptors.j.c(this), ", ", h() + '(', ")", 0, null, null, 56, null);
    }
}