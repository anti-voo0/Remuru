package com.google.zxing.multi;

import com.google.zxing.NotFoundException;
import com.google.zxing.d;
import com.google.zxing.n;
import java.util.Map;

/* JADX INFO: compiled from: MultipleBarcodeReader.java */
/* JADX INFO: loaded from: classes5.dex */
public interface c {
    n[] b(com.google.zxing.c cVar) throws NotFoundException;

    n[] d(com.google.zxing.c cVar, Map<d, ?> map) throws NotFoundException;
}