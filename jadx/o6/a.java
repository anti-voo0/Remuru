package o6;

/* JADX INFO: compiled from: Event.java */
/* JADX INFO: loaded from: classes5.dex */
public class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<T> f114530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final T f114531b;

    public a(Class<T> cls, T t10) {
        cls.getClass();
        this.f114530a = cls;
        t10.getClass();
        this.f114531b = t10;
    }

    public T a() {
        return this.f114531b;
    }

    public Class<T> b() {
        return this.f114530a;
    }

    public String toString() {
        return String.format("Event{type: %s, payload: %s}", this.f114530a, this.f114531b);
    }
}