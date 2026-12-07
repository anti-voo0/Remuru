package androidx.paging;

import androidx.paging.r2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: RecordingCallback.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u0003\b\u0000\u0018\u0000 \n2\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\tJ\u001f\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\tJ\u0015\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0001¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0010¨\u0006\u0012"}, d2 = {"Landroidx/paging/g4;", "Landroidx/paging/r2$c;", "<init>", "()V", "", "position", "count", "", "a", "(II)V", "b", "c", "other", "d", "(Landroidx/paging/r2$c;)V", "", "Ljava/util/List;", "list", "paging-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class g4 extends r2.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f60163b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f60164c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f60165d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f60166e = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final List<Integer> f60167a = new ArrayList();

    /* JADX INFO: compiled from: RecordingCallback.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Landroidx/paging/g4$a;", "", "<init>", "()V", "", "Changed", "I", "Inserted", "Removed", "paging-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    @Override // androidx.paging.r2.c
    public void a(int i10, int i11) {
        this.f60167a.add(0);
        this.f60167a.add(Integer.valueOf(i10));
        this.f60167a.add(Integer.valueOf(i11));
    }

    @Override // androidx.paging.r2.c
    public void b(int i10, int i11) {
        this.f60167a.add(1);
        this.f60167a.add(Integer.valueOf(i10));
        this.f60167a.add(Integer.valueOf(i11));
    }

    @Override // androidx.paging.r2.c
    public void c(int i10, int i11) {
        this.f60167a.add(2);
        this.f60167a.add(Integer.valueOf(i10));
        this.f60167a.add(Integer.valueOf(i11));
    }

    public final void d(@qd.l r2.c other) {
        Intrinsics.p(other, "other");
        IntProgression intProgressionB1 = RangesKt.B1(RangesKt.W1(0, this.f60167a.size()), 3);
        int iJ = intProgressionB1.j();
        int iL = intProgressionB1.l();
        int iM = intProgressionB1.m();
        if ((iM > 0 && iJ <= iL) || (iM < 0 && iL <= iJ)) {
            while (true) {
                int iIntValue = this.f60167a.get(iJ).intValue();
                if (iIntValue == 0) {
                    other.a(this.f60167a.get(iJ + 1).intValue(), this.f60167a.get(iJ + 2).intValue());
                } else if (iIntValue == 1) {
                    other.b(this.f60167a.get(iJ + 1).intValue(), this.f60167a.get(iJ + 2).intValue());
                } else {
                    if (iIntValue != 2) {
                        throw new IllegalStateException("Unexpected recording value");
                    }
                    other.c(this.f60167a.get(iJ + 1).intValue(), this.f60167a.get(iJ + 2).intValue());
                }
                if (iJ == iL) {
                    break;
                } else {
                    iJ += iM;
                }
            }
        }
        this.f60167a.clear();
    }
}