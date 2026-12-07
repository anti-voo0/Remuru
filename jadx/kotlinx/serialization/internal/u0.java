package kotlinx.serialization.internal;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: InlineClassDescriptor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0012\u001a\u00020\r8\u0016X\u0096D¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lkotlinx/serialization/internal/u0;", "Lkotlinx/serialization/internal/l2;", "", "name", "Lkotlinx/serialization/internal/p0;", "generatedSerializer", "<init>", "(Ljava/lang/String;Lkotlinx/serialization/internal/p0;)V", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "m", "Z", "isInline", "()Z", "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@PublishedApi
@SourceDebugExtension({"SMAP\nInlineClassDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InlineClassDescriptor.kt\nkotlinx/serialization/internal/InlineClassDescriptor\n+ 2 PluginGeneratedSerialDescriptor.kt\nkotlinx/serialization/internal/PluginGeneratedSerialDescriptorKt\n*L\n1#1,44:1\n111#2,10:45\n*S KotlinDebug\n*F\n+ 1 InlineClassDescriptor.kt\nkotlinx/serialization/internal/InlineClassDescriptor\n*L\n22#1:45,10\n*E\n"})
public final class u0 extends l2 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f111070m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(@qd.l String name, @qd.l p0<?> generatedSerializer) {
        super(name, generatedSerializer, 1);
        Intrinsics.p(name, "name");
        Intrinsics.p(generatedSerializer, "generatedSerializer");
        this.f111070m = true;
    }

    @Override // kotlinx.serialization.internal.l2
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof u0) {
            kotlinx.serialization.descriptors.f fVar = (kotlinx.serialization.descriptors.f) obj;
            if (Intrinsics.g(h(), fVar.h())) {
                u0 u0Var = (u0) obj;
                if (u0Var.f111070m && Arrays.equals(t(), u0Var.t()) && e() == fVar.e()) {
                    int iE = e();
                    for (int i10 = 0; i10 < iE; i10++) {
                        if (Intrinsics.g(d(i10).h(), fVar.d(i10).h()) && Intrinsics.g(d(i10).U(), fVar.d(i10).U())) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // kotlinx.serialization.internal.l2
    public int hashCode() {
        return super.hashCode() * 31;
    }

    @Override // kotlinx.serialization.internal.l2, kotlinx.serialization.descriptors.f
    public boolean isInline() {
        return this.f111070m;
    }
}