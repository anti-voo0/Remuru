package androidx.savedstate.serialization;

import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SavedStateConfiguration.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\u0018\u0000 \u00132\u00020\u0001:\u0002\n\u000eB'\b\u0002\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\n\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\f\u0010\u0011\u001a\u0004\b\u000e\u0010\u0012¨\u0006\u0014"}, d2 = {"Landroidx/savedstate/serialization/h;", "", "Lkotlinx/serialization/modules/f;", "serializersModule", "", "classDiscriminatorMode", "", "encodeDefaults", "<init>", "(Lkotlinx/serialization/modules/f;IZ)V", "a", "Lkotlinx/serialization/modules/f;", "c", "()Lkotlinx/serialization/modules/f;", "b", "I", "()I", "Z", "()Z", "d", "savedstate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    public static final b f63093d = new b();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final h f63094e = new h(null, 0, false, 7, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final kotlinx.serialization.modules.f f63095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f63096b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f63097c;

    /* JADX INFO: compiled from: SavedStateConfiguration.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0006\u0010\u0007R\"\u0010\u000e\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR(\u0010\u0018\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R(\u0010\u001f\u001a\u00020\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0004\b\u001a\u0010\u001b\u0012\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u0010\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Landroidx/savedstate/serialization/h$a;", "", "Landroidx/savedstate/serialization/h;", "configuration", "<init>", "(Landroidx/savedstate/serialization/h;)V", "a", "()Landroidx/savedstate/serialization/h;", "Lkotlinx/serialization/modules/f;", "Lkotlinx/serialization/modules/f;", "f", "()Lkotlinx/serialization/modules/f;", "i", "(Lkotlinx/serialization/modules/f;)V", "serializersModule", "", "b", "Z", "d", "()Z", "h", "(Z)V", "e", "()V", "encodeDefaults", "", "c", "I", "()I", "g", "(I)V", "classDiscriminatorMode", "savedstate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private kotlinx.serialization.modules.f f63098a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f63099b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f63100c;

        public a(@qd.l h configuration) {
            Intrinsics.p(configuration, "configuration");
            this.f63098a = configuration.c();
            this.f63099b = configuration.b();
            this.f63100c = configuration.a();
        }

        public static /* synthetic */ void c() {
        }

        public static /* synthetic */ void e() {
        }

        @qd.l
        public final h a() {
            return new h(kotlinx.serialization.modules.k.c(i.f63101a, this.f63098a), this.f63100c, this.f63099b, null);
        }

        public final int b() {
            return this.f63100c;
        }

        public final boolean d() {
            return this.f63099b;
        }

        @qd.l
        public final kotlinx.serialization.modules.f f() {
            return this.f63098a;
        }

        public final void g(int i10) {
            this.f63100c = i10;
        }

        public final void h(boolean z10) {
            this.f63099b = z10;
        }

        public final void i(@qd.l kotlinx.serialization.modules.f fVar) {
            Intrinsics.p(fVar, "<set-?>");
            this.f63098a = fVar;
        }
    }

    /* JADX INFO: compiled from: SavedStateConfiguration.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/savedstate/serialization/h$b;", "", "<init>", "()V", "Landroidx/savedstate/serialization/h;", "DEFAULT", "Landroidx/savedstate/serialization/h;", "savedstate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public /* synthetic */ h(kotlinx.serialization.modules.f fVar, int i10, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(fVar, i10, z10);
    }

    public final int a() {
        return this.f63096b;
    }

    public final boolean b() {
        return this.f63097c;
    }

    @qd.l
    public final kotlinx.serialization.modules.f c() {
        return this.f63095a;
    }

    private h(kotlinx.serialization.modules.f fVar, int i10, boolean z10) {
        this.f63095a = fVar;
        this.f63096b = i10;
        this.f63097c = z10;
    }

    /* synthetic */ h(kotlinx.serialization.modules.f fVar, int i10, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? i.f63101a : fVar, (i11 & 2) != 0 ? 2 : i10, (i11 & 4) != 0 ? false : z10);
    }
}