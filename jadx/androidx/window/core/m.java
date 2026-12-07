package androidx.window.core;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SpecificationComputer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\t\b \u0018\u0000 \r*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J6\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\b\tH&¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\r\u001a\u0004\u0018\u00018\u0000H&¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0005H\u0004¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Landroidx/window/core/m;", "", "T", "<init>", "()V", "", "message", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "condition", "c", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Landroidx/window/core/m;", "a", "()Ljava/lang/Object;", "value", "b", "(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class m<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final a f64311a = new a();

    /* JADX INFO: compiled from: SpecificationComputer.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000b\"\b\b\u0001\u0010\u0004*\u00020\u0001*\u00028\u00012\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/window/core/m$a;", "", "<init>", "()V", "T", "", "tag", "Landroidx/window/core/o;", "verificationMode", "Landroidx/window/core/j;", "logger", "Landroidx/window/core/m;", "a", "(Ljava/lang/Object;Ljava/lang/String;Landroidx/window/core/o;Landroidx/window/core/j;)Landroidx/window/core/m;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public static /* synthetic */ m b(a aVar, Object obj, String str, o oVar, j jVar, int i10, Object obj2) {
            if ((i10 & 2) != 0) {
                oVar = d.f64282a.a();
            }
            if ((i10 & 4) != 0) {
                jVar = b.f64275a;
            }
            return aVar.a(obj, str, oVar, jVar);
        }

        @qd.l
        public final <T> m<T> a(@qd.l T t10, @qd.l String tag, @qd.l o verificationMode, @qd.l j logger) {
            Intrinsics.p(t10, "<this>");
            Intrinsics.p(tag, "tag");
            Intrinsics.p(verificationMode, "verificationMode");
            Intrinsics.p(logger, "logger");
            return new n(t10, tag, verificationMode, logger);
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    @qd.m
    public abstract T a();

    @qd.l
    protected final String b(@qd.l Object value, @qd.l String message) {
        Intrinsics.p(value, "value");
        Intrinsics.p(message, "message");
        return message + " value: " + value;
    }

    @qd.l
    public abstract m<T> c(@qd.l String str, @qd.l Function1<? super T, Boolean> function1);
}