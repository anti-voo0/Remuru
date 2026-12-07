package e1;

import androidx.compose.runtime.internal.y0;
import d1.j;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import qd.l;

/* JADX INFO: compiled from: LoremIpsum.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\t\b\u0016¢\u0006\u0004\b\u0005\u0010\u0007J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Le1/c;", "Ld1/j;", "", "", "words", "<init>", "(I)V", "()V", "e", "(I)Ljava/lang/String;", "a", "I", "Lkotlin/sequences/Sequence;", "f0", "()Lkotlin/sequences/Sequence;", "values", "ui-tooling-preview"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
public class c implements j<String> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f96533b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f96534a;

    public c(int i10) {
        this.f96534a = i10;
    }

    private final String e(int i10) {
        final Ref.IntRef intRef = new Ref.IntRef();
        final int size = d.f96535a.size();
        return SequencesKt.H1(SequencesKt.E3(SequencesKt.u(new Function0() { // from class: e1.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return c.f(intRef, size);
            }
        }), i10), " ", null, null, 0, null, null, 62, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String f(Ref.IntRef intRef, int i10) {
        List list = d.f96535a;
        int i11 = intRef.f108334a;
        intRef.f108334a = i11 + 1;
        return (String) list.get(i11 % i10);
    }

    @Override // d1.j
    @l
    public Sequence<String> f0() {
        return SequencesKt.C(e(this.f96534a));
    }

    public c() {
        this(500);
    }
}