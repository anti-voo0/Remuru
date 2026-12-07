package androidx.work.impl.constraints.controllers;

import androidx.work.d0;
import androidx.work.f0;
import androidx.work.impl.model.x;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: ContraintControllers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0015B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0014\u001a\u00020\u000f8\u0014X\u0094D¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Landroidx/work/impl/constraints/controllers/g;", "Landroidx/work/impl/constraints/controllers/a;", "Landroidx/work/impl/constraints/e;", "Landroidx/work/impl/constraints/trackers/g;", "tracker", "<init>", "(Landroidx/work/impl/constraints/trackers/g;)V", "Landroidx/work/impl/model/x;", "workSpec", "", "c", "(Landroidx/work/impl/model/x;)Z", "value", "h", "(Landroidx/work/impl/constraints/e;)Z", "", "b", "I", "e", "()I", "reason", "a", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class g extends androidx.work.impl.constraints.controllers.a<androidx.work.impl.constraints.e> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    public static final a f65239c = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private static final String f65240d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f65241b;

    /* JADX INFO: compiled from: ContraintControllers.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/work/impl/constraints/controllers/g$a;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        String strI = d0.i("NetworkNotRoamingCtrlr");
        Intrinsics.o(strI, "tagWithPrefix(\"NetworkNotRoamingCtrlr\")");
        f65240d = strI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(@l androidx.work.impl.constraints.trackers.g<androidx.work.impl.constraints.e> tracker) {
        super(tracker);
        Intrinsics.p(tracker, "tracker");
        this.f65241b = 7;
    }

    @Override // androidx.work.impl.constraints.controllers.d
    public boolean c(@l x workSpec) {
        Intrinsics.p(workSpec, "workSpec");
        return workSpec.f65626j.f() == f0.NOT_ROAMING;
    }

    @Override // androidx.work.impl.constraints.controllers.a
    protected int e() {
        return this.f65241b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.work.impl.constraints.controllers.a
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public boolean g(@l androidx.work.impl.constraints.e value) {
        Intrinsics.p(value, "value");
        return (value.g() && value.i()) ? false : true;
    }
}