package com.google.common.util.concurrent;

import java.lang.reflect.Constructor;
import java.util.Arrays;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class k1 implements com.google.common.base.t {
    @Override // com.google.common.base.t
    public final Object apply(Object obj) {
        return Arrays.asList(((Constructor) obj).getParameterTypes());
    }
}