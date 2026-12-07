package w4;

import android.content.Context;
import androidx.annotation.n;
import androidx.annotation.v;
import androidx.core.content.e;
import com.applandeo.materialcalendarview.m;
import java.util.Calendar;
import java.util.List;
import y4.j;
import y4.l;
import z4.f;

/* JADX INFO: compiled from: DatePickerBuilder.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f119418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private f f119419b;

    public a(Context context, l lVar) {
        this.f119418a = context;
        f fVar = new f(context);
        this.f119419b = fVar;
        fVar.i0(1);
        this.f119419b.H0(lVar);
    }

    public a A(@n int i10) {
        this.f119419b.d0(e.getColor(this.f119418a, i10));
        return this;
    }

    public a B(@n int i10) {
        this.f119419b.f0(e.getColor(this.f119418a, i10));
        return this;
    }

    public a C(@n int i10) {
        this.f119419b.g0(e.getColor(this.f119418a, i10));
        return this;
    }

    public a D(boolean z10) {
        this.f119419b.j0(z10);
        return this;
    }

    public a E(Calendar calendar) {
        this.f119419b.h0(calendar);
        return this;
    }

    public a F(@n int i10) {
        this.f119419b.l0(e.getColor(this.f119418a, i10));
        return this;
    }

    public a G(@n int i10) {
        this.f119419b.m0(i10);
        return this;
    }

    public a H(List<Calendar> list) {
        this.f119419b.n0(list);
        return this;
    }

    public a I(@n int i10) {
        this.f119419b.o0(e.getColor(this.f119418a, i10));
        return this;
    }

    public a J(List<m> list) {
        if (list != null) {
            this.f119419b.q0(true);
            this.f119419b.p0(list);
        }
        return this;
    }

    public a K(@v int i10) {
        this.f119419b.r0(e.getDrawable(this.f119418a, i10));
        return this;
    }

    public a L(j jVar) {
        this.f119419b.F0(jVar);
        return this;
    }

    public a M(@n int i10) {
        this.f119419b.s0(i10);
        return this;
    }

    public a N(@n int i10) {
        this.f119419b.t0(i10);
        return this;
    }

    public a O(int i10) {
        this.f119419b.u0(i10);
        return this;
    }

    public a P(Calendar calendar) {
        this.f119419b.y0(calendar);
        return this;
    }

    public a Q(int i10) {
        this.f119419b.z0(i10);
        return this;
    }

    public a R(Calendar calendar) {
        this.f119419b.A0(calendar);
        return this;
    }

    public a S(int i10) {
        this.f119419b.B0(i10);
        return this;
    }

    public a T(int i10) {
        this.f119419b.C0(i10);
        return this;
    }

    public a U(int i10) {
        this.f119419b.D0(i10);
        return this;
    }

    public a V(@n int i10) {
        this.f119419b.J0(e.getColor(this.f119418a, i10));
        return this;
    }

    public a W(int i10) {
        this.f119419b.i0(i10);
        return this;
    }

    public a X(int i10) {
        this.f119419b.K0(i10);
        return this;
    }

    public a Y(int i10) {
        this.f119419b.L0(i10);
        return this;
    }

    public a Z(@v int i10) {
        this.f119419b.M0(e.getDrawable(this.f119418a, i10));
        return this;
    }

    @Deprecated
    public a a(@n int i10) {
        return A(i10);
    }

    public a a0(j jVar) {
        this.f119419b.G0(jVar);
        return this;
    }

    public a b(int i10) {
        this.f119419b.e0(i10);
        return this;
    }

    public a b0(boolean z10) {
        this.f119419b.N0(z10);
        return this;
    }

    @Deprecated
    public a c(@n int i10) {
        return B(i10);
    }

    public a c0(int i10) {
        this.f119419b.O0(i10);
        return this;
    }

    @Deprecated
    public a d(@n int i10) {
        return C(i10);
    }

    public a d0(List<Calendar> list) {
        this.f119419b.R0(list);
        return this;
    }

    public com.applandeo.materialcalendarview.l e() {
        return new com.applandeo.materialcalendarview.l(this.f119418a, this.f119419b);
    }

    public a e0(@v int i10) {
        this.f119419b.S0(i10);
        return this;
    }

    @Deprecated
    public a f(Calendar calendar) {
        return E(calendar);
    }

    public a f0(@n int i10) {
        this.f119419b.T0(e.getColor(this.f119418a, i10));
        return this;
    }

    @Deprecated
    public a g(@n int i10) {
        return F(i10);
    }

    public a g0(@n int i10) {
        this.f119419b.U0(e.getColor(this.f119418a, i10));
        return this;
    }

    @Deprecated
    public a h(@n int i10) {
        return G(i10);
    }

    public a h0(@n int i10) {
        this.f119419b.V0(e.getColor(this.f119418a, i10));
        return this;
    }

    @Deprecated
    public a i(List<Calendar> list) {
        return H(list);
    }

    public a i0(@v int i10) {
        this.f119419b.X0(i10);
        return this;
    }

    @Deprecated
    public a j(@n int i10) {
        return I(i10);
    }

    public a j0(@n int i10) {
        this.f119419b.Y0(e.getColor(this.f119418a, i10));
        return this;
    }

    @Deprecated
    public a k(@v int i10) {
        return K(i10);
    }

    public a k0(@n int i10) {
        this.f119419b.Z0(e.getColor(this.f119418a, i10));
        return this;
    }

    @Deprecated
    public a l(j jVar) {
        return L(jVar);
    }

    @Deprecated
    public a l0(@n int i10) {
        return k0(i10);
    }

    @Deprecated
    public a m(@n int i10) {
        return M(i10);
    }

    @Deprecated
    public a n(@n int i10) {
        return N(i10);
    }

    @Deprecated
    public a o(int i10) {
        return O(i10);
    }

    public a p(List<Calendar> list) {
        this.f119419b.v0(list);
        return this;
    }

    public a q(@n int i10) {
        this.f119419b.w0(e.getColor(this.f119418a, i10));
        return this;
    }

    @Deprecated
    public a r(Calendar calendar) {
        return P(calendar);
    }

    @Deprecated
    public a s(Calendar calendar) {
        return R(calendar);
    }

    @Deprecated
    public a t(@n int i10) {
        return V(i10);
    }

    @Deprecated
    public a u(int i10) {
        return W(i10);
    }

    @Deprecated
    public a v(@v int i10) {
        return Z(i10);
    }

    @Deprecated
    public a w(j jVar) {
        return a0(jVar);
    }

    @Deprecated
    public a x(List<Calendar> list) {
        return d0(list);
    }

    @Deprecated
    public a y(@n int i10) {
        return f0(i10);
    }

    @Deprecated
    public a z(@n int i10) {
        return g0(i10);
    }
}