package androidx.window.core;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SpecificationComputer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B/\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ6\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0007\u001a\u00020\u00052\u0017\u0010\u0011\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0002\b\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0011\u0010\u0014\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001d\u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010'\u001a\u00020$8\u0006¢\u0006\f\n\u0004\b\u001a\u0010%\u001a\u0004\b\u001c\u0010&¨\u0006("}, d2 = {"Landroidx/window/core/i;", "", "T", "Landroidx/window/core/m;", "value", "", "tag", "message", "Landroidx/window/core/j;", "logger", "Landroidx/window/core/o;", "verificationMode", "<init>", "(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Landroidx/window/core/j;Landroidx/window/core/o;)V", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "condition", "c", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Landroidx/window/core/m;", "a", "()Ljava/lang/Object;", "b", "Ljava/lang/Object;", "h", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "d", "f", "e", "Landroidx/window/core/j;", "()Landroidx/window/core/j;", "Landroidx/window/core/o;", "i", "()Landroidx/window/core/o;", "Landroidx/window/core/WindowStrictModeException;", "Landroidx/window/core/WindowStrictModeException;", "()Landroidx/window/core/WindowStrictModeException;", "exception", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSpecificationComputer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpecificationComputer.kt\nandroidx/window/core/FailedSpecification\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,170:1\n37#2,2:171\n*S KotlinDebug\n*F\n+ 1 SpecificationComputer.kt\nandroidx/window/core/FailedSpecification\n*L\n142#1:171,2\n*E\n"})
final class i<T> extends m<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final T f64298b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final String f64299c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final String f64300d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final j f64301e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final o f64302f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final WindowStrictModeException f64303g;

    /* JADX INFO: compiled from: SpecificationComputer.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f64304a;

        static {
            int[] iArr = new int[o.values().length];
            try {
                iArr[o.STRICT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[o.LOG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[o.QUIET.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f64304a = iArr;
        }
    }

    public i(@qd.l T value, @qd.l String tag, @qd.l String message, @qd.l j logger, @qd.l o verificationMode) {
        Intrinsics.p(value, "value");
        Intrinsics.p(tag, "tag");
        Intrinsics.p(message, "message");
        Intrinsics.p(logger, "logger");
        Intrinsics.p(verificationMode, "verificationMode");
        this.f64298b = value;
        this.f64299c = tag;
        this.f64300d = message;
        this.f64301e = logger;
        this.f64302f = verificationMode;
        WindowStrictModeException windowStrictModeException = new WindowStrictModeException(b(value, message));
        StackTraceElement[] stackTrace = windowStrictModeException.getStackTrace();
        Intrinsics.o(stackTrace, "getStackTrace(...)");
        windowStrictModeException.setStackTrace((StackTraceElement[]) ArraysKt.D9(stackTrace, 2).toArray(new StackTraceElement[0]));
        this.f64303g = windowStrictModeException;
    }

    @Override // androidx.window.core.m
    @qd.m
    public T a() throws WindowStrictModeException {
        int i10 = a.f64304a[this.f64302f.ordinal()];
        if (i10 == 1) {
            throw this.f64303g;
        }
        if (i10 == 2) {
            this.f64301e.a(this.f64299c, b(this.f64298b, this.f64300d));
            return null;
        }
        if (i10 == 3) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // androidx.window.core.m
    @qd.l
    public m<T> c(@qd.l String message, @qd.l Function1<? super T, Boolean> condition) {
        Intrinsics.p(message, "message");
        Intrinsics.p(condition, "condition");
        return this;
    }

    @qd.l
    public final WindowStrictModeException d() {
        return this.f64303g;
    }

    @qd.l
    public final j e() {
        return this.f64301e;
    }

    @qd.l
    public final String f() {
        return this.f64300d;
    }

    @qd.l
    public final String g() {
        return this.f64299c;
    }

    @qd.l
    public final T h() {
        return this.f64298b;
    }

    @qd.l
    public final o i() {
        return this.f64302f;
    }
}