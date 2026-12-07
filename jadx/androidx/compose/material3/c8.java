package androidx.compose.material3;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DatePicker.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010%\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\r\u001a\u0004\u0018\u00010\u00022\b\u0010\t\u001a\u0004\u0018\u00010\b2\n\u0010\f\u001a\u00060\nj\u0002`\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0012\u001a\u0004\u0018\u00010\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\b2\n\u0010\f\u001a\u00060\nj\u0002`\u000b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001f\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u001b\u001a\u0004\b \u0010\u001dR \u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00140!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\"¨\u0006$"}, d2 = {"Landroidx/compose/material3/c8;", "Landroidx/compose/material3/b8;", "", "yearSelectionSkeleton", "selectedDateSkeleton", "selectedDateDescriptionSkeleton", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "monthMillis", "Ljava/util/Locale;", "Landroidx/compose/material3/CalendarLocale;", "locale", "a", "(Ljava/lang/Long;Ljava/util/Locale;)Ljava/lang/String;", "dateMillis", "", "forContentDescription", "c", "(Ljava/lang/Long;Ljava/util/Locale;Z)Ljava/lang/String;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "b", "e", "d", "", "Ljava/util/Map;", "formatterCache", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class c8 implements b8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final String f20787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final String f20788b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final String f20789c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Map<String, Object> f20790d = new LinkedHashMap();

    public c8(@qd.l String str, @qd.l String str2, @qd.l String str3) {
        this.f20787a = str;
        this.f20788b = str2;
        this.f20789c = str3;
    }

    @Override // androidx.compose.material3.b8
    @qd.m
    public String a(@qd.m Long l10, @qd.l Locale locale) {
        if (l10 == null) {
            return null;
        }
        return androidx.compose.material3.internal.k1.b(l10.longValue(), this.f20787a, locale, this.f20790d);
    }

    @Override // androidx.compose.material3.b8
    @qd.m
    public String c(@qd.m Long l10, @qd.l Locale locale, boolean z10) {
        if (l10 == null) {
            return null;
        }
        return androidx.compose.material3.internal.k1.b(l10.longValue(), z10 ? this.f20789c : this.f20788b, locale, this.f20790d);
    }

    @qd.l
    public final String d() {
        return this.f20789c;
    }

    @qd.l
    public final String e() {
        return this.f20788b;
    }

    public boolean equals(@qd.m Object obj) {
        if (!(obj instanceof c8)) {
            return false;
        }
        c8 c8Var = (c8) obj;
        return Intrinsics.g(this.f20787a, c8Var.f20787a) && Intrinsics.g(this.f20788b, c8Var.f20788b) && Intrinsics.g(this.f20789c, c8Var.f20789c);
    }

    @qd.l
    public final String f() {
        return this.f20787a;
    }

    public int hashCode() {
        return this.f20789c.hashCode() + androidx.compose.foundation.text.modifiers.k0.a(this.f20788b, this.f20787a.hashCode() * 31, 31);
    }
}