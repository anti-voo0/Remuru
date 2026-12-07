package androidx.work.impl.constraints.controllers;

import androidx.work.impl.model.x;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: ContraintControllers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0013\u001a\u00020\u000e8\u0014X\u0094D¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Landroidx/work/impl/constraints/controllers/i;", "Landroidx/work/impl/constraints/controllers/a;", "", "Landroidx/work/impl/constraints/trackers/g;", "tracker", "<init>", "(Landroidx/work/impl/constraints/trackers/g;)V", "Landroidx/work/impl/model/x;", "workSpec", "c", "(Landroidx/work/impl/model/x;)Z", "value", "h", "(Z)Z", "", "b", "I", "e", "()I", "reason", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class i extends a<Boolean> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f65243b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(@l androidx.work.impl.constraints.trackers.g<Boolean> tracker) {
        super(tracker);
        Intrinsics.p(tracker, "tracker");
        this.f65243b = 9;
    }

    @Override // androidx.work.impl.constraints.controllers.d
    public boolean c(@l x workSpec) {
        Intrinsics.p(workSpec, "workSpec");
        return workSpec.f65626j.k();
    }

    @Override // androidx.work.impl.constraints.controllers.a
    protected int e() {
        return this.f65243b;
    }

    @Override // androidx.work.impl.constraints.controllers.a
    public boolean g(Boolean bool) {
        return !bool.booleanValue();
    }

    protected boolean h(boolean z10) {
        return !z10;
    }
}