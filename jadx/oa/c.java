package oa;

import androidx.compose.runtime.internal.y0;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: AccessibilityEventFilterProvider.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR'\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Loa/c;", "", "Loa/f;", "characterAIAccessibilityEventFilter", "<init>", "(Loa/f;)V", "", "packageName", "Loa/a;", "d", "(Ljava/lang/String;)Loa/a;", "a", "Loa/f;", "", "b", "Lkotlin/Lazy;", "c", "()Ljava/util/Map;", "filtersMap", "AirDroid_Kids_1.8.7.0_intlRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 0)
@wb.f
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f114545c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final f f114546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final Lazy f114547b;

    @wb.a
    public c(@l f characterAIAccessibilityEventFilter) {
        Intrinsics.p(characterAIAccessibilityEventFilter, "characterAIAccessibilityEventFilter");
        this.f114546a = characterAIAccessibilityEventFilter;
        this.f114547b = LazyKt.c(new Function0() { // from class: oa.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return c.b(this.f114544a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map b(c cVar) {
        return MapsKt.k(new Pair(com.sand.airdroidkids.detect.model.g.CHARACTER_AI.d(), cVar.f114546a));
    }

    private final Map<String, a> c() {
        return (Map) this.f114547b.getValue();
    }

    @m
    public final a d(@l String packageName) {
        Intrinsics.p(packageName, "packageName");
        return c().get(packageName);
    }
}