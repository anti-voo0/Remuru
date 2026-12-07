package androidx.compose.foundation.internal;

import android.os.Parcel;
import android.util.Base64;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.graphics.h2;
import androidx.compose.ui.graphics.h5;
import androidx.compose.ui.text.font.q0;
import androidx.compose.ui.text.font.r0;
import androidx.compose.ui.text.font.v0;
import androidx.compose.ui.text.style.n;
import androidx.compose.ui.text.style.u;
import androidx.compose.ui.text.z3;
import androidx.compose.ui.unit.a0;
import androidx.compose.ui.unit.c0;
import kotlin.Metadata;
import kotlin.ULong;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ClipboardUtils.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0010J\u0015\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001bJ\u0015\u0010!\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\u0015\u0010%\u001a\u00020\u00042\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\u0015\u0010)\u001a\u00020\u00042\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*J\u0015\u0010-\u001a\u00020\u00042\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.J\u0015\u00101\u001a\u00020\u00042\u0006\u00100\u001a\u00020/¢\u0006\u0004\b1\u00102J\u0015\u00105\u001a\u00020\u00042\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u0010\u001bJ\u0015\u00108\u001a\u00020\u00042\u0006\u00107\u001a\u000206¢\u0006\u0004\b8\u0010\"J\u0015\u0010;\u001a\u00020\u00042\u0006\u0010:\u001a\u000209¢\u0006\u0004\b;\u0010\u0010J\u0015\u0010=\u001a\u00020\u00042\u0006\u0010<\u001a\u00020\u0006¢\u0006\u0004\b=\u0010>R\u0016\u0010A\u001a\u00020?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010@¨\u0006B"}, d2 = {"Landroidx/compose/foundation/internal/e;", "", "<init>", "()V", "", "q", "", "p", "()Ljava/lang/String;", "Landroidx/compose/ui/text/z3;", "spanStyle", "e", "(Landroidx/compose/ui/text/z3;)V", "Landroidx/compose/ui/graphics/h2;", "color", "m", "(J)V", "Landroidx/compose/ui/unit/a0;", "textUnit", "j", "Landroidx/compose/ui/text/font/v0;", "fontWeight", "f", "(Landroidx/compose/ui/text/font/v0;)V", "Landroidx/compose/ui/text/font/q0;", "fontStyle", "o", "(I)V", "Landroidx/compose/ui/text/font/r0;", "fontSynthesis", "l", "Landroidx/compose/ui/text/style/a;", "baselineShift", "k", "(F)V", "Landroidx/compose/ui/text/style/u;", "textGeometricTransform", "h", "(Landroidx/compose/ui/text/style/u;)V", "Landroidx/compose/ui/text/style/n;", "textDecoration", "g", "(Landroidx/compose/ui/text/style/n;)V", "Landroidx/compose/ui/graphics/h5;", "shadow", "d", "(Landroidx/compose/ui/graphics/h5;)V", "", "byte", "a", "(B)V", "", "int", "c", "", "float", "b", "Lkotlin/ULong;", "uLong", "n", "string", "i", "(Ljava/lang/String;)V", "Landroid/os/Parcel;", "Landroid/os/Parcel;", "parcel", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nClipboardUtils.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClipboardUtils.android.kt\nandroidx/compose/foundation/internal/EncodeHelper\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,571:1\n65#2:572\n69#2:575\n60#3:573\n70#3:576\n23#4:574\n23#4:577\n*S KotlinDebug\n*F\n+ 1 ClipboardUtils.android.kt\nandroidx/compose/foundation/internal/EncodeHelper\n*L\n284#1:572\n285#1:575\n284#1:573\n285#1:576\n284#1:574\n285#1:577\n*E\n"})
public final class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f9653b = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private Parcel f9654a = Parcel.obtain();

    public final void a(byte b10) {
        this.f9654a.writeByte(b10);
    }

    public final void b(float f10) {
        this.f9654a.writeFloat(f10);
    }

    public final void c(int i10) {
        this.f9654a.writeInt(i10);
    }

    public final void d(@qd.l h5 h5Var) {
        n(h5Var.f());
        b(Float.intBitsToFloat((int) (h5Var.h() >> 32)));
        b(Float.intBitsToFloat((int) (h5Var.h() & 4294967295L)));
        b(h5Var.d());
    }

    public final void e(@qd.l z3 z3Var) {
        long jM = z3Var.m();
        h2.a aVar = h2.f32494b;
        aVar.getClass();
        if (!ULong.o(jM, h2.f32507o)) {
            a((byte) 1);
            n(z3Var.m());
        }
        long jQ = z3Var.q();
        a0.a aVar2 = a0.f37194b;
        aVar2.getClass();
        if (!a0.j(jQ, a0.f37196d)) {
            a((byte) 2);
            j(z3Var.q());
        }
        v0 v0VarT = z3Var.t();
        if (v0VarT != null) {
            a((byte) 3);
            c(v0VarT.u());
        }
        q0 q0VarR = z3Var.r();
        if (q0VarR != null) {
            int iJ = q0VarR.j();
            a((byte) 4);
            o(iJ);
        }
        r0 r0VarS = z3Var.s();
        if (r0VarS != null) {
            int iN = r0VarS.n();
            a((byte) 5);
            l(iN);
        }
        String strP = z3Var.p();
        if (strP != null) {
            a((byte) 6);
            i(strP);
        }
        long jU = z3Var.u();
        aVar2.getClass();
        if (!a0.j(jU, a0.f37196d)) {
            a((byte) 7);
            j(z3Var.u());
        }
        androidx.compose.ui.text.style.a aVarK = z3Var.k();
        if (aVarK != null) {
            float fL = aVarK.l();
            a((byte) 8);
            b(fL);
        }
        u uVarA = z3Var.A();
        if (uVarA != null) {
            a((byte) 9);
            h(uVarA);
        }
        long j10 = z3Var.j();
        aVar.getClass();
        if (!ULong.o(j10, h2.f32507o)) {
            a((byte) 10);
            n(z3Var.j());
        }
        n nVarY = z3Var.y();
        if (nVarY != null) {
            a(com.google.common.base.c.f81822m);
            c(nVarY.e());
        }
        h5 h5VarX = z3Var.x();
        if (h5VarX != null) {
            a(com.google.common.base.c.f81823n);
            d(h5VarX);
        }
    }

    public final void f(@qd.l v0 v0Var) {
        c(v0Var.u());
    }

    public final void g(@qd.l n nVar) {
        c(nVar.e());
    }

    public final void h(@qd.l u uVar) {
        b(uVar.d());
        b(uVar.e());
    }

    public final void i(@qd.l String str) {
        this.f9654a.writeString(str);
    }

    public final void j(long j10) {
        long jM = a0.m(j10);
        c0.a aVar = c0.f37207b;
        aVar.getClass();
        byte b10 = 0;
        if (!c0.g(jM, c0.f37208c)) {
            if (d.a(aVar, jM)) {
                b10 = 1;
            } else {
                aVar.getClass();
                if (c0.g(jM, c0.f37210e)) {
                    b10 = 2;
                }
            }
        }
        a(b10);
        long jM2 = a0.m(j10);
        aVar.getClass();
        if (c0.g(jM2, c0.f37208c)) {
            return;
        }
        b(a0.n(j10));
    }

    public final void k(float f10) {
        b(f10);
    }

    public final void l(int i10) {
        r0.a aVar = r0.f36516b;
        aVar.getClass();
        byte b10 = 0;
        if (i10 != r0.f36517c) {
            aVar.getClass();
            if (i10 == r0.f36520f) {
                b10 = 1;
            } else {
                aVar.getClass();
                if (i10 == r0.f36518d) {
                    b10 = 2;
                } else {
                    aVar.getClass();
                    if (i10 == r0.f36519e) {
                        b10 = 3;
                    }
                }
            }
        }
        a(b10);
    }

    public final void m(long j10) {
        n(j10);
    }

    public final void n(long j10) {
        this.f9654a.writeLong(j10);
    }

    public final void o(int i10) {
        q0.a aVar = q0.f36507b;
        aVar.getClass();
        byte b10 = 0;
        if (i10 != q0.f36508c) {
            aVar.getClass();
            if (i10 == q0.f36509d) {
                b10 = 1;
            }
        }
        a(b10);
    }

    @qd.l
    public final String p() {
        return Base64.encodeToString(this.f9654a.marshall(), 0);
    }

    public final void q() {
        this.f9654a.recycle();
        this.f9654a = Parcel.obtain();
    }
}