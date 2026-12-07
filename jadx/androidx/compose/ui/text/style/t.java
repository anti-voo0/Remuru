package androidx.compose.ui.text.style;

import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.graphics.f5;
import androidx.compose.ui.graphics.h2;
import androidx.compose.ui.graphics.l5;
import androidx.compose.ui.graphics.x1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TextForegroundStyle.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\b`\u0018\u0000 \u00142\u00020\u0001:\u0002\u0006\u0014J\u0017\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\u0006\u001a\u00020\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00000\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0015À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/text/style/t;", "", "other", "c", "(Landroidx/compose/ui/text/style/t;)Landroidx/compose/ui/text/style/t;", "Lkotlin/Function0;", "b", "(Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/text/style/t;", "Landroidx/compose/ui/graphics/h2;", "l", "()J", "color", "Landroidx/compose/ui/graphics/x1;", "u0", "()Landroidx/compose/ui/graphics/x1;", "brush", "", "getAlpha", "()F", "alpha", "a", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final a f37072a = a.f37073a;

    /* JADX INFO: compiled from: TextForegroundStyle.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/compose/ui/text/style/t$a;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/h2;", "color", "Landroidx/compose/ui/text/style/t;", "b", "(J)Landroidx/compose/ui/text/style/t;", "Landroidx/compose/ui/graphics/x1;", "brush", "", "alpha", "a", "(Landroidx/compose/ui/graphics/x1;F)Landroidx/compose/ui/text/style/t;", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTextForegroundStyle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextForegroundStyle.kt\nandroidx/compose/ui/text/style/TextForegroundStyle$Companion\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,147:1\n635#2:148\n*S KotlinDebug\n*F\n+ 1 TextForegroundStyle.kt\nandroidx/compose/ui/text/style/TextForegroundStyle$Companion\n*L\n78#1:148\n*E\n"})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f37073a = new a();

        private a() {
        }

        @qd.l
        public final t a(@qd.m x1 x1Var, float f10) {
            if (x1Var == null) {
                return b.f37074b;
            }
            if (x1Var instanceof l5) {
                return b(q.c(((l5) x1Var).d(), f10));
            }
            if (x1Var instanceof f5) {
                return new c((f5) x1Var, f10);
            }
            throw new NoWhenBranchMatchedException();
        }

        @qd.l
        public final t b(long j10) {
            return j10 != 16 ? new d(j10, null) : b.f37074b;
        }
    }

    /* JADX INFO: compiled from: TextForegroundStyle.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000f\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/text/style/t$b;", "Landroidx/compose/ui/text/style/t;", "<init>", "()V", "Landroidx/compose/ui/graphics/h2;", "l", "()J", "color", "Landroidx/compose/ui/graphics/x1;", "u0", "()Landroidx/compose/ui/graphics/x1;", "brush", "", "getAlpha", "()F", "alpha", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    public static final class b implements t {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        public static final b f37074b = new b();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f37075c = 0;

        private b() {
        }

        @Override // androidx.compose.ui.text.style.t
        public float getAlpha() {
            return Float.NaN;
        }

        @Override // androidx.compose.ui.text.style.t
        public long l() {
            h2.f32494b.getClass();
            return h2.k();
        }

        @Override // androidx.compose.ui.text.style.t
        @qd.m
        public x1 u0() {
            return null;
        }
    }

    private static float a(t tVar) {
        return ((c) tVar).getAlpha();
    }

    static float d(t tVar) {
        return ((c) tVar).getAlpha();
    }

    static t e(t tVar) {
        return tVar;
    }

    private static t f(t tVar) {
        return tVar;
    }

    @qd.l
    default t b(@qd.l Function0<? extends t> function0) {
        return !equals(b.f37074b) ? this : function0.invoke();
    }

    @qd.l
    default t c(@qd.l t tVar) {
        boolean z10 = tVar instanceof c;
        if (!z10 || !(this instanceof c)) {
            return (!z10 || (this instanceof c)) ? (z10 || !(this instanceof c)) ? tVar.b(new Function0() { // from class: androidx.compose.ui.text.style.s
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    t tVar2 = this.f37071a;
                    t.e(tVar2);
                    return tVar2;
                }
            }) : this : tVar;
        }
        c cVar = (c) tVar;
        return new c(cVar.k(), q.d(cVar.getAlpha(), new Function0() { // from class: androidx.compose.ui.text.style.r
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Float.valueOf(t.d(this.f37070a));
            }
        }));
    }

    float getAlpha();

    long l();

    @qd.m
    x1 u0();
}