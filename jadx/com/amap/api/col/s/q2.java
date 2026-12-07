package com.amap.api.col.s;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;

/* JADX INFO: compiled from: StatisticsPubDataStrategy.java */
/* JADX INFO: loaded from: classes3.dex */
public final class q2 extends r2 {
    public q2() {
    }

    @Override // com.amap.api.col.s.r2
    protected final byte[] b(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(new SimpleDateFormat("yyyyMMdd HHmmss").format(new Date()));
        stringBuffer.append(" ");
        stringBuffer.append(UUID.randomUUID().toString());
        stringBuffer.append(" ");
        if (stringBuffer.length() != 53) {
            return new byte[0];
        }
        byte[] bArrP = u0.p(stringBuffer.toString());
        byte[] bArr2 = new byte[bArrP.length + bArr.length];
        System.arraycopy(bArrP, 0, bArr2, 0, bArrP.length);
        System.arraycopy(bArr, 0, bArr2, bArrP.length, bArr.length);
        return bArr2;
    }

    public q2(r2 r2Var) {
        super(r2Var);
    }
}