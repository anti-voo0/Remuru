package androidx.window.embedding;

import android.content.Context;
import androidx.window.embedding.j0;
import java.io.IOException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.EmptySet;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: RuleController.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u0000 \u00122\u00020\u0001:\u0001\fB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\rJ\u001b\u0010\u0010\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0014¨\u0006\u0015"}, d2 = {"Landroidx/window/embedding/l1;", "", "Landroidx/window/embedding/j0;", "embeddingBackend", "<init>", "(Landroidx/window/embedding/j0;)V", "", "Landroidx/window/embedding/t0;", "d", "()Ljava/util/Set;", "rule", "", "a", "(Landroidx/window/embedding/t0;)V", "f", "rules", "g", "(Ljava/util/Set;)V", "b", "()V", "Landroidx/window/embedding/j0;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class l1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f64573b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final j0 f64574a;

    /* JADX INFO: compiled from: RuleController.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/window/embedding/l1$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroidx/window/embedding/l1;", "a", "(Landroid/content/Context;)Landroidx/window/embedding/l1;", "", "staticRuleResourceId", "", "Landroidx/window/embedding/t0;", "b", "(Landroid/content/Context;I)Ljava/util/Set;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @JvmStatic
        @qd.l
        public final l1 a(@qd.l Context context) {
            Intrinsics.p(context, "context");
            Context applicationContext = context.getApplicationContext();
            j0.a aVar = j0.f64477a;
            Intrinsics.m(applicationContext);
            return new l1(aVar.d(applicationContext));
        }

        @JvmStatic
        @qd.l
        public final Set<t0> b(@qd.l Context context, @androidx.annotation.o1 int i10) throws XmlPullParserException, IOException {
            Intrinsics.p(context, "context");
            m1 m1Var = m1.f64580a;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.o(applicationContext, "getApplicationContext(...)");
            Set<t0> setF = m1Var.f(applicationContext, i10);
            return setF == null ? EmptySet.f107857a : setF;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public l1(@qd.l j0 embeddingBackend) {
        Intrinsics.p(embeddingBackend, "embeddingBackend");
        this.f64574a = embeddingBackend;
    }

    @JvmStatic
    @qd.l
    public static final l1 c(@qd.l Context context) {
        return f64573b.a(context);
    }

    @JvmStatic
    @qd.l
    public static final Set<t0> e(@qd.l Context context, @androidx.annotation.o1 int i10) {
        return f64573b.b(context, i10);
    }

    public final void a(@qd.l t0 rule) {
        Intrinsics.p(rule, "rule");
        this.f64574a.u(rule);
    }

    public final void b() {
        this.f64574a.h(EmptySet.f107857a);
    }

    @qd.l
    public final Set<t0> d() {
        return this.f64574a.B();
    }

    public final void f(@qd.l t0 rule) {
        Intrinsics.p(rule, "rule");
        this.f64574a.w(rule);
    }

    public final void g(@qd.l Set<? extends t0> rules) {
        Intrinsics.p(rules, "rules");
        this.f64574a.h(rules);
    }
}