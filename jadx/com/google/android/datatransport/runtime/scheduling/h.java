package com.google.android.datatransport.runtime.scheduling;

import android.content.Context;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.y;

/* JADX INFO: compiled from: SchedulingModule.java */
/* JADX INFO: loaded from: classes3.dex */
@f5.e
public abstract class h {
    @f5.f
    static y b(Context context, com.google.android.datatransport.runtime.scheduling.persistence.d dVar, com.google.android.datatransport.runtime.scheduling.jobscheduling.g gVar, @com.google.android.datatransport.runtime.time.b com.google.android.datatransport.runtime.time.a aVar) {
        return new com.google.android.datatransport.runtime.scheduling.jobscheduling.e(context, dVar, gVar);
    }

    @f5.a
    abstract e a(c cVar);
}