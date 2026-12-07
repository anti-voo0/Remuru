package ma;

import com.sand.airdroidkids.servers.http.handlers.i;
import com.sand.airdroidkids.vnc.RotationListenerService;
import dagger.k;
import kotlin.Metadata;
import qd.l;

/* JADX INFO: compiled from: ForwardHttpComponent.kt */
/* JADX INFO: loaded from: classes6.dex */
@k
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001:\u0001\u0012J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018H&¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001cÀ\u0006\u0003"}, d2 = {"Lma/a;", "", "Lcom/sand/airdroidkids/servers/forward/data/processing/b;", "handler", "", "b", "(Lcom/sand/airdroidkids/servers/forward/data/processing/b;)V", "Lcom/sand/airdroidkids/servers/http/handlers/e;", "f", "(Lcom/sand/airdroidkids/servers/http/handlers/e;)V", "Lcom/sand/airdroidkids/servers/http/handlers/l;", "c", "(Lcom/sand/airdroidkids/servers/http/handlers/l;)V", "Lcom/sand/airdroidkids/servers/http/handlers/i;", "d", "(Lcom/sand/airdroidkids/servers/http/handlers/i;)V", "Lcom/sand/airdroidkids/ime/a;", "helper", "a", "(Lcom/sand/airdroidkids/ime/a;)V", "Lcom/sand/airdroidkids/vnc/RotationListenerService;", "service", "g", "(Lcom/sand/airdroidkids/vnc/RotationListenerService;)V", "Lcom/sand/airdroidkids/vnc/c;", "listener", "e", "(Lcom/sand/airdroidkids/vnc/c;)V", "AirDroid_Kids_1.8.7.0_intlRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface a {

    /* JADX INFO: renamed from: ma.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ForwardHttpComponent.kt */
    @k.b
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lma/a$a;", "", "Lma/a;", "create", "()Lma/a;", "AirDroid_Kids_1.8.7.0_intlRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface InterfaceC1214a {
        @l
        a create();
    }

    void a(@l com.sand.airdroidkids.ime.a aVar);

    void b(@l com.sand.airdroidkids.servers.forward.data.processing.b bVar);

    void c(@l com.sand.airdroidkids.servers.http.handlers.l lVar);

    void d(@l i iVar);

    void e(@l com.sand.airdroidkids.vnc.c cVar);

    void f(@l com.sand.airdroidkids.servers.http.handlers.e eVar);

    void g(@l RotationListenerService rotationListenerService);
}