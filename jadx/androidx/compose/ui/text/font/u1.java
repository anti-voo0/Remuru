package androidx.compose.ui.text.font;

import androidx.compose.runtime.d9;
import androidx.compose.ui.text.font.v1;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FontFamilyResolver.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J;\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u001e\u0010\t\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\u000f\u001a\u00020\b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\r2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0018\u001a\u00020\u00138\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R \u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Landroidx/compose/ui/text/font/u1;", "", "<init>", "()V", "Landroidx/compose/ui/text/font/s1;", "typefaceRequest", "Lkotlin/Function1;", "Landroidx/compose/ui/text/font/v1;", "", "resolveTypeface", "Landroidx/compose/runtime/d9;", "f", "(Landroidx/compose/ui/text/font/s1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/d9;", "", "typefaceRequests", "e", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "b", "(Landroidx/compose/ui/text/font/s1;)Landroidx/compose/ui/text/font/v1;", "Landroidx/compose/ui/text/platform/c0;", "a", "Landroidx/compose/ui/text/platform/c0;", "c", "()Landroidx/compose/ui/text/platform/c0;", "lock", "Landroidx/collection/k1;", "Landroidx/collection/k1;", "resultCache", "", "d", "()I", "size", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nFontFamilyResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FontFamilyResolver.kt\nandroidx/compose/ui/text/font/TypefaceRequestCache\n+ 2 Synchronization.android.kt\nandroidx/compose/ui/text/platform/Synchronization_jvmKt\n*L\n1#1,259:1\n28#2:260\n35#2:261\n35#2:262\n35#2:263\n35#2:264\n35#2:265\n35#2:266\n35#2:267\n*S KotlinDebug\n*F\n+ 1 FontFamilyResolver.kt\nandroidx/compose/ui/text/font/TypefaceRequestCache\n*L\n168#1:260\n176#1:261\n216#1:262\n233#1:263\n247#1:264\n253#1:265\n257#1:266\n205#1:267\n*E\n"})
public final class u1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f36553c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.platform.c0 f36554a = new androidx.compose.ui.text.platform.c0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.collection.k1<s1, v1> f36555b = new androidx.collection.k1<>(16);

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(u1 u1Var, s1 s1Var, v1 v1Var) {
        Unit unit;
        synchronized (u1Var.f36554a) {
            try {
                if (v1Var.n()) {
                }
                unit = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return unit;
    }

    @qd.m
    public final v1 b(@qd.l s1 s1Var) {
        v1 v1Var;
        synchronized (this.f36554a) {
            v1Var = (v1) this.f36555b.get(s1Var);
        }
        return v1Var;
    }

    @qd.l
    public final androidx.compose.ui.text.platform.c0 c() {
        return this.f36554a;
    }

    public final int d() {
        int size;
        synchronized (this.f36554a) {
            size = this.f36555b.size();
        }
        return size;
    }

    public final void e(@qd.l List<s1> list, @qd.l Function1<? super s1, ? extends v1> function1) {
        v1 v1Var;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            s1 s1Var = list.get(i10);
            synchronized (this.f36554a) {
                v1Var = (v1) this.f36555b.get(s1Var);
            }
            if (v1Var == null) {
                try {
                    v1 v1VarInvoke = function1.invoke(s1Var);
                    if (v1VarInvoke instanceof v1.a) {
                        continue;
                    }
                } catch (Exception e10) {
                    throw new IllegalStateException("Could not load font", e10);
                }
            }
        }
    }

    @qd.l
    public final d9<Object> f(@qd.l final s1 s1Var, @qd.l Function1<? super Function1<? super v1, Unit>, ? extends v1> function1) {
        synchronized (this.f36554a) {
            v1 v1Var = (v1) this.f36555b.get(s1Var);
            if (v1Var != null) {
                if (v1Var.n()) {
                    return v1Var;
                }
            }
            try {
                v1 v1VarInvoke = function1.invoke(new Function1() { // from class: androidx.compose.ui.text.font.t1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return u1.g(this.f36534a, s1Var, (v1) obj);
                    }
                });
                synchronized (this.f36554a) {
                    try {
                        if (this.f36555b.get(s1Var) == null && v1VarInvoke.n()) {
                            this.f36555b.put(s1Var, v1VarInvoke);
                        }
                        Unit unit = Unit.f107790a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return v1VarInvoke;
            } catch (Exception e10) {
                throw new IllegalStateException("Could not load font", e10);
            }
        }
    }
}