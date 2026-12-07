package oa;

import dagger.internal.h;
import dagger.internal.t;
import dagger.internal.w;
import dagger.internal.x;

/* JADX INFO: compiled from: CharacterAIAccessibilityEventFilter_Factory.java */
/* JADX INFO: loaded from: classes6.dex */
@dagger.internal.e
@x
@w
public final class g implements h<f> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t<com.sand.airdroidkid.common.configs.log.e> f114553a;

    private g(t<com.sand.airdroidkid.common.configs.log.e> log4jUtilsProvider) {
        this.f114553a = log4jUtilsProvider;
    }

    public static g a(t<com.sand.airdroidkid.common.configs.log.e> log4jUtilsProvider) {
        return new g(log4jUtilsProvider);
    }

    public static f c(com.sand.airdroidkid.common.configs.log.e log4jUtils) {
        return new f(log4jUtils);
    }

    @Override // wb.c, sb.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f get() {
        return new f(this.f114553a.get());
    }
}