package androidx.compose.foundation.style;

import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;

/* JADX INFO: compiled from: StyleState.kt */
/* JADX INFO: loaded from: classes.dex */
@c
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/compose/foundation/style/g;", "Landroidx/compose/foundation/style/d0;", "Lx0/a;", "Landroidx/compose/foundation/style/f;", "<init>", "()V", "Landroidx/compose/foundation/style/e;", "state", "l", "(Landroidx/compose/foundation/style/e;)Lx0/a;", "value", "", "m", "(Lx0/a;Landroidx/compose/foundation/style/e;)V", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class g extends d0<x0.a> implements f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    public static final g f12896i = new g();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f12897j = 8;

    /* JADX INFO: compiled from: StyleState.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f12898a;

        static {
            int[] iArr = new int[x0.a.values().length];
            try {
                iArr[x0.a.On.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[x0.a.Off.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f12898a = iArr;
        }
    }

    private g() {
        super(x0.a.Off);
    }

    @Override // androidx.compose.foundation.style.d0
    @qd.l
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public x0.a g(@qd.l e eVar) {
        int iM = eVar.m() & 96;
        return iM != 0 ? iM != 32 ? x0.a.Indeterminate : x0.a.On : x0.a.Off;
    }

    @Override // androidx.compose.foundation.style.d0
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public void k(@qd.l x0.a aVar, @qd.l e eVar) {
        int iM = eVar.m() & (-97);
        int i10 = a.f12898a[aVar.ordinal()];
        eVar.v((i10 != 1 ? i10 != 2 ? 64 : 0 : 32) | iM);
    }
}