package androidx.window.core;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SpecificationComputer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B'\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ6\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\r\u001a\u00020\u00052\u0017\u0010\u0011\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0002\b\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001a\u0010 \u001a\u0004\b\u001c\u0010!¨\u0006\""}, d2 = {"Landroidx/window/core/n;", "", "T", "Landroidx/window/core/m;", "value", "", "tag", "Landroidx/window/core/o;", "verificationMode", "Landroidx/window/core/j;", "logger", "<init>", "(Ljava/lang/Object;Ljava/lang/String;Landroidx/window/core/o;Landroidx/window/core/j;)V", "message", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "condition", "c", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Landroidx/window/core/m;", "a", "()Ljava/lang/Object;", "b", "Ljava/lang/Object;", "f", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "d", "Landroidx/window/core/o;", "g", "()Landroidx/window/core/o;", "Landroidx/window/core/j;", "()Landroidx/window/core/j;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class n<T> extends m<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final T f64312b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final String f64313c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final o f64314d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final j f64315e;

    public n(@qd.l T value, @qd.l String tag, @qd.l o verificationMode, @qd.l j logger) {
        Intrinsics.p(value, "value");
        Intrinsics.p(tag, "tag");
        Intrinsics.p(verificationMode, "verificationMode");
        Intrinsics.p(logger, "logger");
        this.f64312b = value;
        this.f64313c = tag;
        this.f64314d = verificationMode;
        this.f64315e = logger;
    }

    @Override // androidx.window.core.m
    @qd.l
    public T a() {
        return this.f64312b;
    }

    @Override // androidx.window.core.m
    @qd.l
    public m<T> c(@qd.l String message, @qd.l Function1<? super T, Boolean> condition) {
        Intrinsics.p(message, "message");
        Intrinsics.p(condition, "condition");
        return condition.invoke(this.f64312b).booleanValue() ? this : new i(this.f64312b, this.f64313c, message, this.f64315e, this.f64314d);
    }

    @qd.l
    public final j d() {
        return this.f64315e;
    }

    @qd.l
    public final String e() {
        return this.f64313c;
    }

    @qd.l
    public final T f() {
        return this.f64312b;
    }

    @qd.l
    public final o g() {
        return this.f64314d;
    }
}