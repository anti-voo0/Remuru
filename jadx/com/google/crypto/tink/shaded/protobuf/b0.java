package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.h2;
import com.google.crypto.tink.shaded.protobuf.w4;
import com.google.crypto.tink.shaded.protobuf.y4;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: CodedOutputStreamWriter.java */
/* JADX INFO: loaded from: classes5.dex */
@y
final class b0 implements y4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CodedOutputStream f86767a;

    /* JADX INFO: compiled from: CodedOutputStreamWriter.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f86768a;

        static {
            int[] iArr = new int[w4.b.values().length];
            f86768a = iArr;
            try {
                iArr[w4.b.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f86768a[w4.b.FIXED32.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f86768a[w4.b.INT32.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f86768a[w4.b.SFIXED32.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f86768a[w4.b.SINT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f86768a[w4.b.UINT32.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f86768a[w4.b.FIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f86768a[w4.b.INT64.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f86768a[w4.b.SFIXED64.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f86768a[w4.b.SINT64.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f86768a[w4.b.UINT64.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f86768a[w4.b.STRING.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    private b0(CodedOutputStream output) {
        r1.e(output, "output");
        this.f86767a = output;
        output.f86699a = this;
    }

    private void B0(int fieldNumber, f2 value, boolean packed) throws IOException {
        int i10 = 0;
        if (!packed) {
            while (i10 < value.size()) {
                this.f86767a.f(fieldNumber, value.getLong(i10));
                i10++;
            }
            return;
        }
        this.f86767a.g2(fieldNumber, 2);
        int iB1 = 0;
        for (int i11 = 0; i11 < value.size(); i11++) {
            iB1 += CodedOutputStream.b1(value.getLong(i11));
        }
        this.f86767a.h2(iB1);
        while (i10 < value.size()) {
            this.f86767a.i2(value.getLong(i10));
            i10++;
        }
    }

    private void C0(int fieldNumber, List<Long> value, boolean packed) throws IOException {
        int i10 = 0;
        if (!packed) {
            while (i10 < value.size()) {
                this.f86767a.f(fieldNumber, value.get(i10).longValue());
                i10++;
            }
            return;
        }
        this.f86767a.g2(fieldNumber, 2);
        int iB1 = 0;
        for (int i11 = 0; i11 < value.size(); i11++) {
            iB1 += CodedOutputStream.b1(value.get(i11).longValue());
        }
        this.f86767a.h2(iB1);
        while (i10 < value.size()) {
            this.f86767a.i2(value.get(i10).longValue());
            i10++;
        }
    }

    public static b0 T(CodedOutputStream output) {
        b0 b0Var = output.f86699a;
        return b0Var != null ? b0Var : new b0(output);
    }

    private void V(int i10, q qVar, boolean z10) throws IOException {
        int i11 = 0;
        if (!z10) {
            while (i11 < qVar.size()) {
                this.f86767a.p(i10, qVar.getBoolean(i11));
                i11++;
            }
            return;
        }
        this.f86767a.g2(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < qVar.size(); i13++) {
            qVar.getBoolean(i13);
            i12++;
        }
        this.f86767a.h2(i12);
        while (i11 < qVar.size()) {
            this.f86767a.T(qVar.getBoolean(i11) ? (byte) 1 : (byte) 0);
            i11++;
        }
    }

    private void W(int i10, List<Boolean> list, boolean z10) throws IOException {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f86767a.p(i10, list.get(i11).booleanValue());
                i11++;
            }
            return;
        }
        this.f86767a.g2(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            list.get(i13).getClass();
            i12++;
        }
        this.f86767a.h2(i12);
        while (i11 < list.size()) {
            this.f86767a.T(list.get(i11).booleanValue() ? (byte) 1 : (byte) 0);
            i11++;
        }
    }

    private <V> void X(int fieldNumber, boolean key, V value, h2.b<Boolean, V> metadata) throws IOException {
        this.f86767a.g2(fieldNumber, 2);
        this.f86767a.h2(h2.b(metadata, Boolean.valueOf(key), value));
        h2.l(this.f86767a, metadata, Boolean.valueOf(key), value);
    }

    private <V> void Y(int fieldNumber, h2.b<Integer, V> metadata, Map<Integer, V> map) throws IOException {
        int size = map.size();
        int[] iArr = new int[size];
        Iterator<Integer> it = map.keySet().iterator();
        int i10 = 0;
        while (it.hasNext()) {
            iArr[i10] = it.next().intValue();
            i10++;
        }
        Arrays.sort(iArr);
        for (int i11 = 0; i11 < size; i11++) {
            int i12 = iArr[i11];
            V v10 = map.get(Integer.valueOf(i12));
            this.f86767a.g2(fieldNumber, 2);
            this.f86767a.h2(h2.b(metadata, Integer.valueOf(i12), v10));
            h2.l(this.f86767a, metadata, Integer.valueOf(i12), v10);
        }
    }

    private <V> void Z(int fieldNumber, h2.b<Long, V> metadata, Map<Long, V> map) throws IOException {
        int size = map.size();
        long[] jArr = new long[size];
        Iterator<Long> it = map.keySet().iterator();
        int i10 = 0;
        while (it.hasNext()) {
            jArr[i10] = it.next().longValue();
            i10++;
        }
        Arrays.sort(jArr);
        for (int i11 = 0; i11 < size; i11++) {
            long j10 = jArr[i11];
            V v10 = map.get(Long.valueOf(j10));
            this.f86767a.g2(fieldNumber, 2);
            this.f86767a.h2(h2.b(metadata, Long.valueOf(j10), v10));
            h2.l(this.f86767a, metadata, Long.valueOf(j10), v10);
        }
    }

    private <K, V> void a0(int fieldNumber, h2.b<K, V> metadata, Map<K, V> map) throws IOException {
        switch (a.f86768a[metadata.f86846a.ordinal()]) {
            case 1:
                V v10 = map.get(Boolean.FALSE);
                if (v10 != null) {
                    X(fieldNumber, false, v10, metadata);
                }
                V v11 = map.get(Boolean.TRUE);
                if (v11 != null) {
                    X(fieldNumber, true, v11, metadata);
                    return;
                }
                return;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                Y(fieldNumber, metadata, map);
                return;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                Z(fieldNumber, metadata, map);
                return;
            case 12:
                b0(fieldNumber, metadata, map);
                return;
            default:
                throw new IllegalArgumentException("does not support key type: " + metadata.f86846a);
        }
    }

    private <V> void b0(int fieldNumber, h2.b<String, V> metadata, Map<String, V> map) throws IOException {
        int size = map.size();
        String[] strArr = new String[size];
        Iterator<String> it = map.keySet().iterator();
        int i10 = 0;
        while (it.hasNext()) {
            strArr[i10] = it.next();
            i10++;
        }
        Arrays.sort(strArr);
        for (int i11 = 0; i11 < size; i11++) {
            String str = strArr[i11];
            V v10 = map.get(str);
            this.f86767a.g2(fieldNumber, 2);
            this.f86767a.h2(h2.b(metadata, str, v10));
            h2.l(this.f86767a, metadata, str, v10);
        }
    }

    private void c0(int fieldNumber, e0 value, boolean packed) throws IOException {
        int i10 = 0;
        if (!packed) {
            while (i10 < value.size()) {
                this.f86767a.B(fieldNumber, value.getDouble(i10));
                i10++;
            }
            return;
        }
        this.f86767a.g2(fieldNumber, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < value.size(); i12++) {
            value.getDouble(i12);
            i11 += 8;
        }
        this.f86767a.h2(i11);
        while (i10 < value.size()) {
            this.f86767a.A1(value.getDouble(i10));
            i10++;
        }
    }

    private void d0(int fieldNumber, List<Double> value, boolean packed) throws IOException {
        int i10 = 0;
        if (!packed) {
            while (i10 < value.size()) {
                this.f86767a.B(fieldNumber, value.get(i10).doubleValue());
                i10++;
            }
            return;
        }
        this.f86767a.g2(fieldNumber, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < value.size(); i12++) {
            value.get(i12).getClass();
            i11 += 8;
        }
        this.f86767a.h2(i11);
        while (i10 < value.size()) {
            this.f86767a.A1(value.get(i10).doubleValue());
            i10++;
        }
    }

    private void e0(int fieldNumber, q1 value, boolean packed) throws IOException {
        int i10 = 0;
        if (!packed) {
            while (i10 < value.size()) {
                this.f86767a.h(fieldNumber, value.getInt(i10));
                i10++;
            }
            return;
        }
        this.f86767a.g2(fieldNumber, 2);
        int iB1 = 0;
        for (int i11 = 0; i11 < value.size(); i11++) {
            iB1 += CodedOutputStream.b1(value.getInt(i11));
        }
        this.f86767a.h2(iB1);
        while (i10 < value.size()) {
            this.f86767a.J1(value.getInt(i10));
            i10++;
        }
    }

    private void f0(int fieldNumber, List<Integer> value, boolean packed) throws IOException {
        int i10 = 0;
        if (!packed) {
            while (i10 < value.size()) {
                this.f86767a.h(fieldNumber, value.get(i10).intValue());
                i10++;
            }
            return;
        }
        this.f86767a.g2(fieldNumber, 2);
        int iB1 = 0;
        for (int i11 = 0; i11 < value.size(); i11++) {
            iB1 += CodedOutputStream.b1(value.get(i11).intValue());
        }
        this.f86767a.h2(iB1);
        while (i10 < value.size()) {
            this.f86767a.J1(value.get(i10).intValue());
            i10++;
        }
    }

    private void g0(int fieldNumber, q1 value, boolean packed) throws IOException {
        int i10 = 0;
        if (!packed) {
            while (i10 < value.size()) {
                this.f86767a.c(fieldNumber, value.getInt(i10));
                i10++;
            }
            return;
        }
        this.f86767a.g2(fieldNumber, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < value.size(); i12++) {
            value.getInt(i12);
            i11 += 4;
        }
        this.f86767a.h2(i11);
        while (i10 < value.size()) {
            this.f86767a.C1(value.getInt(i10));
            i10++;
        }
    }

    private void h0(int fieldNumber, List<Integer> value, boolean packed) throws IOException {
        int i10 = 0;
        if (!packed) {
            while (i10 < value.size()) {
                this.f86767a.c(fieldNumber, value.get(i10).intValue());
                i10++;
            }
            return;
        }
        this.f86767a.g2(fieldNumber, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < value.size(); i12++) {
            value.get(i12).getClass();
            i11 += 4;
        }
        this.f86767a.h2(i11);
        while (i10 < value.size()) {
            this.f86767a.C1(value.get(i10).intValue());
            i10++;
        }
    }

    private void i0(int fieldNumber, f2 value, boolean packed) throws IOException {
        int i10 = 0;
        if (!packed) {
            while (i10 < value.size()) {
                this.f86767a.n(fieldNumber, value.getLong(i10));
                i10++;
            }
            return;
        }
        this.f86767a.g2(fieldNumber, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < value.size(); i12++) {
            value.getLong(i12);
            i11 += 8;
        }
        this.f86767a.h2(i11);
        while (i10 < value.size()) {
            this.f86767a.D1(value.getLong(i10));
            i10++;
        }
    }

    private void j0(int fieldNumber, List<Long> value, boolean packed) throws IOException {
        int i10 = 0;
        if (!packed) {
            while (i10 < value.size()) {
                this.f86767a.n(fieldNumber, value.get(i10).longValue());
                i10++;
            }
            return;
        }
        this.f86767a.g2(fieldNumber, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < value.size(); i12++) {
            value.get(i12).getClass();
            i11 += 8;
        }
        this.f86767a.h2(i11);
        while (i10 < value.size()) {
            this.f86767a.D1(value.get(i10).longValue());
            i10++;
        }
    }

    private void k0(int fieldNumber, g1 value, boolean packed) throws IOException {
        int i10 = 0;
        if (!packed) {
            while (i10 < value.size()) {
                this.f86767a.J(fieldNumber, value.getFloat(i10));
                i10++;
            }
            return;
        }
        this.f86767a.g2(fieldNumber, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < value.size(); i12++) {
            value.getFloat(i12);
            i11 += 4;
        }
        this.f86767a.h2(i11);
        while (i10 < value.size()) {
            this.f86767a.E1(value.getFloat(i10));
            i10++;
        }
    }

    private void l0(int fieldNumber, List<Float> value, boolean packed) throws IOException {
        int i10 = 0;
        if (!packed) {
            while (i10 < value.size()) {
                this.f86767a.J(fieldNumber, value.get(i10).floatValue());
                i10++;
            }
            return;
        }
        this.f86767a.g2(fieldNumber, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < value.size(); i12++) {
            value.get(i12).getClass();
            i11 += 4;
        }
        this.f86767a.h2(i11);
        while (i10 < value.size()) {
            this.f86767a.E1(value.get(i10).floatValue());
            i10++;
        }
    }

    private void m0(int fieldNumber, q1 value, boolean packed) throws IOException {
        int i10 = 0;
        if (!packed) {
            while (i10 < value.size()) {
                this.f86767a.h(fieldNumber, value.getInt(i10));
                i10++;
            }
            return;
        }
        this.f86767a.g2(fieldNumber, 2);
        int iB1 = 0;
        for (int i11 = 0; i11 < value.size(); i11++) {
            iB1 += CodedOutputStream.b1(value.getInt(i11));
        }
        this.f86767a.h2(iB1);
        while (i10 < value.size()) {
            this.f86767a.J1(value.getInt(i10));
            i10++;
        }
    }

    private void n0(int fieldNumber, List<Integer> value, boolean packed) throws IOException {
        int i10 = 0;
        if (!packed) {
            while (i10 < value.size()) {
                this.f86767a.h(fieldNumber, value.get(i10).intValue());
                i10++;
            }
            return;
        }
        this.f86767a.g2(fieldNumber, 2);
        int iB1 = 0;
        for (int i11 = 0; i11 < value.size(); i11++) {
            iB1 += CodedOutputStream.b1(value.get(i11).intValue());
        }
        this.f86767a.h2(iB1);
        while (i10 < value.size()) {
            this.f86767a.J1(value.get(i10).intValue());
            i10++;
        }
    }

    private void o0(int fieldNumber, f2 value, boolean packed) throws IOException {
        int i10 = 0;
        if (!packed) {
            while (i10 < value.size()) {
                this.f86767a.f(fieldNumber, value.getLong(i10));
                i10++;
            }
            return;
        }
        this.f86767a.g2(fieldNumber, 2);
        int iB1 = 0;
        for (int i11 = 0; i11 < value.size(); i11++) {
            iB1 += CodedOutputStream.b1(value.getLong(i11));
        }
        this.f86767a.h2(iB1);
        while (i10 < value.size()) {
            this.f86767a.i2(value.getLong(i10));
            i10++;
        }
    }

    private void p0(int fieldNumber, List<Long> value, boolean packed) throws IOException {
        int i10 = 0;
        if (!packed) {
            while (i10 < value.size()) {
                this.f86767a.f(fieldNumber, value.get(i10).longValue());
                i10++;
            }
            return;
        }
        this.f86767a.g2(fieldNumber, 2);
        int iB1 = 0;
        for (int i11 = 0; i11 < value.size(); i11++) {
            iB1 += CodedOutputStream.b1(value.get(i11).longValue());
        }
        this.f86767a.h2(iB1);
        while (i10 < value.size()) {
            this.f86767a.i2(value.get(i10).longValue());
            i10++;
        }
    }

    private void q0(int fieldNumber, Object value) throws IOException {
        if (value instanceof String) {
            this.f86767a.e(fieldNumber, (String) value);
        } else {
            this.f86767a.S(fieldNumber, (u) value);
        }
    }

    private void r0(int fieldNumber, q1 value, boolean packed) throws IOException {
        int i10 = 0;
        if (!packed) {
            while (i10 < value.size()) {
                this.f86767a.c(fieldNumber, value.getInt(i10));
                i10++;
            }
            return;
        }
        this.f86767a.g2(fieldNumber, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < value.size(); i12++) {
            value.getInt(i12);
            i11 += 4;
        }
        this.f86767a.h2(i11);
        while (i10 < value.size()) {
            this.f86767a.C1(value.getInt(i10));
            i10++;
        }
    }

    private void s0(int fieldNumber, List<Integer> value, boolean packed) throws IOException {
        int i10 = 0;
        if (!packed) {
            while (i10 < value.size()) {
                this.f86767a.c(fieldNumber, value.get(i10).intValue());
                i10++;
            }
            return;
        }
        this.f86767a.g2(fieldNumber, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < value.size(); i12++) {
            value.get(i12).getClass();
            i11 += 4;
        }
        this.f86767a.h2(i11);
        while (i10 < value.size()) {
            this.f86767a.C1(value.get(i10).intValue());
            i10++;
        }
    }

    private void t0(int fieldNumber, f2 value, boolean packed) throws IOException {
        int i10 = 0;
        if (!packed) {
            while (i10 < value.size()) {
                this.f86767a.n(fieldNumber, value.getLong(i10));
                i10++;
            }
            return;
        }
        this.f86767a.g2(fieldNumber, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < value.size(); i12++) {
            value.getLong(i12);
            i11 += 8;
        }
        this.f86767a.h2(i11);
        while (i10 < value.size()) {
            this.f86767a.D1(value.getLong(i10));
            i10++;
        }
    }

    private void u0(int fieldNumber, List<Long> value, boolean packed) throws IOException {
        int i10 = 0;
        if (!packed) {
            while (i10 < value.size()) {
                this.f86767a.n(fieldNumber, value.get(i10).longValue());
                i10++;
            }
            return;
        }
        this.f86767a.g2(fieldNumber, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < value.size(); i12++) {
            value.get(i12).getClass();
            i11 += 8;
        }
        this.f86767a.h2(i11);
        while (i10 < value.size()) {
            this.f86767a.D1(value.get(i10).longValue());
            i10++;
        }
    }

    private void v0(int fieldNumber, q1 value, boolean packed) throws IOException {
        int i10 = 0;
        if (!packed) {
            while (i10 < value.size()) {
                this.f86767a.M(fieldNumber, value.getInt(i10));
                i10++;
            }
            return;
        }
        this.f86767a.g2(fieldNumber, 2);
        int iS0 = 0;
        for (int i11 = 0; i11 < value.size(); i11++) {
            iS0 += CodedOutputStream.S0(value.getInt(i11));
        }
        this.f86767a.h2(iS0);
        while (i10 < value.size()) {
            this.f86767a.d2(value.getInt(i10));
            i10++;
        }
    }

    private void x0(int fieldNumber, f2 value, boolean packed) throws IOException {
        int i10 = 0;
        if (!packed) {
            while (i10 < value.size()) {
                this.f86767a.k(fieldNumber, value.getLong(i10));
                i10++;
            }
            return;
        }
        this.f86767a.g2(fieldNumber, 2);
        int iU0 = 0;
        for (int i11 = 0; i11 < value.size(); i11++) {
            iU0 += CodedOutputStream.U0(value.getLong(i11));
        }
        this.f86767a.h2(iU0);
        while (i10 < value.size()) {
            this.f86767a.e2(value.getLong(i10));
            i10++;
        }
    }

    private void y0(int fieldNumber, List<Long> value, boolean packed) throws IOException {
        int i10 = 0;
        if (!packed) {
            while (i10 < value.size()) {
                this.f86767a.k(fieldNumber, value.get(i10).longValue());
                i10++;
            }
            return;
        }
        this.f86767a.g2(fieldNumber, 2);
        int iU0 = 0;
        for (int i11 = 0; i11 < value.size(); i11++) {
            iU0 += CodedOutputStream.U0(value.get(i11).longValue());
        }
        this.f86767a.h2(iU0);
        while (i10 < value.size()) {
            this.f86767a.e2(value.get(i10).longValue());
            i10++;
        }
    }

    private void z0(int fieldNumber, q1 value, boolean packed) throws IOException {
        int i10 = 0;
        if (!packed) {
            while (i10 < value.size()) {
                this.f86767a.l(fieldNumber, value.getInt(i10));
                i10++;
            }
            return;
        }
        this.f86767a.g2(fieldNumber, 2);
        int iZ0 = 0;
        for (int i11 = 0; i11 < value.size(); i11++) {
            iZ0 += CodedOutputStream.Z0(value.getInt(i11));
        }
        this.f86767a.h2(iZ0);
        while (i10 < value.size()) {
            this.f86767a.h2(value.getInt(i10));
            i10++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public void A(int fieldNumber, List<Integer> value, boolean packed) throws IOException {
        if (value instanceof q1) {
            e0(fieldNumber, (q1) value, packed);
        } else {
            f0(fieldNumber, value, packed);
        }
    }

    public void A0(int fieldNumber, List<Integer> value, boolean packed) throws IOException {
        int i10 = 0;
        if (!packed) {
            while (i10 < value.size()) {
                this.f86767a.l(fieldNumber, value.get(i10).intValue());
                i10++;
            }
            return;
        }
        this.f86767a.g2(fieldNumber, 2);
        int iZ0 = 0;
        for (int i11 = 0; i11 < value.size(); i11++) {
            iZ0 += CodedOutputStream.Z0(value.get(i11).intValue());
        }
        this.f86767a.h2(iZ0);
        while (i10 < value.size()) {
            this.f86767a.h2(value.get(i10).intValue());
            i10++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public void B(int fieldNumber, double value) throws IOException {
        this.f86767a.B(fieldNumber, value);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public void C(int fieldNumber, List<Long> value, boolean packed) throws IOException {
        if (value instanceof f2) {
            t0(fieldNumber, (f2) value, packed);
        } else {
            u0(fieldNumber, value, packed);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public y4.a D() {
        return y4.a.ASCENDING;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public void E(int fieldNumber, Object value) throws IOException {
        this.f86767a.L1(fieldNumber, (o2) value);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public void F(int fieldNumber, long value) throws IOException {
        this.f86767a.f(fieldNumber, value);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public void G(int fieldNumber, List<Integer> value, boolean packed) throws IOException {
        if (value instanceof q1) {
            r0(fieldNumber, (q1) value, packed);
        } else {
            s0(fieldNumber, value, packed);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public void H(int fieldNumber, List<Boolean> value, boolean packed) throws IOException {
        if (value instanceof q) {
            V(fieldNumber, (q) value, packed);
        } else {
            W(fieldNumber, value, packed);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    @Deprecated
    public void I(int fieldNumber, Object value) throws IOException {
        this.f86767a.F1(fieldNumber, (o2) value);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public void J(int fieldNumber, float value) throws IOException {
        this.f86767a.J(fieldNumber, value);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public void K(int fieldNumber, int value) throws IOException {
        this.f86767a.h(fieldNumber, value);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public void L(int fieldNumber, List<Long> value, boolean packed) throws IOException {
        if (value instanceof f2) {
            o0(fieldNumber, (f2) value, packed);
        } else {
            p0(fieldNumber, value, packed);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public void M(int fieldNumber, int value) throws IOException {
        this.f86767a.M(fieldNumber, value);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public <K, V> void N(int fieldNumber, h2.b<K, V> metadata, Map<K, V> map) throws IOException {
        if (this.f86767a.h1()) {
            a0(fieldNumber, metadata, map);
            return;
        }
        for (Map.Entry<K, V> entry : map.entrySet()) {
            this.f86767a.g2(fieldNumber, 2);
            this.f86767a.h2(h2.b(metadata, entry.getKey(), entry.getValue()));
            h2.l(this.f86767a, metadata, entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public void O(int fieldNumber, Object value, o3 schema) throws IOException {
        this.f86767a.G1(fieldNumber, (o2) value, schema);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public void P(int fieldNumber, List<?> value, o3 schema) throws IOException {
        for (int i10 = 0; i10 < value.size(); i10++) {
            Q(fieldNumber, value.get(i10), schema);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public void Q(int fieldNumber, Object value, o3 schema) throws IOException {
        this.f86767a.M1(fieldNumber, (o2) value, schema);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public void R(int fieldNumber, List<?> value, o3 schema) throws IOException {
        for (int i10 = 0; i10 < value.size(); i10++) {
            O(fieldNumber, value.get(i10), schema);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public void S(int fieldNumber, u value) throws IOException {
        this.f86767a.S(fieldNumber, value);
    }

    public int U() {
        return this.f86767a.f1();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public void a(int fieldNumber, List<Float> value, boolean packed) throws IOException {
        if (value instanceof g1) {
            k0(fieldNumber, (g1) value, packed);
        } else {
            l0(fieldNumber, value, packed);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public final void b(int fieldNumber, Object value) throws IOException {
        if (value instanceof u) {
            this.f86767a.Y1(fieldNumber, (u) value);
        } else {
            this.f86767a.P1(fieldNumber, (o2) value);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public void c(int fieldNumber, int value) throws IOException {
        this.f86767a.c(fieldNumber, value);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    @Deprecated
    public void d(int fieldNumber, List<?> value) throws IOException {
        for (int i10 = 0; i10 < value.size(); i10++) {
            I(fieldNumber, value.get(i10));
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public void e(int fieldNumber, String value) throws IOException {
        this.f86767a.e(fieldNumber, value);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public void f(int fieldNumber, long value) throws IOException {
        this.f86767a.f(fieldNumber, value);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public void g(int fieldNumber, List<Integer> value, boolean packed) throws IOException {
        if (value instanceof q1) {
            m0(fieldNumber, (q1) value, packed);
        } else {
            n0(fieldNumber, value, packed);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public void h(int fieldNumber, int value) throws IOException {
        this.f86767a.h(fieldNumber, value);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public void i(int fieldNumber, List<Integer> value, boolean packed) throws IOException {
        if (value instanceof q1) {
            g0(fieldNumber, (q1) value, packed);
        } else {
            h0(fieldNumber, value, packed);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public void j(int fieldNumber, List<Integer> value, boolean packed) throws IOException {
        if (value instanceof q1) {
            z0(fieldNumber, (q1) value, packed);
        } else {
            A0(fieldNumber, value, packed);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public void k(int fieldNumber, long value) throws IOException {
        this.f86767a.k(fieldNumber, value);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public void l(int fieldNumber, int value) throws IOException {
        this.f86767a.l(fieldNumber, value);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public void m(int fieldNumber, List<Long> value, boolean packed) throws IOException {
        if (value instanceof f2) {
            B0(fieldNumber, (f2) value, packed);
        } else {
            C0(fieldNumber, value, packed);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public void n(int fieldNumber, long value) throws IOException {
        this.f86767a.n(fieldNumber, value);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public void o(int fieldNumber, List<?> value) throws IOException {
        for (int i10 = 0; i10 < value.size(); i10++) {
            E(fieldNumber, value.get(i10));
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public void p(int fieldNumber, boolean value) throws IOException {
        this.f86767a.p(fieldNumber, value);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public void q(int fieldNumber, int value) throws IOException {
        this.f86767a.c(fieldNumber, value);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    @Deprecated
    public void r(int fieldNumber) throws IOException {
        this.f86767a.g2(fieldNumber, 3);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public void s(int fieldNumber, List<Long> value, boolean packed) throws IOException {
        if (value instanceof f2) {
            i0(fieldNumber, (f2) value, packed);
        } else {
            j0(fieldNumber, value, packed);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    @Deprecated
    public void t(int fieldNumber) throws IOException {
        this.f86767a.g2(fieldNumber, 4);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public void u(int fieldNumber, List<Integer> value, boolean packed) throws IOException {
        if (value instanceof q1) {
            v0(fieldNumber, (q1) value, packed);
        } else {
            w0(fieldNumber, value, packed);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public void v(int fieldNumber, List<Double> value, boolean packed) throws IOException {
        if (value instanceof e0) {
            c0(fieldNumber, (e0) value, packed);
        } else {
            d0(fieldNumber, value, packed);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public void w(int fieldNumber, List<u> value) throws IOException {
        for (int i10 = 0; i10 < value.size(); i10++) {
            this.f86767a.S(fieldNumber, value.get(i10));
        }
    }

    public void w0(int fieldNumber, List<Integer> value, boolean packed) throws IOException {
        int i10 = 0;
        if (!packed) {
            while (i10 < value.size()) {
                this.f86767a.M(fieldNumber, value.get(i10).intValue());
                i10++;
            }
            return;
        }
        this.f86767a.g2(fieldNumber, 2);
        int iS0 = 0;
        for (int i11 = 0; i11 < value.size(); i11++) {
            iS0 += CodedOutputStream.S0(value.get(i11).intValue());
        }
        this.f86767a.h2(iS0);
        while (i10 < value.size()) {
            this.f86767a.d2(value.get(i10).intValue());
            i10++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public void x(int fieldNumber, List<String> value) throws IOException {
        int i10 = 0;
        if (!(value instanceof z1)) {
            while (i10 < value.size()) {
                this.f86767a.e(fieldNumber, value.get(i10));
                i10++;
            }
        } else {
            z1 z1Var = (z1) value;
            while (i10 < value.size()) {
                q0(fieldNumber, z1Var.k0(i10));
                i10++;
            }
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public void y(int fieldNumber, long value) throws IOException {
        this.f86767a.n(fieldNumber, value);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public void z(int fieldNumber, List<Long> value, boolean packed) throws IOException {
        if (value instanceof f2) {
            x0(fieldNumber, (f2) value, packed);
        } else {
            y0(fieldNumber, value, packed);
        }
    }
}