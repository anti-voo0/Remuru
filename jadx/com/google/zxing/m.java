package com.google.zxing;

import java.util.Map;

/* JADX INFO: compiled from: Reader.java */
/* JADX INFO: loaded from: classes5.dex */
public interface m {
    n a(c cVar, Map<d, ?> map) throws NotFoundException, ChecksumException, FormatException;

    n c(c cVar) throws NotFoundException, ChecksumException, FormatException;

    void reset();
}