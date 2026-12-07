package i9;

import androidx.compose.runtime.internal.y0;
import com.sand.airdroidkid.common.configs.log.e;
import k9.h;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.log4j.Logger;
import org.greenrobot.eventbus.ThreadMode;
import qd.l;
import qd.m;
import wb.f;

/* JADX INFO: compiled from: PushEventReceiver.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\"\u0010\u001d\u001a\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u0015\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Li9/a;", "", "<init>", "()V", "", "b", "d", "Lj9/b;", "event", "onPushConnectStateChangeEvent", "(Lj9/b;)V", "Lk9/h;", "onHeartBeatSuccessEvent", "(Lk9/h;)V", "Lk9/f;", "onHeartBeatFailedEvent", "(Lk9/f;)V", "Lj9/a;", "onCheckPushServiceEvent", "(Lj9/a;)V", "Lorg/apache/log4j/Logger;", "a", "Lorg/apache/log4j/Logger;", "logger", "Lorg/greenrobot/eventbus/c;", "Lorg/greenrobot/eventbus/c;", "()Lorg/greenrobot/eventbus/c;", "c", "(Lorg/greenrobot/eventbus/c;)V", "mBus", "common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 0)
@f
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f98559c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final Logger f98560a = e.c.f("PushEventReceiver");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @wb.a
    public org.greenrobot.eventbus.c f98561b;

    @wb.a
    public a() {
    }

    @l
    public final org.greenrobot.eventbus.c a() {
        org.greenrobot.eventbus.c cVar = this.f98561b;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.S("mBus");
        throw null;
    }

    public final void b() {
        a().v(this);
    }

    public final void c(@l org.greenrobot.eventbus.c cVar) {
        Intrinsics.p(cVar, "<set-?>");
        this.f98561b = cVar;
    }

    public final void d() {
        a().A(this);
    }

    @org.greenrobot.eventbus.l(threadMode = ThreadMode.BACKGROUND)
    public final void onCheckPushServiceEvent(@l j9.a event) {
        Intrinsics.p(event, "event");
        this.f98560a.info("PushService[ACTION_CHECK]: " + event.c() + " , " + event.b());
    }

    @org.greenrobot.eventbus.l(threadMode = ThreadMode.BACKGROUND)
    public final void onHeartBeatFailedEvent(@m k9.f fVar) {
        this.f98560a.info("HeartBeatFailedEvent");
    }

    @org.greenrobot.eventbus.l(threadMode = ThreadMode.BACKGROUND)
    public final void onHeartBeatSuccessEvent(@m h hVar) {
    }

    @org.greenrobot.eventbus.l(threadMode = ThreadMode.BACKGROUND)
    public final void onPushConnectStateChangeEvent(@l j9.b event) {
        Intrinsics.p(event, "event");
        this.f98560a.info("PushConnectStateChangeEvent: ".concat(com.sand.airdroidkid.common.base.a.f(event.a())));
    }
}