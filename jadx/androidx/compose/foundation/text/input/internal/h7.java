package androidx.compose.foundation.text.input.internal;

import androidx.compose.ui.text.f;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TextStyleBuffer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0019\u0012\u0010\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0012J\u0017\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0012J%\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\u001bJ)\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001d0\u001c2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001d0\u001c¢\u0006\u0004\b \u0010!J%\u0010\"\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\"\u0010\u001bJ%\u0010$\u001a\u00020\u00192\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u0006¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\r¢\u0006\u0004\b&\u0010'J\u001a\u0010)\u001a\u00020\u00192\b\u0010(\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0006H\u0016¢\u0006\u0004\b+\u0010,R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00028\u00000-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\"\u00105\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u0010,\"\u0004\b4\u0010\u0012R\"\u00108\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u00102\u001a\u0004\b6\u0010,\"\u0004\b7\u0010\u0012R\u0014\u0010:\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b9\u0010,¨\u0006;"}, d2 = {"Landroidx/compose/foundation/text/input/internal/h7;", "T", "", "source", "<init>", "(Landroidx/compose/foundation/text/input/internal/h7;)V", "", "index", "s", "(I)I", "i", "start", "end", "", "g", "(II)V", "count", "q", "(I)V", "r", "f", "e", "requiredSize", "h", "style", "", "c", "(Ljava/lang/Object;II)Z", "", "Landroidx/compose/ui/text/f$e;", "o", "(II)Ljava/util/List;", "j", "()Ljava/util/List;", "t", "newLength", "u", "(III)Z", "d", "()V", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Landroidx/compose/foundation/text/input/internal/w3;", "a", "Landroidx/compose/foundation/text/input/internal/w3;", "intervalTree", "b", "I", "n", "w", "gapStart", "l", "v", "gapEnd", "m", "gapLength", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nTextStyleBuffer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextStyleBuffer.kt\nandroidx/compose/foundation/text/input/internal/TextStyleBuffer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 IntIntervalTree.kt\nandroidx/compose/foundation/text/input/internal/IntIntervalTree\n+ 4 IntList.kt\nandroidx/collection/IntList\n*L\n1#1,346:1\n1#2:347\n466#3,2:348\n396#3,20:350\n468#3,10:370\n419#3,21:380\n482#3:401\n483#3,3:408\n466#3,2:411\n396#3,20:413\n468#3,10:433\n419#3,21:443\n482#3:464\n483#3,3:471\n466#3,2:474\n396#3,20:476\n468#3,10:496\n419#3,21:506\n482#3:527\n483#3,3:534\n466#3,2:537\n396#3,20:539\n468#3,10:559\n419#3,21:569\n482#3:590\n483#3,3:597\n466#3,2:600\n396#3,20:602\n468#3,10:622\n419#3,21:632\n482#3:653\n483#3,3:660\n237#4,6:402\n237#4,6:465\n237#4,6:528\n237#4,6:591\n237#4,6:654\n*S KotlinDebug\n*F\n+ 1 TextStyleBuffer.kt\nandroidx/compose/foundation/text/input/internal/TextStyleBuffer\n*L\n258#1:348,2\n258#1:350,20\n258#1:370,10\n258#1:380,21\n258#1:401\n258#1:408,3\n273#1:411,2\n273#1:413,20\n273#1:433,10\n273#1:443,21\n273#1:464\n273#1:471,3\n292#1:474,2\n292#1:476,20\n292#1:496,10\n292#1:506,21\n292#1:527\n292#1:534,3\n306#1:537,2\n306#1:539,20\n306#1:559,10\n306#1:569,21\n306#1:590\n306#1:597,3\n322#1:600,2\n322#1:602,20\n322#1:622,10\n322#1:632,21\n322#1:653\n322#1:660,3\n258#1:402,6\n273#1:465,6\n292#1:528,6\n306#1:591,6\n322#1:654,6\n*E\n"})
public final class h7<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f13982d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final w3<T> f13983a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f13984b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f13985c;

    /* JADX WARN: Multi-variable type inference failed */
    public h7() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    private final void e(int i10) {
        if (i10 == 0) {
            return;
        }
        w3<T> w3Var = this.f13983a;
        int i11 = this.f13985c;
        int i12 = i11 + i10;
        androidx.collection.y1 y1VarE = w3Var.E();
        if (w3Var.C() != w3Var.F() && w3Var.y(w3Var.C()) >= i11 && w3Var.z(w3Var.C()) <= i12) {
            int iC = w3Var.C();
            loop0: while (true) {
                char c10 = 0;
                while (iC != w3Var.F()) {
                    if (c10 != 0) {
                        if (c10 == 1) {
                            int iD = w3Var.D(iC);
                            int i13 = this.f13985c;
                            if (iD < i13 + i10 && i13 <= iD) {
                                iD = i13 + i10;
                            }
                            w3Var.c0(iC, iD);
                            int iV = w3Var.v(iC);
                            int i14 = this.f13985c;
                            if (iV < i14 + i10 && i14 <= iV) {
                                iV = i14 + i10;
                            }
                            w3Var.V(iC, iV);
                            int iZ = w3Var.z(iC);
                            int i15 = this.f13985c;
                            if (iZ < i15 + i10 && i15 <= iZ) {
                                iZ = i15 + i10;
                            }
                            w3Var.Y(iC, iZ);
                            int iY = w3Var.y(iC);
                            int i16 = this.f13985c;
                            if (iY < i16 + i10 && i16 <= iY) {
                                iY = i16 + i10;
                            }
                            w3Var.X(iC, iY);
                            if (w3Var.v(iC) <= w3Var.D(iC)) {
                                y1VarE.b0(iC);
                            }
                            if (w3Var.B(iC) != w3Var.F() && w3Var.y(w3Var.B(iC)) >= i11 && w3Var.z(w3Var.B(iC)) <= i12) {
                                iC = w3Var.B(iC);
                            } else {
                                c10 = 2;
                            }
                        } else if (c10 == 2) {
                            if (w3Var.A(iC) != w3Var.F()) {
                                c10 = iC == w3Var.x(w3Var.A(iC)) ? (char) 1 : (char) 2;
                            }
                            iC = w3Var.A(iC);
                        }
                    } else if (w3Var.x(iC) != w3Var.F() && w3Var.y(w3Var.x(iC)) >= i11) {
                        iC = w3Var.x(iC);
                    } else {
                        c10 = 1;
                    }
                }
                break loop0;
            }
        }
        int[] iArr = y1VarE.f6065a;
        int i17 = y1VarE.f6066b;
        for (int i18 = 0; i18 < i17; i18++) {
            w3Var.Q(iArr[i18], false);
        }
        y1VarE.f6066b = 0;
        w3Var.j();
        this.f13985c += i10;
    }

    private final void f(int i10) {
        if (i10 == 0) {
            return;
        }
        int i11 = this.f13984b;
        int i12 = i11 - i10;
        w3<T> w3Var = this.f13983a;
        androidx.collection.y1 y1VarE = w3Var.E();
        if (w3Var.C() != w3Var.F() && w3Var.y(w3Var.C()) >= i12 && w3Var.z(w3Var.C()) <= i11) {
            int iC = w3Var.C();
            loop0: while (true) {
                char c10 = 0;
                while (iC != w3Var.F()) {
                    if (c10 != 0) {
                        if (c10 == 1) {
                            int iD = w3Var.D(iC);
                            if (i12 <= iD && iD < this.f13984b) {
                                iD = this.f13985c;
                            }
                            w3Var.c0(iC, iD);
                            int iV = w3Var.v(iC);
                            if (i12 <= iV && iV < this.f13984b) {
                                iV = this.f13985c;
                            }
                            w3Var.V(iC, iV);
                            int iZ = w3Var.z(iC);
                            if (i12 <= iZ && iZ < this.f13984b) {
                                iZ = this.f13985c;
                            }
                            w3Var.Y(iC, iZ);
                            int iY = w3Var.y(iC);
                            if (i12 <= iY && iY < this.f13984b) {
                                iY = this.f13985c;
                            }
                            w3Var.X(iC, iY);
                            if (w3Var.v(iC) <= w3Var.D(iC)) {
                                y1VarE.b0(iC);
                            }
                            if (w3Var.B(iC) != w3Var.F() && w3Var.y(w3Var.B(iC)) >= i12 && w3Var.z(w3Var.B(iC)) <= i11) {
                                iC = w3Var.B(iC);
                            } else {
                                c10 = 2;
                            }
                        } else if (c10 == 2) {
                            if (w3Var.A(iC) != w3Var.F()) {
                                c10 = iC == w3Var.x(w3Var.A(iC)) ? (char) 1 : (char) 2;
                            }
                            iC = w3Var.A(iC);
                        }
                    } else if (w3Var.x(iC) != w3Var.F() && w3Var.y(w3Var.x(iC)) >= i12) {
                        iC = w3Var.x(iC);
                    } else {
                        c10 = 1;
                    }
                }
                break loop0;
            }
        }
        int[] iArr = y1VarE.f6065a;
        int i13 = y1VarE.f6066b;
        for (int i14 = 0; i14 < i13; i14++) {
            w3Var.Q(iArr[i14], false);
        }
        y1VarE.f6066b = 0;
        w3Var.j();
        this.f13984b -= i10;
    }

    private final void g(int i10, int i11) {
        int i12 = this.f13984b;
        if (i10 < i12 && i11 <= i12) {
            q(i12 - i11);
            f(i11 - i10);
        } else if (i10 >= i12 || i11 < i12) {
            r(i10 - i12);
            e(i11 - i10);
        } else {
            f(i12 - i10);
            e(i11 - i12);
        }
    }

    private final void h(int i10) {
        if (!this.f13983a.H() && m() < i10) {
            int iM = (m() - i10) + 1000;
            w3<T> w3Var = this.f13983a;
            int i11 = this.f13984b;
            androidx.collection.y1 y1VarE = w3Var.E();
            if (w3Var.C() != w3Var.F() && w3Var.y(w3Var.C()) >= i11 && w3Var.z(w3Var.C()) <= Integer.MAX_VALUE) {
                int iC = w3Var.C();
                loop0: while (true) {
                    char c10 = 0;
                    while (iC != w3Var.F()) {
                        if (c10 != 0) {
                            if (c10 == 1) {
                                int iD = w3Var.D(iC);
                                if (iD >= this.f13984b) {
                                    iD += iM;
                                }
                                w3Var.c0(iC, iD);
                                int iV = w3Var.v(iC);
                                if (iV >= this.f13984b) {
                                    iV += iM;
                                }
                                w3Var.V(iC, iV);
                                int iZ = w3Var.z(iC);
                                if (iZ >= this.f13984b) {
                                    iZ += iM;
                                }
                                w3Var.Y(iC, iZ);
                                int iY = w3Var.y(iC);
                                if (iY >= this.f13984b) {
                                    iY += iM;
                                }
                                w3Var.X(iC, iY);
                                if (w3Var.v(iC) <= w3Var.D(iC)) {
                                    y1VarE.b0(iC);
                                }
                                if (w3Var.B(iC) != w3Var.F() && w3Var.y(w3Var.B(iC)) >= i11 && w3Var.z(w3Var.B(iC)) <= Integer.MAX_VALUE) {
                                    iC = w3Var.B(iC);
                                } else {
                                    c10 = 2;
                                }
                            } else if (c10 == 2) {
                                if (w3Var.A(iC) != w3Var.F()) {
                                    c10 = iC == w3Var.x(w3Var.A(iC)) ? (char) 1 : (char) 2;
                                }
                                iC = w3Var.A(iC);
                            }
                        } else if (w3Var.x(iC) != w3Var.F() && w3Var.y(w3Var.x(iC)) >= i11) {
                            iC = w3Var.x(iC);
                        } else {
                            c10 = 1;
                        }
                    }
                    break loop0;
                }
            }
            int[] iArr = y1VarE.f6065a;
            int i12 = y1VarE.f6066b;
            for (int i13 = 0; i13 < i12; i13++) {
                w3Var.Q(iArr[i13], false);
            }
            y1VarE.f6066b = 0;
            w3Var.j();
            this.f13985c += iM;
        }
    }

    private final int i(int i10) {
        return i10 < this.f13984b ? i10 : i10 - m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(List list, h7 h7Var, Object obj, int i10, int i11) {
        list.add(new f.e(obj, h7Var.i(i10), h7Var.i(i11)));
        return Unit.f107790a;
    }

    private final int m() {
        return this.f13985c - this.f13984b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(List list, h7 h7Var, Object obj, int i10, int i11) {
        list.add(new f.e(obj, h7Var.i(i10), h7Var.i(i11)));
        return Unit.f107790a;
    }

    private final void q(int i10) {
        if (i10 == 0) {
            return;
        }
        w3<T> w3Var = this.f13983a;
        int i11 = this.f13984b;
        int i12 = i11 - i10;
        androidx.collection.y1 y1VarE = w3Var.E();
        if (w3Var.C() != w3Var.F() && w3Var.y(w3Var.C()) >= i12 && w3Var.z(w3Var.C()) <= i11) {
            int iC = w3Var.C();
            loop0: while (true) {
                char c10 = 0;
                while (iC != w3Var.F()) {
                    if (c10 != 0) {
                        if (c10 == 1) {
                            int iD = w3Var.D(iC);
                            int i13 = this.f13984b;
                            int i14 = i13 - i10;
                            if (iD < i13 && i14 <= iD) {
                                iD += m();
                            }
                            w3Var.c0(iC, iD);
                            int iV = w3Var.v(iC);
                            int i15 = this.f13984b;
                            int i16 = i15 - i10;
                            if (iV < i15 && i16 <= iV) {
                                iV += m();
                            }
                            w3Var.V(iC, iV);
                            int iZ = w3Var.z(iC);
                            int i17 = this.f13984b;
                            int i18 = i17 - i10;
                            if (iZ < i17 && i18 <= iZ) {
                                iZ += m();
                            }
                            w3Var.Y(iC, iZ);
                            int iY = w3Var.y(iC);
                            int i19 = this.f13984b;
                            int i20 = i19 - i10;
                            if (iY < i19 && i20 <= iY) {
                                iY += m();
                            }
                            w3Var.X(iC, iY);
                            if (w3Var.v(iC) <= w3Var.D(iC)) {
                                y1VarE.b0(iC);
                            }
                            if (w3Var.B(iC) != w3Var.F() && w3Var.y(w3Var.B(iC)) >= i12 && w3Var.z(w3Var.B(iC)) <= i11) {
                                iC = w3Var.B(iC);
                            } else {
                                c10 = 2;
                            }
                        } else if (c10 == 2) {
                            if (w3Var.A(iC) != w3Var.F()) {
                                c10 = iC == w3Var.x(w3Var.A(iC)) ? (char) 1 : (char) 2;
                            }
                            iC = w3Var.A(iC);
                        }
                    } else if (w3Var.x(iC) != w3Var.F() && w3Var.y(w3Var.x(iC)) >= i12) {
                        iC = w3Var.x(iC);
                    } else {
                        c10 = 1;
                    }
                }
                break loop0;
            }
        }
        int[] iArr = y1VarE.f6065a;
        int i21 = y1VarE.f6066b;
        for (int i22 = 0; i22 < i21; i22++) {
            w3Var.Q(iArr[i22], false);
        }
        y1VarE.f6066b = 0;
        w3Var.j();
        this.f13984b -= i10;
        this.f13985c -= i10;
    }

    private final void r(int i10) {
        if (i10 == 0) {
            return;
        }
        w3<T> w3Var = this.f13983a;
        int i11 = this.f13985c;
        int i12 = i11 + i10;
        androidx.collection.y1 y1VarE = w3Var.E();
        if (w3Var.C() != w3Var.F() && w3Var.y(w3Var.C()) >= i11 && w3Var.z(w3Var.C()) <= i12) {
            int iC = w3Var.C();
            loop0: while (true) {
                char c10 = 0;
                while (iC != w3Var.F()) {
                    if (c10 != 0) {
                        if (c10 == 1) {
                            int iD = w3Var.D(iC);
                            int i13 = this.f13985c;
                            if (iD < i13 + i10 && i13 <= iD) {
                                iD -= m();
                            }
                            w3Var.c0(iC, iD);
                            int iV = w3Var.v(iC);
                            int i14 = this.f13985c;
                            if (iV < i14 + i10 && i14 <= iV) {
                                iV -= m();
                            }
                            w3Var.V(iC, iV);
                            int iZ = w3Var.z(iC);
                            int i15 = this.f13985c;
                            if (iZ < i15 + i10 && i15 <= iZ) {
                                iZ -= m();
                            }
                            w3Var.Y(iC, iZ);
                            int iY = w3Var.y(iC);
                            int i16 = this.f13985c;
                            if (iY < i16 + i10 && i16 <= iY) {
                                iY -= m();
                            }
                            w3Var.X(iC, iY);
                            if (w3Var.v(iC) <= w3Var.D(iC)) {
                                y1VarE.b0(iC);
                            }
                            if (w3Var.B(iC) != w3Var.F() && w3Var.y(w3Var.B(iC)) >= i11 && w3Var.z(w3Var.B(iC)) <= i12) {
                                iC = w3Var.B(iC);
                            } else {
                                c10 = 2;
                            }
                        } else if (c10 == 2) {
                            if (w3Var.A(iC) != w3Var.F()) {
                                c10 = iC == w3Var.x(w3Var.A(iC)) ? (char) 1 : (char) 2;
                            }
                            iC = w3Var.A(iC);
                        }
                    } else if (w3Var.x(iC) != w3Var.F() && w3Var.y(w3Var.x(iC)) >= i11) {
                        iC = w3Var.x(iC);
                    } else {
                        c10 = 1;
                    }
                }
                break loop0;
            }
        }
        int[] iArr = y1VarE.f6065a;
        int i17 = y1VarE.f6066b;
        for (int i18 = 0; i18 < i17; i18++) {
            w3Var.Q(iArr[i18], false);
        }
        y1VarE.f6066b = 0;
        w3Var.j();
        this.f13984b += i10;
        this.f13985c += i10;
    }

    private final int s(int i10) {
        return i10 < this.f13984b ? i10 : i10 + m();
    }

    public final boolean c(T t10, int i10, int i11) {
        return this.f13983a.g(t10, s(i10), s(i11));
    }

    public final void d() {
        this.f13983a.k();
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof h7) {
            return Intrinsics.g(this.f13983a, ((h7) obj).f13983a);
        }
        return false;
    }

    public int hashCode() {
        return this.f13983a.hashCode();
    }

    @qd.l
    public final List<f.e<T>> j() {
        final ArrayList arrayList = new ArrayList();
        this.f13983a.o(new Function3() { // from class: androidx.compose.foundation.text.input.internal.f7
            @Override // kotlin.jvm.functions.Function3
            public final Object r(Object obj, Object obj2, Object obj3) {
                return h7.k(arrayList, this, obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
            }
        });
        return arrayList;
    }

    public final int l() {
        return this.f13985c;
    }

    public final int n() {
        return this.f13984b;
    }

    @qd.l
    public final List<f.e<T>> o(int i10, int i11) {
        if (i10 > i11) {
            return EmptyList.f107855a;
        }
        int iS = s(i10);
        int iS2 = s(i11);
        final ArrayList arrayList = new ArrayList();
        this.f13983a.p(iS, iS2, new Function3() { // from class: androidx.compose.foundation.text.input.internal.g7
            @Override // kotlin.jvm.functions.Function3
            public final Object r(Object obj, Object obj2, Object obj3) {
                return h7.p(arrayList, this, obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
            }
        });
        return arrayList;
    }

    public final boolean t(T t10, int i10, int i11) {
        return this.f13983a.P(t10, s(i10), s(i11));
    }

    public final boolean u(int i10, int i11, int i12) {
        if (this.f13983a.H()) {
            return false;
        }
        h(i12 - (i11 - i10));
        g(i10, i11);
        this.f13984b += i12;
        return true;
    }

    public final void v(int i10) {
        this.f13985c = i10;
    }

    public final void w(int i10) {
        this.f13984b = i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public h7(@qd.m h7<T> h7Var) {
        w3<T> w3Var;
        if (h7Var != null) {
            w3Var = new w3<>(h7Var.f13983a);
        } else {
            w3Var = new w3<>(null, 1, 0 == true ? 1 : 0);
        }
        this.f13983a = w3Var;
        if (h7Var != null) {
            this.f13984b = h7Var.f13984b;
            this.f13985c = h7Var.f13985c;
        } else {
            this.f13984b = 0;
            this.f13985c = 1000;
        }
    }

    public /* synthetic */ h7(h7 h7Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : h7Var);
    }
}