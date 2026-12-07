package h6;

/* JADX INFO: compiled from: MiddleOutFallbackStrategy.java */
/* JADX INFO: loaded from: classes5.dex */
public class a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f98339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d[] f98340b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f98341c;

    public a(int i10, d... dVarArr) {
        this.f98339a = i10;
        this.f98340b = dVarArr;
        this.f98341c = new b(i10);
    }

    @Override // h6.d
    public StackTraceElement[] a(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= this.f98339a) {
            return stackTraceElementArr;
        }
        StackTraceElement[] stackTraceElementArrA = stackTraceElementArr;
        for (d dVar : this.f98340b) {
            if (stackTraceElementArrA.length <= this.f98339a) {
                break;
            }
            stackTraceElementArrA = dVar.a(stackTraceElementArr);
        }
        return stackTraceElementArrA.length > this.f98339a ? this.f98341c.a(stackTraceElementArrA) : stackTraceElementArrA;
    }
}