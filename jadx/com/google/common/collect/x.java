package com.google.common.collect;

/* JADX INFO: compiled from: BoundType.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
public enum x {
    OPEN(false),
    CLOSED(true);

    final boolean inclusive;

    x(boolean inclusive) {
        this.inclusive = inclusive;
    }

    static x b(boolean inclusive) {
        return inclusive ? CLOSED : OPEN;
    }
}