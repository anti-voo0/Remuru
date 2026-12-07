package androidx.compose.runtime.saveable;

import androidx.compose.runtime.f7;
import androidx.compose.runtime.saveable.w;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: RememberSaveable.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\u00020\u0003BG\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00028\u0000\u0012\u0010\u0010\r\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00050\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012JM\u0010\u0013\u001a\u00020\u00102\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00028\u00002\u0010\u0010\r\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00050\f¢\u0006\u0004\b\u0013\u0010\u000fJ\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0012J\u000f\u0010\u0018\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u0012J\u000f\u0010\u0019\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0019\u0010\u0012J!\u0010\u001a\u001a\u0004\u0018\u00018\u00002\u0010\u0010\r\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00050\f¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001cR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001fR\u0016\u0010\u000b\u001a\u00028\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010 R \u0010\r\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00050\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010!R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u001c\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006*"}, d2 = {"Landroidx/compose/runtime/saveable/m;", "T", "Landroidx/compose/runtime/saveable/h0;", "Landroidx/compose/runtime/f7;", "Landroidx/compose/runtime/saveable/d0;", "", "saver", "Landroidx/compose/runtime/saveable/w;", "registry", "", "key", "value", "", "inputs", "<init>", "(Landroidx/compose/runtime/saveable/d0;Landroidx/compose/runtime/saveable/w;Ljava/lang/String;Ljava/lang/Object;[Ljava/lang/Object;)V", "", "d", "()V", "e", "", "a", "(Ljava/lang/Object;)Z", "j", "w", "q", "c", "([Ljava/lang/Object;)Ljava/lang/Object;", "Landroidx/compose/runtime/saveable/d0;", "b", "Landroidx/compose/runtime/saveable/w;", "Ljava/lang/String;", "Ljava/lang/Object;", "[Ljava/lang/Object;", "Landroidx/compose/runtime/saveable/w$a;", "f", "Landroidx/compose/runtime/saveable/w$a;", "entry", "Lkotlin/Function0;", "g", "Lkotlin/jvm/functions/Function0;", "valueProvider", "runtime-saveable"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRememberSaveable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RememberSaveable.kt\nandroidx/compose/runtime/saveable/SaveableHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,386:1\n1#2:387\n*E\n"})
final class m<T> implements h0, f7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private d0<T, Object> f31129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private w f31130b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private String f31131c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private T f31132d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private Object[] f31133e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private w.a f31134f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final Function0<Object> f31135g = new Function0() { // from class: androidx.compose.runtime.saveable.l
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return m.f(this.f31128a);
        }
    };

    public m(@qd.l d0<T, Object> d0Var, @qd.m w wVar, @qd.l String str, T t10, @qd.l Object[] objArr) {
        this.f31129a = d0Var;
        this.f31130b = wVar;
        this.f31131c = str;
        this.f31132d = t10;
        this.f31133e = objArr;
    }

    private final void d() {
        w wVar = this.f31130b;
        if (this.f31134f != null) {
            throw new IllegalArgumentException(("entry(" + this.f31134f + ") is not null").toString());
        }
        if (wVar != null) {
            j.d(wVar, this.f31135g.invoke());
            this.f31134f = wVar.b(this.f31131c, this.f31135g);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object f(m mVar) {
        d0<T, Object> d0Var = mVar.f31129a;
        T t10 = mVar.f31132d;
        if (t10 != null) {
            return d0Var.a(mVar, t10);
        }
        throw new IllegalArgumentException("Value should be initialized");
    }

    @Override // androidx.compose.runtime.saveable.h0
    public boolean a(@qd.l Object obj) {
        w wVar = this.f31130b;
        return wVar == null || wVar.a(obj);
    }

    @qd.m
    public final T c(@qd.l Object[] objArr) {
        if (Arrays.equals(objArr, this.f31133e)) {
            return this.f31132d;
        }
        return null;
    }

    public final void e(@qd.l d0<T, Object> d0Var, @qd.m w wVar, @qd.l String str, T t10, @qd.l Object[] objArr) {
        boolean z10;
        boolean z11 = true;
        if (this.f31130b != wVar) {
            this.f31130b = wVar;
            z10 = true;
        } else {
            z10 = false;
        }
        if (Intrinsics.g(this.f31131c, str)) {
            z11 = z10;
        } else {
            this.f31131c = str;
        }
        this.f31129a = d0Var;
        this.f31132d = t10;
        this.f31133e = objArr;
        w.a aVar = this.f31134f;
        if (aVar == null || !z11) {
            return;
        }
        if (aVar != null) {
            aVar.a();
        }
        this.f31134f = null;
        d();
    }

    @Override // androidx.compose.runtime.f7
    public void j() {
        d();
    }

    @Override // androidx.compose.runtime.f7
    public void q() {
        w.a aVar = this.f31134f;
        if (aVar != null) {
            aVar.a();
        }
    }

    @Override // androidx.compose.runtime.f7
    public void w() {
        w.a aVar = this.f31134f;
        if (aVar != null) {
            aVar.a();
        }
    }
}