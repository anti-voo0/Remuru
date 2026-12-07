package androidx.collection;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.ULong;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;

/* JADX INFO: compiled from: ObjectFloatMap.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u001c\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\n\u0010\u0006J\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00032\u0006\u0010\r\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0016\u001a\u00020\u00142\u0006\u0010\r\u001a\u00028\u00002\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017J \u0010\u0019\u001a\u00020\u00072\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u0018\u001a\u00020\u0014H\u0086\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u0018\u001a\u00020\u0014¢\u0006\u0004\b\u001b\u0010\u001aJ%\u0010\u001d\u001a\u00020\u00142\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u001b\u0010 \u001a\u00020\u00072\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b \u0010!J\u001e\u0010\"\u001a\u00020\u00072\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086\n¢\u0006\u0004\b\"\u0010!J\u0015\u0010#\u001a\u00020\u00072\u0006\u0010\r\u001a\u00028\u0000¢\u0006\u0004\b#\u0010$J\u001d\u0010&\u001a\u00020%2\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u0018\u001a\u00020\u0014¢\u0006\u0004\b&\u0010'J-\u0010*\u001a\u00020\u00072\u0018\u0010)\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020%0(H\u0086\bø\u0001\u0000¢\u0006\u0004\b*\u0010+J\u0018\u0010,\u001a\u00020\u00072\u0006\u0010\r\u001a\u00028\u0000H\u0086\n¢\u0006\u0004\b,\u0010$J \u0010/\u001a\u00020\u00072\u000e\u0010.\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000-H\u0086\n¢\u0006\u0004\b/\u00100J\u001e\u00102\u001a\u00020\u00072\f\u0010.\u001a\b\u0012\u0004\u0012\u00028\u000001H\u0086\n¢\u0006\u0004\b2\u00103J\u001e\u00105\u001a\u00020\u00072\f\u0010.\u001a\b\u0012\u0004\u0012\u00028\u000004H\u0086\n¢\u0006\u0004\b5\u00106J\u001e\u00108\u001a\u00020\u00072\f\u0010.\u001a\b\u0012\u0004\u0012\u00028\u000007H\u0086\n¢\u0006\u0004\b8\u00109J\u0017\u0010;\u001a\u00020\u00072\u0006\u0010:\u001a\u00020\u0003H\u0001¢\u0006\u0004\b;\u0010\u0006J\r\u0010<\u001a\u00020\u0007¢\u0006\u0004\b<\u0010\fJ\r\u0010=\u001a\u00020\u0003¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\u0007H\u0000¢\u0006\u0004\b?\u0010\fJ\u000f\u0010@\u001a\u00020\u0007H\u0000¢\u0006\u0004\b@\u0010\fJ\u0017\u0010B\u001a\u00020\u00072\u0006\u0010A\u001a\u00020\u0003H\u0000¢\u0006\u0004\bB\u0010\u0006R\u0016\u0010E\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010D\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006F"}, d2 = {"Landroidx/collection/l2;", "K", "Landroidx/collection/v2;", "", "initialCapacity", "<init>", "(I)V", "", "W", "capacity", "V", "U", "()V", "key", "S", "(Ljava/lang/Object;)I", "hash1", "R", "(I)I", "Lkotlin/Function0;", "", "defaultValue", "T", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)F", "value", "l0", "(Ljava/lang/Object;F)V", "e0", "default", "d0", "(Ljava/lang/Object;FF)F", "from", "f0", "(Landroidx/collection/v2;)V", "c0", "g0", "(Ljava/lang/Object;)V", "", "h0", "(Ljava/lang/Object;F)Z", "Lkotlin/Function2;", "predicate", "i0", "(Lkotlin/jvm/functions/Function2;)V", "Z", "", "keys", "b0", "([Ljava/lang/Object;)V", "", "Y", "(Ljava/lang/Iterable;)V", "Lkotlin/sequences/Sequence;", "a0", "(Lkotlin/sequences/Sequence;)V", "Landroidx/collection/j3;", "X", "(Landroidx/collection/j3;)V", "index", "j0", "P", "m0", "()I", "O", "Q", "newCapacity", "k0", "f", "I", "growthLimit", "collection"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nObjectFloatMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ObjectFloatMap.kt\nandroidx/collection/MutableObjectFloatMap\n+ 2 RuntimeHelpers.kt\nandroidx/collection/internal/RuntimeHelpersKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 5 ObjectFloatMap.kt\nandroidx/collection/ObjectFloatMap\n+ 6 ScatterSet.kt\nandroidx/collection/ScatterSet\n*L\n1#1,1051:1\n59#2,5:1052\n1#3:1057\n1254#4,6:1058\n1399#4:1074\n1270#4:1078\n1399#4:1095\n1270#4:1099\n1399#4:1119\n1270#4:1123\n1230#4:1134\n1254#4,6:1135\n1242#4:1141\n1241#4,4:1142\n1254#4,6:1146\n1165#4,3:1152\n1175#4:1155\n1179#4:1156\n1372#4,3:1157\n1386#4,3:1160\n1312#4:1163\n1303#4:1164\n1297#4:1165\n1309#4:1166\n1393#4:1167\n1265#4:1168\n1220#4:1169\n1262#4:1170\n1220#4:1171\n1230#4:1172\n1254#4,6:1173\n1242#4:1179\n1241#4,4:1180\n1372#4,3:1184\n1399#4:1187\n1297#4:1188\n1144#4,14:1189\n1220#4:1203\n1165#4,3:1204\n1175#4:1207\n1179#4:1208\n1254#4,6:1209\n1220#4:1215\n1179#4:1216\n1254#4,6:1217\n1254#4,6:1223\n1179#4:1229\n1254#4,6:1230\n1268#4:1236\n1220#4:1237\n1165#4,3:1238\n1175#4:1241\n1179#4:1242\n1230#4:1243\n1254#4,6:1244\n1242#4:1250\n1241#4,4:1251\n395#5,4:1064\n367#5,6:1068\n377#5,3:1075\n380#5,9:1079\n399#5:1088\n367#5,6:1089\n377#5,3:1096\n380#5,9:1100\n231#6,3:1109\n200#6,7:1112\n211#6,3:1120\n214#6,9:1124\n234#6:1133\n*S KotlinDebug\n*F\n+ 1 ObjectFloatMap.kt\nandroidx/collection/MutableObjectFloatMap\n*L\n647#1:1052,5\n675#1:1058,6\n744#1:1074\n744#1:1078\n775#1:1095\n775#1:1099\n811#1:1119\n811#1:1123\n820#1:1134\n820#1:1135,6\n820#1:1141\n820#1:1142,4\n829#1:1146,6\n842#1:1152,3\n843#1:1155\n844#1:1156\n851#1:1157,3\n852#1:1160,3\n853#1:1163\n854#1:1164\n854#1:1165\n858#1:1166\n861#1:1167\n870#1:1168\n870#1:1169\n876#1:1170\n876#1:1171\n877#1:1172\n877#1:1173,6\n877#1:1179\n877#1:1180,4\n892#1:1184,3\n893#1:1187\n895#1:1188\n941#1:1189,14\n947#1:1203\n961#1:1204,3\n962#1:1207\n973#1:1208\n974#1:1209,6\n984#1:1215\n987#1:1216\n988#1:1217,6\n989#1:1223,6\n999#1:1229\n1000#1:1230,6\n1039#1:1236\n1039#1:1237\n1041#1:1238,3\n1042#1:1241\n1044#1:1242\n1044#1:1243\n1044#1:1244,6\n1044#1:1250\n1044#1:1251,4\n744#1:1064,4\n744#1:1068,6\n744#1:1075,3\n744#1:1079,9\n744#1:1088\n775#1:1089,6\n775#1:1096,3\n775#1:1100,9\n811#1:1109,3\n811#1:1112,7\n811#1:1120,3\n811#1:1124,9\n811#1:1133\n*E\n"})
public final class l2<K> extends v2<K> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f6052f;

    public l2() {
        this(0, 1, null);
    }

    private final int R(int i10) {
        int i11 = this.f6267d;
        int i12 = i10 & i11;
        int i13 = 0;
        while (true) {
            long[] jArr = this.f6264a;
            int i14 = i12 >> 3;
            int i15 = (i12 & 7) << 3;
            long j10 = ((jArr[i14 + 1] << (64 - i15)) & ((-i15) >> 63)) | (jArr[i14] >>> i15);
            long j11 = j10 & ((~j10) << 7) & (-9187201950435737472L);
            if (j11 != 0) {
                return (i12 + (Long.numberOfTrailingZeros(j11) >> 3)) & i11;
            }
            i13 += 8;
            i12 = (i12 + i13) & i11;
        }
    }

    private final int S(K k10) {
        int iHashCode = (k10 != null ? k10.hashCode() : 0) * (-862048943);
        int i10 = iHashCode ^ (iHashCode << 16);
        int i11 = i10 >>> 7;
        int i12 = i10 & 127;
        int i13 = this.f6267d;
        int i14 = i11 & i13;
        int i15 = 0;
        while (true) {
            long[] jArr = this.f6264a;
            int i16 = i14 >> 3;
            int i17 = (i14 & 7) << 3;
            long j10 = ((jArr[i16 + 1] << (64 - i17)) & ((-i17) >> 63)) | (jArr[i16] >>> i17);
            long j11 = i12;
            int i18 = i12;
            long j12 = j10 ^ (j11 * 72340172838076673L);
            for (long j13 = (~j12) & (j12 - 72340172838076673L) & (-9187201950435737472L); j13 != 0; j13 &= j13 - 1) {
                int iNumberOfTrailingZeros = (i14 + (Long.numberOfTrailingZeros(j13) >> 3)) & i13;
                if (Intrinsics.g(this.f6265b[iNumberOfTrailingZeros], k10)) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((((~j10) << 6) & j10 & (-9187201950435737472L)) != 0) {
                int iR = R(i11);
                if (this.f6052f == 0 && ((this.f6264a[iR >> 3] >> ((iR & 7) << 3)) & 255) != 254) {
                    O();
                    iR = R(i11);
                }
                this.f6268e++;
                int i19 = this.f6052f;
                long[] jArr2 = this.f6264a;
                int i20 = iR >> 3;
                long j14 = jArr2[i20];
                int i21 = (iR & 7) << 3;
                this.f6052f = i19 - (((j14 >> i21) & 255) == 128 ? 1 : 0);
                int i22 = this.f6267d;
                long j15 = ((~(255 << i21)) & j14) | (j11 << i21);
                jArr2[i20] = j15;
                jArr2[(((iR - 7) & i22) + (i22 & 7)) >> 3] = j15;
                return ~iR;
            }
            i15 += 8;
            i14 = (i14 + i15) & i13;
            i12 = i18;
        }
    }

    private final void U() {
        this.f6052f = i3.p(this.f6267d) - this.f6268e;
    }

    private final void V(int i10) {
        long[] jArr;
        if (i10 == 0) {
            jArr = i3.f6016e;
        } else {
            long[] jArr2 = new long[((i10 + 15) & (-8)) >> 3];
            ArraysKt.U1(jArr2, -9187201950435737472L, 0, 0, 6, null);
            jArr = jArr2;
        }
        this.f6264a = jArr;
        int i11 = i10 >> 3;
        long j10 = 255 << ((i10 & 7) << 3);
        jArr[i11] = (jArr[i11] & (~j10)) | j10;
        U();
    }

    private final void W(int i10) {
        int iMax = i10 > 0 ? Math.max(7, i3.y(i10)) : 0;
        this.f6267d = iMax;
        V(iMax);
        this.f6265b = new Object[iMax];
        this.f6266c = new float[iMax];
    }

    public final void O() {
        if (this.f6267d > 8) {
            long j10 = this.f6268e;
            ULong.h(j10);
            if (Long.compareUnsigned(j10 * 32, ((long) this.f6267d) * 25) <= 0) {
                Q();
                return;
            }
        }
        k0(i3.x(this.f6267d));
    }

    public final void P() {
        this.f6268e = 0;
        long[] jArr = this.f6264a;
        if (jArr != i3.f6016e) {
            ArraysKt.U1(jArr, -9187201950435737472L, 0, 0, 6, null);
            long[] jArr2 = this.f6264a;
            int i10 = this.f6267d;
            int i11 = i10 >> 3;
            long j10 = 255 << ((i10 & 7) << 3);
            jArr2[i11] = (jArr2[i11] & (~j10)) | j10;
        }
        ArraysKt.M1(this.f6265b, null, 0, this.f6267d);
        U();
    }

    public final void Q() {
        long j10;
        long[] jArr = this.f6264a;
        int i10 = this.f6267d;
        Object[] objArr = this.f6265b;
        float[] fArr = this.f6266c;
        int i11 = (i10 + 7) >> 3;
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            long j11 = jArr[i13] & (-9187201950435737472L);
            jArr[i13] = (-72340172838076674L) & ((~j11) + (j11 >>> 7));
        }
        int iNe = ArraysKt.Ne(jArr);
        int i14 = iNe - 1;
        long j12 = 72057594037927935L;
        jArr[i14] = (jArr[i14] & 72057594037927935L) | (-72057594037927936L);
        jArr[iNe] = jArr[0];
        int i15 = 0;
        while (i15 != i10) {
            int i16 = i15 >> 3;
            int i17 = (i15 & 7) << 3;
            long j13 = (jArr[i16] >> i17) & 255;
            if (j13 != 128 && j13 == 254) {
                Object obj = objArr[i15];
                int iHashCode = (obj != null ? obj.hashCode() : i12) * (-862048943);
                int i18 = iHashCode ^ (iHashCode << 16);
                int i19 = i18 >>> 7;
                int iR = R(i19);
                int i20 = i19 & i10;
                int i21 = i12;
                if (((iR - i20) & i10) / 8 == ((i15 - i20) & i10) / 8) {
                    jArr[i16] = (((long) (i18 & 127)) << i17) | ((~(255 << i17)) & jArr[i16]);
                    jArr[ArraysKt.Ne(jArr)] = (jArr[i21] & j12) | Long.MIN_VALUE;
                    i15++;
                    i12 = i21;
                } else {
                    int i22 = iR >> 3;
                    long j14 = jArr[i22];
                    int i23 = (iR & 7) << 3;
                    if (((j14 >> i23) & 255) == 128) {
                        j10 = j12;
                        jArr[i22] = (((long) (i18 & 127)) << i23) | (j14 & (~(255 << i23)));
                        jArr[i16] = (jArr[i16] & (~(255 << i17))) | (128 << i17);
                        objArr[iR] = objArr[i15];
                        objArr[i15] = null;
                        fArr[iR] = fArr[i15];
                        fArr[i15] = 0.0f;
                    } else {
                        j10 = j12;
                        jArr[i22] = (((long) (i18 & 127)) << i23) | (j14 & (~(255 << i23)));
                        Object obj2 = objArr[iR];
                        objArr[iR] = objArr[i15];
                        objArr[i15] = obj2;
                        float f10 = fArr[iR];
                        fArr[iR] = fArr[i15];
                        fArr[i15] = f10;
                        i15--;
                    }
                    jArr[ArraysKt.Ne(jArr)] = (jArr[i21] & j10) | Long.MIN_VALUE;
                    i15++;
                    i12 = i21;
                    j12 = j10;
                }
            } else {
                i15++;
            }
        }
        U();
    }

    public final float T(K k10, @qd.l Function0<Float> defaultValue) {
        Intrinsics.p(defaultValue, "defaultValue");
        int i10 = i(k10);
        if (i10 >= 0) {
            return this.f6266c[i10];
        }
        float fFloatValue = defaultValue.invoke().floatValue();
        l0(k10, fFloatValue);
        return fFloatValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void X(@qd.l j3<K> keys) {
        Intrinsics.p(keys, "keys");
        Object[] objArr = keys.f6033b;
        long[] jArr = keys.f6032a;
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
                        g0(objArr[(i10 << 3) + i12]);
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

    public final void Y(@qd.l Iterable<? extends K> keys) {
        Intrinsics.p(keys, "keys");
        Iterator<? extends K> it = keys.iterator();
        while (it.hasNext()) {
            g0(it.next());
        }
    }

    public final void Z(K k10) {
        g0(k10);
    }

    public final void a0(@qd.l Sequence<? extends K> keys) {
        Intrinsics.p(keys, "keys");
        Iterator<? extends K> it = keys.iterator();
        while (it.hasNext()) {
            g0(it.next());
        }
    }

    public final void b0(@qd.l K[] keys) {
        Intrinsics.p(keys, "keys");
        for (K k10 : keys) {
            g0(k10);
        }
    }

    public final void c0(@qd.l v2<K> from) {
        Intrinsics.p(from, "from");
        f0(from);
    }

    public final float d0(K k10, float f10, float f11) {
        int iS = S(k10);
        if (iS < 0) {
            iS = ~iS;
        } else {
            f11 = this.f6266c[iS];
        }
        this.f6265b[iS] = k10;
        this.f6266c[iS] = f10;
        return f11;
    }

    public final void e0(K k10, float f10) {
        l0(k10, f10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f0(@qd.l v2<K> from) {
        Intrinsics.p(from, "from");
        Object[] objArr = from.f6265b;
        float[] fArr = from.f6266c;
        long[] jArr = from.f6264a;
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
                        l0(objArr[i13], fArr[i13]);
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

    public final void g0(K k10) {
        int i10 = i(k10);
        if (i10 >= 0) {
            j0(i10);
        }
    }

    public final boolean h0(K k10, float f10) {
        int i10 = i(k10);
        if (i10 < 0 || this.f6266c[i10] != f10) {
            return false;
        }
        j0(i10);
        return true;
    }

    public final void i0(@qd.l Function2<? super K, ? super Float, Boolean> predicate) {
        Intrinsics.p(predicate, "predicate");
        long[] jArr = this.f6264a;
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
                        if (predicate.invoke(this.f6265b[i13], Float.valueOf(this.f6266c[i13])).booleanValue()) {
                            j0(i13);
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

    @PublishedApi
    public final void j0(int i10) {
        this.f6268e--;
        long[] jArr = this.f6264a;
        int i11 = this.f6267d;
        int i12 = i10 >> 3;
        int i13 = (i10 & 7) << 3;
        long j10 = (jArr[i12] & (~(255 << i13))) | (254 << i13);
        jArr[i12] = j10;
        jArr[(((i10 - 7) & i11) + (i11 & 7)) >> 3] = j10;
        this.f6265b[i10] = null;
    }

    public final void k0(int i10) {
        int i11;
        long[] jArr = this.f6264a;
        Object[] objArr = this.f6265b;
        float[] fArr = this.f6266c;
        int i12 = this.f6267d;
        W(i10);
        long[] jArr2 = this.f6264a;
        Object[] objArr2 = this.f6265b;
        float[] fArr2 = this.f6266c;
        int i13 = this.f6267d;
        int i14 = 0;
        while (i14 < i12) {
            if (((jArr[i14 >> 3] >> ((i14 & 7) << 3)) & 255) < 128) {
                Object obj = objArr[i14];
                int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
                int i15 = iHashCode ^ (iHashCode << 16);
                int iR = R(i15 >>> 7);
                i11 = i14;
                long j10 = i15 & 127;
                int i16 = iR >> 3;
                int i17 = (iR & 7) << 3;
                long j11 = (j10 << i17) | (jArr2[i16] & (~(255 << i17)));
                jArr2[i16] = j11;
                jArr2[(((iR - 7) & i13) + (i13 & 7)) >> 3] = j11;
                objArr2[iR] = obj;
                fArr2[iR] = fArr[i11];
            } else {
                i11 = i14;
            }
            i14 = i11 + 1;
        }
    }

    public final void l0(K k10, float f10) {
        int iS = S(k10);
        if (iS < 0) {
            iS = ~iS;
        }
        this.f6265b[iS] = k10;
        this.f6266c[iS] = f10;
    }

    public final int m0() {
        int i10 = this.f6267d;
        int iY = i3.y(i3.A(this.f6268e));
        if (iY >= i10) {
            return 0;
        }
        k0(iY);
        return i10 - this.f6267d;
    }

    public /* synthetic */ l2(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 6 : i10);
    }

    public l2(int i10) {
        super(null);
        if (i10 >= 0) {
            W(i3.A(i10));
        } else {
            r.f.c("Capacity must be a positive value.");
            throw null;
        }
    }
}