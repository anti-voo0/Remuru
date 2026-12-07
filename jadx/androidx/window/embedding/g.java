package androidx.window.embedding;

import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ActivityRule.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\f\u0018\u00002\u00020\u0001:\u0001\u001dB+\b\u0000\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\f\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0005H\u0080\u0002¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u0017\u0010\u001c¨\u0006\u001e"}, d2 = {"Landroidx/window/embedding/g;", "Landroidx/window/embedding/t0;", "", "tag", "", "Landroidx/window/embedding/f;", "filters", "", "alwaysExpand", "<init>", "(Ljava/lang/String;Ljava/util/Set;Z)V", "filter", "d", "(Landroidx/window/embedding/f;)Landroidx/window/embedding/g;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "b", "Ljava/util/Set;", "c", "()Ljava/util/Set;", "Z", "()Z", "a", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class g extends t0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Set<f> f64416b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f64417c;

    /* JADX INFO: compiled from: ActivityRule.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012R\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0013R\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0014¨\u0006\u0015"}, d2 = {"Landroidx/window/embedding/g$a;", "", "", "Landroidx/window/embedding/f;", "filters", "<init>", "(Ljava/util/Set;)V", "", "alwaysExpand", "b", "(Z)Landroidx/window/embedding/g$a;", "", "tag", "c", "(Ljava/lang/String;)Landroidx/window/embedding/g$a;", "Landroidx/window/embedding/g;", "a", "()Landroidx/window/embedding/g;", "Ljava/util/Set;", "Ljava/lang/String;", "Z", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nActivityRule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityRule.kt\nandroidx/window/embedding/ActivityRule$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,109:1\n1#2:110\n*E\n"})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final Set<f> f64418a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.m
        private String f64419b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f64420c;

        public a(@qd.l Set<f> filters) {
            Intrinsics.p(filters, "filters");
            this.f64418a = filters;
        }

        @qd.l
        public final g a() {
            return new g(this.f64419b, this.f64418a, this.f64420c);
        }

        @qd.l
        public final a b(boolean z10) {
            this.f64420c = z10;
            return this;
        }

        @qd.l
        public final a c(@qd.m String str) {
            this.f64419b = str;
            return this;
        }
    }

    public /* synthetic */ g(String str, Set set, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, set, (i10 & 4) != 0 ? false : z10);
    }

    public final boolean b() {
        return this.f64417c;
    }

    @qd.l
    public final Set<f> c() {
        return this.f64416b;
    }

    @qd.l
    public final g d(@qd.l f filter) {
        Intrinsics.p(filter, "filter");
        return new g(a(), SetsKt.D(this.f64416b, filter), this.f64417c);
    }

    @Override // androidx.window.embedding.t0
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g) || !super.equals(obj)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.g(this.f64416b, gVar.f64416b) && this.f64417c == gVar.f64417c;
    }

    @Override // androidx.window.embedding.t0
    public int hashCode() {
        return Boolean.hashCode(this.f64417c) + ((this.f64416b.hashCode() + (super.hashCode() * 31)) * 31);
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ActivityRule:{tag={");
        sb2.append(a());
        sb2.append("},filters={");
        sb2.append(this.f64416b);
        sb2.append("}, alwaysExpand={");
        return androidx.appcompat.app.h.a(sb2, this.f64417c, "}}");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(@qd.m String str, @qd.l Set<f> filters, boolean z10) {
        super(str);
        Intrinsics.p(filters, "filters");
        this.f64416b = filters;
        this.f64417c = z10;
    }
}