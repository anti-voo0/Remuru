package androidx.constraintlayout.compose;

import androidx.compose.foundation.layout.f7;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ConstraintLayout.kt */
/* JADX INFO: loaded from: classes2.dex */
@f7
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0017B\u0013\b\u0000\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0011\u001a\u00060\u0010R\u00020\u00002\u0012\u0010\u000f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\u000e\"\u00020\t¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Landroidx/constraintlayout/compose/e0;", "Landroidx/constraintlayout/compose/t;", "Landroidx/constraintlayout/core/parser/h;", "extendFrom", "<init>", "(Landroidx/constraintlayout/core/parser/h;)V", "", "n0", "()Ljava/lang/String;", "", "id", "Landroidx/constraintlayout/compose/q;", "l0", "(Ljava/lang/Object;)Landroidx/constraintlayout/compose/q;", "", "ids", "Landroidx/constraintlayout/compose/e0$a;", "m0", "([Ljava/lang/Object;)Landroidx/constraintlayout/compose/e0$a;", "", "g", "I", "generatedCount", "a", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class e0 extends t {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f37945h = 8;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f37946g;

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\t\u0010\bJ\u0010\u0010\n\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\n\u0010\bJ\u0010\u0010\u000b\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\u000b\u0010\bJ\u0010\u0010\f\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\f\u0010\bJ\u0010\u0010\r\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\r\u0010\bJ\u0010\u0010\u000e\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\u000e\u0010\bJ\u0010\u0010\u000f\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\u000f\u0010\bJ\u0010\u0010\u0010\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\u0010\u0010\bJ\u0010\u0010\u0011\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\u0011\u0010\bJ\u0010\u0010\u0012\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\u0012\u0010\bJ\u0010\u0010\u0013\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\u0013\u0010\bJ\u0010\u0010\u0014\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\u0014\u0010\bJ\u0010\u0010\u0015\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\u0015\u0010\bJ\u0010\u0010\u0016\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\u0016\u0010\bJ\u0010\u0010\u0017\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\u0017\u0010\bR\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0018¨\u0006\u0019"}, d2 = {"Landroidx/constraintlayout/compose/e0$a;", "", "", "ids", "<init>", "(Landroidx/constraintlayout/compose/e0;[Ljava/lang/Object;)V", "Landroidx/constraintlayout/compose/q;", "a", "()Landroidx/constraintlayout/compose/q;", "i", "j", "k", "l", "m", "n", "o", "p", "b", "c", "d", "e", "f", "g", "h", "[Ljava/lang/Object;", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nConstraintLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConstraintLayout.kt\nandroidx/constraintlayout/compose/ConstraintSetScope$ConstrainedLayoutReferences\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2303:1\n1#2:2304\n*E\n"})
    public final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final Object[] f37947a;

        public a(@qd.l Object[] objArr) {
            this.f37947a = objArr;
        }

        @qd.l
        public final q a() {
            Object[] objArr = this.f37947a;
            return new q(ArraysKt.Oe(objArr) >= 0 ? objArr[0] : e0.this.n0());
        }

        @qd.l
        public final q b() {
            e0 e0Var = e0.this;
            Object[] objArr = this.f37947a;
            Object objN0 = 9 <= ArraysKt.Oe(objArr) ? objArr[9] : e0Var.n0();
            e0Var.getClass();
            return new q(objN0);
        }

        @qd.l
        public final q c() {
            e0 e0Var = e0.this;
            Object[] objArr = this.f37947a;
            Object objN0 = 10 <= ArraysKt.Oe(objArr) ? objArr[10] : e0Var.n0();
            e0Var.getClass();
            return new q(objN0);
        }

        @qd.l
        public final q d() {
            e0 e0Var = e0.this;
            Object[] objArr = this.f37947a;
            Object objN0 = 11 <= ArraysKt.Oe(objArr) ? objArr[11] : e0Var.n0();
            e0Var.getClass();
            return new q(objN0);
        }

        @qd.l
        public final q e() {
            e0 e0Var = e0.this;
            Object[] objArr = this.f37947a;
            Object objN0 = 12 <= ArraysKt.Oe(objArr) ? objArr[12] : e0Var.n0();
            e0Var.getClass();
            return new q(objN0);
        }

        @qd.l
        public final q f() {
            e0 e0Var = e0.this;
            Object[] objArr = this.f37947a;
            Object objN0 = 13 <= ArraysKt.Oe(objArr) ? objArr[13] : e0Var.n0();
            e0Var.getClass();
            return new q(objN0);
        }

        @qd.l
        public final q g() {
            e0 e0Var = e0.this;
            Object[] objArr = this.f37947a;
            Object objN0 = 14 <= ArraysKt.Oe(objArr) ? objArr[14] : e0Var.n0();
            e0Var.getClass();
            return new q(objN0);
        }

        @qd.l
        public final q h() {
            e0 e0Var = e0.this;
            Object[] objArr = this.f37947a;
            Object objN0 = 15 <= ArraysKt.Oe(objArr) ? objArr[15] : e0Var.n0();
            e0Var.getClass();
            return new q(objN0);
        }

        @qd.l
        public final q i() {
            e0 e0Var = e0.this;
            Object[] objArr = this.f37947a;
            Object objN0 = 1 <= ArraysKt.Oe(objArr) ? objArr[1] : e0Var.n0();
            e0Var.getClass();
            return new q(objN0);
        }

        @qd.l
        public final q j() {
            e0 e0Var = e0.this;
            Object[] objArr = this.f37947a;
            Object objN0 = 2 <= ArraysKt.Oe(objArr) ? objArr[2] : e0Var.n0();
            e0Var.getClass();
            return new q(objN0);
        }

        @qd.l
        public final q k() {
            e0 e0Var = e0.this;
            Object[] objArr = this.f37947a;
            Object objN0 = 3 <= ArraysKt.Oe(objArr) ? objArr[3] : e0Var.n0();
            e0Var.getClass();
            return new q(objN0);
        }

        @qd.l
        public final q l() {
            e0 e0Var = e0.this;
            Object[] objArr = this.f37947a;
            Object objN0 = 4 <= ArraysKt.Oe(objArr) ? objArr[4] : e0Var.n0();
            e0Var.getClass();
            return new q(objN0);
        }

        @qd.l
        public final q m() {
            e0 e0Var = e0.this;
            Object[] objArr = this.f37947a;
            Object objN0 = 5 <= ArraysKt.Oe(objArr) ? objArr[5] : e0Var.n0();
            e0Var.getClass();
            return new q(objN0);
        }

        @qd.l
        public final q n() {
            e0 e0Var = e0.this;
            Object[] objArr = this.f37947a;
            Object objN0 = 6 <= ArraysKt.Oe(objArr) ? objArr[6] : e0Var.n0();
            e0Var.getClass();
            return new q(objN0);
        }

        @qd.l
        public final q o() {
            e0 e0Var = e0.this;
            Object[] objArr = this.f37947a;
            Object objN0 = 7 <= ArraysKt.Oe(objArr) ? objArr[7] : e0Var.n0();
            e0Var.getClass();
            return new q(objN0);
        }

        @qd.l
        public final q p() {
            e0 e0Var = e0.this;
            Object[] objArr = this.f37947a;
            Object objN0 = 8 <= ArraysKt.Oe(objArr) ? objArr[8] : e0Var.n0();
            e0Var.getClass();
            return new q(objN0);
        }
    }

    public e0(@qd.m androidx.constraintlayout.core.parser.h hVar) {
        super(hVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String n0() {
        StringBuilder sb2 = new StringBuilder("androidx.constraintlayout.id");
        int i10 = this.f37946g;
        this.f37946g = i10 + 1;
        sb2.append(i10);
        return sb2.toString();
    }

    @qd.l
    public final q l0(@qd.l Object obj) {
        return new q(obj);
    }

    @qd.l
    public final a m0(@qd.l Object... objArr) {
        return new a(Arrays.copyOf(objArr, objArr.length));
    }
}