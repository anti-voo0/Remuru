package o9;

/* JADX INFO: compiled from: EventChannel.java */
/* JADX INFO: loaded from: classes6.dex */
public interface a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f114540a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f114541b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f114542c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f114543d = 3;

    boolean a(String heartBeat);

    boolean b(byte[] bytes);

    boolean c(String msg);

    int getType();

    boolean isReady();
}