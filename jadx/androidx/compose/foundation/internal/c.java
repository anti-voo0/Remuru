package androidx.compose.foundation.internal;

import android.os.Parcel;
import android.util.Base64;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.graphics.h2;
import androidx.compose.ui.graphics.h5;
import androidx.compose.ui.graphics.m0;
import androidx.compose.ui.text.font.q0;
import androidx.compose.ui.text.font.r0;
import androidx.compose.ui.text.font.v0;
import androidx.compose.ui.text.style.n;
import androidx.compose.ui.text.style.u;
import androidx.compose.ui.text.z3;
import androidx.compose.ui.unit.a0;
import androidx.compose.ui.unit.b0;
import androidx.compose.ui.unit.c0;
import kotlin.Metadata;
import kotlin.ULong;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ClipboardUtils.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\bJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001f\u0010\u0017J\r\u0010!\u001a\u00020 ¢\u0006\u0004\b!\u0010\"J\r\u0010$\u001a\u00020#¢\u0006\u0004\b$\u0010\u001aJ\r\u0010&\u001a\u00020%¢\u0006\u0004\b&\u0010\u001aJ\r\u0010(\u001a\u00020'¢\u0006\u0004\b(\u0010)J\r\u0010+\u001a\u00020*¢\u0006\u0004\b+\u0010\u0017J\r\u0010-\u001a\u00020,¢\u0006\u0004\b-\u0010\u0017R\u0014\u00100\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010/¨\u00061"}, d2 = {"Landroidx/compose/foundation/internal/c;", "", "", "string", "<init>", "(Ljava/lang/String;)V", "Landroidx/compose/ui/text/style/a;", "b", "()F", "Landroidx/compose/ui/text/style/u;", "n", "()Landroidx/compose/ui/text/style/u;", "Landroidx/compose/ui/text/style/n;", "m", "()Landroidx/compose/ui/text/style/n;", "Landroidx/compose/ui/graphics/h5;", "j", "()Landroidx/compose/ui/graphics/h5;", "", "c", "()B", "", "i", "()I", "Lkotlin/ULong;", "p", "()J", "", "e", "l", "()Ljava/lang/String;", "a", "Landroidx/compose/ui/text/z3;", "k", "()Landroidx/compose/ui/text/z3;", "Landroidx/compose/ui/graphics/h2;", "d", "Landroidx/compose/ui/unit/a0;", "o", "Landroidx/compose/ui/text/font/v0;", "h", "()Landroidx/compose/ui/text/font/v0;", "Landroidx/compose/ui/text/font/q0;", "f", "Landroidx/compose/ui/text/font/r0;", "g", "Landroid/os/Parcel;", "Landroid/os/Parcel;", "parcel", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nClipboardUtils.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClipboardUtils.android.kt\nandroidx/compose/foundation/internal/DecodeHelper\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,571:1\n30#2:572\n53#3,3:573\n*S KotlinDebug\n*F\n+ 1 ClipboardUtils.android.kt\nandroidx/compose/foundation/internal/DecodeHelper\n*L\n465#1:572\n465#1:573,3\n*E\n"})
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f9651b = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Parcel f9652a;

    public c(@qd.l String str) {
        Parcel parcelObtain = Parcel.obtain();
        this.f9652a = parcelObtain;
        byte[] bArrDecode = Base64.decode(str, 0);
        parcelObtain.unmarshall(bArrDecode, 0, bArrDecode.length);
        parcelObtain.setDataPosition(0);
    }

    private final int a() {
        return this.f9652a.dataAvail();
    }

    private final float b() {
        return this.f9652a.readFloat();
    }

    private final byte c() {
        return this.f9652a.readByte();
    }

    private final float e() {
        return this.f9652a.readFloat();
    }

    private final int i() {
        return this.f9652a.readInt();
    }

    private final h5 j() {
        long jD = d();
        float f10 = this.f9652a.readFloat();
        return new h5(jD, (((long) Float.floatToRawIntBits(this.f9652a.readFloat())) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32), this.f9652a.readFloat(), null);
    }

    private final String l() {
        return this.f9652a.readString();
    }

    private final n m() {
        int i10 = this.f9652a.readInt();
        n.a aVar = n.f37056b;
        aVar.getClass();
        boolean z10 = (n.f37060f.e() & i10) != 0;
        aVar.getClass();
        boolean z11 = (i10 & n.f37059e.e()) != 0;
        if (z10 && z11) {
            aVar.getClass();
            n nVar = n.f37060f;
            aVar.getClass();
            return aVar.a(CollectionsKt.Q(nVar, n.f37059e));
        }
        if (z10) {
            aVar.getClass();
            return n.f37060f;
        }
        if (z11) {
            aVar.getClass();
            return n.f37059e;
        }
        aVar.getClass();
        return n.f37058d;
    }

    private final u n() {
        return new u(this.f9652a.readFloat(), this.f9652a.readFloat());
    }

    private final long p() {
        long j10 = this.f9652a.readLong();
        ULong.h(j10);
        return j10;
    }

    public final long d() {
        return m0.a(h2.f32494b, this.f9652a.readLong());
    }

    public final int f() {
        byte b10 = this.f9652a.readByte();
        if (b10 == 0) {
            q0.f36507b.getClass();
            return q0.f36508c;
        }
        if (b10 == 1) {
            q0.f36507b.getClass();
            return q0.f36509d;
        }
        q0.f36507b.getClass();
        return q0.f36508c;
    }

    public final int g() {
        byte b10 = this.f9652a.readByte();
        if (b10 == 0) {
            r0.f36516b.getClass();
            return r0.f36517c;
        }
        if (b10 == 1) {
            r0.f36516b.getClass();
            return r0.f36520f;
        }
        if (b10 == 3) {
            r0.f36516b.getClass();
            return r0.f36519e;
        }
        if (b10 == 2) {
            r0.f36516b.getClass();
            return r0.f36518d;
        }
        r0.f36516b.getClass();
        return r0.f36517c;
    }

    @qd.l
    public final v0 h() {
        return new v0(this.f9652a.readInt());
    }

    @qd.l
    public final z3 k() {
        i iVar = new i(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 16383, null);
        while (this.f9652a.dataAvail() > 1) {
            byte b10 = this.f9652a.readByte();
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
                                                            if (this.f9652a.dataAvail() < 20) {
                                                                break;
                                                            }
                                                            iVar.z(j());
                                                        } else {
                                                            continue;
                                                        }
                                                    } else {
                                                        if (this.f9652a.dataAvail() < 4) {
                                                            break;
                                                        }
                                                        iVar.A(m());
                                                    }
                                                } else {
                                                    if (this.f9652a.dataAvail() < 8) {
                                                        break;
                                                    }
                                                    iVar.o(d());
                                                }
                                            } else {
                                                if (this.f9652a.dataAvail() < 8) {
                                                    break;
                                                }
                                                iVar.B(n());
                                            }
                                        } else {
                                            if (this.f9652a.dataAvail() < 4) {
                                                break;
                                            }
                                            iVar.p(androidx.compose.ui.text.style.a.e(this.f9652a.readFloat()));
                                        }
                                    } else {
                                        if (this.f9652a.dataAvail() < 5) {
                                            break;
                                        }
                                        iVar.x(o());
                                    }
                                } else {
                                    iVar.s(this.f9652a.readString());
                                }
                            } else {
                                if (this.f9652a.dataAvail() < 1) {
                                    break;
                                }
                                iVar.v(r0.e(g()));
                            }
                        } else {
                            if (this.f9652a.dataAvail() < 1) {
                                break;
                            }
                            iVar.u(q0.c(f()));
                        }
                    } else {
                        if (this.f9652a.dataAvail() < 4) {
                            break;
                        }
                        iVar.w(h());
                    }
                } else {
                    if (this.f9652a.dataAvail() < 5) {
                        break;
                    }
                    iVar.t(o());
                }
            } else {
                if (this.f9652a.dataAvail() < 8) {
                    break;
                }
                iVar.q(d());
            }
        }
        return iVar.C();
    }

    public final long o() {
        long j10;
        byte b10 = this.f9652a.readByte();
        if (b10 == 1) {
            c0.f37207b.getClass();
            j10 = c0.f37209d;
        } else if (b10 == 2) {
            c0.f37207b.getClass();
            j10 = c0.f37210e;
        } else {
            c0.f37207b.getClass();
            j10 = c0.f37208c;
        }
        c0.f37207b.getClass();
        if (!c0.g(j10, c0.f37208c)) {
            return b0.v(j10, this.f9652a.readFloat());
        }
        a0.f37194b.getClass();
        return a0.f37196d;
    }
}