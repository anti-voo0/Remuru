package androidx.collection;

import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.ULong;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FloatObjectMap.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\u0001\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0001\u0010\u0006J\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0015\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J \u0010\u0018\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001a\u001a\u0004\u0018\u00018\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00028\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001d\u001a\u00020\u00072\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001e\u0010\u001f\u001a\u00020\u00072\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086\n¢\u0006\u0004\b\u001f\u0010\u001eJ\u0017\u0010 \u001a\u0004\u0018\u00018\u00002\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b \u0010!J\u001d\u0010#\u001a\u00020\"2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00028\u0000¢\u0006\u0004\b#\u0010$J-\u0010'\u001a\u00020\u00072\u0018\u0010&\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\"0%H\u0086\bø\u0001\u0000¢\u0006\u0004\b'\u0010(J\u0018\u0010)\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0086\n¢\u0006\u0004\b)\u0010*J\u0018\u0010-\u001a\u00020\u00072\u0006\u0010,\u001a\u00020+H\u0086\n¢\u0006\u0004\b-\u0010.J\u0018\u00100\u001a\u00020\u00072\u0006\u0010,\u001a\u00020/H\u0086\n¢\u0006\u0004\b0\u00101J\u0018\u00103\u001a\u00020\u00072\u0006\u0010,\u001a\u000202H\u0086\n¢\u0006\u0004\b3\u00104J\u0019\u00106\u001a\u0004\u0018\u00018\u00002\u0006\u00105\u001a\u00020\u0003H\u0001¢\u0006\u0004\b6\u00107J\r\u00108\u001a\u00020\u0007¢\u0006\u0004\b8\u0010\u000bJ\r\u00109\u001a\u00020\u0003¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u0007H\u0000¢\u0006\u0004\b;\u0010\u000bJ\u000f\u0010<\u001a\u00020\u0007H\u0000¢\u0006\u0004\b<\u0010\u000bJ\u0017\u0010>\u001a\u00020\u00072\u0006\u0010=\u001a\u00020\u0003H\u0000¢\u0006\u0004\b>\u0010\u0006R\u0016\u0010A\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006B"}, d2 = {"Landroidx/collection/u1;", "V", "Landroidx/collection/a0;", "", "initialCapacity", "<init>", "(I)V", "", "W", "capacity", "U", "()V", "", "key", "R", "(F)I", "hash1", "S", "(I)I", "Lkotlin/Function0;", "defaultValue", "T", "(FLkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "value", "j0", "(FLjava/lang/Object;)V", "c0", "(FLjava/lang/Object;)Ljava/lang/Object;", "from", "d0", "(Landroidx/collection/a0;)V", "b0", "e0", "(F)Ljava/lang/Object;", "", "f0", "(FLjava/lang/Object;)Z", "Lkotlin/Function2;", "predicate", "g0", "(Lkotlin/jvm/functions/Function2;)V", "X", "(F)V", "", "keys", "a0", "([F)V", "Landroidx/collection/c0;", "Z", "(Landroidx/collection/c0;)V", "Landroidx/collection/w;", "Y", "(Landroidx/collection/w;)V", "index", "h0", "(I)Ljava/lang/Object;", "P", "k0", "()I", "O", "Q", "newCapacity", "i0", "f", "I", "growthLimit", "collection"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFloatObjectMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatObjectMap.kt\nandroidx/collection/MutableFloatObjectMap\n+ 2 RuntimeHelpers.kt\nandroidx/collection/internal/RuntimeHelpersKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 5 FloatObjectMap.kt\nandroidx/collection/FloatObjectMap\n+ 6 FloatSet.kt\nandroidx/collection/FloatSetKt\n+ 7 FloatSet.kt\nandroidx/collection/FloatSet\n+ 8 FloatList.kt\nandroidx/collection/FloatList\n*L\n1#1,1017:1\n757#1,2:1173\n757#1,2:1186\n59#2,5:1018\n1#3:1023\n1254#4,6:1024\n1399#4:1040\n1270#4:1044\n1179#4:1060\n1175#4:1063\n1372#4,3:1068\n1386#4,3:1072\n1312#4:1076\n1303#4:1078\n1297#4:1079\n1309#4:1084\n1393#4:1086\n1179#4:1100\n1175#4:1103\n1372#4,3:1108\n1386#4,3:1112\n1312#4:1116\n1303#4:1118\n1297#4:1119\n1309#4:1124\n1393#4:1126\n1399#4:1141\n1270#4:1145\n1399#4:1166\n1270#4:1170\n1230#4:1189\n1254#4,6:1190\n1242#4:1196\n1241#4,4:1197\n1254#4,6:1201\n1175#4:1210\n1179#4:1211\n1372#4,3:1212\n1386#4,3:1215\n1312#4:1218\n1303#4:1219\n1297#4:1220\n1309#4:1221\n1393#4:1222\n1265#4:1223\n1220#4:1224\n1262#4:1225\n1220#4:1226\n1230#4:1227\n1254#4,6:1228\n1242#4:1234\n1241#4,4:1235\n1372#4,3:1239\n1399#4:1242\n1297#4:1243\n1144#4,14:1244\n1220#4:1258\n1175#4:1262\n1179#4:1263\n1254#4,6:1264\n1220#4:1270\n1179#4:1271\n1254#4,6:1272\n1254#4,6:1278\n1179#4:1284\n1254#4,6:1285\n1268#4:1291\n1220#4:1292\n1175#4:1296\n1179#4:1297\n1230#4:1298\n1254#4,6:1299\n1242#4:1305\n1241#4,4:1306\n382#5,4:1030\n354#5,6:1034\n364#5,3:1041\n367#5,9:1045\n386#5:1054\n577#5:1055\n578#5:1059\n580#5,2:1061\n582#5,4:1064\n586#5:1071\n587#5:1075\n588#5:1077\n589#5,4:1080\n595#5:1085\n596#5,8:1087\n577#5:1095\n578#5:1099\n580#5,2:1101\n582#5,4:1104\n586#5:1111\n587#5:1115\n588#5:1117\n589#5,4:1120\n595#5:1125\n596#5,8:1127\n354#5,6:1135\n364#5,3:1142\n367#5,9:1146\n882#6,3:1056\n882#6,3:1096\n882#6,3:1207\n882#6,3:1259\n882#6,3:1293\n257#7,4:1155\n227#7,7:1159\n238#7,3:1167\n241#7,2:1171\n244#7,6:1175\n261#7:1181\n237#8,4:1182\n242#8:1188\n*S KotlinDebug\n*F\n+ 1 FloatObjectMap.kt\nandroidx/collection/MutableFloatObjectMap\n*L\n769#1:1173,2\n774#1:1186,2\n637#1:1018,5\n665#1:1024,6\n712#1:1040\n712#1:1044\n723#1:1060\n723#1:1063\n723#1:1068,3\n723#1:1072,3\n723#1:1076\n723#1:1078\n723#1:1079\n723#1:1084\n723#1:1086\n735#1:1100\n735#1:1103\n735#1:1108,3\n735#1:1112,3\n735#1:1116\n735#1:1118\n735#1:1119\n735#1:1124\n735#1:1126\n747#1:1141\n747#1:1145\n769#1:1166\n769#1:1170\n783#1:1189\n783#1:1190,6\n783#1:1196\n783#1:1197,4\n795#1:1201,6\n809#1:1210\n810#1:1211\n817#1:1212,3\n818#1:1215,3\n819#1:1218\n820#1:1219\n820#1:1220\n824#1:1221\n827#1:1222\n836#1:1223\n836#1:1224\n842#1:1225\n842#1:1226\n843#1:1227\n843#1:1228,6\n843#1:1234\n843#1:1235,4\n858#1:1239,3\n859#1:1242\n861#1:1243\n907#1:1244,14\n913#1:1258\n928#1:1262\n939#1:1263\n940#1:1264,6\n950#1:1270\n953#1:1271\n954#1:1272,6\n955#1:1278,6\n965#1:1284\n966#1:1285,6\n1005#1:1291\n1005#1:1292\n1008#1:1296\n1010#1:1297\n1010#1:1298\n1010#1:1299,6\n1010#1:1305\n1010#1:1306,4\n712#1:1030,4\n712#1:1034,6\n712#1:1041,3\n712#1:1045,9\n712#1:1054\n723#1:1055\n723#1:1059\n723#1:1061,2\n723#1:1064,4\n723#1:1071\n723#1:1075\n723#1:1077\n723#1:1080,4\n723#1:1085\n723#1:1087,8\n735#1:1095\n735#1:1099\n735#1:1101,2\n735#1:1104,4\n735#1:1111\n735#1:1115\n735#1:1117\n735#1:1120,4\n735#1:1125\n735#1:1127,8\n747#1:1135,6\n747#1:1142,3\n747#1:1146,9\n723#1:1056,3\n735#1:1096,3\n808#1:1207,3\n927#1:1259,3\n1007#1:1293,3\n769#1:1155,4\n769#1:1159,7\n769#1:1167,3\n769#1:1171,2\n769#1:1175,6\n769#1:1181\n774#1:1182,4\n774#1:1188\n*E\n"})
public final class u1<V> extends a0<V> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f6243f;

    public u1() {
        this(0, 1, null);
    }

    private final int R(float f10) {
        int iHashCode = Float.hashCode(f10) * i3.f6021j;
        int i10 = iHashCode ^ (iHashCode << 16);
        int i11 = i10 >>> 7;
        int i12 = i10 & 127;
        int i13 = this.f5900d;
        int i14 = i11 & i13;
        int i15 = 0;
        while (true) {
            long[] jArr = this.f5897a;
            int i16 = i14 >> 3;
            int i17 = (i14 & 7) << 3;
            long j10 = ((jArr[i16 + 1] << (64 - i17)) & ((-i17) >> 63)) | (jArr[i16] >>> i17);
            long j11 = i12;
            int i18 = i15;
            long j12 = j10 ^ (j11 * i3.f6022k);
            for (long j13 = (~j12) & (j12 - i3.f6022k) & (-9187201950435737472L); j13 != 0; j13 &= j13 - 1) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j13) >> 3) + i14) & i13;
                if (this.f5898b[iNumberOfTrailingZeros] == f10) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((((~j10) << 6) & j10 & (-9187201950435737472L)) != 0) {
                int iS = S(i11);
                if (this.f6243f == 0 && ((this.f5897a[iS >> 3] >> ((iS & 7) << 3)) & 255) != 254) {
                    O();
                    iS = S(i11);
                }
                this.f5901e++;
                int i19 = this.f6243f;
                long[] jArr2 = this.f5897a;
                int i20 = iS >> 3;
                long j14 = jArr2[i20];
                int i21 = (iS & 7) << 3;
                this.f6243f = i19 - (((j14 >> i21) & 255) == 128 ? 1 : 0);
                int i22 = this.f5900d;
                long j15 = ((~(255 << i21)) & j14) | (j11 << i21);
                jArr2[i20] = j15;
                jArr2[(((iS - 7) & i22) + (i22 & 7)) >> 3] = j15;
                return iS;
            }
            i15 = i18 + 8;
            i14 = (i14 + i15) & i13;
        }
    }

    private final int S(int i10) {
        int i11 = this.f5900d;
        int i12 = i10 & i11;
        int i13 = 0;
        while (true) {
            long[] jArr = this.f5897a;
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

    private final void U() {
        this.f6243f = i3.p(this.f5900d) - this.f5901e;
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
        this.f5897a = jArr;
        int i11 = i10 >> 3;
        long j10 = 255 << ((i10 & 7) << 3);
        jArr[i11] = (jArr[i11] & (~j10)) | j10;
        U();
    }

    private final void W(int i10) {
        int iMax = i10 > 0 ? Math.max(7, i3.y(i10)) : 0;
        this.f5900d = iMax;
        V(iMax);
        this.f5898b = new float[iMax];
        this.f5899c = new Object[iMax];
    }

    public final void O() {
        if (this.f5900d > 8) {
            long j10 = this.f5901e;
            ULong.h(j10);
            if (Long.compareUnsigned(j10 * 32, ((long) this.f5900d) * 25) <= 0) {
                Q();
                return;
            }
        }
        i0(i3.x(this.f5900d));
    }

    public final void P() {
        this.f5901e = 0;
        long[] jArr = this.f5897a;
        if (jArr != i3.f6016e) {
            ArraysKt.U1(jArr, -9187201950435737472L, 0, 0, 6, null);
            long[] jArr2 = this.f5897a;
            int i10 = this.f5900d;
            int i11 = i10 >> 3;
            long j10 = 255 << ((i10 & 7) << 3);
            jArr2[i11] = (jArr2[i11] & (~j10)) | j10;
        }
        ArraysKt.M1(this.f5899c, null, 0, this.f5900d);
        U();
    }

    public final void Q() {
        long j10;
        long[] jArr = this.f5897a;
        int i10 = this.f5900d;
        float[] fArr = this.f5898b;
        Object[] objArr = this.f5899c;
        int i11 = (i10 + 7) >> 3;
        char c10 = 0;
        for (int i12 = 0; i12 < i11; i12++) {
            long j11 = jArr[i12] & (-9187201950435737472L);
            jArr[i12] = (-72340172838076674L) & ((~j11) + (j11 >>> 7));
        }
        int iNe = ArraysKt.Ne(jArr);
        int i13 = iNe - 1;
        long j12 = 72057594037927935L;
        jArr[i13] = (jArr[i13] & 72057594037927935L) | (-72057594037927936L);
        jArr[iNe] = jArr[0];
        int i14 = 0;
        while (i14 != i10) {
            int i15 = i14 >> 3;
            int i16 = (i14 & 7) << 3;
            long j13 = (jArr[i15] >> i16) & 255;
            if (j13 != 128 && j13 == 254) {
                int iHashCode = Float.hashCode(fArr[i14]) * i3.f6021j;
                int i17 = iHashCode ^ (iHashCode << 16);
                int i18 = i17 >>> 7;
                int iS = S(i18);
                int i19 = i18 & i10;
                char c11 = c10;
                if (((iS - i19) & i10) / 8 == ((i14 - i19) & i10) / 8) {
                    jArr[i15] = (((long) (i17 & 127)) << i16) | ((~(255 << i16)) & jArr[i15]);
                    jArr[ArraysKt.Ne(jArr)] = (jArr[c11] & j12) | Long.MIN_VALUE;
                    i14++;
                    c10 = c11;
                } else {
                    int i20 = iS >> 3;
                    long j14 = jArr[i20];
                    int i21 = (iS & 7) << 3;
                    if (((j14 >> i21) & 255) == 128) {
                        j10 = j12;
                        jArr[i20] = (((long) (i17 & 127)) << i21) | (j14 & (~(255 << i21)));
                        jArr[i15] = (jArr[i15] & (~(255 << i16))) | (128 << i16);
                        fArr[iS] = fArr[i14];
                        fArr[i14] = 0.0f;
                        objArr[iS] = objArr[i14];
                        objArr[i14] = null;
                    } else {
                        j10 = j12;
                        jArr[i20] = (((long) (i17 & 127)) << i21) | (j14 & (~(255 << i21)));
                        float f10 = fArr[iS];
                        fArr[iS] = fArr[i14];
                        fArr[i14] = f10;
                        Object obj = objArr[iS];
                        objArr[iS] = objArr[i14];
                        objArr[i14] = obj;
                        i14--;
                    }
                    jArr[ArraysKt.Ne(jArr)] = (jArr[c11] & j10) | Long.MIN_VALUE;
                    i14++;
                    c10 = c11;
                    j12 = j10;
                }
            } else {
                i14++;
            }
        }
        U();
    }

    public final V T(float f10, @qd.l Function0<? extends V> defaultValue) {
        Intrinsics.p(defaultValue, "defaultValue");
        V v10 = (V) n(f10);
        if (v10 != null) {
            return v10;
        }
        V vInvoke = defaultValue.invoke();
        j0(f10, vInvoke);
        return vInvoke;
    }

    public final void X(float f10) {
        e0(f10);
    }

    public final void Y(@qd.l w keys) {
        Intrinsics.p(keys, "keys");
        float[] fArr = keys.f6269a;
        int i10 = keys.f6270b;
        for (int i11 = 0; i11 < i10; i11++) {
            e0(fArr[i11]);
        }
    }

    public final void Z(@qd.l c0 keys) {
        Intrinsics.p(keys, "keys");
        float[] fArr = keys.f5919b;
        long[] jArr = keys.f5918a;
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
                        e0(fArr[(i10 << 3) + i12]);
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

    public final void a0(@qd.l float[] keys) {
        Intrinsics.p(keys, "keys");
        for (float f10 : keys) {
            e0(f10);
        }
    }

    public final void b0(@qd.l a0<V> from) {
        Intrinsics.p(from, "from");
        d0(from);
    }

    @qd.m
    public final V c0(float f10, V v10) {
        int iR = R(f10);
        Object[] objArr = this.f5899c;
        V v11 = (V) objArr[iR];
        this.f5898b[iR] = f10;
        objArr[iR] = v10;
        return v11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d0(@qd.l a0<V> from) {
        Intrinsics.p(from, "from");
        float[] fArr = from.f5898b;
        Object[] objArr = from.f5899c;
        long[] jArr = from.f5897a;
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
                        j0(fArr[i13], objArr[i13]);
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

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0063, code lost:
    
        if (((r4 & ((~r4) << 6)) & (-9187201950435737472L)) == 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0065, code lost:
    
        r10 = -1;
     */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final V e0(float f10) {
        int iNumberOfTrailingZeros;
        int iHashCode = Float.hashCode(f10) * i3.f6021j;
        int i10 = iHashCode ^ (iHashCode << 16);
        int i11 = i10 & 127;
        int i12 = this.f5900d;
        int i13 = (i10 >>> 7) & i12;
        int i14 = 0;
        loop0: while (true) {
            long[] jArr = this.f5897a;
            int i15 = i13 >> 3;
            int i16 = (i13 & 7) << 3;
            long j10 = ((jArr[i15 + 1] << (64 - i16)) & ((-i16) >> 63)) | (jArr[i15] >>> i16);
            long j11 = (((long) i11) * i3.f6022k) ^ j10;
            long j12 = (~j11) & (j11 - i3.f6022k) & (-9187201950435737472L);
            while (true) {
                if (j12 == 0) {
                    break;
                }
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j12) >> 3) + i13) & i12;
                if (this.f5898b[iNumberOfTrailingZeros] == f10) {
                    break loop0;
                }
                j12 &= j12 - 1;
            }
            i14 += 8;
            i13 = (i13 + i14) & i12;
        }
        if (iNumberOfTrailingZeros >= 0) {
            return h0(iNumberOfTrailingZeros);
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0066, code lost:
    
        if (((r6 & ((~r6) << 6)) & (-9187201950435737472L)) == 0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0068, code lost:
    
        r10 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f0(float f10, V v10) {
        int iNumberOfTrailingZeros;
        int iHashCode = Float.hashCode(f10) * i3.f6021j;
        int i10 = iHashCode ^ (iHashCode << 16);
        int i11 = i10 & 127;
        int i12 = this.f5900d;
        int i13 = (i10 >>> 7) & i12;
        int i14 = 0;
        loop0: while (true) {
            long[] jArr = this.f5897a;
            int i15 = i13 >> 3;
            int i16 = (i13 & 7) << 3;
            long j10 = ((jArr[i15 + 1] << (64 - i16)) & ((-i16) >> 63)) | (jArr[i15] >>> i16);
            long j11 = (((long) i11) * i3.f6022k) ^ j10;
            long j12 = (~j11) & (j11 - i3.f6022k) & (-9187201950435737472L);
            while (true) {
                if (j12 == 0) {
                    break;
                }
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j12) >> 3) + i13) & i12;
                if (this.f5898b[iNumberOfTrailingZeros] == f10) {
                    break loop0;
                }
                j12 &= j12 - 1;
            }
            i14 += 8;
            i13 = (i13 + i14) & i12;
        }
        if (iNumberOfTrailingZeros < 0 || !Intrinsics.g(this.f5899c[iNumberOfTrailingZeros], v10)) {
            return false;
        }
        h0(iNumberOfTrailingZeros);
        return true;
    }

    public final void g0(@qd.l Function2<? super Float, ? super V, Boolean> predicate) {
        Intrinsics.p(predicate, "predicate");
        long[] jArr = this.f5897a;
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
                        if (predicate.invoke(Float.valueOf(this.f5898b[i13]), this.f5899c[i13]).booleanValue()) {
                            h0(i13);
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

    @qd.m
    @PublishedApi
    public final V h0(int i10) {
        this.f5901e--;
        long[] jArr = this.f5897a;
        int i11 = this.f5900d;
        int i12 = i10 >> 3;
        int i13 = (i10 & 7) << 3;
        long j10 = (jArr[i12] & (~(255 << i13))) | (254 << i13);
        jArr[i12] = j10;
        jArr[(((i10 - 7) & i11) + (i11 & 7)) >> 3] = j10;
        Object[] objArr = this.f5899c;
        V v10 = (V) objArr[i10];
        objArr[i10] = null;
        return v10;
    }

    public final void i0(int i10) {
        long[] jArr;
        u1<V> u1Var = this;
        long[] jArr2 = u1Var.f5897a;
        float[] fArr = u1Var.f5898b;
        Object[] objArr = u1Var.f5899c;
        int i11 = u1Var.f5900d;
        W(i10);
        long[] jArr3 = u1Var.f5897a;
        float[] fArr2 = u1Var.f5898b;
        Object[] objArr2 = u1Var.f5899c;
        int i12 = u1Var.f5900d;
        int i13 = 0;
        while (i13 < i11) {
            if (((jArr2[i13 >> 3] >> ((i13 & 7) << 3)) & 255) < 128) {
                float f10 = fArr[i13];
                int iHashCode = Float.hashCode(f10) * i3.f6021j;
                int i14 = iHashCode ^ (iHashCode << 16);
                int iS = u1Var.S(i14 >>> 7);
                long j10 = i14 & 127;
                int i15 = iS >> 3;
                int i16 = (iS & 7) << 3;
                jArr = jArr2;
                long j11 = (jArr3[i15] & (~(255 << i16))) | (j10 << i16);
                jArr3[i15] = j11;
                jArr3[(((iS - 7) & i12) + (i12 & 7)) >> 3] = j11;
                fArr2[iS] = f10;
                objArr2[iS] = objArr[i13];
            } else {
                jArr = jArr2;
            }
            i13++;
            u1Var = this;
            jArr2 = jArr;
        }
    }

    public final void j0(float f10, V v10) {
        int iR = R(f10);
        this.f5898b[iR] = f10;
        this.f5899c[iR] = v10;
    }

    public final int k0() {
        int i10 = this.f5900d;
        int iY = i3.y(i3.A(this.f5901e));
        if (iY >= i10) {
            return 0;
        }
        i0(iY);
        return i10 - this.f5900d;
    }

    public /* synthetic */ u1(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 6 : i10);
    }

    public u1(int i10) {
        super(null);
        if (i10 >= 0) {
            W(i3.A(i10));
        } else {
            r.f.c("Capacity must be a positive value.");
            throw null;
        }
    }
}