package androidx.compose.ui.platform;

import android.view.View;
import kotlin.Metadata;
import q0.b;

/* JADX INFO: compiled from: HapticFeedback.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/compose/ui/platform/r1;", "Lq0/a;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "Lq0/b;", "hapticFeedbackType", "", "a", "(I)V", "Landroid/view/View;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class r1 implements q0.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f35647b = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final View f35648a;

    public r1(@qd.l View view) {
        this.f35648a = view;
    }

    @Override // q0.a
    public void a(int i10) {
        int i11;
        b.a aVar = q0.b.f118198b;
        aVar.getClass();
        q0.d dVar = q0.d.f118202a;
        if (i10 == dVar.a()) {
            i11 = 16;
        } else {
            aVar.getClass();
            if (i10 == dVar.b()) {
                i11 = 6;
            } else {
                aVar.getClass();
                if (i10 == dVar.c()) {
                    i11 = 13;
                } else {
                    aVar.getClass();
                    if (i10 == dVar.d()) {
                        i11 = 23;
                    } else {
                        aVar.getClass();
                        if (i10 == dVar.e()) {
                            i11 = 3;
                        } else {
                            aVar.getClass();
                            if (i10 == dVar.f()) {
                                i11 = 0;
                            } else {
                                aVar.getClass();
                                if (i10 == dVar.g()) {
                                    i11 = 17;
                                } else {
                                    aVar.getClass();
                                    if (i10 == dVar.h()) {
                                        i11 = 27;
                                    } else {
                                        aVar.getClass();
                                        if (i10 == dVar.i()) {
                                            i11 = 26;
                                        } else {
                                            aVar.getClass();
                                            if (i10 == dVar.j()) {
                                                i11 = 9;
                                            } else {
                                                aVar.getClass();
                                                if (i10 == dVar.k()) {
                                                    i11 = 22;
                                                } else {
                                                    aVar.getClass();
                                                    if (i10 == dVar.l()) {
                                                        i11 = 21;
                                                    } else {
                                                        aVar.getClass();
                                                        i11 = i10 == dVar.m() ? 1 : -1;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        androidx.core.view.y1.r1(this.f35648a, i11);
    }
}