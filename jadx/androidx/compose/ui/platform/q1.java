package androidx.compose.ui.platform;

import android.os.Parcel;
import android.util.Base64;
import kotlin.Metadata;
import kotlin.ULong;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AndroidClipboardManager.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\bJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001f\u0010\u0017J\r\u0010!\u001a\u00020 ¢\u0006\u0004\b!\u0010\"J\r\u0010$\u001a\u00020#¢\u0006\u0004\b$\u0010\u001aJ\r\u0010&\u001a\u00020%¢\u0006\u0004\b&\u0010\u001aJ\r\u0010(\u001a\u00020'¢\u0006\u0004\b(\u0010)J\r\u0010+\u001a\u00020*¢\u0006\u0004\b+\u0010\u0017J\r\u0010-\u001a\u00020,¢\u0006\u0004\b-\u0010\u0017R\u0014\u00100\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010/¨\u00061"}, d2 = {"Landroidx/compose/ui/platform/q1;", "", "", "string", "<init>", "(Ljava/lang/String;)V", "Landroidx/compose/ui/text/style/a;", "b", "()F", "Landroidx/compose/ui/text/style/u;", "n", "()Landroidx/compose/ui/text/style/u;", "Landroidx/compose/ui/text/style/n;", "m", "()Landroidx/compose/ui/text/style/n;", "Landroidx/compose/ui/graphics/h5;", "j", "()Landroidx/compose/ui/graphics/h5;", "", "c", "()B", "", "i", "()I", "Lkotlin/ULong;", "p", "()J", "", "e", "l", "()Ljava/lang/String;", "a", "Landroidx/compose/ui/text/z3;", "k", "()Landroidx/compose/ui/text/z3;", "Landroidx/compose/ui/graphics/h2;", "d", "Landroidx/compose/ui/unit/a0;", "o", "Landroidx/compose/ui/text/font/v0;", "h", "()Landroidx/compose/ui/text/font/v0;", "Landroidx/compose/ui/text/font/q0;", "f", "Landroidx/compose/ui/text/font/r0;", "g", "Landroid/os/Parcel;", "Landroid/os/Parcel;", "parcel", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nAndroidClipboardManager.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidClipboardManager.android.kt\nandroidx/compose/ui/platform/DecodeHelper\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,595:1\n30#2:596\n53#3,3:597\n*S KotlinDebug\n*F\n+ 1 AndroidClipboardManager.android.kt\nandroidx/compose/ui/platform/DecodeHelper\n*L\n491#1:596\n491#1:597,3\n*E\n"})
public final class q1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f35637b = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Parcel f35638a;

    public q1(@qd.l String str) {
        Parcel parcelObtain = Parcel.obtain();
        this.f35638a = parcelObtain;
        byte[] bArrDecode = Base64.decode(str, 0);
        parcelObtain.unmarshall(bArrDecode, 0, bArrDecode.length);
        parcelObtain.setDataPosition(0);
    }

    private final int a() {
        return this.f35638a.dataAvail();
    }

    private final float b() {
        return this.f35638a.readFloat();
    }

    private final byte c() {
        return this.f35638a.readByte();
    }

    private final float e() {
        return this.f35638a.readFloat();
    }

    private final int i() {
        return this.f35638a.readInt();
    }

    private final androidx.compose.ui.graphics.h5 j() {
        long jD = d();
        float f10 = this.f35638a.readFloat();
        return new androidx.compose.ui.graphics.h5(jD, (((long) Float.floatToRawIntBits(this.f35638a.readFloat())) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32), this.f35638a.readFloat(), null);
    }

    private final String l() {
        return this.f35638a.readString();
    }

    private final androidx.compose.ui.text.style.n m() {
        return androidx.compose.ui.text.style.n.f37056b.h(this.f35638a.readInt());
    }

    private final androidx.compose.ui.text.style.u n() {
        return new androidx.compose.ui.text.style.u(this.f35638a.readFloat(), this.f35638a.readFloat());
    }

    private final long p() {
        long j10 = this.f35638a.readLong();
        ULong.h(j10);
        return j10;
    }

    public final long d() {
        return androidx.compose.ui.graphics.m0.a(androidx.compose.ui.graphics.h2.f32494b, this.f35638a.readLong());
    }

    public final int f() {
        byte b10 = this.f35638a.readByte();
        if (b10 == 0) {
            androidx.compose.ui.text.font.q0.f36507b.getClass();
            return androidx.compose.ui.text.font.q0.f36508c;
        }
        if (b10 == 1) {
            androidx.compose.ui.text.font.q0.f36507b.getClass();
            return androidx.compose.ui.text.font.q0.f36509d;
        }
        androidx.compose.ui.text.font.q0.f36507b.getClass();
        return androidx.compose.ui.text.font.q0.f36508c;
    }

    public final int g() {
        byte b10 = this.f35638a.readByte();
        if (b10 == 0) {
            androidx.compose.ui.text.font.r0.f36516b.getClass();
            return androidx.compose.ui.text.font.r0.f36517c;
        }
        if (b10 == 1) {
            androidx.compose.ui.text.font.r0.f36516b.getClass();
            return androidx.compose.ui.text.font.r0.f36520f;
        }
        if (b10 == 3) {
            androidx.compose.ui.text.font.r0.f36516b.getClass();
            return androidx.compose.ui.text.font.r0.f36519e;
        }
        if (b10 == 2) {
            androidx.compose.ui.text.font.r0.f36516b.getClass();
            return androidx.compose.ui.text.font.r0.f36518d;
        }
        androidx.compose.ui.text.font.r0.f36516b.getClass();
        return androidx.compose.ui.text.font.r0.f36517c;
    }

    @qd.l
    public final androidx.compose.ui.text.font.v0 h() {
        return new androidx.compose.ui.text.font.v0(this.f35638a.readInt());
    }

    @qd.l
    public final androidx.compose.ui.text.z3 k() {
        x2 x2Var = new x2(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 16383, null);
        while (this.f35638a.dataAvail() > 1) {
            byte b10 = this.f35638a.readByte();
            if (b10 != 1) {
                if (b10 != 2) {
                    if (b10 != 3) {
                        if (b10 != 4) {
                            if (b10 != 5) {
                                if (b10 != 6) {
                                    if (b10 != 7) {
                                        if (b10 != 8) {
                                            if (b10 != 9) {
                                                if (b10 != 10) {
                                                    if (b10 != 11) {
                                                        if (b10 == 12) {
                                                            if (this.f35638a.dataAvail() < 20) {
                                                                break;
                                                            }
                                                            x2Var.z(j());
                                                        } else {
                                                            continue;
                                                        }
                                                    } else {
                                                        if (this.f35638a.dataAvail() < 4) {
                                                            break;
                                                        }
                                                        x2Var.A(m());
                                                    }
                                                } else {
                                                    if (this.f35638a.dataAvail() < 8) {
                                                        break;
                                                    }
                                                    x2Var.o(d());
                                                }
                                            } else {
                                                if (this.f35638a.dataAvail() < 8) {
                                                    break;
                                                }
                                                x2Var.B(n());
                                            }
                                        } else {
                                            if (this.f35638a.dataAvail() < 4) {
                                                break;
                                            }
                                            x2Var.p(androidx.compose.ui.text.style.a.e(this.f35638a.readFloat()));
                                        }
                                    } else {
                                        if (this.f35638a.dataAvail() < 5) {
                                            break;
                                        }
                                        x2Var.x(o());
                                    }
                                } else {
                                    x2Var.s(this.f35638a.readString());
                                }
                            } else {
                                if (this.f35638a.dataAvail() < 1) {
                                    break;
                                }
                                x2Var.v(androidx.compose.ui.text.font.r0.e(g()));
                            }
                        } else {
                            if (this.f35638a.dataAvail() < 1) {
                                break;
                            }
                            x2Var.u(androidx.compose.ui.text.font.q0.c(f()));
                        }
                    } else {
                        if (this.f35638a.dataAvail() < 4) {
                            break;
                        }
                        x2Var.w(h());
                    }
                } else {
                    if (this.f35638a.dataAvail() < 5) {
                        break;
                    }
                    x2Var.t(o());
                }
            } else {
                if (this.f35638a.dataAvail() < 8) {
                    break;
                }
                x2Var.q(d());
            }
        }
        return x2Var.C();
    }

    public final long o() {
        long j10;
        byte b10 = this.f35638a.readByte();
        if (b10 == 1) {
            androidx.compose.ui.unit.c0.f37207b.getClass();
            j10 = androidx.compose.ui.unit.c0.f37209d;
        } else if (b10 == 2) {
            androidx.compose.ui.unit.c0.f37207b.getClass();
            j10 = androidx.compose.ui.unit.c0.f37210e;
        } else {
            androidx.compose.ui.unit.c0.f37207b.getClass();
            j10 = androidx.compose.ui.unit.c0.f37208c;
        }
        androidx.compose.ui.unit.c0.f37207b.getClass();
        if (!androidx.compose.ui.unit.c0.g(j10, androidx.compose.ui.unit.c0.f37208c)) {
            return androidx.compose.ui.unit.b0.v(j10, this.f35638a.readFloat());
        }
        androidx.compose.ui.unit.a0.f37194b.getClass();
        return androidx.compose.ui.unit.a0.f37196d;
    }
}