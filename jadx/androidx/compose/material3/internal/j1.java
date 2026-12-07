package androidx.compose.material3.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchGroup;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CalendarModel.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\"\u0014\u0010\u0007\u001a\u00020\u00058\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0006\"\u0014\u0010\u000b\u001a\u00020\b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"", "localeFormat", "Landroidx/compose/material3/internal/t1;", "a", "(Ljava/lang/String;)Landroidx/compose/material3/internal/t1;", "", "I", "DaysInWeek", "", "b", "J", "MillisecondsIn24Hours", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f23308a = 7;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f23309b = 86400000;

    @qd.l
    public static final t1 a(@qd.l String str) {
        String strD4 = StringsKt.D4(StringsKt.z2(new Regex("y{1,4}").p(new Regex("M{1,2}").p(new Regex("d{1,2}").p(new Regex("[^dMy/\\-.]").p(str, ""), "dd"), "MM"), "yyyy"), "My", "M/y", false, 4, null), ".");
        MatchResult matchResultD = new Regex("[/\\-.]").d(strD4, 0);
        Intrinsics.m(matchResultD);
        MatchGroup matchGroup = matchResultD.a().get(0);
        Intrinsics.m(matchGroup);
        return new t1(strD4, matchGroup.f().charAt(0));
    }
}