package androidx.compose.ui.text.platform;

import androidx.compose.runtime.d9;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.t8;
import androidx.emoji2.text.g;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EmojiCompatStatus.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u001e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\tR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0007¨\u0006\f"}, d2 = {"Landroidx/compose/ui/text/platform/v;", "Landroidx/compose/ui/text/platform/y;", "<init>", "()V", "Landroidx/compose/runtime/d9;", "", "c", "()Landroidx/compose/runtime/d9;", "a", "Landroidx/compose/runtime/d9;", "loadState", "fontLoaded", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class v implements y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private d9<Boolean> f36963a;

    /* JADX INFO: compiled from: EmojiCompatStatus.android.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0007\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"androidx/compose/ui/text/platform/v$a", "Landroidx/emoji2/text/g$g;", "", "b", "()V", "", "throwable", "a", "(Ljava/lang/Throwable;)V", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends g.AbstractC0397g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e5<Boolean> f36964a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ v f36965b;

        a(e5<Boolean> e5Var, v vVar) {
            this.f36964a = e5Var;
            this.f36965b = vVar;
        }

        @Override // androidx.emoji2.text.g.AbstractC0397g
        public void a(Throwable th) {
            this.f36965b.f36963a = z.f36970a;
        }

        @Override // androidx.emoji2.text.g.AbstractC0397g
        public void b() {
            this.f36964a.setValue(Boolean.TRUE);
            this.f36965b.f36963a = new a0(true);
        }
    }

    public v() {
        this.f36963a = androidx.emoji2.text.g.q() ? c() : null;
    }

    private final d9<Boolean> c() {
        androidx.emoji2.text.g gVarC = androidx.emoji2.text.g.c();
        if (gVarC.i() == 1) {
            return new a0(true);
        }
        e5 e5VarL = t8.l(Boolean.FALSE, null, 2, null);
        gVarC.B(new a(e5VarL, this));
        return e5VarL;
    }

    @Override // androidx.compose.ui.text.platform.y
    @qd.l
    public d9<Boolean> a() {
        d9<Boolean> d9Var = this.f36963a;
        if (d9Var != null) {
            Intrinsics.m(d9Var);
            return d9Var;
        }
        if (!androidx.emoji2.text.g.q()) {
            return z.f36970a;
        }
        d9<Boolean> d9VarC = c();
        this.f36963a = d9VarC;
        return d9VarC;
    }
}