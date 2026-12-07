package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Tagged.kt */
/* JADX INFO: loaded from: classes7.dex */
@kotlinx.serialization.i
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b'\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\b\u001a\u00020\u0002*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0006H\u0004¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000e\u0010\tJ\u001f\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0002H\u0004¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lkotlinx/serialization/internal/r1;", "Lkotlinx/serialization/internal/g3;", "", "<init>", "()V", "Lkotlinx/serialization/descriptors/f;", "", "index", "k0", "(Lkotlinx/serialization/descriptors/f;I)Ljava/lang/String;", "nestedName", "l0", "(Ljava/lang/String;)Ljava/lang/String;", "descriptor", "j0", "parentName", "childName", "i0", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "m0", "()Ljava/lang/String;", "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class r1 extends g3<String> {
    @qd.l
    protected String i0(@qd.l String parentName, @qd.l String childName) {
        Intrinsics.p(parentName, "parentName");
        Intrinsics.p(childName, "childName");
        if (parentName.length() == 0) {
            return childName;
        }
        return parentName + org.apache.commons.io.j.f116242a + childName;
    }

    @qd.l
    protected String j0(@qd.l kotlinx.serialization.descriptors.f descriptor, int i10) {
        Intrinsics.p(descriptor, "descriptor");
        return descriptor.f(i10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.g3
    @qd.l
    /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
    public final String d0(@qd.l kotlinx.serialization.descriptors.f fVar, int i10) {
        Intrinsics.p(fVar, "<this>");
        return l0(j0(fVar, i10));
    }

    @qd.l
    protected final String l0(@qd.l String nestedName) {
        Intrinsics.p(nestedName, "nestedName");
        String str = (String) c0();
        if (str == null) {
            str = "";
        }
        return i0(str, nestedName);
    }

    @qd.l
    protected final String m0() {
        return e0().isEmpty() ? "$" : CollectionsKt.r3(e0(), ".", "$.", null, 0, null, null, 60, null);
    }
}