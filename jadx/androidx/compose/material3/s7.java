package androidx.compose.material3;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: DateInput.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.a9
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\t\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\n\u0012\u0006\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J+\u0010\u0018\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u00132\n\u0010\u0017\u001a\u00060\u0015j\u0002`\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\"R\u0014\u0010\f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\"R\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\"R\u0014\u0010\u000e\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\"R$\u0010+\u001a\u0004\u0018\u00010&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b\u001c\u0010)\"\u0004\b \u0010*R$\u0010-\u001a\u0004\u0018\u00010&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010(\u001a\u0004\b\u001a\u0010)\"\u0004\b\u001e\u0010*¨\u0006."}, d2 = {"Landroidx/compose/material3/s7;", "", "Lkotlin/ranges/IntRange;", "yearRange", "Landroidx/compose/material3/xw;", "selectableDates", "Landroidx/compose/material3/internal/t1;", "dateInputFormat", "Landroidx/compose/material3/b8;", "dateFormatter", "", "errorDatePattern", "errorDateOutOfYearRange", "errorInvalidNotAllowed", "errorInvalidRangeInput", "<init>", "(Lkotlin/ranges/IntRange;Landroidx/compose/material3/xw;Landroidx/compose/material3/internal/t1;Landroidx/compose/material3/b8;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroidx/compose/material3/internal/g1;", "dateToValidate", "Landroidx/compose/material3/ui;", "inputIdentifier", "Ljava/util/Locale;", "Landroidx/compose/material3/CalendarLocale;", "locale", "e", "(Landroidx/compose/material3/internal/g1;ILjava/util/Locale;)Ljava/lang/String;", "a", "Lkotlin/ranges/IntRange;", "b", "Landroidx/compose/material3/xw;", "c", "Landroidx/compose/material3/internal/t1;", "d", "Landroidx/compose/material3/b8;", "Ljava/lang/String;", "f", "g", "h", "", "i", "Ljava/lang/Long;", "()Ljava/lang/Long;", "(Ljava/lang/Long;)V", "currentStartDateMillis", "j", "currentEndDateMillis", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class s7 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f27068k = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final IntRange f27069a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final xw f27070b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.material3.internal.t1 f27071c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final b8 f27072d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final String f27073e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final String f27074f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final String f27075g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final String f27076h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.m
    private Long f27077i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.m
    private Long f27078j;

    public s7(@qd.l IntRange intRange, @qd.l xw xwVar, @qd.l androidx.compose.material3.internal.t1 t1Var, @qd.l b8 b8Var, @qd.l String str, @qd.l String str2, @qd.l String str3, @qd.l String str4) {
        this.f27069a = intRange;
        this.f27070b = xwVar;
        this.f27071c = t1Var;
        this.f27072d = b8Var;
        this.f27073e = str;
        this.f27074f = str2;
        this.f27075g = str3;
        this.f27076h = str4;
    }

    @qd.m
    public final Long a() {
        return this.f27078j;
    }

    @qd.m
    public final Long b() {
        return this.f27077i;
    }

    public final void c(@qd.m Long l10) {
        this.f27078j = l10;
    }

    public final void d(@qd.m Long l10) {
        this.f27077i = l10;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0075  */
    @qd.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String e(@qd.m androidx.compose.material3.internal.g1 g1Var, int i10, @qd.l Locale locale) {
        if (g1Var == null) {
            String str = this.f27073e;
            String upperCase = this.f27071c.f().toUpperCase(Locale.ROOT);
            Intrinsics.o(upperCase, "toUpperCase(...)");
            return androidx.compose.material3.internal.m3.a(str, upperCase);
        }
        if (!this.f27069a.q(g1Var.l())) {
            return androidx.compose.material3.internal.m3.a(this.f27074f, d4.c(this.f27069a.j(), 0, 0, false, locale, 7, null), d4.c(this.f27069a.l(), 0, 0, false, locale, 7, null));
        }
        this.f27070b.getClass();
        ui.f27963b.getClass();
        if (i10 == ui.f27965d) {
            long jK = g1Var.k();
            Long l10 = this.f27078j;
            if (jK <= (l10 != null ? l10.longValue() : Long.MAX_VALUE)) {
                if (i10 != ui.f27966e) {
                    return "";
                }
                long jK2 = g1Var.k();
                Long l11 = this.f27077i;
                if (jK2 >= (l11 != null ? l11.longValue() : Long.MIN_VALUE)) {
                    return "";
                }
            }
        }
        return this.f27076h;
    }
}