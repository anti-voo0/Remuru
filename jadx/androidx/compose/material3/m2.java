package androidx.compose.material3;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: DatePicker.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.a9
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b!\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\u0010\n\u001a\u00060\bj\u0002`\t¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\n\u001a\u00060\bj\u0002`\t8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0019\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R+\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00068F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0011\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020!0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u001cR$\u0010(\u001a\u00020\u00022\u0006\u0010$\u001a\u00020\u00028F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b%\u0010&\"\u0004\b\r\u0010'¨\u0006)"}, d2 = {"Landroidx/compose/material3/m2;", "", "", "initialDisplayedMonthMillis", "Lkotlin/ranges/IntRange;", "yearRange", "Landroidx/compose/material3/xw;", "selectableDates", "Ljava/util/Locale;", "Landroidx/compose/material3/CalendarLocale;", "locale", "<init>", "(Ljava/lang/Long;Lkotlin/ranges/IntRange;Landroidx/compose/material3/xw;Ljava/util/Locale;)V", "a", "Lkotlin/ranges/IntRange;", "c", "()Lkotlin/ranges/IntRange;", "b", "Ljava/util/Locale;", "getLocale", "()Ljava/util/Locale;", "Landroidx/compose/material3/internal/h1;", "Landroidx/compose/material3/internal/h1;", "l", "()Landroidx/compose/material3/internal/h1;", "calendarModel", "<set-?>", "d", "Landroidx/compose/runtime/e5;", "()Landroidx/compose/material3/xw;", "m", "(Landroidx/compose/material3/xw;)V", "Landroidx/compose/runtime/e5;", "Landroidx/compose/material3/internal/l1;", "e", "_displayedMonth", "monthMillis", "f", "()J", "(J)V", "displayedMonthMillis", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/BaseDatePickerStateImpl\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,2305:1\n85#2:2306\n117#2,2:2307\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/BaseDatePickerStateImpl\n*L\n1133#1:2306\n1133#1:2307,2\n*E\n"})
public abstract class m2 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f24823f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final IntRange f24824a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Locale f24825b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.material3.internal.h1 f24826c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f24827d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5<androidx.compose.material3.internal.l1> f24828e;

    public m2(@qd.m Long l10, @qd.l IntRange intRange, @qd.l xw xwVar, @qd.l Locale locale) {
        androidx.compose.material3.internal.l1 l1VarO;
        this.f24824a = intRange;
        this.f24825b = locale;
        androidx.compose.material3.internal.i1 i1Var = new androidx.compose.material3.internal.i1(locale);
        this.f24826c = i1Var;
        this.f24827d = androidx.compose.runtime.y8.g(xwVar, null, 2, null);
        if (l10 != null) {
            l1VarO = i1Var.n(l10.longValue());
            if (!intRange.q(l1VarO.n())) {
                l1VarO = i1Var.o(i1Var.p());
            }
        } else {
            l1VarO = i1Var.o(i1Var.p());
        }
        this.f24828e = androidx.compose.runtime.y8.g(l1VarO, null, 2, null);
    }

    public final void a(long j10) {
        androidx.compose.material3.internal.l1 l1VarN = this.f24826c.n(j10);
        if (this.f24824a.q(l1VarN.n())) {
            this.f24828e.setValue(l1VarN);
        }
    }

    @qd.l
    public final xw b() {
        return (xw) this.f24827d.getValue();
    }

    @qd.l
    public final IntRange c() {
        return this.f24824a;
    }

    public final long f() {
        return this.f24828e.getValue().m();
    }

    @qd.l
    public final Locale getLocale() {
        return this.f24825b;
    }

    @qd.l
    public final androidx.compose.material3.internal.h1 l() {
        return this.f24826c;
    }

    public final void m(@qd.l xw xwVar) {
        this.f24827d.setValue(xwVar);
    }
}