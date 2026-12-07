package od;

import org.greenrobot.eventbus.g;

/* JADX INFO: compiled from: AndroidComponents.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final a f114554c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.greenrobot.eventbus.f f114555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f114556b;

    static {
        f114554c = b.c() ? b.b() : null;
    }

    public a(org.greenrobot.eventbus.f fVar, g gVar) {
        this.f114555a = fVar;
        this.f114556b = gVar;
    }

    public static boolean a() {
        return f114554c != null;
    }

    public static a b() {
        return f114554c;
    }
}