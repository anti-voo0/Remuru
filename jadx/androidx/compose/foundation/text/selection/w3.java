package androidx.compose.foundation.text.selection;

import kotlin.Metadata;

/* JADX INFO: compiled from: SelectionRegistrar.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u0000 \r2\u00020\u0001:\u0001\rJ\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\tH&¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H&¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0015H&¢\u0006\u0004\b\u0019\u0010\u001aJ?\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H&¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0006H&¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\tH&¢\u0006\u0004\b\"\u0010\u000eR\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020$0#8&X¦\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006(À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/text/selection/w3;", "", "Landroidx/compose/foundation/text/selection/t0;", "selectable", "h", "(Landroidx/compose/foundation/text/selection/t0;)Landroidx/compose/foundation/text/selection/t0;", "", "b", "(Landroidx/compose/foundation/text/selection/t0;)V", "", "e", "()J", "selectableId", "a", "(J)V", "Landroidx/compose/ui/layout/j0;", "layoutCoordinates", "Lo0/g;", "startPosition", "Landroidx/compose/foundation/text/selection/c1;", "adjustment", "", "isInTouchMode", "i", "(Landroidx/compose/ui/layout/j0;JLandroidx/compose/foundation/text/selection/c1;Z)V", "j", "(JZ)V", "newPosition", "previousPosition", "isStartHandle", "c", "(Landroidx/compose/ui/layout/j0;JJZLandroidx/compose/foundation/text/selection/c1;Z)Z", "d", "()V", "g", "Landroidx/collection/e1;", "Landroidx/compose/foundation/text/selection/w0;", "f", "()Landroidx/collection/e1;", "subselections", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface w3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final a f15744a = a.f15746a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f15745b = 0;

    /* JADX INFO: compiled from: SelectionRegistrar.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Landroidx/compose/foundation/text/selection/w3$a;", "", "<init>", "()V", "", "b", "J", "InvalidSelectableId", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f15746a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final long f15747b = 0;

        private a() {
        }
    }

    void a(long j10);

    void b(@qd.l t0 t0Var);

    boolean c(@qd.l androidx.compose.ui.layout.j0 j0Var, long j10, long j11, boolean z10, @qd.l c1 c1Var, boolean z11);

    void d();

    long e();

    @qd.l
    androidx.collection.e1<w0> f();

    void g(long j10);

    @qd.l
    t0 h(@qd.l t0 t0Var);

    void i(@qd.l androidx.compose.ui.layout.j0 j0Var, long j10, @qd.l c1 c1Var, boolean z10);

    void j(long j10, boolean z10);
}