package androidx.media3.datasource;

import androidx.media3.common.PriorityTaskManager;
import androidx.media3.datasource.o;

/* JADX INFO: compiled from: PriorityDataSourceFactory.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
@Deprecated
public final class h1 implements o.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o.a f50071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PriorityTaskManager f50072b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f50073c;

    public h1(o.a aVar, PriorityTaskManager priorityTaskManager, int i10) {
        this.f50071a = aVar;
        this.f50072b = priorityTaskManager;
        this.f50073c = i10;
    }

    @Override // androidx.media3.datasource.o.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public g1 a() {
        return new g1(this.f50071a.a(), this.f50072b, this.f50073c);
    }
}