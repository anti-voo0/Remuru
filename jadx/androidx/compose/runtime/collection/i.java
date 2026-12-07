package androidx.compose.runtime.collection;

import androidx.collection.i3;
import androidx.collection.j3;
import androidx.collection.k3;
import androidx.collection.r2;
import androidx.collection.s2;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmInline;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: ScopeMap.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010$\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0081@\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001B\u001d\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\t\u001a\u0004\u0018\u00010\u00012\u0006\u0010\b\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u0001¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0010\u001a\u00020\f2\u0006\u0010\b\u001a\u00028\u00002\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0013\u001a\u00020\f2\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00028\u0001¢\u0006\u0004\b\u0013\u0010\u000eJ\u0018\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u0016\u0010\u0017J0\u0010\u001c\u001a\u00020\f2!\u0010\u001b\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\f0\u0018¢\u0006\u0004\b\u001c\u0010\u001dJ;\u0010\u001e\u001a\u00020\f2\u0006\u0010\b\u001a\u00028\u00002!\u0010\u001b\u001a\u001d\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0018H\u0086\b¢\u0006\u0004\b\u001e\u0010\u001fJ;\u0010 \u001a\u00020\u00152\u0006\u0010\b\u001a\u00028\u00002!\u0010\u001b\u001a\u001d\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00150\u0018H\u0086\b¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\f¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\u0015¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u0015¢\u0006\u0004\b&\u0010%JH\u0010(\u001a\u00020\f26\u0010\u001b\u001a2\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\f0'H\u0086\b¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u0004\u0018\u00010\u00012\u0006\u0010\b\u001a\u00028\u0000¢\u0006\u0004\b*\u0010\nJ\u001d\u0010+\u001a\u00020\u00152\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u0001¢\u0006\u0004\b+\u0010,J5\u0010.\u001a\u00020\f2#\b\u0004\u0010-\u001a\u001d\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00150\u0018H\u0086\b¢\u0006\u0004\b.\u0010\u001dJ*\u0010/\u001a\u00020\f2\u0018\u0010-\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00150'H\u0086\b¢\u0006\u0004\b/\u0010)J\u0015\u00100\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00028\u0001¢\u0006\u0004\b0\u00101J\u001f\u00104\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010302¢\u0006\u0004\b4\u00105J\u0010\u00107\u001a\u000206HÖ\u0001¢\u0006\u0004\b7\u00108J\u0010\u0010:\u001a\u000209HÖ\u0001¢\u0006\u0004\b:\u0010;J\u001a\u0010=\u001a\u00020\u00152\b\u0010<\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b=\u0010>R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010?\u001a\u0004\b@\u0010AR\u0011\u0010D\u001a\u0002098F¢\u0006\u0006\u001a\u0004\bB\u0010C\u0088\u0001\u0005\u0092\u0001\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0004¨\u0006E"}, d2 = {"Landroidx/compose/runtime/collection/i;", "", "Key", "Scope", "Landroidx/collection/r2;", "map", "g", "(Landroidx/collection/r2;)Landroidx/collection/r2;", "key", "o", "(Landroidx/collection/r2;Ljava/lang/Object;)Ljava/lang/Object;", "scope", "", "a", "(Landroidx/collection/r2;Ljava/lang/Object;Ljava/lang/Object;)V", "Landroidx/collection/j3;", "b", "(Landroidx/collection/r2;Ljava/lang/Object;Landroidx/collection/j3;)V", "value", "z", "element", "", "i", "(Landroidx/collection/r2;Ljava/lang/Object;)Z", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "block", "m", "(Landroidx/collection/r2;Lkotlin/jvm/functions/Function1;)V", "n", "(Landroidx/collection/r2;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "c", "(Landroidx/collection/r2;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Z", "f", "(Landroidx/collection/r2;)V", "s", "(Landroidx/collection/r2;)Z", "t", "Lkotlin/Function2;", "l", "(Landroidx/collection/r2;Lkotlin/jvm/functions/Function2;)V", "u", "v", "(Landroidx/collection/r2;Ljava/lang/Object;Ljava/lang/Object;)Z", "predicate", "y", "w", "x", "(Landroidx/collection/r2;Ljava/lang/Object;)V", "", "", "d", "(Landroidx/collection/r2;)Ljava/util/Map;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Landroidx/collection/r2;", "p", "()Landroidx/collection/r2;", "q", "(Landroidx/collection/r2;)I", "size", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
@SourceDebugExtension({"SMAP\nScopeMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScopeMap.kt\nandroidx/compose/runtime/collection/ScopeMap\n+ 2 ScatterMap.kt\nandroidx/collection/MutableScatterMap\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 5 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 6 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 7 ScatterSet.kt\nandroidx/collection/MutableScatterSet\n*L\n1#1,244:1\n100#1,6:323\n108#1,4:354\n694#2,15:245\n694#2,5:260\n701#2,8:266\n842#2:383\n844#2:397\n845#2,3:425\n848#2:434\n842#2:435\n844#2:449\n845#2,3:477\n848#2:486\n842#2:487\n844#2,4:501\n848#2:511\n1#3:265\n365#4,3:274\n329#4,6:277\n339#4,3:284\n342#4,9:288\n368#4:297\n357#4,4:358\n329#4,6:362\n339#4,3:369\n342#4,9:373\n361#4:382\n329#4,6:384\n339#4,3:391\n342#4,2:395\n345#4,6:428\n329#4,6:436\n339#4,3:443\n342#4,2:447\n345#4,6:480\n329#4,6:488\n339#4,3:495\n342#4,2:499\n345#4,6:505\n357#4,4:512\n329#4,6:516\n339#4,3:523\n342#4,9:527\n361#4:536\n1399#5:283\n1270#5:287\n1399#5:308\n1270#5:312\n1399#5:339\n1270#5:343\n1399#5:368\n1270#5:372\n1399#5:390\n1270#5:394\n1399#5:407\n1270#5:411\n1399#5:442\n1270#5:446\n1399#5:459\n1270#5:463\n1399#5:494\n1270#5:498\n1399#5:522\n1270#5:526\n231#6,3:298\n200#6,7:301\n211#6,3:309\n214#6,9:313\n234#6:322\n231#6,3:329\n200#6,7:332\n211#6,3:340\n214#6,9:344\n234#6:353\n200#6,7:400\n211#6,3:408\n214#6,2:412\n217#6,6:418\n200#6,7:452\n211#6,3:460\n214#6,2:464\n217#6,6:470\n809#7,2:398\n812#7,4:414\n816#7:424\n809#7,2:450\n812#7,4:466\n816#7:476\n*S KotlinDebug\n*F\n+ 1 ScopeMap.kt\nandroidx/compose/runtime/collection/ScopeMap\n*L\n114#1:323,6\n114#1:354,4\n41#1:245,15\n64#1:260,5\n64#1:266,8\n174#1:383\n174#1:397\n174#1:425,3\n174#1:434\n190#1:435\n190#1:449\n190#1:477,3\n190#1:486\n210#1:487\n210#1:501,4\n210#1:511\n95#1:274,3\n95#1:277,6\n95#1:284,3\n95#1:288,9\n95#1:297\n130#1:358,4\n130#1:362,6\n130#1:369,3\n130#1:373,9\n130#1:382\n174#1:384,6\n174#1:391,3\n174#1:395,2\n174#1:428,6\n190#1:436,6\n190#1:443,3\n190#1:447,2\n190#1:480,6\n210#1:488,6\n210#1:495,3\n210#1:499,2\n210#1:505,6\n230#1:512,4\n230#1:516,6\n230#1:523,3\n230#1:527,9\n230#1:536\n95#1:283\n95#1:287\n105#1:308\n105#1:312\n114#1:339\n114#1:343\n130#1:368\n130#1:372\n174#1:390\n174#1:394\n178#1:407\n178#1:411\n190#1:442\n190#1:446\n195#1:459\n195#1:463\n210#1:494\n210#1:498\n230#1:522\n230#1:526\n105#1:298,3\n105#1:301,7\n105#1:309,3\n105#1:313,9\n105#1:322\n114#1:329,3\n114#1:332,7\n114#1:340,3\n114#1:344,9\n114#1:353\n178#1:400,7\n178#1:408,3\n178#1:412,2\n178#1:418,6\n195#1:452,7\n195#1:460,3\n195#1:464,2\n195#1:470,6\n178#1:398,2\n178#1:414,4\n178#1:424\n195#1:450,2\n195#1:466,4\n195#1:476\n*E\n"})
public final class i<Key, Scope> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final r2<Object, Object> f29608a;

    private /* synthetic */ i(r2 r2Var) {
        this.f29608a = r2Var;
    }

    public static String A(r2<Object, Object> r2Var) {
        return "ScopeMap(map=" + r2Var + ')';
    }

    public static final void a(r2<Object, Object> r2Var, @l Key key, @l Scope scope) {
        int iO = r2Var.O(key);
        int i10 = 0;
        int i11 = 1;
        boolean z10 = iO < 0;
        DefaultConstructorMarker defaultConstructorMarker = null;
        Object obj = z10 ? null : r2Var.f6002c[iO];
        if (obj != null) {
            if (obj instanceof s2) {
                ((s2) obj).C(scope);
            } else if (obj != scope) {
                s2 s2Var = new s2(i10, i11, defaultConstructorMarker);
                s2Var.C(obj);
                s2Var.C(scope);
                scope = (Scope) s2Var;
            }
            scope = (Scope) obj;
        }
        if (!z10) {
            r2Var.f6002c[iO] = scope;
            return;
        }
        int i12 = ~iO;
        r2Var.f6001b[i12] = key;
        r2Var.f6002c[i12] = scope;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(r2<Object, Object> r2Var, @l Key key, @l j3<Scope> j3Var) {
        Object obj;
        int iO = r2Var.O(key);
        boolean z10 = iO < 0;
        Object obj2 = z10 ? null : r2Var.f6002c[iO];
        if (obj2 == null) {
            s2 s2VarB = k3.b();
            s2VarB.F(j3Var);
            obj = s2VarB;
        } else if (obj2 instanceof s2) {
            s2 s2Var = (s2) obj2;
            s2Var.F(j3Var);
            obj = s2Var;
        } else if (j3Var.f6035d == 1) {
            boolean zE = j3Var.e(obj2);
            obj = obj2;
            if (!zE) {
                s2 s2VarB2 = k3.b();
                s2VarB2.F(j3Var);
                s2VarB2.C(obj2);
                obj = s2VarB2;
            }
        }
        if (!z10) {
            r2Var.f6002c[iO] = obj;
            return;
        }
        int i10 = ~iO;
        r2Var.f6001b[i10] = key;
        r2Var.f6002c[i10] = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean c(r2<Object, Object> r2Var, @l Key key, @l Function1<? super Scope, Boolean> function1) {
        Object objP = r2Var.p(key);
        if (objP != null) {
            if (objP instanceof s2) {
                s2 s2Var = (s2) objP;
                Object[] objArr = s2Var.f6033b;
                long[] jArr = s2Var.f6032a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i10 = 0;
                    while (true) {
                        long j10 = jArr[i10];
                        if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i11 = 8 - ((~(i10 - length)) >>> 31);
                            for (int i12 = 0; i12 < i11; i12++) {
                                if ((255 & j10) < 128 && function1.invoke(objArr[(i10 << 3) + i12]).booleanValue()) {
                                    return true;
                                }
                                j10 >>= 8;
                            }
                            if (i11 != 8) {
                                break;
                            }
                            if (i10 == length) {
                                break;
                            }
                            i10++;
                        }
                    }
                }
            } else if (function1.invoke(objP).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0069  */
    @l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Map<Key, Set<Scope>> d(r2<Object, Object> r2Var) {
        Set setQ;
        HashMap map = new HashMap();
        Object[] objArr = r2Var.f6001b;
        Object[] objArr2 = r2Var.f6002c;
        long[] jArr = r2Var.f6000a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128) {
                            int i13 = (i10 << 3) + i12;
                            Object obj = objArr[i13];
                            Object obj2 = objArr2[i13];
                            Intrinsics.n(obj, "null cannot be cast to non-null type Key of androidx.compose.runtime.collection.ScopeMap");
                            if (obj2 instanceof s2) {
                                Intrinsics.n(obj2, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>");
                                setQ = ((s2) obj2).d();
                            } else {
                                Intrinsics.n(obj2, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap");
                                setQ = SetsKt.q(obj2);
                            }
                            map.put(obj, setQ);
                        }
                        j10 >>= 8;
                    }
                    if (i11 != 8) {
                        break;
                    }
                    if (i10 == length) {
                        break;
                    }
                    i10++;
                }
            }
        }
        return map;
    }

    public static final /* synthetic */ i e(r2 r2Var) {
        return new i(r2Var);
    }

    public static final void f(r2<Object, Object> r2Var) {
        r2Var.K();
    }

    @l
    public static <Key, Scope> r2<Object, Object> g(@l r2<Object, Object> r2Var) {
        return r2Var;
    }

    public static r2 h(r2 r2Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        return (i10 & 1) != 0 ? i3.u() : r2Var;
    }

    public static final boolean i(r2<Object, Object> r2Var, @l Key key) {
        return r2Var.g(key);
    }

    public static boolean j(r2<Object, Object> r2Var, Object obj) {
        return (obj instanceof i) && Intrinsics.g(r2Var, ((i) obj).f29608a);
    }

    public static final boolean k(r2<Object, Object> r2Var, r2<Object, Object> r2Var2) {
        return Intrinsics.g(r2Var, r2Var2);
    }

    public static final void l(r2<Object, Object> r2Var, @l Function2<? super Key, Object, Unit> function2) {
        Object[] objArr = r2Var.f6001b;
        Object[] objArr2 = r2Var.f6002c;
        long[] jArr = r2Var.f6000a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        int i13 = (i10 << 3) + i12;
                        Object obj = objArr[i13];
                        Object obj2 = objArr2[i13];
                        Intrinsics.n(obj, "null cannot be cast to non-null type Key of androidx.compose.runtime.collection.ScopeMap");
                        function2.invoke(obj, obj2);
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    public static final void m(r2<Object, Object> r2Var, @l Function1<? super Key, Unit> function1) {
        Intrinsics.n(function1, "null cannot be cast to non-null type kotlin.Function1<kotlin.Any, kotlin.Unit>");
        TypeIntrinsics.q(function1, 1);
        Function1<? super Key, Unit> function12 = function1;
        Object[] objArr = r2Var.f6001b;
        long[] jArr = r2Var.f6000a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        function12.invoke(objArr[(i10 << 3) + i12]);
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    public static final void n(r2<Object, Object> r2Var, @l Key key, @l Function1<? super Scope, Unit> function1) {
        Object objP = r2Var.p(key);
        if (objP == null) {
            return;
        }
        if (!(objP instanceof s2)) {
            function1.invoke(objP);
            return;
        }
        s2 s2Var = (s2) objP;
        Object[] objArr = s2Var.f6033b;
        long[] jArr = s2Var.f6032a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        function1.invoke(objArr[(i10 << 3) + i12]);
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    @m
    public static final Object o(r2<Object, Object> r2Var, @l Key key) {
        return r2Var.p(key);
    }

    public static final int q(r2<Object, Object> r2Var) {
        return r2Var.f6004e;
    }

    public static int r(r2<Object, Object> r2Var) {
        return r2Var.hashCode();
    }

    public static final boolean s(r2<Object, Object> r2Var) {
        return r2Var.x();
    }

    public static final boolean t(r2<Object, Object> r2Var) {
        return r2Var.y();
    }

    @m
    public static final Object u(r2<Object, Object> r2Var, @l Key key) {
        return r2Var.l0(key);
    }

    public static final boolean v(r2<Object, Object> r2Var, @l Key key, @l Scope scope) {
        Object objP = r2Var.p(key);
        if (objP == null) {
            return false;
        }
        if (!(objP instanceof s2)) {
            if (!objP.equals(scope)) {
                return false;
            }
            r2Var.l0(key);
            return true;
        }
        s2 s2Var = (s2) objP;
        boolean zG0 = s2Var.g0(scope);
        if (zG0 && s2Var.r()) {
            r2Var.l0(key);
        }
        return zG0;
    }

    public static final void w(r2<Object, Object> r2Var, @l Function2<? super Key, ? super Scope, Boolean> function2) {
        long[] jArr;
        long[] jArr2;
        long j10;
        char c10;
        long j11;
        int i10;
        int i11;
        boolean zBooleanValue;
        long[] jArr3;
        long j12;
        long[] jArr4 = r2Var.f6000a;
        int length = jArr4.length - 2;
        if (length < 0) {
            return;
        }
        int i12 = 0;
        while (true) {
            long j13 = jArr4[i12];
            char c11 = 7;
            long j14 = -9187201950435737472L;
            if ((((~j13) << 7) & j13 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i13 = 8;
                int i14 = 8 - ((~(i12 - length)) >>> 31);
                int i15 = 0;
                while (i15 < i14) {
                    if ((j13 & 255) < 128) {
                        int i16 = (i12 << 3) + i15;
                        c10 = c11;
                        Object obj = r2Var.f6001b[i16];
                        j11 = j14;
                        Object obj2 = r2Var.f6002c[i16];
                        Intrinsics.n(obj, "null cannot be cast to non-null type Key of androidx.compose.runtime.collection.ScopeMap");
                        if (obj2 instanceof s2) {
                            Intrinsics.n(obj2, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>");
                            s2 s2Var = (s2) obj2;
                            Object[] objArr = s2Var.f6033b;
                            long[] jArr5 = s2Var.f6032a;
                            int length2 = jArr5.length - 2;
                            if (length2 >= 0) {
                                j10 = j13;
                                int i17 = i13;
                                int i18 = 0;
                                while (true) {
                                    long j15 = jArr5[i18];
                                    Object[] objArr2 = objArr;
                                    i10 = i15;
                                    if ((((~j15) << c10) & j15 & j11) != j11) {
                                        int i19 = 8 - ((~(i18 - length2)) >>> 31);
                                        int i20 = 0;
                                        while (i20 < i19) {
                                            if ((j15 & 255) < 128) {
                                                jArr3 = jArr4;
                                                int i21 = (i18 << 3) + i20;
                                                j12 = j15;
                                                if (function2.invoke(obj, objArr2[i21]).booleanValue()) {
                                                    s2Var.n0(i21);
                                                }
                                            } else {
                                                jArr3 = jArr4;
                                                j12 = j15;
                                            }
                                            j15 = j12 >> i17;
                                            i20++;
                                            jArr4 = jArr3;
                                        }
                                        jArr2 = jArr4;
                                        if (i19 != i17) {
                                            break;
                                        }
                                    } else {
                                        jArr2 = jArr4;
                                    }
                                    if (i18 == length2) {
                                        break;
                                    }
                                    i18++;
                                    i15 = i10;
                                    objArr = objArr2;
                                    jArr4 = jArr2;
                                    i17 = 8;
                                }
                            } else {
                                jArr2 = jArr4;
                                j10 = j13;
                                i10 = i15;
                            }
                            zBooleanValue = s2Var.r();
                        } else {
                            jArr2 = jArr4;
                            j10 = j13;
                            i10 = i15;
                            Intrinsics.n(obj2, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap");
                            zBooleanValue = function2.invoke(obj, obj2).booleanValue();
                        }
                        if (zBooleanValue) {
                            r2Var.o0(i16);
                        }
                        i11 = 8;
                    } else {
                        jArr2 = jArr4;
                        j10 = j13;
                        c10 = c11;
                        j11 = j14;
                        i10 = i15;
                        i11 = i13;
                    }
                    j13 = j10 >> i11;
                    i15 = i10 + 1;
                    i13 = i11;
                    c11 = c10;
                    j14 = j11;
                    jArr4 = jArr2;
                }
                jArr = jArr4;
                if (i14 != i13) {
                    return;
                }
            } else {
                jArr = jArr4;
            }
            if (i12 == length) {
                return;
            }
            i12++;
            jArr4 = jArr;
        }
    }

    public static final void x(r2<Object, Object> r2Var, @l Scope scope) {
        boolean zR;
        long[] jArr = r2Var.f6000a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        int i13 = (i10 << 3) + i12;
                        Object obj = r2Var.f6001b[i13];
                        Object obj2 = r2Var.f6002c[i13];
                        if (obj2 instanceof s2) {
                            Intrinsics.n(obj2, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>");
                            s2 s2Var = (s2) obj2;
                            s2Var.g0(scope);
                            zR = s2Var.r();
                        } else {
                            zR = obj2 == scope;
                        }
                        if (zR) {
                            r2Var.o0(i13);
                        }
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    public static final void y(r2<Object, Object> r2Var, @l Function1<? super Scope, Boolean> function1) {
        long[] jArr;
        long[] jArr2;
        long j10;
        char c10;
        long j11;
        int i10;
        boolean zBooleanValue;
        s2 s2Var;
        long[] jArr3;
        int i11;
        s2 s2Var2;
        long[] jArr4 = r2Var.f6000a;
        int length = jArr4.length - 2;
        if (length < 0) {
            return;
        }
        int i12 = 0;
        while (true) {
            long j12 = jArr4[i12];
            char c11 = 7;
            long j13 = -9187201950435737472L;
            if ((((~j12) << 7) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i13 = 8;
                int i14 = 8 - ((~(i12 - length)) >>> 31);
                int i15 = 0;
                while (i15 < i14) {
                    if ((j12 & 255) < 128) {
                        int i16 = (i12 << 3) + i15;
                        c10 = c11;
                        Object obj = r2Var.f6001b[i16];
                        Object obj2 = r2Var.f6002c[i16];
                        j11 = j13;
                        if (obj2 instanceof s2) {
                            Intrinsics.n(obj2, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>");
                            s2 s2Var3 = (s2) obj2;
                            Object[] objArr = s2Var3.f6033b;
                            long[] jArr5 = s2Var3.f6032a;
                            int length2 = jArr5.length - 2;
                            if (length2 >= 0) {
                                int i17 = i13;
                                s2 s2Var4 = s2Var3;
                                int i18 = 0;
                                while (true) {
                                    long j14 = jArr5[i18];
                                    j10 = j12;
                                    if ((((~j14) << c10) & j14 & j11) != j11) {
                                        int i19 = 8 - ((~(i18 - length2)) >>> 31);
                                        int i20 = 0;
                                        while (i20 < i19) {
                                            if ((j14 & 255) < 128) {
                                                jArr3 = jArr4;
                                                int i21 = (i18 << 3) + i20;
                                                i11 = i20;
                                                if (function1.invoke(objArr[i21]).booleanValue()) {
                                                    s2Var2 = s2Var4;
                                                    s2Var2.n0(i21);
                                                }
                                                j14 >>= i17;
                                                s2Var4 = s2Var2;
                                                i20 = i11 + 1;
                                                jArr4 = jArr3;
                                            } else {
                                                jArr3 = jArr4;
                                                i11 = i20;
                                            }
                                            s2Var2 = s2Var4;
                                            j14 >>= i17;
                                            s2Var4 = s2Var2;
                                            i20 = i11 + 1;
                                            jArr4 = jArr3;
                                        }
                                        jArr2 = jArr4;
                                        s2Var = s2Var4;
                                        if (i19 != i17) {
                                            break;
                                        }
                                    } else {
                                        jArr2 = jArr4;
                                        s2Var = s2Var4;
                                    }
                                    if (i18 == length2) {
                                        break;
                                    }
                                    i18++;
                                    s2Var4 = s2Var;
                                    j12 = j10;
                                    jArr4 = jArr2;
                                    i17 = 8;
                                }
                            } else {
                                jArr2 = jArr4;
                                j10 = j12;
                                s2Var = s2Var3;
                            }
                            zBooleanValue = s2Var.r();
                        } else {
                            jArr2 = jArr4;
                            j10 = j12;
                            Intrinsics.n(obj2, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap");
                            zBooleanValue = function1.invoke(obj2).booleanValue();
                        }
                        if (zBooleanValue) {
                            r2Var.o0(i16);
                        }
                        i10 = 8;
                    } else {
                        jArr2 = jArr4;
                        j10 = j12;
                        c10 = c11;
                        j11 = j13;
                        i10 = i13;
                    }
                    j12 = j10 >> i10;
                    i15++;
                    i13 = i10;
                    c11 = c10;
                    j13 = j11;
                    jArr4 = jArr2;
                }
                jArr = jArr4;
                if (i14 != i13) {
                    return;
                }
            } else {
                jArr = jArr4;
            }
            if (i12 == length) {
                return;
            }
            i12++;
            jArr4 = jArr;
        }
    }

    public static final void z(r2<Object, Object> r2Var, @l Key key, @l Scope scope) {
        r2Var.q0(key, scope);
    }

    public final /* synthetic */ r2 B() {
        return this.f29608a;
    }

    public boolean equals(Object obj) {
        return j(this.f29608a, obj);
    }

    public int hashCode() {
        return this.f29608a.hashCode();
    }

    @l
    public final r2<Object, Object> p() {
        return this.f29608a;
    }

    public String toString() {
        return A(this.f29608a);
    }
}