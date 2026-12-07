package androidx.activity.result;

import android.content.Context;
import android.content.Intent;
import androidx.activity.result.g;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ActivityResultCaller.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003B1\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006\u0012\u0006\u0010\b\u001a\u00028\u0000¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\b\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR'\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00010\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u001c\u001a\u0004\b\u001d\u0010\u0017R&\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u0015\u001a\u0004\b\u0012\u0010\u0017¨\u0006!"}, d2 = {"Landroidx/activity/result/g;", "I", "O", "Landroidx/activity/result/i;", "", "launcher", "Lb/a;", "callerContract", "callerInput", "<init>", "(Landroidx/activity/result/i;Lb/a;Ljava/lang/Object;)V", "input", "Landroidx/core/app/g;", "options", "i", "(Lkotlin/Unit;Landroidx/core/app/g;)V", "d", "()V", "a", "Landroidx/activity/result/i;", "b", "Lb/a;", "f", "()Lb/a;", "c", "Ljava/lang/Object;", "g", "()Ljava/lang/Object;", "Lkotlin/Lazy;", "h", "resultContract", "e", "contract", "activity"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class g<I, O> extends i<Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final i<I> f1443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final b.a<I, O> f1444b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final I f1445c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Lazy f1446d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final b.a<Unit, O> f1447e;

    /* JADX INFO: compiled from: ActivityResultCaller.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\f\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"androidx/activity/result/g$a", "Lb/a;", "", "Landroid/content/Context;", "context", "input", "Landroid/content/Intent;", "d", "(Landroid/content/Context;Lkotlin/Unit;)Landroid/content/Intent;", "", "resultCode", "intent", "c", "(ILandroid/content/Intent;)Ljava/lang/Object;", "activity"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends b.a<Unit, O> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g<I, O> f1448a;

        a(g<I, O> gVar) {
            this.f1448a = gVar;
        }

        @Override // b.a
        public O c(int i10, Intent intent) {
            return this.f1448a.f().c(i10, intent);
        }

        @Override // b.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Intent a(Context context, Unit input) {
            Intrinsics.p(context, "context");
            Intrinsics.p(input, "input");
            return this.f1448a.f().a(context, this.f1448a.g());
        }
    }

    public g(@qd.l i<I> launcher, @qd.l b.a<I, O> callerContract, I i10) {
        Intrinsics.p(launcher, "launcher");
        Intrinsics.p(callerContract, "callerContract");
        this.f1443a = launcher;
        this.f1444b = callerContract;
        this.f1445c = i10;
        this.f1446d = LazyKt.c(new Function0() { // from class: androidx.activity.result.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return new g.a(this.f1442a);
            }
        });
        this.f1447e = h();
    }

    public static a e(g gVar) {
        return new a(gVar);
    }

    private final b.a<Unit, O> h() {
        return (b.a) this.f1446d.getValue();
    }

    private static final a j(g gVar) {
        return new a(gVar);
    }

    @Override // androidx.activity.result.i
    @qd.l
    public b.a<Unit, ?> a() {
        return this.f1447e;
    }

    @Override // androidx.activity.result.i
    public void d() {
        this.f1443a.d();
    }

    @qd.l
    public final b.a<I, O> f() {
        return this.f1444b;
    }

    public final I g() {
        return this.f1445c;
    }

    @Override // androidx.activity.result.i
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public void c(@qd.l Unit input, @qd.m androidx.core.app.g gVar) {
        Intrinsics.p(input, "input");
        this.f1443a.c(this.f1445c, gVar);
    }
}