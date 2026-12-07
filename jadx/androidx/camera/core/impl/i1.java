package androidx.camera.core.impl;

import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.collections.builders.SetBuilder;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DynamicRanges.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ1\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006H\u0007¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0011¨\u0006\u0014"}, d2 = {"Landroidx/camera/core/impl/i1;", "", "<init>", "()V", "Landroidx/camera/core/m0;", "dynamicRangeToTest", "", "fullySpecifiedDynamicRanges", "", "c", "(Landroidx/camera/core/m0;Ljava/util/Set;)Z", "dynamicRangesToTest", "e", "(Ljava/util/Set;Ljava/util/Set;)Ljava/util/Set;", "underSpecifiedDynamicRange", "fullySpecifiedDynamicRange", "d", "(Landroidx/camera/core/m0;Landroidx/camera/core/m0;)Z", "a", "b", "camera-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDynamicRanges.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DynamicRanges.kt\nandroidx/camera/core/impl/DynamicRanges\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,130:1\n288#2,2:131\n1855#2:133\n1855#2,2:134\n1856#2:136\n*S KotlinDebug\n*F\n+ 1 DynamicRanges.kt\nandroidx/camera/core/impl/DynamicRanges\n*L\n40#1:131,2\n65#1:133\n74#1:134,2\n65#1:136\n*E\n"})
public final class i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final i1 f4540a = new i1();

    private i1() {
    }

    private final boolean a(androidx.camera.core.m0 m0Var, androidx.camera.core.m0 m0Var2) {
        androidx.core.util.t.o(m0Var2.e(), "Fully specified range is not actually fully specified.");
        return m0Var.a() == 0 || m0Var.a() == m0Var2.a();
    }

    private final boolean b(androidx.camera.core.m0 m0Var, androidx.camera.core.m0 m0Var2) {
        androidx.core.util.t.o(m0Var2.e(), "Fully specified range is not actually fully specified.");
        int iB = m0Var.b();
        if (iB == 0) {
            return true;
        }
        int iB2 = m0Var2.b();
        return (iB == 2 && iB2 != 1) || iB == iB2;
    }

    @JvmStatic
    public static final boolean c(@qd.l androidx.camera.core.m0 dynamicRangeToTest, @qd.l Set<androidx.camera.core.m0> fullySpecifiedDynamicRanges) {
        Object next;
        Intrinsics.p(dynamicRangeToTest, "dynamicRangeToTest");
        Intrinsics.p(fullySpecifiedDynamicRanges, "fullySpecifiedDynamicRanges");
        if (dynamicRangeToTest.e()) {
            return fullySpecifiedDynamicRanges.contains(dynamicRangeToTest);
        }
        Iterator<T> it = fullySpecifiedDynamicRanges.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (f4540a.d(dynamicRangeToTest, (androidx.camera.core.m0) next)) {
                break;
            }
        }
        return next != null;
    }

    private final boolean d(androidx.camera.core.m0 m0Var, androidx.camera.core.m0 m0Var2) {
        return a(m0Var, m0Var2) && b(m0Var, m0Var2);
    }

    @JvmStatic
    @qd.l
    public static final Set<androidx.camera.core.m0> e(@qd.l Set<androidx.camera.core.m0> dynamicRangesToTest, @qd.l Set<androidx.camera.core.m0> fullySpecifiedDynamicRanges) {
        Intrinsics.p(dynamicRangesToTest, "dynamicRangesToTest");
        Intrinsics.p(fullySpecifiedDynamicRanges, "fullySpecifiedDynamicRanges");
        if (dynamicRangesToTest.isEmpty()) {
            throw new IllegalArgumentException("Candidate dynamic range set must contain at least 1 candidate dynamic range.");
        }
        SetBuilder setBuilder = new SetBuilder();
        for (androidx.camera.core.m0 m0Var : dynamicRangesToTest) {
            if (!m0Var.e()) {
                for (androidx.camera.core.m0 m0Var2 : fullySpecifiedDynamicRanges) {
                    if (f4540a.d(m0Var, m0Var2)) {
                        setBuilder.add(m0Var2);
                    }
                }
            } else if (fullySpecifiedDynamicRanges.contains(m0Var)) {
                setBuilder.add(m0Var);
            }
        }
        return SetsKt.a(setBuilder);
    }
}