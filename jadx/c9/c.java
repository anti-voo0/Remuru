package c9;

import androidx.compose.runtime.internal.y0;
import com.sand.airdroidkid.common.components.g2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConfigModule.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0010¨\u0006\u0011"}, d2 = {"Lc9/c;", "", "Lcom/sand/airdroidkid/common/configs/app/a;", "config", "<init>", "(Lcom/sand/airdroidkid/common/configs/app/a;)V", "a", "()Lcom/sand/airdroidkid/common/configs/app/a;", "Lcom/sand/airdroidkid/common/components/g2;", "c", "()Lcom/sand/airdroidkid/common/components/g2;", "Lcom/sand/airdroidkid/common/configs/urls/c;", "domainProvider", "Lcom/sand/airdroidkid/common/configs/urls/a;", "b", "(Lcom/sand/airdroidkid/common/configs/urls/c;)Lcom/sand/airdroidkid/common/configs/urls/a;", "Lcom/sand/airdroidkid/common/configs/app/a;", "common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 0)
@dagger.h
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f68572b = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final com.sand.airdroidkid.common.configs.app.a f68573a;

    public c(@qd.l com.sand.airdroidkid.common.configs.app.a config) {
        Intrinsics.p(config, "config");
        this.f68573a = config;
    }

    @dagger.i
    @qd.l
    public final com.sand.airdroidkid.common.configs.app.a a() {
        return this.f68573a;
    }

    @dagger.i
    @qd.l
    public final com.sand.airdroidkid.common.configs.urls.a b(@qd.l com.sand.airdroidkid.common.configs.urls.c domainProvider) {
        Intrinsics.p(domainProvider, "domainProvider");
        return new com.sand.airdroidkid.common.configs.urls.a(domainProvider);
    }

    @dagger.i
    @qd.l
    @wb.f
    public final g2 c() {
        return g2.m;
    }
}