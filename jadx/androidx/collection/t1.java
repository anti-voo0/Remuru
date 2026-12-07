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

/* JADX INFO: compiled from: FloatLongMap.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\u0005J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0016\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017J \u0010\u0019\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0014H\u0086\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0014¢\u0006\u0004\b\u001b\u0010\u001aJ%\u0010\u001d\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010 \u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u0001¢\u0006\u0004\b \u0010!J\u0018\u0010\"\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u0001H\u0086\n¢\u0006\u0004\b\"\u0010!J\u0015\u0010#\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b#\u0010$J\u001d\u0010&\u001a\u00020%2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0014¢\u0006\u0004\b&\u0010'J-\u0010*\u001a\u00020\u00062\u0018\u0010)\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020%0(H\u0086\bø\u0001\u0000¢\u0006\u0004\b*\u0010+J\u0018\u0010,\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0086\n¢\u0006\u0004\b,\u0010$J\u0018\u0010/\u001a\u00020\u00062\u0006\u0010.\u001a\u00020-H\u0086\n¢\u0006\u0004\b/\u00100J\u0018\u00102\u001a\u00020\u00062\u0006\u0010.\u001a\u000201H\u0086\n¢\u0006\u0004\b2\u00103J\u0018\u00105\u001a\u00020\u00062\u0006\u0010.\u001a\u000204H\u0086\n¢\u0006\u0004\b5\u00106J\u0017\u00108\u001a\u00020\u00062\u0006\u00107\u001a\u00020\u0002H\u0001¢\u0006\u0004\b8\u0010\u0005J\r\u00109\u001a\u00020\u0006¢\u0006\u0004\b9\u0010\u000bJ\r\u0010:\u001a\u00020\u0002¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u0006H\u0000¢\u0006\u0004\b<\u0010\u000bJ\u000f\u0010=\u001a\u00020\u0006H\u0000¢\u0006\u0004\b=\u0010\u000bJ\u0017\u0010?\u001a\u00020\u00062\u0006\u0010>\u001a\u00020\u0002H\u0000¢\u0006\u0004\b?\u0010\u0005R\u0016\u0010B\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010A\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006C"}, d2 = {"Landroidx/collection/t1;", "Landroidx/collection/y;", "", "initialCapacity", "<init>", "(I)V", "", "W", "capacity", "V", "U", "()V", "", "key", "S", "(F)I", "hash1", "R", "(I)I", "Lkotlin/Function0;", "", "defaultValue", "T", "(FLkotlin/jvm/functions/Function0;)J", "value", "k0", "(FJ)V", "d0", "default", "c0", "(FJJ)J", "from", "e0", "(Landroidx/collection/y;)V", "b0", "f0", "(F)V", "", "g0", "(FJ)Z", "Lkotlin/Function2;", "predicate", "h0", "(Lkotlin/jvm/functions/Function2;)V", "X", "", "keys", "a0", "([F)V", "Landroidx/collection/c0;", "Z", "(Landroidx/collection/c0;)V", "Landroidx/collection/w;", "Y", "(Landroidx/collection/w;)V", "index", "i0", "P", "l0", "()I", "O", "Q", "newCapacity", "j0", "f", "I", "growthLimit", "collection"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFloatLongMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatLongMap.kt\nandroidx/collection/MutableFloatLongMap\n+ 2 RuntimeHelpers.kt\nandroidx/collection/internal/RuntimeHelpersKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 5 FloatLongMap.kt\nandroidx/collection/FloatLongMap\n+ 6 FloatSet.kt\nandroidx/collection/FloatSet\n+ 7 FloatList.kt\nandroidx/collection/FloatList\n+ 8 FloatSet.kt\nandroidx/collection/FloatSetKt\n*L\n1#1,1036:1\n59#2,5:1037\n1#3:1042\n1254#4,6:1043\n1399#4:1059\n1270#4:1063\n1399#4:1080\n1270#4:1084\n1399#4:1105\n1270#4:1109\n1230#4:1126\n1254#4,6:1127\n1242#4:1133\n1241#4,4:1134\n1254#4,6:1138\n1175#4:1147\n1179#4:1148\n1372#4,3:1149\n1386#4,3:1152\n1312#4:1155\n1303#4:1156\n1297#4:1157\n1309#4:1158\n1393#4:1159\n1265#4:1160\n1220#4:1161\n1262#4:1162\n1220#4:1163\n1230#4:1164\n1254#4,6:1165\n1242#4:1171\n1241#4,4:1172\n1372#4,3:1176\n1399#4:1179\n1297#4:1180\n1144#4,14:1181\n1220#4:1195\n1175#4:1199\n1179#4:1200\n1254#4,6:1201\n1220#4:1207\n1179#4:1208\n1254#4,6:1209\n1254#4,6:1215\n1179#4:1221\n1254#4,6:1222\n1268#4:1228\n1220#4:1229\n1175#4:1233\n1179#4:1234\n1230#4:1235\n1254#4,6:1236\n1242#4:1242\n1241#4,4:1243\n389#5,4:1049\n361#5,6:1053\n371#5,3:1060\n374#5,9:1064\n393#5:1073\n361#5,6:1074\n371#5,3:1081\n374#5,9:1085\n257#6,4:1094\n227#6,7:1098\n238#6,3:1106\n241#6,9:1110\n261#6:1119\n237#7,6:1120\n882#8,3:1144\n882#8,3:1196\n882#8,3:1230\n*S KotlinDebug\n*F\n+ 1 FloatLongMap.kt\nandroidx/collection/MutableFloatLongMap\n*L\n641#1:1037,5\n669#1:1043,6\n741#1:1059\n741#1:1063\n772#1:1080\n772#1:1084\n793#1:1105\n793#1:1109\n807#1:1126\n807#1:1127,6\n807#1:1133\n807#1:1134,4\n815#1:1138,6\n828#1:1147\n829#1:1148\n836#1:1149,3\n837#1:1152,3\n838#1:1155\n839#1:1156\n839#1:1157\n843#1:1158\n846#1:1159\n855#1:1160\n855#1:1161\n861#1:1162\n861#1:1163\n862#1:1164\n862#1:1165,6\n862#1:1171\n862#1:1172,4\n877#1:1176,3\n878#1:1179\n880#1:1180\n926#1:1181,14\n932#1:1195\n947#1:1199\n958#1:1200\n959#1:1201,6\n969#1:1207\n972#1:1208\n973#1:1209,6\n974#1:1215,6\n984#1:1221\n985#1:1222,6\n1024#1:1228\n1024#1:1229\n1027#1:1233\n1029#1:1234\n1029#1:1235\n1029#1:1236,6\n1029#1:1242\n1029#1:1243,4\n741#1:1049,4\n741#1:1053,6\n741#1:1060,3\n741#1:1064,9\n741#1:1073\n772#1:1074,6\n772#1:1081,3\n772#1:1085,9\n793#1:1094,4\n793#1:1098,7\n793#1:1106,3\n793#1:1110,9\n793#1:1119\n798#1:1120,6\n827#1:1144,3\n946#1:1196,3\n1026#1:1230,3\n*E\n"})
public final class t1 extends y {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f6199f;

    public t1() {
        this(0, 1, null);
    }

    private final int R(int i10) {
        int i11 = this.f6289d;
        int i12 = i10 & i11;
        int i13 = 0;
        while (true) {
            long[] jArr = this.f6286a;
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

    private final int S(float f10) {
        int iHashCode = Float.hashCode(f10) * (-862048943);
        int i10 = iHashCode ^ (iHashCode << 16);
        int i11 = i10 >>> 7;
        int i12 = i10 & 127;
        int i13 = this.f6289d;
        int i14 = i11 & i13;
        int i15 = 0;
        while (true) {
            long[] jArr = this.f6286a;
            int i16 = i14 >> 3;
            int i17 = (i14 & 7) << 3;
            long j10 = ((jArr[i16 + 1] << (64 - i17)) & ((-i17) >> 63)) | (jArr[i16] >>> i17);
            long j11 = i12;
            int i18 = i15;
            long j12 = j10 ^ (j11 * 72340172838076673L);
            for (long j13 = (~j12) & (j12 - 72340172838076673L) & (-9187201950435737472L); j13 != 0; j13 &= j13 - 1) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j13) >> 3) + i14) & i13;
                if (this.f6287b[iNumberOfTrailingZeros] == f10) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((((~j10) << 6) & j10 & (-9187201950435737472L)) != 0) {
                int iR = R(i11);
                if (this.f6199f == 0 && ((this.f6286a[iR >> 3] >> ((iR & 7) << 3)) & 255) != 254) {
                    O();
                    iR = R(i11);
                }
                this.f6290e++;
                int i19 = this.f6199f;
                long[] jArr2 = this.f6286a;
                int i20 = iR >> 3;
                long j14 = jArr2[i20];
                int i21 = (iR & 7) << 3;
                this.f6199f = i19 - (((j14 >> i21) & 255) == 128 ? 1 : 0);
                int i22 = this.f6289d;
                long j15 = ((~(255 << i21)) & j14) | (j11 << i21);
                jArr2[i20] = j15;
                jArr2[(((iR - 7) & i22) + (i22 & 7)) >> 3] = j15;
                return ~iR;
            }
            i15 = i18 + 8;
            i14 = (i14 + i15) & i13;
        }
    }

    private final void U() {
        this.f6199f = i3.p(this.f6289d) - this.f6290e;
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
        this.f6286a = jArr;
        int i11 = i10 >> 3;
        long j10 = 255 << ((i10 & 7) << 3);
        jArr[i11] = (jArr[i11] & (~j10)) | j10;
        U();
    }

    private final void W(int i10) {
        int iMax = i10 > 0 ? Math.max(7, i3.y(i10)) : 0;
        this.f6289d = iMax;
        V(iMax);
        this.f6287b = new float[iMax];
        this.f6288c = new long[iMax];
    }

    public final void O() {
        if (this.f6289d > 8) {
            long j10 = this.f6290e;
            ULong.h(j10);
            if (Long.compareUnsigned(j10 * 32, ((long) this.f6289d) * 25) <= 0) {
                Q();
                return;
            }
        }
        j0(i3.x(this.f6289d));
    }

    public final void P() {
        this.f6290e = 0;
        long[] jArr = this.f6286a;
        if (jArr != i3.f6016e) {
            ArraysKt.U1(jArr, -9187201950435737472L, 0, 0, 6, null);
            long[] jArr2 = this.f6286a;
            int i10 = this.f6289d;
            int i11 = i10 >> 3;
            long j10 = 255 << ((i10 & 7) << 3);
            jArr2[i11] = (jArr2[i11] & (~j10)) | j10;
        }
        U();
    }

    public final void Q() {
        long j10;
        long[] jArr = this.f6286a;
        int i10 = this.f6289d;
        float[] fArr = this.f6287b;
        long[] jArr2 = this.f6288c;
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
                int iHashCode = Float.hashCode(fArr[i14]) * (-862048943);
                int i17 = iHashCode ^ (iHashCode << 16);
                int i18 = i17 >>> 7;
                int iR = R(i18);
                int i19 = i18 & i10;
                char c11 = c10;
                if (((iR - i19) & i10) / 8 == ((i14 - i19) & i10) / 8) {
                    jArr[i15] = (((long) (i17 & 127)) << i16) | ((~(255 << i16)) & jArr[i15]);
                    jArr[ArraysKt.Ne(jArr)] = (jArr[c11] & j12) | Long.MIN_VALUE;
                    i14++;
                    c10 = c11;
                } else {
                    int i20 = iR >> 3;
                    long j14 = jArr[i20];
                    int i21 = (iR & 7) << 3;
                    if (((j14 >> i21) & 255) == 128) {
                        j10 = j12;
                        jArr[i20] = (((long) (i17 & 127)) << i21) | (j14 & (~(255 << i21)));
                        jArr[i15] = (jArr[i15] & (~(255 << i16))) | (128 << i16);
                        fArr[iR] = fArr[i14];
                        fArr[i14] = 0.0f;
                        jArr2[iR] = jArr2[i14];
                        jArr2[i14] = 0;
                    } else {
                        j10 = j12;
                        jArr[i20] = (((long) (i17 & 127)) << i21) | (j14 & (~(255 << i21)));
                        float f10 = fArr[iR];
                        fArr[iR] = fArr[i14];
                        fArr[i14] = f10;
                        long j15 = jArr2[iR];
                        jArr2[iR] = jArr2[i14];
                        jArr2[i14] = j15;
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

    public final long T(float f10, @qd.l Function0<Long> defaultValue) {
        Intrinsics.p(defaultValue, "defaultValue");
        int i10 = i(f10);
        if (i10 >= 0) {
            return this.f6288c[i10];
        }
        long jLongValue = defaultValue.invoke().longValue();
        k0(f10, jLongValue);
        return jLongValue;
    }

    public final void X(float f10) {
        f0(f10);
    }

    public final void Y(@qd.l w keys) {
        Intrinsics.p(keys, "keys");
        float[] fArr = keys.f6269a;
        int i10 = keys.f6270b;
        for (int i11 = 0; i11 < i10; i11++) {
            f0(fArr[i11]);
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
                        f0(fArr[(i10 << 3) + i12]);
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
            f0(f10);
        }
    }

    public final void b0(@qd.l y from) {
        Intrinsics.p(from, "from");
        e0(from);
    }

    public final long c0(float f10, long j10, long j11) {
        int iS = S(f10);
        if (iS < 0) {
            iS = ~iS;
        } else {
            j11 = this.f6288c[iS];
        }
        this.f6287b[iS] = f10;
        this.f6288c[iS] = j10;
        return j11;
    }

    public final void d0(float f10, long j10) {
        k0(f10, j10);
    }

    public final void e0(@qd.l y from) {
        Intrinsics.p(from, "from");
        float[] fArr = from.f6287b;
        long[] jArr = from.f6288c;
        long[] jArr2 = from.f6286a;
        int length = jArr2.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr2[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        int i13 = (i10 << 3) + i12;
                        k0(fArr[i13], jArr[i13]);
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

    public final void f0(float f10) {
        int i10 = i(f10);
        if (i10 >= 0) {
            i0(i10);
        }
    }

    public final boolean g0(float f10, long j10) {
        int i10 = i(f10);
        if (i10 < 0 || this.f6288c[i10] != j10) {
            return false;
        }
        i0(i10);
        return true;
    }

    public final void h0(@qd.l Function2<? super Float, ? super Long, Boolean> predicate) {
        Intrinsics.p(predicate, "predicate");
        long[] jArr = this.f6286a;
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
                        if (predicate.invoke(Float.valueOf(this.f6287b[i13]), Long.valueOf(this.f6288c[i13])).booleanValue()) {
                            i0(i13);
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
    public final void i0(int i10) {
        this.f6290e--;
        long[] jArr = this.f6286a;
        int i11 = this.f6289d;
        int i12 = i10 >> 3;
        int i13 = (i10 & 7) << 3;
        long j10 = (jArr[i12] & (~(255 << i13))) | (254 << i13);
        jArr[i12] = j10;
        jArr[(((i10 - 7) & i11) + (i11 & 7)) >> 3] = j10;
    }

    public final void j0(int i10) {
        long[] jArr;
        t1 t1Var = this;
        long[] jArr2 = t1Var.f6286a;
        float[] fArr = t1Var.f6287b;
        long[] jArr3 = t1Var.f6288c;
        int i11 = t1Var.f6289d;
        W(i10);
        long[] jArr4 = t1Var.f6286a;
        float[] fArr2 = t1Var.f6287b;
        long[] jArr5 = t1Var.f6288c;
        int i12 = t1Var.f6289d;
        int i13 = 0;
        while (i13 < i11) {
            if (((jArr2[i13 >> 3] >> ((i13 & 7) << 3)) & 255) < 128) {
                float f10 = fArr[i13];
                int iHashCode = Float.hashCode(f10) * (-862048943);
                int i14 = iHashCode ^ (iHashCode << 16);
                int iR = t1Var.R(i14 >>> 7);
                long j10 = i14 & 127;
                int i15 = iR >> 3;
                int i16 = (iR & 7) << 3;
                jArr = jArr2;
                long j11 = (jArr4[i15] & (~(255 << i16))) | (j10 << i16);
                jArr4[i15] = j11;
                jArr4[(((iR - 7) & i12) + (i12 & 7)) >> 3] = j11;
                fArr2[iR] = f10;
                jArr5[iR] = jArr3[i13];
            } else {
                jArr = jArr2;
            }
            i13++;
            t1Var = this;
            jArr2 = jArr;
        }
    }

    public final void k0(float f10, long j10) {
        int iS = S(f10);
        if (iS < 0) {
            iS = ~iS;
        }
        this.f6287b[iS] = f10;
        this.f6288c[iS] = j10;
    }

    public final int l0() {
        int i10 = this.f6289d;
        int iY = i3.y(i3.A(this.f6290e));
        if (iY >= i10) {
            return 0;
        }
        j0(iY);
        return i10 - this.f6289d;
    }

    public t1(int i10) {
        super(null);
        if (i10 >= 0) {
            W(i3.A(i10));
        } else {
            r.f.c("Capacity must be a positive value.");
            throw null;
        }
    }

    public /* synthetic */ t1(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 6 : i10);
    }
}