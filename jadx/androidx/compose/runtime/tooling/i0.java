package androidx.compose.runtime.tooling;

import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import com.hivemq.client.mqtt.datatypes.MqttTopicFilter;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SourceInformation.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0004\u001a\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u0019\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n*\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\r\u001a\u0019\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\n*\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\r\u001a\u0019\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\n*\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\r\u001a\u0013\u0010\u0011\u001a\u00020\u0000*\u00020\u0000H\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"", "data", "Landroidx/compose/runtime/tooling/h0;", "e", "(Ljava/lang/String;)Landroidx/compose/runtime/tooling/h0;", "f", "Landroidx/compose/runtime/tooling/g0;", "", "a", "(Landroidx/compose/runtime/tooling/g0;)Z", "", "Landroidx/compose/runtime/tooling/c0;", "c", "(Landroidx/compose/runtime/tooling/g0;)Ljava/util/List;", "d", "Landroidx/compose/runtime/tooling/z;", "b", "g", "(Ljava/lang/String;)Ljava/lang/String;", "runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSourceInformation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SourceInformation.kt\nandroidx/compose/runtime/tooling/SourceInformationKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n*L\n1#1,354:1\n1#2:355\n106#3:356\n35#3,5:357\n107#3:362\n106#3:363\n35#3,5:364\n107#3:369\n*S KotlinDebug\n*F\n+ 1 SourceInformation.kt\nandroidx/compose/runtime/tooling/SourceInformationKt\n*L\n239#1:356\n239#1:357,5\n239#1:362\n261#1:363\n261#1:364,5\n261#1:369\n*E\n"})
public final class i0 {
    private static final boolean a(g0 g0Var) {
        return g0Var.g() < g0Var.f().length() - 1 && Character.isLetter(g0Var.f().charAt(g0Var.g())) && g0Var.f().charAt(g0Var.g() + 1) == '(';
    }

    private static final List<z> b(g0 g0Var) throws d0 {
        boolean z10;
        Integer numValueOf;
        ArrayList arrayList = new ArrayList();
        while (!g0Var.c() && !g0Var.h(':')) {
            if (g0Var.h('*')) {
                g0.b(g0Var, 0, 1, null);
                z10 = true;
            } else {
                z10 = false;
            }
            Integer numValueOf2 = !g0Var.h('@') ? Integer.valueOf(g0Var.k("@") + 1) : null;
            g0.b(g0Var, 0, 1, null);
            int iK = g0Var.k("L,:");
            if (g0Var.h('L')) {
                g0.b(g0Var, 0, 1, null);
                numValueOf = Integer.valueOf(g0Var.k(",:"));
            } else {
                numValueOf = null;
            }
            arrayList.add(new z(numValueOf2 != null ? numValueOf2.intValue() : -1, iK, numValueOf != null ? numValueOf.intValue() : -1, z10));
            if (g0Var.h(StringUtil.COMMA)) {
                g0.b(g0Var, 0, 1, null);
            }
        }
        g0.b(g0Var, 0, 1, null);
        return arrayList;
    }

    private static final List<c0> c(g0 g0Var) throws d0 {
        String strG;
        g0Var.a(2);
        ArrayList arrayList = new ArrayList();
        boolean z10 = false;
        while (!g0Var.c() && !g0Var.h(')')) {
            if (g0Var.h('!')) {
                g0.b(g0Var, 0, 1, null);
                String strL = g0Var.l("!,)");
                if (strL.length() != 0) {
                    int i10 = Integer.parseInt(strL);
                    int i11 = 0;
                    while (i10 > 0) {
                        int size = arrayList.size();
                        int i12 = 0;
                        while (true) {
                            if (i12 >= size) {
                                arrayList.add(new c0(i11, null, null, 6, null));
                                i10--;
                                break;
                            }
                            if (((c0) arrayList.get(i12)).c() == i11) {
                                i11++;
                                break;
                            }
                            i12++;
                        }
                    }
                } else {
                    z10 = true;
                }
            } else {
                int iK = g0Var.k("!:,)");
                if (g0Var.h(':')) {
                    g0.b(g0Var, 0, 1, null);
                    strG = g(g0Var.l("!,)"));
                } else {
                    strG = null;
                }
                if (z10) {
                    int i13 = 0;
                    while (i13 < iK) {
                        int size2 = arrayList.size();
                        int i14 = 0;
                        while (true) {
                            if (i14 >= size2) {
                                arrayList.add(new c0(i13, null, null, 6, null));
                                break;
                            }
                            if (((c0) arrayList.get(i14)).c() == i13) {
                                i13++;
                                break;
                            }
                            i14++;
                        }
                    }
                    z10 = false;
                }
                arrayList.add(new c0(iK, null, strG, 2, null));
            }
            if (g0Var.h(StringUtil.COMMA)) {
                g0.b(g0Var, 0, 1, null);
            }
        }
        g0Var.e(')');
        g0.b(g0Var, 0, 1, null);
        return arrayList;
    }

