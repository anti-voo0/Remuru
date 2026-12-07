package androidx.compose.ui.layout;

import androidx.compose.ui.layout.g3;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SubcomposeLayout.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B#\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0011R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\f8VX\u0096\u0004¢\u0006\f\u0012\u0004\b\u000f\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Landroidx/compose/ui/layout/l3;", "Ljava/lang/IllegalStateException;", "Lkotlin/IllegalStateException;", "Landroidx/collection/m0;", "operations", "", "slotId", "", "cause", "<init>", "(Landroidx/collection/m0;Ljava/lang/Object;Ljava/lang/Throwable;)V", "", "", "b", "()Ljava/util/List;", "a", "Landroidx/collection/m0;", "Ljava/lang/Object;", "getMessage", "()Ljava/lang/String;", "()V", "message", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSubcomposeLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/SubcomposeLayoutPausableCompositionException\n+ 2 IntList.kt\nandroidx/collection/IntList\n*L\n1#1,1577:1\n65#2:1578\n*S KotlinDebug\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/SubcomposeLayoutPausableCompositionException\n*L\n1535#1:1578\n*E\n"})
final class l3 extends IllegalStateException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.collection.m0 f34206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final Object f34207b;

    public l3(@qd.l androidx.collection.m0 m0Var, @qd.m Object obj, @qd.m Throwable th) {
        super(th);
        this.f34206a = m0Var;
        this.f34207b = obj;
    }

    public static /* synthetic */ void a() {
    }

    private final List<String> b() {
        String strA;
        List listJ = CollectionsKt.j();
        for (int i10 = this.f34206a.f6066b - 1; i10 >= 0; i10 += -1) {
            int iW = this.f34206a.w(i10);
            g3.a aVar = g3.f34115b;
            aVar.getClass();
            if (iW == g3.b()) {
                strA = "CancelPausedPrecomposition";
            } else {
                aVar.getClass();
                if (iW == g3.h()) {
                    strA = "ReuseForceSyncDeactivation";
                } else {
                    aVar.getClass();
                    if (iW == g3.i()) {
                        strA = "ReuseScheduleOutOfFrameDeactivation";
                    } else {
                        aVar.getClass();
                        if (iW == g3.j()) {
                            strA = "ReuseSyncDeactivation";
                        } else {
                            aVar.getClass();
                            if (iW == g3.g()) {
                                strA = "ReuseDeactivationViaHost";
                            } else {
                                aVar.getClass();
                                if (iW == g3.r()) {
                                    strA = "TookFromPrecomposeMap";
                                } else {
                                    aVar.getClass();
                                    if (iW == g3.n()) {
                                        strA = "Subcompose";
                                    } else {
                                        aVar.getClass();
                                        if (iW == g3.p()) {
                                            strA = "SubcomposeNew";
                                        } else {
                                            aVar.getClass();
                                            if (iW == g3.q()) {
                                                strA = "SubcomposePausable";
                                            } else {
                                                aVar.getClass();
                                                if (iW == g3.o()) {
                                                    strA = "SubcomposeForceReuse";
                                                } else {
                                                    aVar.getClass();
                                                    if (iW == g3.c()) {
                                                        strA = "DeactivateOutOfFrame";
                                                    } else {
                                                        aVar.getClass();
                                                        if (iW == g3.d()) {
                                                            strA = "DeactivateOutOfFrameCancelled";
                                                        } else {
                                                            aVar.getClass();
                                                            if (iW == g3.l()) {
                                                                strA = "SlotToReusedFromOnDeactivate";
                                                            } else {
                                                                aVar.getClass();
                                                                if (iW == g3.m()) {
                                                                    strA = "SlotToReusedFromOnReuse";
                                                                } else {
                                                                    aVar.getClass();
                                                                    if (iW == g3.k()) {
                                                                        strA = "Reused";
                                                                    } else {
                                                                        aVar.getClass();
                                                                        if (iW == g3.f()) {
                                                                            strA = "ResumePaused";
                                                                        } else {
                                                                            aVar.getClass();
                                                                            if (iW == g3.e()) {
                                                                                strA = "PausePaused";
                                                                            } else {
                                                                                aVar.getClass();
                                                                                strA = iW == g3.a() ? "ApplyPaused" : android.support.v4.media.a.a("Unexpected ", iW);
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
                            }
                        }
                    }
                }
            }
            ((ListBuilder) listJ).add(i10 + ": " + strA);
        }
        return CollectionsKt.b(listJ);
    }

    @Override // java.lang.Throwable
    @qd.m
    public String getMessage() {
        StringBuilder sb2 = new StringBuilder("\n            |slotid=");
        sb2.append(this.f34207b);
        sb2.append(". Last operations:\n            |");
        return StringsKt.x(android.support.v4.media.c.a(sb2, CollectionsKt.r3(b(), "\n", null, null, 0, null, null, 62, null), "\n            "), null, 1, null);
    }
}