    private static final List<c0> d(g0 g0Var) throws d0 {
        String strG;
        g0Var.a(2);
        ArrayList arrayList = new ArrayList();
        while (!g0Var.c() && !g0Var.h(')')) {
            String strL = g0Var.l(":,)");
            if (g0Var.h(':')) {
                g0.b(g0Var, 0, 1, null);
                strG = g(g0Var.l(",)"));
            } else {
                strG = null;
            }
            arrayList.add(new c0(arrayList.size(), strL, strG));
            if (g0Var.h(StringUtil.COMMA)) {
                g0.b(g0Var, 0, 1, null);
            }
        }
        g0Var.e(')');
        g0.b(g0Var, 0, 1, null);
        return arrayList;
    }

    @g
    @qd.m
    public static final h0 e(@qd.l String str) {
        if (str.length() == 0) {
            return null;
        }
        try {
            return f(str);
        } catch (d0 unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00bc  */
    @qd.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final h0 f(@qd.l String str) throws d0 {
        boolean z10;
        boolean z11;
        String strL;
        String strL2;
        g0 g0Var = new g0(str);
        String strM = null;
        if (g0Var.h('C')) {
            g0.b(g0Var, 0, 1, null);
            if (g0Var.h('C')) {
                g0.b(g0Var, 0, 1, null);
                z10 = true;
            } else {
                z10 = false;
            }
            if (g0Var.h('(')) {
                g0.b(g0Var, 0, 1, null);
                strL = g0Var.l(")");
                g0Var.e(')');
                g0.b(g0Var, 0, 1, null);
                z11 = true;
                List<c0> listC = EmptyList.f107855a;
                while (a(g0Var)) {
                    char cD = g0Var.d();
                    if (cD == 'N') {
                        listC = d(g0Var);
                    } else if (cD != 'P') {
                        g0Var.a(2);
                        int i10 = 0;
                        while (true) {
                            if (i10 <= 0 && g0Var.h(')')) {
                                g0Var.e(')');
                                g0.b(g0Var, 0, 1, null);
                                break;
                            }
                            if (g0Var.c()) {
                                g0Var.n("unexpected end");
                                throw null;
                            }
                            if (g0Var.h('(')) {
                                i10++;
                            } else if (g0Var.h(')')) {
                                i10--;
                            }
                            g0.b(g0Var, 0, 1, null);
                        }
                    } else {
                        listC = c(g0Var);
                    }
                }
                List listB = EmptyList.f107855a;
                if (g0Var.h(':')) {
                    listB = b(g0Var);
                } else {
                    g0.b(g0Var, 0, 1, null);
                }
                strL2 = g0Var.l("#");
                if (strL2.length() <= 0) {
                    strL2 = null;
                }
                if (g0Var.h(MqttTopicFilter.MULTI_LEVEL_WILDCARD)) {
                    g0.b(g0Var, 0, 1, null);
                    strM = g0Var.m();
                }
                String str2 = strL2;
                return new h0(z11, z10, strL, str2, listC, strM, listB, str);
            }
            z11 = true;
        } else {
            z10 = false;
            z11 = false;
        }
        strL = null;
        List<c0> listC2 = EmptyList.f107855a;
        while (a(g0Var)) {
        }
        List listB2 = EmptyList.f107855a;
        if (g0Var.h(':')) {
        }
        strL2 = g0Var.l("#");
        if (strL2.length() <= 0) {
        }
        if (g0Var.h(MqttTopicFilter.MULTI_LEVEL_WILDCARD)) {
        }
        String str22 = strL2;
        return new h0(z11, z10, strL, str22, listC2, strM, listB2, str);
    }

    private static final String g(String str) {
        return StringsKt.D2(str, "c#", "androidx.compose.", false, 4, null);
    }
}